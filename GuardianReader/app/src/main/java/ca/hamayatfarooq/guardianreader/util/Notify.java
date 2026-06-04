package ca.hamayatfarooq.guardianreader.util;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.android.material.snackbar.Snackbar;

/**
 * Collection of static UI helpers (toast, snackbar and the shared help dialog)
 * so the individual activities stay short and consistent.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public final class Notify {

    /** Utility class; no instances. */
    private Notify() {
    }

    /**
     * Shows a short toast message.
     *
     * @param context the calling context
     * @param message text to display
     */
    public static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    /**
     * Shows a snackbar anchored to the given view.
     *
     * @param anchor  any view inside the current screen
     * @param message text to display
     */
    public static void snack(View anchor, String message) {
        Snackbar.make(anchor, message, Snackbar.LENGTH_LONG).show();
    }

    /**
     * Displays the per-screen help dialog required by the assignment.
     *
     * @param context  the hosting activity context
     * @param titleRes string resource for the dialog title
     * @param bodyRes  string resource for the help text
     */
    public static void help(Context context, int titleRes, int bodyRes) {
        new AlertDialog.Builder(context)
                .setTitle(titleRes)
                .setMessage(bodyRes)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
