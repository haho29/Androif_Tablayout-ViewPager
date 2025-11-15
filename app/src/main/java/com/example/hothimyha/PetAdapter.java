package com.example.hothimyha;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Adapter dùng để hiển thị danh sách PetItem lên RecyclerView
public class PetAdapter extends RecyclerView.Adapter<PetAdapter.PetViewHolder> {
    private final List<PetItem> petList;
    private Context context;

    public PetAdapter(List<PetItem> petList) {
        this.petList = petList;
    }

    @NonNull
    @Override
    public PetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_pet, parent, false);
        return new PetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PetViewHolder holder, int position) {
        PetItem item = petList.get(position);

        holder.tvPetName.setText(item.getName());
        holder.tvDescription.setText(item.getDescription());

        holder.cardView.setCardBackgroundColor(context.getColor(item.getCardColorResId()));

        holder.itemView.setOnClickListener(v -> {

        });
    }

    @Override
    public int getItemCount() {
        return petList.size();
    }

    public static class PetViewHolder extends RecyclerView.ViewHolder {
        final TextView tvPetName;
        final TextView tvDescription;
        final CardView cardView;

        public PetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPetName = itemView.findViewById(R.id.tvPetName);
            tvDescription = itemView.findViewById(R.id.tvDescription);

            cardView = (CardView) itemView;
        }
    }
}