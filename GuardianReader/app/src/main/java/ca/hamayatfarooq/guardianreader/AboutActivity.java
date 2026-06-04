package ca.hamayatfarooq.guardianreader;

import android.os.Bundle;
import android.widget.TextView;

/**
 * Simple informational screen that names the author and shows the application
 * version.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class AboutActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        helpBodyRes = R.string.help_about;
        setupToolbar(findViewById(R.id.toolbar), R.string.title_about);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        ((TextView) findViewById(R.id.about_body))
                .setText(getString(R.string.about_body, getString(R.string.app_version)));
    }

    /** Makes the toolbar up arrow behave like the system back button. */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
