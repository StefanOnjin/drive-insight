package com.driveinsight.mobile.ui.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.driveinsight.mobile.R;
import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DriveAdapter extends RecyclerView.Adapter<DriveAdapter.DriveViewHolder> {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.ENGLISH);

    private final List<DriveListItemResponse> drives = new ArrayList<>();
    private final OnDriveClickListener clickListener;

    public DriveAdapter(OnDriveClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public void setDrives(List<DriveListItemResponse> newDrives) {
        drives.clear();
        drives.addAll(newDrives);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DriveViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_drive, parent, false);
        return new DriveViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DriveViewHolder holder, int position) {
        holder.bind(drives.get(position), clickListener);
    }

    @Override
    public int getItemCount() {
        return drives.size();
    }

    static class DriveViewHolder extends RecyclerView.ViewHolder {

        private final TextView date;
        private final TextView status;
        private final TextView summary;
        private final TextView averageSpeed;
        private final TextView eventCount;
        private final TextView score;

        DriveViewHolder(@NonNull View itemView) {
            super(itemView);
            date = itemView.findViewById(R.id.driveDate);
            status = itemView.findViewById(R.id.driveStatus);
            summary = itemView.findViewById(R.id.driveSummary);
            averageSpeed = itemView.findViewById(R.id.driveAverageSpeed);
            eventCount = itemView.findViewById(R.id.driveEventCount);
            score = itemView.findViewById(R.id.driveScore);
        }

        void bind(DriveListItemResponse drive, OnDriveClickListener clickListener) {
            date.setText(formatDate(drive.getStartedAt()));
            status.setText(formatStatus(drive.getStatus()));
            summary.setText(itemView.getContext().getString(
                    R.string.history_drive_summary,
                    formatDistance(drive.getDistanceMeters()),
                    formatDuration(drive.getDurationSeconds())
            ));

            if (drive.getAverageSpeedKmh() == null) {
                averageSpeed.setText(R.string.history_value_unavailable);
            } else {
                averageSpeed.setText(itemView.getContext().getString(
                        R.string.history_drive_speed,
                        drive.getAverageSpeedKmh()
                ));
            }

            eventCount.setText(itemView.getContext().getString(
                    R.string.history_drive_events,
                    drive.getEventCount()
            ));

            if (drive.getScore() == null) {
                score.setVisibility(View.GONE);
            } else {
                score.setVisibility(View.VISIBLE);
                score.setText(itemView.getContext().getString(
                        R.string.history_drive_score,
                        drive.getScore()
                ));
            }

            itemView.setOnClickListener(view -> clickListener.onDriveClick(drive.getDriveId()));
        }

        private String formatDate(String value) {
            if (value == null) {
                return "Unknown date";
            }

            try {
                return OffsetDateTime.parse(value)
                        .atZoneSameInstant(ZoneId.systemDefault())
                        .format(DATE_FORMAT);
            } catch (DateTimeParseException exception) {
                return value;
            }
        }

        private String formatStatus(String value) {
            if (value == null || value.isEmpty()) {
                return "Unknown";
            }

            return Character.toUpperCase(value.charAt(0)) + value.substring(1);
        }

        private String formatDistance(Double meters) {
            if (meters == null) {
                return "Distance unavailable";
            }

            if (meters >= 1000) {
                return String.format(Locale.ENGLISH, "%.1f km", meters / 1000);
            }

            return String.format(Locale.ENGLISH, "%.0f m", meters);
        }

        private String formatDuration(Integer seconds) {
            if (seconds == null) {
                return "Duration unavailable";
            }

            int minutes = seconds / 60;
            int remainingSeconds = seconds % 60;
            return String.format(Locale.ENGLISH, "%d min %d sec", minutes, remainingSeconds);
        }
    }

    public interface OnDriveClickListener {
        void onDriveClick(String driveId);
    }
}
