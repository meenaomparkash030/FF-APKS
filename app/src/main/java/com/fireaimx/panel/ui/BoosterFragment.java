package com.fireaimx.panel.ui;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.fireaimx.panel.R;
import com.fireaimx.panel.util.*;

public class BoosterFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        View v = inf.inflate(R.layout.fragment_booster, c, false);
        ((TextView) v.findViewById(R.id.boost_ram))
            .setText("RAM — free: " + DeviceInfo.availableRam(requireContext())
                  + " / total: " + DeviceInfo.totalRam(requireContext()));
        ((TextView) v.findViewById(R.id.boost_cpu))
            .setText("CPU — cores: " + DeviceInfo.cpuCores()
                  + "  ABI: " + DeviceInfo.cpuAbi());
        ((TextView) v.findViewById(R.id.boost_battery))
            .setText("Battery: " + BatteryInfo.percent(requireContext()) + "%  temp: "
                  + BatteryInfo.temperatureC(requireContext()) + "°C");
        ((TextView) v.findViewById(R.id.boost_storage))
            .setText("Storage — free: " + DeviceInfo.storageFree()
                  + " / total: " + DeviceInfo.storageTotal());

        TextView net = v.findViewById(R.id.boost_net);
        v.findViewById(R.id.btn_ping).setOnClickListener(x -> {
            long start = System.currentTimeMillis();
            try {
                java.net.InetAddress.getByName("8.8.8.8").isReachable(3000);
                long elapsed = System.currentTimeMillis() - start;
                net.setText("Ping to 8.8.8.8: " + elapsed + " ms (reachability-based)");
            } catch (Exception e) {
                net.setText("Ping failed: " + e.getMessage());
            }
        });
        return v;
    }
}
