package ca.hamayatfarooq.guardianreader;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import ca.hamayatfarooq.guardianreader.model.NewsStory;
import ca.hamayatfarooq.guardianreader.network.SearchTask;
import ca.hamayatfarooq.guardianreader.ui.StoryListFragment;
import ca.hamayatfarooq.guardianreader.util.Notify;
import ca.hamayatfarooq.guardianreader.util.Prefs;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.navigation.NavigationView;

import java.util.List;

/**
 * Landing screen of the application. It lets the reader type a keyword, runs a
 * background {@link SearchTask} against the Guardian API and shows the results
 * inside a {@link StoryListFragment}. Navigation to the other screens is
 * available both from toolbar icons and from the navigation drawer.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class HomeActivity extends BaseActivity
        implements SearchTask.Callback, NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer;
    private EditText searchField;
    private ProgressBar progressBar;
    private Prefs prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        helpBodyRes = R.string.help_home;
        prefs = new Prefs(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setupToolbar(toolbar, R.string.title_home);

        drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar,
                R.string.drawer_open, R.string.drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        searchField = findViewById(R.id.search_field);
        progressBar = findViewById(R.id.search_progress);
        searchField.setText(prefs.getLastTerm());

        MaterialButton searchButton = findViewById(R.id.search_button);
        searchButton.setOnClickListener(v -> runSearch());
    }

    /** Validates input, remembers it and launches the background search. */
    private void runSearch() {
        String term = searchField.getText().toString().trim();
        if (term.isEmpty()) {
            Notify.toast(this, getString(R.string.msg_enter_term));
            return;
        }
        prefs.setLastTerm(term);
        progressBar.setVisibility(View.VISIBLE);
        progressBar.setProgress(0);
        new SearchTask(this).execute(term);
    }

    /* ---------- SearchTask.Callback ---------- */

    /** {@inheritDoc} */
    @Override
    public void onProgress(int percent) {
        progressBar.setProgress(percent);
    }

    /** {@inheritDoc} */
    @Override
    public void onStoriesReady(List<NewsStory> stories) {
        progressBar.setVisibility(View.GONE);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.results_container, StoryListFragment.newInstance(stories))
                .commit();
        Notify.snack(findViewById(R.id.home_root),
                getString(R.string.msg_result_count, stories.size()));
    }

    /** {@inheritDoc} */
    @Override
    public void onFailure(String message) {
        progressBar.setVisibility(View.GONE);
        Notify.snack(findViewById(R.id.home_root), getString(R.string.msg_load_error));
    }

    /* ---------- Toolbar action icons ---------- */

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_bookmarks) {
            startActivity(new Intent(this, BookmarksActivity.class));
            return true;
        } else if (id == R.id.action_search) {
            runSearch();
            return true;
        } else if (id == R.id.action_help) {
            Notify.help(this, R.string.help_title, helpBodyRes);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /* ---------- Navigation drawer ---------- */

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_bookmarks) {
            startActivity(new Intent(this, BookmarksActivity.class));
        } else if (id == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (id == R.id.nav_about) {
            startActivity(new Intent(this, AboutActivity.class));
        }
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    /** Closes the drawer on back press instead of leaving the app. */
    @Override
    public void onBackPressed() {
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
