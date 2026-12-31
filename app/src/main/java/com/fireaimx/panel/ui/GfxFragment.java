package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;

public class GfxFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_gfx, c, false);
        RadioGroup rg = v.findViewById(R.id.gfx_group);
        TextView note = v.findViewById(R.id.gfx_note);

        rg.setOnCheckedChangeListener((g, id) -> {
            if (id == R.id.gfx_smooth)
                note.setText("Smooth: high graphics, all effects on. For high-end devices.");
            else if (id == R.id.gfx_balanced)
                note.setText("Balanced: medium graphics. Good mix for most phones.");
            else if (id == R.id.gfx_performance)
                note.setText("Performance: low graphics, shadows off, high FPS. Recommended.");
            else if (id == R.id.gfx_battery)
                note.setText("Battery saving: low FPS, lowest graphics. Longest session.");
        });
        return v;
    }
}
