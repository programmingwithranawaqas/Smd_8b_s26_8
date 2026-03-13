package com.example.smd_8b_s26_8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PassengerAdapter extends RecyclerView.Adapter<PassengerAdapter.PassengerViewHolder> {
    Context context;
    ArrayList<Passenger> passengers;
    public PassengerAdapter(Context context, ArrayList<Passenger> passengers)
    {
        this.context = context;
        this.passengers = passengers;
    }

    @NonNull
    @Override
    public PassengerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(context)
                .inflate(R.layout.single_passenger_item_design, parent, false);
        return new PassengerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PassengerViewHolder holder, int position) {
        Passenger passenger = passengers.get(position);
        holder.tvName.setText(passenger.getName());
        holder.tvPhone.setText(passenger.getPhone());
        String pref= passenger.getPref();
        if(pref.equals("bus"))
        {
            holder.ivPref.setImageDrawable(context.getDrawable(R.drawable.bus_icon));
        }
        else if(pref.equals("train"))
        {
            holder.ivPref.setImageDrawable(context.getDrawable(R.drawable.train_icon));
        }
        else if(pref.equals("plane"))
        {
            holder.ivPref.setImageDrawable(context.getDrawable(R.drawable.plane_icon));
        }

        holder.itemView.setOnClickListener(v->{
            passengers.remove(passenger);
            Toast.makeText(context, "Record deleted", Toast.LENGTH_SHORT).show();
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        return passengers.size();
    }


    public class PassengerViewHolder extends RecyclerView.ViewHolder
    {
        TextView tvName, tvPhone;
        ImageView ivPref;
        public PassengerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            ivPref = itemView.findViewById(R.id.ivPreference);
        }
    }
}
