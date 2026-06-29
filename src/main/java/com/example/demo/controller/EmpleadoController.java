package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Empleado;
import com.example.demo.service.EmpleadoService;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    // LISTAR
    @GetMapping
    public String listar(Model model) {

        model.addAttribute("empleados", empleadoService.listar());

        return "lista";
    }

    // MOSTRAR FORMULARIO NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("empleado", new Empleado());

        return "formulario";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Empleado empleado) {
       System.out.println("Guardar o Editar:" + empleado.getId());
    	
       	if(empleado.getId()==null) {
       		empleadoService.guardar(empleado);
       	}
       	else {
       		empleadoService.actualizar(empleado);
       	}
        return "redirect:/empleados";
    }

    // EDITAR (mostrar datos)
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
    	
        model.addAttribute("empleado", empleadoService.buscarPorId(id));
        return "formulario";
    
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {

        empleadoService.eliminar(id);

        return "redirect:/empleados";
    }
}
