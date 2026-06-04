package ca.hamayatfarooq.guardianreader.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import ca.hamayatfarooq.guardianreader.R;
import ca.hamayatfarooq.guardianreader.StoryDetailActivity;
import ca.hamayatfarooq.guardianreader.model.NewsStory;

import java.util.ArrayList;
import java.util.List;

/**
 * Fragment that owns the results {@link ListView}. Tapping a row opens the
 * {@link StoryDetailActivity} for the chosen story. Data is supplied through
 * the fragment's arguments bundle so it can be re-created safely.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class StoryListFragment extends Fragment {

    private static final String ARG_STORIES = "arg_stories";

    /**
     * Factory that packages the result list into the fragment arguments.
     *
     * @param stories the stories to display
     * @return a configured fragment instance
     */
    public static StoryListFragment newInstance(List<NewsStory> stories) {
        StoryListFragment fragment = new StoryListFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_STORIES, new ArrayList<>(stories));
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * Inflates the list layout and wires up the click behaviour.
     *
     * @param inflater  the layout inflater
     * @param container the parent view group
     * @param state     saved instance state (unused)
     * @return the fragment's root view
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle state) {
        View root = inflater.inflate(R.layout.fragment_story_list, container, false);

        ArrayList<NewsStory> stories = new ArrayList<>();
        if (getArguments() != null) {
            //noinspection unchecked
            stories = (ArrayList<NewsStory>) getArguments().getSerializable(ARG_STORIES);
        }

        ListView listView = root.findViewById(R.id.story_list);
        listView.setEmptyView(root.findViewById(R.id.empty_label));
        StoryListAdapter adapter = new StoryListAdapter(requireContext(), stories);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            NewsStory chosen = adapter.getItem(position);
            Intent intent = new Intent(requireContext(), StoryDetailActivity.class);
            intent.putExtra(StoryDetailActivity.EXTRA_STORY, chosen);
            startActivity(intent);
        });
        return root;
    }
}
