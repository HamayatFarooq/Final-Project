package ca.hamayatfarooq.guardianreader;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import ca.hamayatfarooq.guardianreader.data.BookmarkStore;
import ca.hamayatfarooq.guardianreader.model.NewsStory;
import ca.hamayatfarooq.guardianreader.ui.StoryListAdapter;

import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * Displays the reader's saved stories from the SQLite database. Saved stories
 * survive app restarts. Tapping a row re-opens its detail view, while a long
 * press deletes it and offers an Undo action through a Snackbar.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class BookmarksActivity extends BaseActivity {

    private BookmarkStore store;
    private StoryListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmarks);
        helpBodyRes = R.string.help_bookmarks;
        setupToolbar(findViewById(R.id.toolbar), R.string.title_bookmarks);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        store = new BookmarkStore(this);
        ListView list = findViewById(R.id.bookmark_list);
        list.setEmptyView(findViewById(R.id.empty_label));
        adapter = new StoryListAdapter(this, store.listAll());
        list.setAdapter(adapter);

        list.setOnItemClickListener((parent, view, position, id) -> {
            NewsStory story = adapter.getItem(position);
            Intent intent = new Intent(this, StoryDetailActivity.class);
            intent.putExtra(StoryDetailActivity.EXTRA_STORY, story);
            startActivity(intent);
        });

        list.setOnItemLongClickListener((parent, view, position, id) -> {
            deleteWithUndo(adapter.getItem(position), view);
            return true;
        });
    }

    /**
     * Deletes a bookmark and shows a Snackbar that lets the reader undo the
     * deletion by re-inserting the row.
     *
     * @param story  the story being removed
     * @param anchor view used to anchor the snackbar
     */
    private void deleteWithUndo(NewsStory story, View anchor) {
        store.remove(story.getRowId());
        refresh();
        Snackbar.make(anchor, getString(R.string.msg_deleted), Snackbar.LENGTH_LONG)
                .setAction(R.string.action_undo, v -> {
                    store.add(story);
                    refresh();
                })
                .show();
    }

    /** Reloads the list contents from the database. */
    private void refresh() {
        List<NewsStory> data = store.listAll();
        adapter.clear();
        adapter.addAll(data);
        adapter.notifyDataSetChanged();
    }

    /** Refresh when returning from the detail screen so new saves appear. */
    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            refresh();
        }
    }

    /** Makes the toolbar up arrow behave like the system back button. */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
