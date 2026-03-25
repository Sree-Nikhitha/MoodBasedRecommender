package model;

public class User {

    String name;
    String mood;
    int time;
    String suggestion;

    public User(String n, String m, int t, String s) {
        name = n;
        mood = m;
        time = t;
        suggestion = s;
    }

    public String getName() {
        return name;
    }

    public String getMood() {
        return mood;
    }

    public int getTime() {
        return time;
    }

    public String getSuggestion() {
        return suggestion;
    }
}