package com.mouadh.smarthabittracker.ui.home;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mouadh.smarthabittracker.R;
import com.mouadh.smarthabittracker.data.model.Habit;
import com.mouadh.smarthabittracker.data.model.HabitHistory;
import com.mouadh.smarthabittracker.ui.viewmodel.HabitViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Date;

public class HomeFragment extends Fragment {

    private HabitViewModel habitViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        FloatingActionButton buttonAddHabit = view.findViewById(R.id.button_add_habit);
        buttonAddHabit.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_homeFragment_to_addEditHabitFragment);
        });

        // Temporary navigation to stats for demo (could be a menu item)
        view.findViewById(R.id.recycler_view).setOnLongClickListener(v -> {
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.action_homeFragment_to_statisticsFragment);
            return true;
        });

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);

        final HabitAdapter adapter = new HabitAdapter();
        recyclerView.setAdapter(adapter);

        habitViewModel = new ViewModelProvider(this).get(HabitViewModel.class);
        habitViewModel.getAllHabits().observe(getViewLifecycleOwner(), habits -> {
            // Filter habits for today could be done here or in ViewModel query
            adapter.submitList(habits);
        });

        adapter.setOnItemClickListener(habit -> {
            Bundle bundle = new Bundle();
            bundle.putInt("habitId", habit.getId());
            Navigation.findNavController(view).navigate(R.id.action_homeFragment_to_addEditHabitFragment, bundle);
        });

        adapter.setOnItemLongClickListener(habit -> {
            // Simple delete dialog
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle(R.string.delete)
                    .setMessage(R.string.confirm_delete)
                    .setPositiveButton(R.string.delete, (dialog, which) -> habitViewModel.delete(habit))
                    .setNegativeButton(R.string.cancel, null)
                    .show();
        });

        adapter.setOnCheckBoxClickListener((habit, isChecked) -> {
            if (isChecked) {
                HabitHistory history = new HabitHistory(habit.getId(), new Date(), true);
                habitViewModel.insertHistory(history);
                Toast.makeText(getContext(), "Habit completed!", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
