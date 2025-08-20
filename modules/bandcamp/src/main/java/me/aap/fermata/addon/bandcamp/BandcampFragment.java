package me.aap.fermata.addon.bandcamp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import me.aap.fermata.ui.fragment.MainActivityFragment;


public class BandcampFragment extends MainActivityFragment {

    @Override
    public int getFragmentId() {
        return me.aap.fermata.R.id.bandcamp_fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // TODO: Create a layout file, e.g., bandcamp_layout.xml
        return inflater.inflate(R.layout.bandcamp_layout, container, false);
    }

    // TODO: Implement other necessary methods from MainActivityFragment
    // For example:
    // @Override
    // public CharSequence getTitle() { ... }
    // @Override
    // public ToolBarView.Mediator getToolBarMediator() { ... }
}
