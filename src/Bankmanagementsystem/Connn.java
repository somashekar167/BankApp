package Bankmanagementsystem;


import java.sql.*;

public class Connn {
    Connection connection;
    Statement statement;
    public Connn(){
        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","soma@167");
            statement = connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }


    }
}