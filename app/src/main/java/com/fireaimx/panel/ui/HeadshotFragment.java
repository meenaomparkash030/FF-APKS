package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.view.AimTargetView;

public class HeadshotFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_headshot, c, false);
        AimTargetView target = v.findViewById(R.id.headshot_target);
        v.findViewById(R.id.btn_start).setOnClickListener(x -> target.reset());
        v.findViewById(R.id.btn_stop).setOnClickListener(x -> target.stop());
        return v;
    }
}
