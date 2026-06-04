package ca.hamayatfarooq.guardianreader.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import ca.hamayatfarooq.guardianreader.R;
import ca.hamayatfarooq.guardianreader.model.NewsStory;

import java.util.List;

/**
 * Renders {@link NewsStory} rows inside a {@link android.widget.ListView}. A
 * small view-holder is cached on each row to avoid repeated
 * {@code findViewById} look-ups while the list scrolls.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class StoryListAdapter extends ArrayAdapter<NewsStory> {

    /** Caches a row's child views for fast recycling. */
    private static class Holder {
        TextView headline;
        TextView meta;
    }

    /**
     * @param context the hosting context
     * @param data    the backing list of stories
     */
    public StoryListAdapter(Context context, List<NewsStory> data) {
        super(context, 0, data);
    }

    /**
     * Builds (or recycles) the view for a single row.
     *
     * @param position    index of the item within the list
     * @param convertView a recycled view, or {@code null}
     * @param parent      the parent list view
     * @return a populated row view
     */
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        Holder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_story, parent, false);
            holder = new Holder();
            holder.headline = convertView.findViewById(R.id.story_headline);
            holder.meta = convertView.findViewById(R.id.story_meta);
            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }

        NewsStory story = getItem(position);
        if (story != null) {
            holder.headline.setText(story.getHeadline());
            String date = story.getPublished();
            if (date != null && date.length() >= 10) {
                date = date.substring(0, 10);
            }
            holder.meta.setText(getContext().getString(
                    R.string.story_meta_format, story.getSection(), date));
        }
        return convertView;
    }
}
