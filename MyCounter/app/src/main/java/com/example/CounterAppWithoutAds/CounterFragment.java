package com.example.CounterAppWithoutAds;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import com.example.CounterAppWithoutAds.placeholder.Counter;

public class CounterFragment extends Fragment {
    Button btnAdd, btnSub, btnRest;
    TextView cntView;
    ToggleButton tbSigned;
    SharedPreferences mPrefs;
    EditText counterNameET;
    String CurrentCounterID = "CounterInfo";
    Counter readCounter;

    public CounterFragment(String currentCounterID) {
        CurrentCounterID = currentCounterID;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_counter, container, false);
    }

    private void refreshView(){
        if (readCounter.counterName.equals("New Counter")){
            counterNameET.setText("");
            counterNameET.setHint(readCounter.counterName);
        }else {
            counterNameET.setText(readCounter.counterName);
        }

        cntView.setText(String.valueOf(readCounter.countVal));
        tbSigned.setChecked(readCounter.allowNegatives);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        try {
            btnAdd = getView().findViewById(R.id.add_count);
            btnSub = getView().findViewById(R.id.subtract_count);
            btnRest = getView().findViewById(R.id.reset_count);
            cntView = getView().findViewById(R.id.current_count);
            tbSigned = getView().findViewById(R.id.allow_negatives);
            counterNameET = getView().findViewById(R.id.counter_name);

            counterNameET.setImeActionLabel("Custom text", KeyEvent.KEYCODE_ENTER);

            PrefsFunctions pf1 = new PrefsFunctions(getContext(), CurrentCounterID);
            this.readCounter = pf1.deserialiseCounter();

            refreshView();

            counterNameET.addTextChangedListener(new TextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {
                    readCounter.counterName = counterNameET.getText().toString();
                    pf1.packageAndSaveCounter(readCounter);
                }

                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    readCounter.counterName = counterNameET.getText().toString();
                    pf1.packageAndSaveCounter(readCounter);
                }
            });

            btnAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    readCounter.countVal ++;
                    pf1.packageAndSaveCounter(readCounter);
                    refreshView();
                }
            });

            btnSub.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!readCounter.allowNegatives && readCounter.countVal < 1){
                        return;
                    }
                    readCounter.countVal --;
                    pf1.packageAndSaveCounter(readCounter);
                    refreshView();
                }
            });

            btnRest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    readCounter.countVal = 0;
                    pf1.packageAndSaveCounter(readCounter);
                    refreshView();
                }
            });

            tbSigned.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                    readCounter.allowNegatives = isChecked;

                    pf1.packageAndSaveCounter(readCounter);
                    refreshView();
                }
            });
        } catch (Exception e){
            Toast.makeText(getContext(), "Couldn't get the shit", Toast.LENGTH_LONG).show();
        }
    }
}