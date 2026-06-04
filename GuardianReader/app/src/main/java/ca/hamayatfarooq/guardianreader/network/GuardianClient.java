package ca.hamayatfarooq.guardianreader.network;

import android.net.Uri;

/**
 * Small helper that knows how to build Guardian "content search" endpoint URLs.
 * Keeping the API key and the URL assembly in one place keeps the networking
 * task short and easy to read.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public final class GuardianClient {

    /**
     * Developer API key supplied with the assignment. Replace with your own key
     * from https://open-platform.theguardian.com/ if you hit rate limits.
     */
    public static final String API_KEY = "4f732a4a-b27e-4ac7-9350-e9d0b11dd949";

    /** Base address of the Guardian open-platform search endpoint. */
    private static final String SEARCH_ENDPOINT =
            "https://content.guardianapis.com/search";

    /** Utility class; no instances. */
    private GuardianClient() {
    }

    /**
     * Builds a fully encoded search URL for the supplied term.
     *
     * @param term the user supplied search keyword(s)
     * @return a ready to use HTTPS URL string
     */
    public static String buildSearchUrl(String term) {
        return Uri.parse(SEARCH_ENDPOINT)
                .buildUpon()
                .appendQueryParameter("api-key", API_KEY)
                .appendQueryParameter("order-by", "newest")
                .appendQueryParameter("page-size", "25")
                .appendQueryParameter("q", term)
                .build()
                .toString();
    }
}
