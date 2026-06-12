package com.fakenews;

public class DataCleaning {
		    public String cleanText(String text){

		        // convert text into lowercase
		        text = text.toLowerCase();

		        // remove special chars
		        text = text.replaceAll(

		        "[^a-zA-Z\\s ]",""

		        );

		        // remove extra spaces
		        text = text.replaceAll("\\s+"," ").trim();

		        return text;
		    }
}
