package com.driveinsight.mobile.ui.history;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.driveinsight.mobile.R;
import com.driveinsight.mobile.data.dto.response.DriveDetailResponse;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;

public class DriveDetailFragment extends Fragment {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH);

    public DriveDetailFragment() {
        super(R.layout.fragment_drive_detail);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        View loading = view.findViewById(R.id.detailLoading);
        View content = view.findViewById(R.id.detailContent);
        View errorState = view.findViewById(R.id.detailErrorState);
        TextView errorMessage = view.findViewById(R.id.detailErrorMessage);

        view.findViewById(R.id.detailBackButton).setOnClickListener(
                button -> NavHostFragment.findNavController(this).navigateUp()
        );

        String driveId = requireArguments().getString("driveId");
        if (driveId == null) {
            throw new IllegalStateException("Drive id is required");
        }

        DriveDetailViewModel viewModel =
                new ViewModelProvider(this).get(DriveDetailViewModel.class);

        view.findViewById(R.id.detailRetryButton).setOnClickListener(
                button -> viewModel.loadDrive(driveId)
        );

        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            loading.setVisibility(Boolean.TRUE.equals(isLoading) ? View.VISIBLE : View.GONE);
            if (Boolean.TRUE.equals(isLoading)) {
                content.setVisibility(View.GONE);
                errorState.setVisibility(View.GONE);
            }
        });

        viewModel.getDrive().observe(getViewLifecycleOwner(), drive -> {
            if (drive != null) {
                bindDrive(view, drive);
                content.setVisibility(View.VISIBLE);
                errorState.setVisibility(View.GONE);
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null) {
                errorMessage.setText(message);
                content.setVisibility(View.GONE);
                errorState.setVisibility(View.VISIBLE);
            }
        });

        viewModel.loadDrive(driveId);
    }

    private void bindDrive(View view, DriveDetailResponse drive) {
        setText(view, R.id.detailDateStatus, getString(
                R.string.detail_date_status,
                formatDate(drive.getStartedAt()),
                formatText(drive.getStatus())
        ));

        DriveDetailResponse.Analysis analysis = drive.getAnalysis();
        View analysisContent = view.findViewById(R.id.detailAnalysisContent);
        View analysisUnavailable = view.findViewById(R.id.detailAnalysisUnavailable);

        if (analysis == null) {
            analysisContent.setVisibility(View.GONE);
            analysisUnavailable.setVisibility(View.VISIBLE);
        } else {
            analysisContent.setVisibility(View.VISIBLE);
            analysisUnavailable.setVisibility(View.GONE);
            setText(view, R.id.detailScore,
                    getString(R.string.detail_score_value, analysis.getScore()));
            setText(view, R.id.detailSummary,
                    analysis.getSummary() == null
                            ? getString(R.string.detail_summary_unavailable)
                            : analysis.getSummary());
            setText(view, R.id.detailStatistics, getString(
                    R.string.detail_statistics_value,
                    formatDuration(analysis.getDurationSeconds()),
                    formatDistance(analysis.getDistanceMeters()),
                    analysis.getAverageSpeedKmh(),
                    analysis.getMaxSpeedKmh()
            ));
            setText(view, R.id.detailManeuvers, getString(
                    R.string.detail_maneuvers_value,
                    analysis.getHarshAccelerationCount(),
                    analysis.getHarshBrakingCount(),
                    analysis.getSharpTurnCount()
            ));
        }

        setText(view, R.id.detailEvents, formatEvents(drive.getEvents()));
    }

    private String formatEvents(List<DriveDetailResponse.DetectedEvent> events) {
        if (events == null || events.isEmpty()) {
            return getString(R.string.detail_events_empty);
        }

        StringBuilder result = new StringBuilder();
        for (int index = 0; index < events.size(); index++) {
            DriveDetailResponse.DetectedEvent event = events.get(index);
            result.append(formatText(event.getType()))
                    .append(" | ")
                    .append(formatText(event.getSeverity()))
                    .append('\n')
                    .append(formatDate(event.getTimestamp()))
                    .append('\n')
                    .append(getString(R.string.detail_event_value, event.getValue()))
                    .append('\n')
                    .append(getString(
                            R.string.detail_event_location,
                            event.getLatitude(),
                            event.getLongitude()
                    ));

            if (index < events.size() - 1) {
                result.append("\n\n");
            }
        }

        return result.toString();
    }

    private void setText(View view, int viewId, String value) {
        ((TextView) view.findViewById(viewId)).setText(value);
    }

    private String formatDate(String value) {
        if (value == null) {
            return getString(R.string.detail_value_unavailable);
        }

        try {
            return OffsetDateTime.parse(value)
                    .atZoneSameInstant(ZoneId.systemDefault())
                    .format(DATE_FORMAT);
        } catch (DateTimeParseException exception) {
            return value;
        }
    }

    private String formatText(String value) {
        if (value == null || value.isEmpty()) {
            return getString(R.string.detail_value_unavailable);
        }

        String readable = value.replace('_', ' ');
        return Character.toUpperCase(readable.charAt(0)) + readable.substring(1);
    }

    private String formatDuration(int seconds) {
        return getString(R.string.detail_duration_value, seconds / 60, seconds % 60);
    }

    private String formatDistance(double meters) {
        if (meters >= 1000) {
            return getString(R.string.detail_distance_km, meters / 1000);
        }
        return getString(R.string.detail_distance_m, meters);
    }
}
