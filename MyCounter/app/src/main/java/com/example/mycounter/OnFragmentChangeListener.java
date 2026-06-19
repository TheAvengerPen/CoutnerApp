package com.example.mycounter;

public interface OnFragmentChangeListener{
    void changeFragment(ScreensEnum screenToSwitchTo, String counterID);
    void deleteCounter(String counterID);
}
