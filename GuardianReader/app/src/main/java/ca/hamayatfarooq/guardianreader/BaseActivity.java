package ca.hamayatfarooq.guardianreader;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;

import ca.hamayatfarooq.guardianreader.util.Notify;
import ca.hamayatfarooq.guardianreader.util.Prefs;

/**
 * Common parent for every screen in the app. It applies the saved dark-mode
 * preference, helps subclasses wire up a {@link Toolbar} that shows the screen
 * title together with the application version, and provides the shared Help
 * menu item that each activity is required to expose.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public abstract class BaseActivity extends AppCompatActivity {

    /** Help text shown for this particular screen; overridden per activity. */
    protected int helpBodyRes = R.string.help_generic;

    /** Applies the dark-mode preference before any view is created. */
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Prefs prefs = new Prefs(this);
        AppCompatDelegate.setDefaultNightMode(prefs.isDarkMode()
                ? AppCompatDelegate.MODE_NIGHT_YES
                : AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
    }

    /**
     * Helper that subclasses call after {@code setContentView} to attach the
     * shared toolbar and show the version number as its subtitle.
     *
     * @param toolbar the toolbar declared in the screen's layout
     * @param title   string resource for the screen title
     */
    protected void setupToolbar(Toolbar toolbar, int title) {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
            getSupportActionBar().setSubtitle(getString(R.string.app_version));
        }
    }

    /** Inflates the shared help menu into the toolbar. */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar, menu);
        return true;
    }

    /** Handles the Help action common to every screen. */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_help) {
            Notify.help(this, R.string.help_title, helpBodyRes);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
