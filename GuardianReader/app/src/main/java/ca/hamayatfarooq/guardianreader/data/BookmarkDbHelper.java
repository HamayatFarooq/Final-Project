package ca.hamayatfarooq.guardianreader.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Owns creation and version management of the local SQLite database that keeps
 * the reader's saved (bookmarked) stories.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class BookmarkDbHelper extends SQLiteOpenHelper {

    /** File name of the database stored on the device. */
    public static final String DATABASE_NAME = "guardian_reader.db";
    /** Schema version; increment whenever the table layout changes. */
    public static final int DATABASE_VERSION = 1;

    /** Name of the single table used by the app. */
    public static final String TABLE_BOOKMARKS = "saved_stories";
    /** Primary key column. */
    public static final String COL_ID = "_id";
    /** Headline column. */
    public static final String COL_HEADLINE = "headline";
    /** Section column. */
    public static final String COL_SECTION = "section";
    /** Link column (unique). */
    public static final String COL_LINK = "link";
    /** Publication date column. */
    public static final String COL_PUBLISHED = "published";
    /** Timestamp of when the row was saved, used for ordering. */
    public static final String COL_SAVED_AT = "saved_at";

    /**
     * @param context any valid context used to locate the database file
     */
    public BookmarkDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /** Runs once when the database file is first created. */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_BOOKMARKS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_HEADLINE + " TEXT NOT NULL, " +
                COL_SECTION + " TEXT, " +
                COL_LINK + " TEXT NOT NULL UNIQUE, " +
                COL_PUBLISHED + " TEXT, " +
                COL_SAVED_AT + " INTEGER)");
    }

    /**
     * Simple destructive upgrade strategy that is acceptable for a course
     * project: drop the old table and recreate it.
     *
     * @param db         the database being upgraded
     * @param oldVersion previous schema version
     * @param newVersion new schema version
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKMARKS);
        onCreate(db);
    }
}
