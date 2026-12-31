package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.model.SensitivityPreset;
import com.fireaimx.panel.store.PresetRepository;
import com.fireaimx.panel.store.PrefsStore;

public class SensitivityFragment extends Fragment {

    private Seeker[] seekers = new Seeker[6];
    private String[] keys = {"general","redDot","scope2x","scope4x","sniper","freeLook"};
    private PrefsStore prefs;
    private PresetRepository repo;

    static class Seeker { SeekBar bar; TextView val; }

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_sensitivity, c, false);
        prefs = new PrefsStore(requireContext());
        repo = new PresetRepository(requireContext());

        int[] ids = {R.id.sk_general, R.id.sk_redDot, R.id.sk_scope2x,
                     R.id.sk_scope4x, R.id.sk_sniper, R.id.sk_freeLook};
        int[] vids = {R.id.tv_general, R.id.tv_redDot, R.id.tv_scope2x,
                      R.id.tv_scope4x, R.id.tv_sniper, R.id.tv_freeLook};

        SensitivityPreset cur = prefs.loadSensitivity();

        for (int i = 0; i < 6; i++) {
            final int idx = i;
            SeekBar sk = v.findViewById(ids[i]);
            TextView tv = v.findViewById(vids[i]);
            SeekBar sb = sk; TextView tx = tv;
            sb.setMax(200);
            sb.setProgress(getField(cur, keys[i]));
            tx.setText(keys[i] + ": " + sb.getProgress());
            sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                    tx.setText(keys[idx] + ": " + p);
                }
                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            });
        }

        v.findViewById(R.id.btn_save).setOnClickListener(x -> {
            SensitivityPreset p = new SensitivityPreset(
                "custom",
                v.<SeekBar>findViewById(R.id.sk_general).getProgress(),
                v.<SeekBar>findViewById(R.id.sk_redDot).getProgress(),
                v.<SeekBar>findViewById(R.id.sk_scope2x).getProgress(),
                v.<SeekBar>findViewById(R.id.sk_scope4x).getProgress(),
                v.<SeekBar>findViewById(R.id.sk_sniper).getProgress(),
                v.<SeekBar>findViewById(R.id.sk_freeLook).getProgress()
            );
            prefs.saveSensitivity(p);
            Toast.makeText(requireContext(), "Saved", Toast.LENGTH_SHORT).show();
        });

        v.findViewById(R.id.btn_reset).setOnClickListener(x -> {
            for (int id : ids) v.<SeekBar>findViewById(id).setProgress(50);
            Toast.makeText(requireContext(), "Reset", Toast.LENGTH_SHORT).show();
        });

        v.findViewById(R.id.btn_copy).setOnClickListener(x -> {
            SensitivityPreset p = prefs.loadSensitivity();
            StringBuilder sb = new StringBuilder();
            for (String k : keys) sb.append(k).append("=").append(getField(p, k)).append(" ");
            android.content.ClipboardManager cm =
                (android.content.ClipboardManager) requireContext().getSystemService(
                    android.content.Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(android.content.ClipData.newPlainText("sens", sb.toString()));
            Toast.makeText(requireContext(), "Copied", Toast.LENGTH_SHORT).show();
        });

        v.findViewById(R.id.btn_export).setOnClickListener(x -> {
            String json = repo.exportAll();
            android.content.ClipboardManager cm =
                (android.content.ClipboardManager) requireContext().getSystemService(
                    android.content.Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(android.content.ClipData.newPlainText("presets", json));
            Toast.makeText(requireContext(), "Exported (JSON on clipboard)", Toast.LENGTH_SHORT).show();
        });

        // Preset buttons
        int[][] presetValues = {
            {100, 100, 90, 80, 60, 80},   // rush
            {70, 60, 50, 40, 30, 40},     // sniper
            {100, 100, 100, 100, 100, 100}, // balanced
            {150, 150, 130, 120, 100, 120}  // pro
        };
        int[] btnIds = {R.id.btn_rush, R.id.btn_sniper, R.id.btn_balanced, R.id.btn_pro};
        String[] names = {"rush", "sniper", "balanced", "pro"};
        for (int i = 0; i < 4; i++) {
            final int[] pv = presetValues[i]; final String nm = names[i];
            v.findViewById(btnIds[i]).setOnClickListener(x -> {
                for (int k = 0; k < 6; k++) v.<SeekBar>findViewById(ids[k]).setProgress(pv[k]);
                Toast.makeText(requireContext(), nm + " applied", Toast.LENGTH_SHORT).show();
            });
        }
        return v;
    }

    private int getField(SensitivityPreset p, String key) {
        switch (key) {
            case "general": return p.general;
            case "redDot": return p.redDot;
            case "scope2x": return p.scope2x;
            case "scope4x": return p.scope4x;
            case "sniper": return p.sniper;
            case "freeLook": return p.freeLook;
            default: return 50;
        }
    }
}
