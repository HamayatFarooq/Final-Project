package ca.hamayatfarooq.guardianreader.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import ca.hamayatfarooq.guardianreader.model.NewsStory;

import java.util.ArrayList;
import java.util.List;

/**
 * Data-access layer that exposes the create / read / delete operations the rest
 * of the app needs for bookmarked stories. Every direct SQLite call is hidden
 * behind plain Java methods so the activities never touch the database
 * directly.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class BookmarkStore {

    private final BookmarkDbHelper helper;

    /**
     * @param context context used to open the underlying database
     */
    public BookmarkStore(Context context) {
        this.helper = new BookmarkDbHelper(context.getApplicationContext());
    }

    /**
     * Inserts a story into the bookmark table. Duplicate links are ignored so
     * the same article cannot be saved twice.
     *
     * @param story the story to persist
     * @return the new row id, or {@code -1} if the row already existed
     */
    public long add(NewsStory story) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(BookmarkDbHelper.COL_HEADLINE, story.getHeadline());
        values.put(BookmarkDbHelper.COL_SECTION, story.getSection());
        values.put(BookmarkDbHelper.COL_LINK, story.getLink());
        values.put(BookmarkDbHelper.COL_PUBLISHED, story.getPublished());
        values.put(BookmarkDbHelper.COL_SAVED_AT, System.currentTimeMillis());
        long id = db.insertWithOnConflict(BookmarkDbHelper.TABLE_BOOKMARKS, null,
                values, SQLiteDatabase.CONFLICT_IGNORE);
        db.close();
        story.setRowId(id);
        return id;
    }

    /**
     * Removes the row with the given id.
     *
     * @param rowId primary key of the row to delete
     * @return the number of rows removed (0 or 1)
     */
    public int remove(long rowId) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int rows = db.delete(BookmarkDbHelper.TABLE_BOOKMARKS,
                BookmarkDbHelper.COL_ID + "=?",
                new String[]{String.valueOf(rowId)});
        db.close();
        return rows;
    }

    /**
     * Reads every saved story, newest first.
     *
     * @return an ordered list of bookmarked stories (never {@code null})
     */
    public List<NewsStory> listAll() {
        List<NewsStory> out = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.query(BookmarkDbHelper.TABLE_BOOKMARKS, null,
                null, null, null, null,
                BookmarkDbHelper.COL_SAVED_AT + " DESC");
        while (c.moveToNext()) {
            NewsStory story = new NewsStory(
                    c.getString(c.getColumnIndexOrThrow(BookmarkDbHelper.COL_HEADLINE)),
                    c.getString(c.getColumnIndexOrThrow(BookmarkDbHelper.COL_SECTION)),
                    c.getString(c.getColumnIndexOrThrow(BookmarkDbHelper.COL_LINK)),
                    c.getString(c.getColumnIndexOrThrow(BookmarkDbHelper.COL_PUBLISHED)));
            story.setRowId(c.getLong(c.getColumnIndexOrThrow(BookmarkDbHelper.COL_ID)));
            out.add(story);
        }
        c.close();
        db.close();
        return out;
    }
}
