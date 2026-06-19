package com.example.CounterAppWithoutAds;

import static android.view.View.INVISIBLE;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.CounterAppWithoutAds.placeholder.Counter;
import com.example.CounterAppWithoutAds.databinding.CounterItemBinding;

import java.util.List;

public class CounterRecyclerView extends RecyclerView.Adapter<CounterRecyclerView.ViewHolder> {

    private final List<Counter> mValues;
    OnFragmentChangeListener fragmentChangeListener;

    public CounterRecyclerView(List<Counter> items, OnFragmentChangeListener listener) {
        mValues = items;
        fragmentChangeListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        return new ViewHolder(CounterItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mIdView.setText(mValues.get(position).counterName);
        holder.mID.setText(mValues.get(position).id);
        holder.mContentView.setText(String.valueOf(mValues.get(position).countVal));

        if (mValues.get(position).id.equals("NULL")){
            holder.deleteButton.setVisibility(INVISIBLE);
            holder.mContentView.setVisibility(INVISIBLE);
            holder.itemView.setBackgroundColor(Color.parseColor("#36454FFF"));
        }

    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView mIdView;
        public final TextView mContentView;
        public final TextView mID;
        public Button deleteButton;
        public Counter mItem;

        public ViewHolder(CounterItemBinding binding) {
            super(binding.getRoot());
            mIdView = binding.itemNumber;
            mContentView = binding.content;
            mID = binding.hiddenId;
            deleteButton = itemView.findViewById(R.id.dlt_btn);

            if (mIdView.getText().toString().equals("Create New Counter")){
                deleteButton.setVisibility(INVISIBLE);
            }

            deleteButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PrefsFunctions pf1 = new PrefsFunctions(itemView.getContext(), "CounterIDS");
                    pf1.clearPrefValues(mID.getText().toString());

                    fragmentChangeListener.changeFragment(ScreensEnum.HOMESCREEN, "");
                }
            });

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PrefsFunctions pf1 = new PrefsFunctions(itemView.getContext(), "CounterIDS");
                    String itemID = mID.getText().toString();
                    if (mID.getText().toString().equals("NULL")){
                        itemID = pf1.createNewCounter();
                    }
                    fragmentChangeListener.changeFragment(ScreensEnum.COUNTERSCREEN, itemID);

                }
            });
        }

        @NonNull
        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}