package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.EmpleadoDAO;
import com.example.demo.model.Empleado;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoDAO empleadoDAO;

    @Override
    public List<Empleado> listar() {
        return empleadoDAO.listar();
    }

    @Override
    public Empleado buscarPorId(Integer id) {
        return empleadoDAO.buscarPorId(id);
    }

    @Override
    public void guardar(Empleado empleado) {
        empleadoDAO.guardar(empleado);
    }

    @Override
    public void actualizar(Empleado empleado) {
        empleadoDAO.actualizar(empleado);
    }

    @Override
    public void eliminar(Integer id) {
        empleadoDAO.eliminar(id);
    }
}
