package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.krakedev.entidades.Vehiculo;

public class InsertVehiculo {

    public static final Logger log =
            LoggerFactory.getLogger(InsertVehiculo.class);

    public static void insertar(Vehiculo vehiculo) {

        Connection con = null;

        PreparedStatement pst = null;

        String sentenciaPreparedStatement =
                "INSERT INTO vehiculos "
                + "(placa, marca, modelo, anio, precio, color, disponible, kilometraje) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            con = Conexion.conectar();

            pst = con.prepareStatement(
                    sentenciaPreparedStatement);

            pst.setString(
                    1,
                    vehiculo.getPlaca());

            pst.setString(
                    2,
                    vehiculo.getMarca());

            pst.setString(
                    3,
                    vehiculo.getModelo());

            pst.setInt(
                    4,
                    vehiculo.getAnio());

            pst.setDouble(
                    5,
                    vehiculo.getPrecio());

            pst.setString(
                    6,
                    vehiculo.getColor());

            pst.setBoolean(
                    7,
                    vehiculo.isDisponible());

            pst.setInt(
                    8,
                    vehiculo.getKilometraje());

            int filasAfectadas =
                    pst.executeUpdate();

            log.info(
                    "Vehiculo insertado correctamente");

            System.out.println(
                    "Filas insertadas: "
                    + filasAfectadas);

        } catch (SQLException e) {

            log.error(
                    "Error insertando vehiculo: "
                    + e.getMessage());

            throw new RuntimeException(
                    "Error insertando vehiculo");

        } finally {

            try {

                if(pst != null) {

                    pst.close();

                    log.info(
                            "PreparedStatement cerrado");
                }

                if(con != null) {

                    con.close();

                    log.info(
                            "Conexion cerrada correctamente");
                }

            } catch (SQLException e) {

                log.error(
                        "Error cerrando conexion: "
                        + e.getMessage());
            }
        }
    }
}