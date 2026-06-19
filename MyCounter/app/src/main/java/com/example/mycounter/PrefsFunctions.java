package com.example.mycounter;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.mycounter.placeholder.Counter;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class PrefsFunctions {
    public String prefFile = "CounterWithoutAds";
    public String prefTag = "";
    private final Context context;
    SharedPreferences mPrefs;
    SharedPreferences.Editor mEditor;

    public PrefsFunctions(Context c, String prefTag){
        this.context = c;
        this.prefTag = prefTag;
    }

    public Counter deserialiseCounter(){
        this.mPrefs = context.getSharedPreferences(prefFile, 0);
        String[] values = mPrefs.getString(prefTag, "").split(";;");
        String counterName;
        int countVal;
        boolean allowNegatives;

        try {
            counterName = values[0];
            countVal = Integer.parseInt(values[1]);
            allowNegatives = Boolean.parseBoolean(values[2]);
        }catch (Exception e){
            counterName = "New Counter";
            countVal = 0;
            allowNegatives = true;
        }

        Counter c1 = new Counter(prefTag, countVal, counterName, allowNegatives);

        return(c1);
    }

    public String[] getAllCounterIDs(){
        this.mPrefs = context.getSharedPreferences(prefFile, 0);
        String idString = mPrefs.getString(prefTag, "");
        if (idString.isEmpty()){return new String[0];}
        return idString.split(";;");
    }

    public void updateCouterIDs(String[] updateIDs){
        this.mPrefs = context.getSharedPreferences(prefFile, 0);
        StringBuilder s1 = new StringBuilder();

        for (String id : updateIDs){
            s1.append(id);
            s1.append(";;");
        }

        SharedPreferences.Editor mEditor = mPrefs.edit();
        String saveString = (s1.toString().isEmpty()) ? "" : s1.toString().substring(0, s1.length()-2);
        mEditor.putString("CounterIDS", saveString).apply();
    }

    public String createNewCounter(){
        String newID = calculateNewID();
        ArrayList<String> ls1 = new ArrayList<String>(Arrays.asList(getAllCounterIDs()));
        ls1.add(newID);

        String[] allIDs = new String[ls1.size()-1];
        updateCouterIDs(ls1.toArray(allIDs));

        return newID;
    }

    public void clearPrefValues(String counterID){
        this.mPrefs = context.getSharedPreferences(prefFile, 0);
        this.mEditor = mPrefs.edit();

        ArrayList<String> ls1 = new ArrayList<String>(Arrays.asList(getAllCounterIDs()));
        ls1.remove(counterID);
        String[] allIDs = new String[ls1.size()];
        updateCouterIDs(ls1.toArray(allIDs));

        this.mEditor.remove(counterID);
    }

    private String calculateNewID(){
        String proposedID = "";
        boolean placed = false;
        Random ranNo = new Random();
        String[] values = getAllCounterIDs();

        while (!placed){
            proposedID = "CounterNum" + ranNo.nextInt(10000);
            placed = true;

            for(String c : values){
                if (c.equals(proposedID)) {
                    placed = false;
                    break;
                }
            }
        }

        return proposedID;
    }

    public void packageAndSaveCounter(Counter readCounter){
        String counterString = readCounter.counterName + ";;" + String.valueOf(readCounter.countVal) + ";;" + String.valueOf(readCounter.allowNegatives);

        SharedPreferences.Editor mEditor = mPrefs.edit();
        mEditor.putString(prefTag, counterString).apply();
    }

}
