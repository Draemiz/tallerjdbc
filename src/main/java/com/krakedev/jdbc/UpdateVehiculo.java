package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.krakedev.entidades.Vehiculo;

public class UpdateVehiculo {

    public static final Logger log =
            LoggerFactory.getLogger(UpdateVehiculo.class);

    public static void modificar(
            String placa,
            Vehiculo vehiculoNuevo) {

        Connection con = null;
        PreparedStatement pst = null;

        String sql =
                "UPDATE vehiculos "
                + "SET marca = ?, modelo = ?, anio = ?, "
                + "precio = ?, color = ?, disponible = ?, "
                + "kilometraje = ? "
                + "WHERE placa = ?";

        try {

            con = Conexion.conectar();

            pst = con.prepareStatement(sql);

            pst.setString(1, vehiculoNuevo.getMarca());
            pst.setString(2, vehiculoNuevo.getModelo());
            pst.setInt(3, vehiculoNuevo.getAnio());
            pst.setDouble(4, vehiculoNuevo.getPrecio());
            pst.setString(5, vehiculoNuevo.getColor());
            pst.setBoolean(6, vehiculoNuevo.isDisponible());
            pst.setInt(7, vehiculoNuevo.getKilometraje());
            pst.setString(8, placa);

            int filasAfectadas =
                    pst.executeUpdate();

            log.info(
                    "Vehiculo modificado correctamente");

            log.info(
                    "Filas afectadas: "
                    + filasAfectadas);

        } catch (SQLException e) {

            log.error(
                    "Error modificando vehiculo: "
                    + e.getMessage());

            throw new RuntimeException(
                    "Error modificando vehiculo");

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