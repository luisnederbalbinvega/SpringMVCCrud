package com.example.demo.service;


import java.util.List;
import com.example.demo.model.Empleado;

public interface EmpleadoService {

    List<Empleado> listar();

    Empleado buscarPorId(Integer id);

    void guardar(Empleado empleado);

    void actualizar(Empleado empleado);

    void eliminar(Integer id);
}
