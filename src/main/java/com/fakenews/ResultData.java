/*package com.fakenews;

public class ResultData{
    private int score;
    private String words;
    private String confidence;
    public ResultData(
        int score,
        String words,
        String confidence){
            this.score = score;
            this.words = words;
            this.confidence = confidence;
        }
        public int getScore(){
            return score;
        }
        public String getWords(){
            return words;
        }
        public String getConfidence(){
            return confidence;
        }
}*/
package com.fakenews;

public class ResultData {

    private String news;
    private String result;
    private String confidence;
    private String score;
    private String words;

    // Constructor
    public ResultData(

            String news,
            String result,
            String confidence,
            String score,
            String words

    ){

        this.news = news;
        this.result = result;
        this.confidence = confidence;
        this.score = score;
        this.words = words;
    }

    // Getters

    public String getNews() {
        return news;
    }

    public String getResult() {
        return result;
    }

    public String getConfidence() {
        return confidence;
    }

    public String getScore() {
        return score;
    }

    public String getWords() {
        return words;
    }
}