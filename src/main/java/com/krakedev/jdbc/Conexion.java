package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Conexion {

    public static final Logger log =
            LoggerFactory.getLogger(Conexion.class);

    public static final String URL =
            "jdbc:postgresql://localhost:5432/tallerjdbc";

    public static final String USER = "postgres";

    public static final String PASSWORD = "1357Ale";

    public static Connection conectar() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            log.info("Conexion realizada exitosamente");
            
            return con;

        } catch (SQLException e) {

        	log.error(
        		    "Error estableciendo conexion: "
        		    + e.getMessage()
        		);
            
            throw new RuntimeException(
            		"No se pudo establecer conexion"
            		);
        }

    }
}