package ca.hamayatfarooq.guardianreader;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatDelegate;

import ca.hamayatfarooq.guardianreader.util.Notify;
import ca.hamayatfarooq.guardianreader.util.Prefs;

import com.google.android.material.materialswitch.MaterialSwitch;

/**
 * Lets the reader switch between the light and dark themes. The choice is
 * stored in {@link android.content.SharedPreferences} through {@link Prefs} and
 * re-applied automatically on the next launch.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class SettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        helpBodyRes = R.string.help_settings;
        setupToolbar(findViewById(R.id.toolbar), R.string.title_settings);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Prefs prefs = new Prefs(this);
        MaterialSwitch darkSwitch = findViewById(R.id.switch_dark);
        darkSwitch.setChecked(prefs.isDarkMode());
        darkSwitch.setOnCheckedChangeListener((button, checked) -> {
            prefs.setDarkMode(checked);
            AppCompatDelegate.setDefaultNightMode(checked
                    ? AppCompatDelegate.MODE_NIGHT_YES
                    : AppCompatDelegate.MODE_NIGHT_NO);
            Notify.toast(this, getString(R.string.msg_theme_saved));
        });
    }

    /** Makes the toolbar up arrow behave like the system back button. */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
