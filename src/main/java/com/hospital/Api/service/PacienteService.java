package com.hospital.Api.service;

import com.hospital.Api.model.Paciente;
import com.hospital.Api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repository;

    //CREATE
    public Paciente salvarPaciente(Paciente paciente){
        if (paciente.getNome() == null || paciente.getNome().isEmpty()){
            throw new RuntimeException("Erro: O nome do paciente não pode ser vazio!");
        }
        return repository.save(paciente);
    }

    //READ
    public List<Paciente> listarPacientes(){
        return repository.findAll();
    }

    //UPDATE
    public Paciente atualizarPlanoPaciente(Long id, Paciente atualizar){
        Paciente paciente = repository.findById(id).orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        paciente.setTemPlanoSaude(atualizar.isTemPlanoSaude());

        return repository.save(atualizar);
    }

    //DELETE
    public void deletarPaciente(Long id){
        repository.deleteById(id);
    }
}
