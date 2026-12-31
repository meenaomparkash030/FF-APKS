package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.store.PrefsStore;

public class SettingsFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_settings, c, false);
        PrefsStore prefs = new PrefsStore(requireContext());
        TextView about = v.findViewById(R.id.settings_about);
        about.setText("FIRE AIM X — Ultimate Gaming Panel\nVersion 1.0.0");

        v.findViewById(R.id.btn_reset_all).setOnClickListener(x -> {
            prefs.raw().edit().clear().apply();
            Toast.makeText(requireContext(), "Settings cleared", Toast.LENGTH_SHORT).show();
        });
        return v;
    }
}
