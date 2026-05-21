package com.krakedev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.krakedev.entidades.Vehiculo;

public class SelectVehiculo {

    public static final Logger log =
            LoggerFactory.getLogger(SelectVehiculo.class);

    public static ArrayList<Vehiculo> listar() {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        ArrayList<Vehiculo> vehiculos =
                new ArrayList<Vehiculo>();

        try {

            con = Conexion.conectar();

            String sql =
                    "SELECT * FROM vehiculos";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while(rs.next()) {

                Vehiculo veh =
                        new Vehiculo();

                veh.setPlaca(
                        rs.getString("placa"));

                veh.setMarca(
                        rs.getString("marca"));

                veh.setModelo(
                        rs.getString("modelo"));

                veh.setAnio(
                        rs.getInt("anio"));

                veh.setPrecio(
                        rs.getDouble("precio"));

                veh.setColor(
                        rs.getString("color"));

                veh.setDisponible(
                        rs.getBoolean("disponible"));

                veh.setKilometraje(
                        rs.getInt("kilometraje"));

                vehiculos.add(veh);
            }

            log.info(
                    "Vehiculos listados correctamente");

            return vehiculos;

        } catch (SQLException e) {

            log.error(
                    "Error listando vehiculos: "
                    + e.getMessage());

            throw new RuntimeException(
                    "Error listando vehiculos");

        } finally {

            try {

                if(rs != null) {
                    rs.close();
                }

                if(ps != null) {
                    ps.close();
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

    public static Vehiculo buscarPorPlaca(String placa) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        Vehiculo veh = null;

        try {

            con = Conexion.conectar();

            String sql =
                    "SELECT * FROM vehiculos "
                    + "WHERE placa = ?";

            ps = con.prepareStatement(sql);

            ps.setString(1, placa);

            rs = ps.executeQuery();

            if(rs.next()) {

                veh = new Vehiculo();

                veh.setPlaca(
                        rs.getString("placa"));

                veh.setMarca(
                        rs.getString("marca"));

                veh.setModelo(
                        rs.getString("modelo"));

                veh.setAnio(
                        rs.getInt("anio"));

                veh.setPrecio(
                        rs.getDouble("precio"));

                veh.setColor(
                        rs.getString("color"));

                veh.setDisponible(
                        rs.getBoolean("disponible"));

                veh.setKilometraje(
                        rs.getInt("kilometraje"));
            }

            return veh;

        } catch (SQLException e) {

            log.error(
                    "Error buscando vehiculo: "
                    + e.getMessage());

            throw new RuntimeException(
                    "Error buscando vehiculo");

        } finally {

            try {

                if(rs != null) {
                    rs.close();
                }

                if(ps != null) {
                    ps.close();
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