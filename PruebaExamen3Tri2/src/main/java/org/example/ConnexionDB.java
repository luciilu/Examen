package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnexionDB {



    String url = "jdbc:postgresql://aws-1-eu-north-1.pooler.supabase.com:6543/postgres?pgbouncer=true";
    String user = "postgres.vdjexqvtsxpowyyicclj";
    String password = "luciaContraseña1234";

    public Connection conectarBaseDatos() throws SQLException {

        Connection supaBase = null;

        try{ supaBase = DriverManager.getConnection(url,user,password);



        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return supaBase;
    }
}
