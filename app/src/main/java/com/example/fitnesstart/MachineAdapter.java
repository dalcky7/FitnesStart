package com.example.fitnesstart;

// Add these imports:
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List; // This fixes "cannot find symbol class List"

public class MachineAdapter extends RecyclerView.Adapter<MachineAdapter.MachineViewHolder> {

    private List<Machine> machineList;

    public MachineAdapter(List<Machine> machineList) {
        this.machineList = machineList;
    }

    @NonNull
    @Override
    public MachineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_machine, parent, false);
        return new MachineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MachineViewHolder holder, int position) {
        Machine current = machineList.get(position);
        holder.name.setText(current.machineName);
        holder.muscle.setText(current.muscleGroup);
    }

    @Override
    public int getItemCount() {
        return machineList.size();
    }

    static class MachineViewHolder extends RecyclerView.ViewHolder {
        TextView name, muscle;
        public MachineViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.text_machine_name);
            muscle = itemView.findViewById(R.id.text_muscle_group);
        }
    }
}