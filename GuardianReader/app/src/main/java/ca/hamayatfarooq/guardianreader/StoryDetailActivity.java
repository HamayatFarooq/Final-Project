package ca.hamayatfarooq.guardianreader;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

import ca.hamayatfarooq.guardianreader.data.BookmarkStore;
import ca.hamayatfarooq.guardianreader.model.NewsStory;
import ca.hamayatfarooq.guardianreader.util.Notify;

import com.google.android.material.button.MaterialButton;

/**
 * Shows the full details of a selected story: headline, section and link. From
 * here the reader can save the story to the local bookmark database, open it
 * inside the in-app reader, or hand it to the device's default web browser.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class StoryDetailActivity extends BaseActivity {

    /** Intent extra key used to pass the selected story in. */
    public static final String EXTRA_STORY = "extra_story";

    private NewsStory story;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detail);
        helpBodyRes = R.string.help_detail;
        setupToolbar(findViewById(R.id.toolbar), R.string.title_detail);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        story = (NewsStory) getIntent().getSerializableExtra(EXTRA_STORY);

        ((TextView) findViewById(R.id.detail_headline)).setText(story.getHeadline());
        ((TextView) findViewById(R.id.detail_section)).setText(story.getSection());
        ((TextView) findViewById(R.id.detail_link)).setText(story.getLink());

        MaterialButton save = findViewById(R.id.detail_save);
        MaterialButton readInApp = findViewById(R.id.detail_open_app);
        MaterialButton readInBrowser = findViewById(R.id.detail_open_browser);

        save.setOnClickListener(v -> {
            long id = new BookmarkStore(this).add(story);
            Notify.toast(this, getString(id == -1
                    ? R.string.msg_already_saved : R.string.msg_saved));
        });

        readInApp.setOnClickListener(v -> {
            Intent intent = new Intent(this, ReaderActivity.class);
            intent.putExtra(ReaderActivity.EXTRA_URL, story.getLink());
            startActivity(intent);
        });

        readInBrowser.setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(story.getLink()))));
    }

    /** Makes the toolbar up arrow behave like the system back button. */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
