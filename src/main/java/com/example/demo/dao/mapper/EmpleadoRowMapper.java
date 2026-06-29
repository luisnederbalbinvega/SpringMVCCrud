package com.example.demo.dao.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.demo.model.Empleado;

public class EmpleadoRowMapper implements RowMapper<Empleado> {

    @Override
    public Empleado mapRow(ResultSet rs, int rowNum) throws SQLException {

        Empleado empleado = new Empleado();

        empleado.setId(rs.getInt("id"));
        empleado.setNombres(rs.getString("nombres"));
        empleado.setApellidos(rs.getString("apellidos"));
        empleado.setCorreo(rs.getString("correo"));
        empleado.setTelefono(rs.getString("telefono"));
        empleado.setSalario(rs.getDouble("salario"));

        return empleado;
    }
}
