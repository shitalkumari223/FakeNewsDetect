package com.fakenews;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SaveResult {

    public void save(

        String news,

        String result,

        String confidence,

        String words

    ){

        try{

            Connection con =

            DBConnection.getConnection();

            String query =

            "INSERT INTO history(news,result,confidence,suspicious_words) VALUES(?,?,?,?)";

            PreparedStatement ps =

            con.prepareStatement(query);

            ps.setString(1,news);

            ps.setString(2,result);

            ps.setString(3,confidence);

            ps.setString(4,words);

            ps.executeUpdate();

        }

        catch(Exception e){

            e.printStackTrace();
        }
    }
}