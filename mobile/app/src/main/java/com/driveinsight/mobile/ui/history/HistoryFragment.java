package com.driveinsight.mobile.ui.history;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.driveinsight.mobile.R;
import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;

import java.util.Collections;
import java.util.List;

public class HistoryFragment extends Fragment {

    private DriveAdapter adapter;
    private RecyclerView driveList;
    private View loadingState;
    private View emptyState;
    private View errorState;
    private TextView errorMessageView;
    private List<DriveListItemResponse> drives = Collections.emptyList();
    private boolean isLoading;
    private String errorMessage;

    public HistoryFragment() {
        super(R.layout.fragment_history);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        driveList = view.findViewById(R.id.driveList);
        loadingState = view.findViewById(R.id.historyLoading);
        emptyState = view.findViewById(R.id.historyEmptyState);
        errorState = view.findViewById(R.id.historyErrorState);
        errorMessageView = view.findViewById(R.id.historyErrorMessage);

        adapter = new DriveAdapter(driveId -> {
            Bundle arguments = new Bundle();
            arguments.putString("driveId", driveId);
            NavHostFragment.findNavController(this).navigate(
                    R.id.action_historyFragment_to_driveDetailFragment,
                    arguments
            );
        });
        driveList.setLayoutManager(new LinearLayoutManager(requireContext()));
        driveList.setAdapter(adapter);

        HistoryViewModel viewModel = new ViewModelProvider(this).get(HistoryViewModel.class);
        view.findViewById(R.id.historyRetryButton).setOnClickListener(
                retryButton -> viewModel.loadDrives()
        );

        viewModel.getDrives().observe(getViewLifecycleOwner(), result -> {
            drives = result == null ? Collections.emptyList() : result;
            adapter.setDrives(drives);
            renderState();
        });

        viewModel.getIsLoading().observe(getViewLifecycleOwner(), loading -> {
            isLoading = Boolean.TRUE.equals(loading);
            renderState();
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            errorMessage = message;
            renderState();
        });
    }

    private void renderState() {
        loadingState.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        errorState.setVisibility(!isLoading && errorMessage != null ? View.VISIBLE : View.GONE);
        emptyState.setVisibility(
                !isLoading && errorMessage == null && drives.isEmpty() ? View.VISIBLE : View.GONE
        );
        driveList.setVisibility(
                !isLoading && errorMessage == null && !drives.isEmpty() ? View.VISIBLE : View.GONE
        );

        if (errorMessage != null) {
            errorMessageView.setText(errorMessage);
        }
    }
}
