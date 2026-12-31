package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.view.HudPreviewView;

public class HudFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_hud, c, false);
        HudPreviewView prev = v.findViewById(R.id.hud_preview);
        prev.setButtons(HudPreviewView.twoFinger());

        v.findViewById(R.id.hud_two).setOnClickListener(x -> prev.setButtons(HudPreviewView.twoFinger()));
        v.findViewById(R.id.hud_three).setOnClickListener(x -> prev.setButtons(HudPreviewView.threeFinger()));
        v.findViewById(R.id.hud_four).setOnClickListener(x -> prev.setButtons(HudPreviewView.fourFinger()));
        return v;
    }
}
