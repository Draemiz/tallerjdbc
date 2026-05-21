package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeleteVehiculo {

    public static final Logger log =
            LoggerFactory.getLogger(DeleteVehiculo.class);

    public static void eliminar(String placa) {

        Connection con = null;
        PreparedStatement pst = null;

        String sentenciaDelete =
                "DELETE FROM vehiculos "
                + "WHERE placa = ?";

        try {

            con = Conexion.conectar();

            pst = con.prepareStatement(
                    sentenciaDelete);

            pst.setString(1, placa);

            int filasAfectadas =
                    pst.executeUpdate();

            log.info(
                    "Filas eliminadas: "
                    + filasAfectadas);

        } catch (SQLException e) {

            log.error(
                    "Error eliminando vehiculo: "
                    + e.getMessage());

            throw new RuntimeException(
                    "Error eliminando vehiculo");

        } finally {

            try {

                if(pst != null) {
                    pst.close();
                }

                if(con != null) {
                    con.close();
                }

            } catch (SQLException e) {

                log.error(
                        "Error cerrando recursos: "
                        + e.getMessage());
            }
        }
    }
}