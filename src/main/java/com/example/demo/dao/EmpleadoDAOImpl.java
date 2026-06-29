package com.example.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Empleado;
import com.example.demo.dao.mapper.EmpleadoRowMapper;

@Repository
public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /*
    @Override
    public List<Empleado> listar() {

        String sql = "SELECT * FROM empleado";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            Empleado empleado = new Empleado();

            empleado.setId(rs.getInt("id"));
            empleado.setNombres(rs.getString("nombres"));
            empleado.setApellidos(rs.getString("apellidos"));
            empleado.setCorreo(rs.getString("correo"));
            empleado.setTelefono(rs.getString("telefono"));
            empleado.setSalario(rs.getDouble("salario"));

            return empleado;
    	
    	
        });
    }
	
    @Override
    public Empleado buscarPorId(Integer id) {

        String sql = "SELECT * FROM empleado WHERE id = ?";

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> {

                    Empleado empleado = new Empleado();

                    empleado.setId(rs.getInt("id"));
                    empleado.setNombres(rs.getString("nombres"));
                    empleado.setApellidos(rs.getString("apellidos"));
                    empleado.setCorreo(rs.getString("correo"));
                    empleado.setTelefono(rs.getString("telefono"));
                    empleado.setSalario(rs.getDouble("salario"));

                    return empleado;

                },
                id
        );

    }
*/
    @Override
    public List<Empleado> listar() {
        String sql = "SELECT * FROM empleado";
        return jdbcTemplate.query(sql, new EmpleadoRowMapper());
    }

    @Override
    public Empleado buscarPorId(Integer id) {
        String sql = "SELECT * FROM empleado WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new EmpleadoRowMapper(), id);
    }
    
    @Override
    public void guardar(Empleado empleado) {

        String sql = "INSERT INTO empleado "
                + "(nombres, apellidos, correo, telefono, salario) "
                + "VALUES (?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                empleado.getNombres(),
                empleado.getApellidos(),
                empleado.getCorreo(),
                empleado.getTelefono(),
                empleado.getSalario());

    }

    @Override
    public void actualizar(Empleado empleado) {

        String sql = "UPDATE empleado "
                + "SET nombres=?, apellidos=?, correo=?, telefono=?, salario=? "
                + "WHERE id=?";

        jdbcTemplate.update(sql,
                empleado.getNombres(),
                empleado.getApellidos(),
                empleado.getCorreo(),
                empleado.getTelefono(),
                empleado.getSalario(),
                empleado.getId());

    }

    @Override
    public void eliminar(Integer id) {

        String sql = "DELETE FROM empleado WHERE id=?";

        jdbcTemplate.update(sql, id);

    }

}