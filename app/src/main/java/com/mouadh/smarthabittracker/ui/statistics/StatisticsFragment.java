package com.mouadh.smarthabittracker.ui.statistics;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.mouadh.smarthabittracker.R;
import com.mouadh.smarthabittracker.ui.viewmodel.HabitViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StatisticsFragment extends Fragment {

    private HabitViewModel habitViewModel;
    private BarChart barChart;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_statistics, container, false);

        barChart = view.findViewById(R.id.bar_chart);
        habitViewModel = new ViewModelProvider(this).get(HabitViewModel.class);

        habitViewModel.getAllHistory().observe(getViewLifecycleOwner(), historyList -> {
            // Process data for chart
            // Example: Count completions per day (simplified for demo)
            // Real implementation would group by date and count

            ArrayList<BarEntry> entries = new ArrayList<>();
            // Mock data or simple logic: just size for demo if logic is complex without
            // Java 8 streams fully setup
            int count = historyList.size();
            entries.add(new BarEntry(1, count));

            BarDataSet dataSet = new BarDataSet(entries, "Total Completions");
            dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
            dataSet.setValueTextColor(Color.BLACK);
            dataSet.setValueTextSize(16f);

            BarData barData = new BarData(dataSet);

            barChart.setFitBars(true);
            barChart.setData(barData);
            barChart.getDescription().setText("Habit Progress");
            barChart.animateY(2000);
        });

        return view;
    }
}
