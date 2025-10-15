package com.example.to_dolistapp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.to_dolistapp.R;
import com.example.to_dolistapp.data.Task;

public class TaskAdapter extends ListAdapter<Task, TaskAdapter.TaskVH> {

    public interface Listener {
        void onToggleDone(Task task);
        void onDelete(Task task);
        void onEdit(Task task);
    }

    private final Listener listener;

    public TaskAdapter(Listener listener) {
        super(DIFF);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Task> DIFF = new DiffUtil.ItemCallback<Task>() {
        @Override public boolean areItemsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.getId() == newItem.getId();
        }
        @Override public boolean areContentsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.equals(newItem);
        }
    };

    @NonNull
    @Override
    public TaskVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskVH holder, int position) {
        Task t = getItem(position);
        holder.bind(t);
    }

    class TaskVH extends RecyclerView.ViewHolder {
        CheckBox cbDone;
        TextView tvTitle, tvDue;
        ImageButton btnMore;

        TaskVH(@NonNull View itemView) {
            super(itemView);
            cbDone = itemView.findViewById(R.id.cbDone);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDue = itemView.findViewById(R.id.tvDue);
            btnMore = itemView.findViewById(R.id.btnMore);
        }

        void bind(final Task t) {
            cbDone.setOnCheckedChangeListener(null);
            cbDone.setChecked(t.isDone());
            tvTitle.setText(t.getTitle());
            tvDue.setText(t.getDueDate() != null ? android.text.format.DateFormat.format("dd/MM/yyyy", t.getDueDate()) : "");

            cbDone.setOnCheckedChangeListener((buttonView, isChecked) -> {
                t.setDone(isChecked);
                listener.onToggleDone(t);
            });

            btnMore.setOnClickListener(v -> {
                // simple delete action for example
                listener.onDelete(t);
            });

            itemView.setOnClickListener(v -> listener.onEdit(t));
        }
    }
}
