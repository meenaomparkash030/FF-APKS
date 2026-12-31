package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.util.DisplayInfo;
import com.fireaimx.panel.view.TouchTestView;

public class TouchFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_touch, c, false);
        TouchTestView tv = v.findViewById(R.id.touch_view);
        TextView info = v.findViewById(R.id.touch_info);
        info.setText("Display: " + DisplayInfo.resolution(requireContext())
            + " @ " + DisplayInfo.dpi(requireContext()) + " dpi");
        tv.setListener((points, latency) -> info.post(() ->
            info.setText("Active pointers: " + points + "  response: " + latency + "ms")));
        return v;
    }
}
