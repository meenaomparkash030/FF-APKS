package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.store.PrefsStore;
import org.json.JSONArray;

public class StatsFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_stats, c, false);
        PrefsStore prefs = new PrefsStore(requireContext());
        JSONArray arr = prefs.stats();

        TextView out = v.findViewById(R.id.stats_out);
        StringBuilder sb = new StringBuilder();
        sb.append("Total sessions: ").append(arr.length()).append("\n");
        sb.append("Best score: ").append(prefs.bestScore()).append("\n\n");
        for (int i = 0; i < arr.length(); i++) {
            sb.append("- session ").append(i + 1)
              .append(" score ").append(arr.optJSONObject(i).optInt("score"))
              .append("\n");
        }
        out.setText(sb.toString());
        return v;
    }
}
