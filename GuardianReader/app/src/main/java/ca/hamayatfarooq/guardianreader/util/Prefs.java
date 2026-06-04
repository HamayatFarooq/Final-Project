package ca.hamayatfarooq.guardianreader.util;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Wrapper around {@link SharedPreferences} that stores small pieces of app
 * state: the reader's last search term and their dark-mode choice. Holding the
 * keys in one place avoids typos scattered across activities.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public final class Prefs {

    private static final String FILE = "guardian_reader_prefs";
    private static final String KEY_LAST_TERM = "last_search_term";
    private static final String KEY_DARK_MODE = "dark_mode";

    private final SharedPreferences sp;

    /**
     * @param context any context; the application context is used internally
     */
    public Prefs(Context context) {
        sp = context.getApplicationContext()
                .getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    /** @return the previously used search term, or "Tesla" on first launch */
    public String getLastTerm() {
        return sp.getString(KEY_LAST_TERM, "Tesla");
    }

    /** @param term the search term to remember for next launch */
    public void setLastTerm(String term) {
        sp.edit().putString(KEY_LAST_TERM, term).apply();
    }

    /** @return {@code true} if the reader enabled the dark theme */
    public boolean isDarkMode() {
        return sp.getBoolean(KEY_DARK_MODE, false);
    }

    /** @param enabled the new dark-mode preference */
    public void setDarkMode(boolean enabled) {
        sp.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }
}
