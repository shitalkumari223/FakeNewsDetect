package com.fakenews;
import java.util.*;
public class NLPProcessor {
  static List<String> stopwords = Arrays.asList("as","the","a","an","this","that","and","to","of");
  
  //NLP processing method
  public String clean(String text) {
	  //Tokenization
	  String[] words = text.split(" ");
	  StringBuilder result = new StringBuilder();
	  
	 //stopware removal
	  for(String word : words) {
		  if(!stopwords.contains(word)) {
			 result.append(word).append(" "); 
		  }
	  }
	  return result.toString().trim();
  }
}
