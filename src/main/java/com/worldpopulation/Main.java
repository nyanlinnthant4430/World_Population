package com.worldpopulation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Class Name: Main
 * Author: Nyan Linn Thant
 * Date: 19.8.2025
 * Description: Collection Test
 */
public class Main {
    //Connection
    //Statement(Direct add Data)/Prepared Statement(more secure for handling Data)
    //ResultSet (Start from index 1)

    private Connection getConnection(String ipaddress,  int portno, String dbname, String username, String password)
    {
        Connection con=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con= DriverManager.getConnection("jdbc:mysql://"+ipaddress+":"+portno+"/"+dbname, username, password);

            //localhost:3306/world_population","root","");
            System.out.println("Successful Connection");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }
    /*
     main method
     */
    public static void main(String[] args) {
        Main m=new Main();
        Connection con=m.getConnection("localhost",3306,"world_population","root","");
    }
    }
