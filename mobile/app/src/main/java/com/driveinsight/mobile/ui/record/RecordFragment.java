package com.driveinsight.mobile.ui.record;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.driveinsight.mobile.R;

public class RecordFragment extends Fragment {

    private ActivityResultLauncher<String[]> locationPermissionLauncher;
    private TextView statusValue;
    private TextView gpsStatus;

    public RecordFragment() {
        super(R.layout.fragment_record);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        locationPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> updatePermissionStatus(hasPreciseLocationPermission())
        );
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        statusValue = view.findViewById(R.id.recordStatusValue);
        gpsStatus = view.findViewById(R.id.recordGpsStatus);

        view.findViewById(R.id.startDriveButton).setOnClickListener(button -> {
            if (hasPreciseLocationPermission()) {
                updatePermissionStatus(true);
                return;
            }

            statusValue.setText(R.string.record_location_permission_required);
            locationPermissionLauncher.launch(new String[]{
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
            });
        });

        updatePermissionStatus(hasPreciseLocationPermission());
    }

    private boolean hasPreciseLocationPermission() {
        return ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED;
    }

    private void updatePermissionStatus(boolean isGranted) {
        if (statusValue == null || gpsStatus == null) {
            return;
        }

        if (isGranted) {
            statusValue.setText(R.string.record_location_ready);
            gpsStatus.setText(R.string.record_location_permission_granted);
        } else {
            statusValue.setText(R.string.record_status_ready);
            gpsStatus.setText(R.string.record_location_permission_denied);
        }
    }
}
