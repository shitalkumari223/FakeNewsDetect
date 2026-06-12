/*package com.fakenews;

public class FeatureExtractor {

    String[] fakeWords = {

        "breaking", "viral", "shocking", "click", "guarantee",  "exclusive",  "100 true" , "must share",
        "forward this","secret","hidden truth","government hiding","media won't show","miracle cure", "cure cancer",
        "within 7 days", "doctors hate this", "click here", "unbelievable", "conspiracy", "hoax", "fake", "dangerous truth",
        "banned", "urgent", "alert", "money giveaway", "free money", "lottery winner", "earn instantly", "no proof", "rumor",
        "scam", "protect business", "share now", "act fast", "limited time", "confirmed secretly"
    };

    public ResultData extractFeatures(

        String text){

        int score = 0;

        String foundWords = "";

        // keyword check
        for(String word : fakeWords){

            if(text.contains(word)){

                score += 2;

                foundWords +=
                word + ", ";
            }
        }

        // short text
        if(text.length() < 50){

            score += 1;

            foundWords +=
            "short text, ";
        }

        // all caps
        if(text.equals(text.toUpperCase())){

            score += 2;

            foundWords +=
            "ALL CAPS, ";
        }

        String confidence;

        if(score >= 8){

            confidence = "High";
        }

        else if(score >= 4){

            confidence = "Medium";
        }

        else{

            confidence = "Low";
        }

        return new ResultData(

            score,

            foundWords,

            confidence
        );
    }
}*/
package com.fakenews;

public class FeatureExtractor {

    public ResultData extractFeatures(String news){

        int score = 0;

        String text = news.toLowerCase();

        // 1. Excessive CAPITAL letters
        int capitalCount = 0;

        for(char ch : news.toCharArray()){

            if(Character.isUpperCase(ch)){

                capitalCount++;
            }
        }

        if(capitalCount > 15){

            score += 2;
        }

        // 2. Too many exclamation marks
        int exclamationCount = 0;

        for(char ch : news.toCharArray()){

            if(ch == '!'){

                exclamationCount++;
            }
        }

        if(exclamationCount >= 3){

            score += 2;
        }

        // 3. Very long sensational sentences
        if(news.length() > 200){

            score += 1;
        }

        // 4. Numbers + emotional pattern
        if(text.matches(".*\\d+.*")){

            score += 1;
        }

        // 5. Detect suspicious phrases automatically
        if(

            text.contains("confirmed") ||
            text.contains("secret") ||
            text.contains("immediately") ||
            text.contains("alert") ||
            text.contains("share") ||
            text.contains("danger") ||
            text.contains("rare event")

        ){

            score += 2;
        }

        // 6. Too many repeated characters
        if(text.contains("!!!") || text.contains("???")){

            score += 2;
        }

        // Final Prediction
        String result;
        String confidence;

        if(score >= 5){

            result = "Fake News";
            confidence = "High";
        }
        else if(score >= 3){

            result = "Fake News";
            confidence = "Medium";
        }
        else{

            result = "Real News";
            confidence = "Low";
        }

        return new ResultData(

            news,
            result,
            confidence,
            String.valueOf(score),
            "Auto Pattern Detection"

        );
    }
}