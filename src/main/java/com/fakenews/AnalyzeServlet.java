package com.fakenews;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AnalyzeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // User input
        String text =
        request.getParameter("text");

        // Step 1 : nlp use
        NLPProcessor p =
        new NLPProcessor();

        String clean =
        p.clean(text);

        // Step 2 : Feature Extraction
        FeatureExtractor f =
        new FeatureExtractor();

       ResultData data = f.extractFeatures(clean);
       String score = data.getScore();
       String confidence = data.getConfidence();
       String result;
       int s = Integer.parseInt(score);
        if(s >= 2){

            result = "Fake";
            confidence = "High";
        }

        else{

            result = "Real";
            confidence = "Low";
        }

        // Step 4 : Save Result
        SaveResult save =
        new SaveResult();

        save.save(
        text,
        result,
        confidence,
        ""
        );

        // Response
        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        out.println(
        "<html><body>");

        out.println(
        "<h1>Fake News Detection</h1>");

        out.println(
        "<h3>Processed Text:</h3>");

        out.println(clean);

        out.println(
        "<h3>Score:</h3>");

        out.println(score);

        out.println(
        "<h3>Prediction:</h3>");

        // Result Color
        if(result.equals("Fake")){

            out.println(
            "<h2 style='color:red;'>Fake News</h2>");
        }

        else{

            out.println(
            "<h2 style='color:green;'>Real News</h2>");
        }

        out.println(
        "<p><b>Confidence:</b> "
        + confidence + "</p>");

        out.println(
        "</body></html>");
    }
}