package com.driveinsight.mobile.ui.record;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.driveinsight.mobile.R;
import com.google.android.material.button.MaterialButton;

public class RecordFragment extends Fragment {

    private ActivityResultLauncher<String[]> locationPermissionLauncher;
    private RecordViewModel viewModel;
    private TextView statusValue;
    private TextView gpsStatus;
    private MaterialButton startDriveButton;

    public RecordFragment() {
        super(R.layout.fragment_record);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        locationPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    boolean isGranted = hasPreciseLocationPermission();
                    updatePermissionStatus(isGranted);
                    if (isGranted && viewModel != null) {
                        viewModel.startDrive();
                    } else if (viewModel != null) {
                        renderState(viewModel.getState().getValue());
                    }
                }
        );
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        statusValue = view.findViewById(R.id.recordStatusValue);
        gpsStatus = view.findViewById(R.id.recordGpsStatus);
        startDriveButton = view.findViewById(R.id.startDriveButton);
        viewModel = new ViewModelProvider(requireActivity()).get(RecordViewModel.class);

        startDriveButton.setOnClickListener(button -> {
            RecordViewModel.State currentState = viewModel.getState().getValue();

            if (currentState == RecordViewModel.State.RECORDING) {
                viewModel.finishDrive();
                return;
            }

            if (currentState != RecordViewModel.State.READY) {
                return;
            }

            if (hasPreciseLocationPermission()) {
                viewModel.startDrive();
                return;
            }

            statusValue.setText(R.string.record_location_permission_required);
            locationPermissionLauncher.launch(new String[]{
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
            });
        });

        viewModel.getState().observe(getViewLifecycleOwner(), this::renderState);
        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show();
            }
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
            gpsStatus.setText(R.string.record_location_permission_granted);
        } else {
            gpsStatus.setText(R.string.record_location_permission_denied);
        }
    }

    private void renderState(RecordViewModel.State state) {
        if (state == null || statusValue == null || startDriveButton == null) {
            return;
        }

        switch (state) {
            case READY:
                statusValue.setText(R.string.record_status_ready);
                startDriveButton.setText(R.string.record_start);
                startDriveButton.setEnabled(true);
                break;
            case STARTING:
                statusValue.setText(R.string.record_status_starting);
                startDriveButton.setText(R.string.record_start);
                startDriveButton.setEnabled(false);
                break;
            case RECORDING:
                statusValue.setText(R.string.record_status_recording);
                startDriveButton.setText(R.string.record_stop);
                startDriveButton.setEnabled(true);
                break;
            case FINISHING:
                statusValue.setText(R.string.record_status_finishing);
                startDriveButton.setText(R.string.record_stop);
                startDriveButton.setEnabled(false);
                break;
        }
    }
}
