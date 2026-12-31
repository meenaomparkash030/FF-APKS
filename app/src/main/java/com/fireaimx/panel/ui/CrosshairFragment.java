package com.fireaimx.panel.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.view.CrosshairView;

public class CrosshairFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_crosshair, c, false);
        CrosshairView cv = v.findViewById(R.id.crosshair_view);
        cv.setGlow(false);

        Spinner shapeSp = v.findViewById(R.id.spinner_shape);
        String[] shapes = {"Dot","Plus","Circle","T","Diamond","Cross"};
        shapeSp.setAdapter(new ArrayAdapter<>(requireContext(),
            android.R.layout.simple_spinner_item, shapes));
        shapeSp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> p, View w, int pos, long id) {
                cv.setShape(pos);
            }
            public void onNothingSelected(AdapterView<?> p) {}
        });

        SeekBar skSize = v.findViewById(R.id.sk_size);
        SeekBar skThick = v.findViewById(R.id.sk_thick);
        SeekBar skAlpha = v.findViewById(R.id.sk_alpha);
        SeekBar skRot = v.findViewById(R.id.sk_rot);

        skSize.setMax(80); skSize.setProgress(20);
        skThick.setMax(12); skThick.setProgress(3);
        skAlpha.setMax(255); skAlpha.setProgress(255);
        skRot.setMax(360); skRot.setProgress(0);

        skSize.setOnSeekBarChangeListener(simple((s, p) -> cv.setSize(p)));
        skThick.setOnSeekBarChangeListener(simple((s, p) -> cv.setThickness(p)));
        skAlpha.setOnSeekBarChangeListener(simple((s, p) -> cv.setAlpha(p)));
        skRot.setOnSeekBarChangeListener(simple((s, p) -> cv.setRotation(p)));

        v.findViewById(R.id.btn_red).setOnClickListener(x -> cv.setColor(0xFFFF1E1E));
        v.findViewById(R.id.btn_green).setOnClickListener(x -> cv.setColor(0xFF1EFF1E));
        v.findViewById(R.id.btn_blue).setOnClickListener(x -> cv.setColor(0xFF1E1EFF));
        v.findViewById(R.id.btn_white).setOnClickListener(x -> cv.setColor(Color.WHITE));

        return v;
    }

    interface IntP { void accept(SeekBar s, int p); }

    private SeekBar.OnSeekBarChangeListener simple(IntP p) {
        return new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int prog, boolean from) { p.accept(s, prog); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        };
    }
}
