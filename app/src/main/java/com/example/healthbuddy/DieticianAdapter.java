package com.example.healthbuddy;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class DieticianAdapter extends RecyclerView.Adapter<DieticianAdapter.ViewHolder> {

    private ArrayList<Dietician> dieticianList;

    public DieticianAdapter(ArrayList<Dietician> dieticianList) {
        this.dieticianList = dieticianList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.dietician_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Dietician dietician = dieticianList.get(position);

        holder.tvName.setText(dietician.Fullname);
        holder.tvSpecialization.setText(dietician.Gender);
        holder.tvExperience.setText(dietician.Experience + " years");
        holder.tvLocation.setText(dietician.Location);


        // Open email app
        holder.btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + dietician.Email));
            v.getContext().startActivity(intent);
        });

        // Open dialer app
        holder.btnPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + dietician.PhoneNumber));
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return dieticianList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSpecialization, tvExperience, tvLocation;
        ImageView  btnEmail, btnPhone;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvSpecialization = itemView.findViewById(R.id.tvGender);
            tvExperience = itemView.findViewById(R.id.tvExperience);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            btnEmail = itemView.findViewById(R.id.btnEmail);
            btnPhone = itemView.findViewById(R.id.btnPhone);
        }
    }
}

