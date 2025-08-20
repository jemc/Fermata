package me.aap.fermata.addon.bandcamp;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.IdRes;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

import me.aap.fermata.addon.AddonInfo;
import me.aap.fermata.addon.FermataAddon;
import me.aap.fermata.addon.FermataFragmentAddon;
import me.aap.fermata.ui.activity.MainActivityPrefs;
import me.aap.utils.app.App;
import me.aap.utils.function.Supplier;
import me.aap.utils.pref.PreferenceStore;
import me.aap.utils.pref.SharedPreferenceStore;
import me.aap.utils.ui.fragment.ActivityFragment;

@Keep
@SuppressWarnings("unused")
public class BandcampAddon implements FermataFragmentAddon, SharedPreferenceStore, PreferenceStore.Listener {
    @NonNull
    private static final AddonInfo info = FermataAddon.findAddonInfo(BandcampAddon.class.getName());

    private static final Pref<Supplier<String>> FOO = Pref.s("FOO", "BAR");

    private final SharedPreferences prefs;
    private boolean ignorePrefChange;
    private Collection<ListenerRef<Listener>> listeners;

    public BandcampAddon() {
        prefs = App.get().getSharedPreferences("bandcamp", Context.MODE_PRIVATE);
    }

    @IdRes
    @Override
    public int getAddonId() {
        return me.aap.fermata.R.id.bandcamp_fragment;
    }

    @NonNull
    public AddonInfo getInfo() {
        return info;
    }

    @NonNull
    @Override
    public ActivityFragment createFragment() {
        return new BandcampFragment();
    }

    @NonNull
    @Override
    public SharedPreferences getSharedPreferences() {
        return prefs;
    }

    @Override
    public Collection<ListenerRef<Listener>> getBroadcastEventListeners() {
        return (listeners != null) ? listeners : (listeners = new LinkedList<>());
    }

    @Override
    public void onPreferenceChanged(PreferenceStore store, List<Pref<?>> prefs) {
        if (ignorePrefChange) return;
        ignorePrefChange = true;

        // TODO

        ignorePrefChange = false;
    }
}
