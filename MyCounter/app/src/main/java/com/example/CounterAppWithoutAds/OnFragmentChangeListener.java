package com.example.CounterAppWithoutAds;

public interface OnFragmentChangeListener{
    void changeFragment(ScreensEnum screenToSwitchTo, String counterID);
    void deleteCounter(String counterID);
}
