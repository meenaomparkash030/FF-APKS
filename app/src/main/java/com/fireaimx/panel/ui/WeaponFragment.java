package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;

public class WeaponFragment extends Fragment {

    static class Guide {
        String name, info;
        Guide(String n, String i) { name = n; info = i; }
    }

    private final Guide[] guides = {
        new Guide("AWM", "Bolt sniper. One-shot headshot. Practice drag from body to head."),
        new Guide("M82B", "Anti-material. Highest headshot damage. Long scope settle."),
        new Guide("Kar98k", "Fast bolt. Aim for upper chest to head flick."),
        new Guide("Woodpecker", "Semi-auto DMR. Tap fire, control recoil per shot."),
        new Guide("SVD", "DMR. Fire slowly for accuracy at range."),
        new Guide("M24", "Bolt sniper. Predictable drop. Hold breath before shot."),
        new Guide("Desert Eagle", "High damage pistol. Short-range drag headshot."),
        new Guide("M1887", "Pump shotgun. Close range headshot timing."),
        new Guide("M1014", "Semi auto shotgun. Fire control per shot."),
        new Guide("MP40", "High fire-rate SMG. Short burst headshot."),
        new Guide("UMP", "Mid-range SMG. Manage spread with taps."),
        new Guide("Thompson", "SMG. Close-range headshot hip-fire."),
        new Guide("SCAR", "AR. Manage recoil with 5-round bursts."),
        new Guide("M4A1", "AR. Low recoil. Head-level burst."),
        new Guide("AK", "AR. High recoil, high damage. Tap fire long range."),
        new Guide("Groza", "AR. Close-mid. Manage recoil with short bursts.")
    };

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_weapon, c, false);
        ListView lv = v.findViewById(R.id.weapon_list);
        lv.setAdapter(new BaseAdapter() {
            public int getCount() { return guides.length; }
            public Object getItem(int p) { return guides[p]; }
            public long getItemId(int p) { return p; }
            public View getView(int p, View cv, ViewGroup parent) {
                View row = LayoutInflater.from(parent.getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
                ((TextView) row.findViewById(android.R.id.text1)).setText(guides[p].name);
                ((TextView) row.findViewById(android.R.id.text2)).setText(guides[p].info);
                return row;
            }
        });
        lv.setOnItemClickListener((par, view, pos, id) ->
            Toast.makeText(requireContext(), guides[pos].info, Toast.LENGTH_LONG).show());
        return v;
    }
}
