package com.example.CounterAppWithoutAds;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.CounterAppWithoutAds.placeholder.Counter;

import java.util.ArrayList;

/**
 * A fragment representing a list of Items.
 */
public class HomeFragment extends Fragment {

    // TODO: Customize parameter argument names
    private static final String ARG_COLUMN_COUNT = "column-count";
    // TODO: Customize parameters
    private int mColumnCount = 1;
    OnFragmentChangeListener fragmentChangeListener;

    /**
     * Mandatory empty constructor for the fragment manager to instantiate the
     * fragment (e.g. upon screen orientation changes).
     */
    public HomeFragment(OnFragmentChangeListener listener) {
        fragmentChangeListener = listener;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mColumnCount = getArguments().getInt(ARG_COLUMN_COUNT);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.counter_item_list, container, false);

        // Set the adapter
        if (view instanceof RecyclerView) {
            Context context = view.getContext();
            RecyclerView recyclerView = (RecyclerView) view;
            if (mColumnCount <= 1) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(context, mColumnCount));
            }

            recyclerView.setAdapter(new CounterRecyclerView(deserialiseCounterIDs(), fragmentChangeListener));
        }
        return view;
    }

    private ArrayList<Counter> deserialiseCounterIDs(){
        ArrayList<Counter> A1 = new ArrayList<>();
        PrefsFunctions pf1 = new PrefsFunctions(getContext(), "CounterIDS");

        String[] values = pf1.getAllCounterIDs();

        for (String currentItem : values) {
            pf1 = new PrefsFunctions(getContext(), currentItem);

            A1.add(pf1.deserialiseCounter());
        }
        Counter c1 = new Counter("NULL", 0, "Create New Counter", false);
        A1.add(c1);

        return A1;
    }
}