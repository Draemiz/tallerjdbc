package com.krakedev.jdbc;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.krakedev.entidades.Vehiculo;

@Service
public class VehiculoService {

    public void insertar(Vehiculo vehiculo) {

        InsertVehiculo.insertar(vehiculo);
    }

    public ArrayList<Vehiculo> listar() {

        return SelectVehiculo.listar();
    }

    public Vehiculo buscarPorPlaca(String placa) {

        return SelectVehiculo.buscarPorPlaca(placa);
    }

    public void modificar(
            String placa,
            Vehiculo vehiculoNuevo) {

        UpdateVehiculo.modificar(
                placa, vehiculoNuevo);
    }

    public void eliminar(String placa) {

        DeleteVehiculo.eliminar(placa);
    }
}