package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.model.AimStats;
import com.fireaimx.panel.store.PrefsStore;
import com.fireaimx.panel.view.AimTargetView;

public class AimTrainerFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_aim, c, false);
        AimTargetView target = v.findViewById(R.id.aim_target);
        TextView status = v.findViewById(R.id.aim_status);
        PrefsStore prefs = new PrefsStore(requireContext());

        target.setListener(new AimTargetView.Listener() {
            public void onHit(int score) {
                status.post(() -> status.setText("Score: " + score));
            }
            public void onMiss() {}
            public void onStats(int hits, int misses, long avgReaction) {
                status.post(() -> status.setText(
                    "Hits: " + hits + "  Misses: " + misses +
                    "  Avg: " + avgReaction + "ms"));
            }
        });

        v.findViewById(R.id.btn_start).setOnClickListener(x -> target.reset());
        v.findViewById(R.id.btn_stop).setOnClickListener(x -> {
            if (target.isRunning()) {
                prefs.appendStats(new AimStats(
                    System.currentTimeMillis(),
                    target.getScore(),
                    target.getHits(),
                    target.getMisses(),
                    target.getAvgReaction()));
                target.stop();
            }
            Toast.makeText(requireContext(),
                "Best score: " + prefs.bestScore(), Toast.LENGTH_SHORT).show();
        });
        return v;
    }
}
