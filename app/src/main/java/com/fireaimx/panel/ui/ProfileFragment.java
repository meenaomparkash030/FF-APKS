package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.store.PrefsStore;

public class ProfileFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_profile, c, false);
        PrefsStore prefs = new PrefsStore(requireContext());
        EditText name = v.findViewById(R.id.profile_name);
        TextView level = v.findViewById(R.id.profile_level);

        name.setText(prefs.raw().getString("username", "Player"));
        refreshLevel(prefs, level);

        v.findViewById(R.id.btn_save_profile).setOnClickListener(x -> {
            prefs.raw().edit().putString("username", name.getText().toString()).apply();
            refreshLevel(prefs, level);
        });
        return v;
    }

    private void refreshLevel(PrefsStore prefs, TextView level) {
        int score = prefs.bestScore();
        int lvl = 1 + score / 200;
        level.setText("Level " + lvl + "  (best score: " + score + ")");
    }
}
