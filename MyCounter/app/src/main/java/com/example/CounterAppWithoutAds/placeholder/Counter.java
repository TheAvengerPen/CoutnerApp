package com.example.CounterAppWithoutAds.placeholder;

    public class Counter {
        public String id;
        public int countVal;
        public String counterName;

        public boolean allowNegatives;

        public Counter(String id, int countVal, String name, boolean allowNegatives) {
            this.id = id;
            this.countVal = countVal;
            this.counterName = name;
            this.allowNegatives = allowNegatives;
        }
    }