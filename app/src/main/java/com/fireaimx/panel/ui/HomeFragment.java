package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.util.BatteryInfo;
import com.fireaimx.panel.util.DeviceInfo;
import com.fireaimx.panel.util.DisplayInfo;
import com.fireaimx.panel.util.NetInfo;

public class HomeFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_home, c, false);
        ((TextView) v.findViewById(R.id.home_device))
            .setText(DeviceInfo.manufacturerModel() + "\n" + DeviceInfo.androidVersion());
        ((TextView) v.findViewById(R.id.home_ram))
            .setText("RAM: " + DeviceInfo.availableRam(requireContext())
                   + " free of " + DeviceInfo.totalRam(requireContext()));
        ((TextView) v.findViewById(R.id.home_battery))
            .setText("Battery: " + BatteryInfo.percent(requireContext())
                   + "% — " + BatteryInfo.charging(requireContext()));
        ((TextView) v.findViewById(R.id.home_network))
            .setText("Network: " + NetInfo.type(requireContext()));
        ((TextView) v.findViewById(R.id.home_resolution))
            .setText("Display: " + DisplayInfo.resolution(requireContext())
                   + " @ " + DisplayInfo.dpi(requireContext()) + " dpi");
        ((TextView) v.findViewById(R.id.home_storage))
            .setText("Storage: " + DeviceInfo.storageFree()
                   + " free of " + DeviceInfo.storageTotal());
        return v;
    }
}
