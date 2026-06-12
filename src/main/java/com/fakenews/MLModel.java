package com.fakenews;

public class MLModel {
    public String predict(int score){
        if(score >= 5){
            return "Fake";
        }else{
            return "Real";
        }
    }
}
