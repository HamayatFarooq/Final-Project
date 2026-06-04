package ca.hamayatfarooq.guardianreader.network;

import android.os.AsyncTask;
import android.util.Log;

import ca.hamayatfarooq.guardianreader.model.NewsStory;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Background worker that downloads and parses Guardian search results without
 * blocking the user-interface thread. Progress updates are published so the
 * hosting activity can animate a {@link android.widget.ProgressBar}.
 * <p>
 * {@link AsyncTask} is used deliberately because the assignment requires HTTP
 * work to be performed on a background task.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
@SuppressWarnings("deprecation")
public class SearchTask extends AsyncTask<String, Integer, List<NewsStory>> {

    private static final String TAG = "SearchTask";

    /**
     * Callback contract the hosting screen implements to receive the outcome of
     * a search. All methods are invoked on the UI thread.
     */
    public interface Callback {
        /** @param stories the parsed result list (may be empty) */
        void onStoriesReady(List<NewsStory> stories);

        /** @param percent current progress between 0 and 100 */
        void onProgress(int percent);

        /** @param message a user friendly failure description */
        void onFailure(String message);
    }

    private final Callback callback;
    private String errorMessage;

    /**
     * @param callback the listener notified when the work finishes
     */
    public SearchTask(Callback callback) {
        this.callback = callback;
    }

    /**
     * Performs the network request off the main thread.
     *
     * @param params {@code params[0]} is the search term
     * @return the parsed list of stories, or an empty list on error
     */
    @Override
    protected List<NewsStory> doInBackground(String... params) {
        List<NewsStory> stories = new ArrayList<>();
        HttpURLConnection connection = null;
        try {
            publishProgress(15);
            URL url = new URL(GuardianClient.buildSearchUrl(params[0]));
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(15000);
            connection.connect();

            StringBuilder raw = new StringBuilder();
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                raw.append(line);
            }
            reader.close();
            publishProgress(70);

            JSONObject response = new JSONObject(raw.toString()).getJSONObject("response");
            JSONArray results = response.getJSONArray("results");
            for (int i = 0; i < results.length(); i++) {
                JSONObject item = results.getJSONObject(i);
                stories.add(new NewsStory(
                        item.optString("webTitle"),
                        item.optString("sectionName"),
                        item.optString("webUrl"),
                        item.optString("webPublicationDate")));
                publishProgress(70 + (int) (((i + 1f) / results.length()) * 30));
            }
            publishProgress(100);
        } catch (Exception e) {
            Log.e(TAG, "Search failed", e);
            errorMessage = e.getMessage();
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        return stories;
    }

    /** Forwards progress updates to the listener on the UI thread. */
    @Override
    protected void onProgressUpdate(Integer... values) {
        if (callback != null) {
            callback.onProgress(values[0]);
        }
    }

    /** Delivers the final result (or an error) back on the UI thread. */
    @Override
    protected void onPostExecute(List<NewsStory> stories) {
        if (callback == null) {
            return;
        }
        if (errorMessage != null) {
            callback.onFailure(errorMessage);
        } else {
            callback.onStoriesReady(stories);
        }
    }
}
