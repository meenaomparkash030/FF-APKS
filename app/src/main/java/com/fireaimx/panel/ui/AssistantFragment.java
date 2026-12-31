package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.store.PrefsStore;
import com.fireaimx.panel.util.BatteryInfo;
import com.fireaimx.panel.util.DeviceInfo;
import com.fireaimx.panel.util.NetInfo;

public class AssistantFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_assistant, c, false);
        TextView out = v.findViewById(R.id.assistant_out);
        PrefsStore prefs = new PrefsStore(requireContext());

        v.findViewById(R.id.btn_analyze).setOnClickListener(x -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Device: ").append(DeviceInfo.manufacturerModel()).append("\n\n");

            int cores = DeviceInfo.cpuCores();
            if (cores >= 8)
                sb.append("CPU: strong (").append(cores).append(" cores) — try Performance GFX preset.\n");
            else
                sb.append("CPU: ").append(cores).append(" cores — Balanced GFX recommended.\n");

            int batt = BatteryInfo.percent(requireContext());
            if (batt < 20)
                sb.append("Battery: ").append(batt).append("% — enable battery saver preset.\n");
            else
                sb.append("Battery: ").append(batt).append("% — fine for a session.\n");

            String net = NetInfo.type(requireContext());
            sb.append("Network: ").append(net).append(".\n");

            int best = prefs.bestScore();
            sb.append("Best aim score: ").append(best).append(".\n");
            if (best < 100)
                sb.append("Suggestion: run 5 rounds of Aim Trainer daily.\n");
            else
                sb.append("Suggestion: increase target speed / add Flick Aim drill.\n");

            out.setText(sb.toString());
        });
        return v;
    }
}
