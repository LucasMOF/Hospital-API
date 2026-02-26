package com.hospital.Api.controller;

import com.hospital.Api.model.Paciente;
import com.hospital.Api.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping
    public Paciente salvarPaciente(@RequestBody Paciente novoPaciente){
        return service.salvarPaciente(novoPaciente);
    }

    @GetMapping
    public List<Paciente> listarPacientes(){
        return service.listarPacientes();
    }

    @PutMapping("/{id}")
    public Paciente atualizarPlanoPaciente(@PathVariable Long id, @RequestBody Paciente atualizar){
        return service.atualizarPlanoPaciente(id, atualizar);
    }

    @DeleteMapping("/{id}")
    public String deletarPaciente(@PathVariable Long id){
         service.deletarPaciente(id);
         return "O paciente: " + id + " foi deletado.";
    }


}
