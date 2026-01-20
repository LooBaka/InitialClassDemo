package edu.bsu.cs;

public class SillyMethods{
    public boolean didGuess42(int num) {
        if (num == 42) {
            return true;
        } else {
            return false;
        }
    }

    public String countTo(int number){
        String result = "0";
        for (int i = 1; i <= number; i = i + 1){
            result += " " + i;
        }
        return result;
    }
}