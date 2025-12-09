package com.mouadh.smarthabittracker.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.mouadh.smarthabittracker.R;
import com.mouadh.smarthabittracker.data.model.Habit;

public class HabitAdapter extends ListAdapter<Habit, HabitAdapter.HabitHolder> {
    private OnItemClickListener listener;
    private OnItemLongClickListener longListener;
    private OnCheckBoxClickListener checkBoxListener;

    public HabitAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Habit> DIFF_CALLBACK = new DiffUtil.ItemCallback<Habit>() {
        @Override
        public boolean areItemsTheSame(@NonNull Habit oldItem, @NonNull Habit newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Habit oldItem, @NonNull Habit newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) &&
                    oldItem.getDescription().equals(newItem.getDescription()) &&
                    oldItem.getReminderTime().equals(newItem.getReminderTime());
        }
    };

    @NonNull
    @Override
    public HabitHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_habit, parent, false);
        return new HabitHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitHolder holder, int position) {
        Habit currentHabit = getItem(position);
        holder.textViewTitle.setText(currentHabit.getTitle());
        holder.textViewDescription.setText(currentHabit.getDescription());
        holder.textViewPriority.setText(currentHabit.getReminderTime());

        // Checkbox state needs to be managed externally or by checking history for
        // today
        // For simplicity, we just set a listener
        holder.checkBoxCompleted.setOnClickListener(v -> {
            if (checkBoxListener != null && position != RecyclerView.NO_POSITION) {
                checkBoxListener.onCheckBoxClick(getItem(position), holder.checkBoxCompleted.isChecked());
            }
        });
    }

    public Habit getHabitAt(int position) {
        return getItem(position);
    }

    class HabitHolder extends RecyclerView.ViewHolder {
        private TextView textViewTitle;
        private TextView textViewDescription;
        private TextView textViewPriority;
        private CheckBox checkBoxCompleted;

        public HabitHolder(View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.text_view_title);
            textViewDescription = itemView.findViewById(R.id.text_view_description);
            textViewPriority = itemView.findViewById(R.id.text_view_priority);
            checkBoxCompleted = itemView.findViewById(R.id.checkbox_completed);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(getItem(position));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (longListener != null && position != RecyclerView.NO_POSITION) {
                    longListener.onItemLongClick(getItem(position));
                    return true;
                }
                return false;
            });
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Habit habit);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Habit habit);
    }

    public interface OnCheckBoxClickListener {
        void onCheckBoxClick(Habit habit, boolean isChecked);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longListener = listener;
    }

    public void setOnCheckBoxClickListener(OnCheckBoxClickListener listener) {
        this.checkBoxListener = listener;
    }
}
