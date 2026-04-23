package com.example.APIFAMILIA.service;

import com.example.APIFAMILIA.model.FamilyMember;
import com.example.APIFAMILIA.repository.FamilyMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamilyMemberService {

    @Autowired
    private FamilyMemberRepository repository;

    // Obtener todos los integrantes de la familia
    public List<FamilyMember> getAllMembers() {
        return repository.findAll();
    }

    // Obtener un integrante por ID
    public Optional<FamilyMember> getMemberById(Integer id) {
        return repository.findById(id);
    }

    // Obtener integrantes por apellido
    public List<FamilyMember> getMembersByApellido(String apellido) {
        return repository.findByApellido(apellido);
    }

    // Obtener integrantes por nombre
    public List<FamilyMember> getMembersByNombre(String nombre) {
        return repository.findByNombre(nombre);
    }

    // Obtener integrantes por parentesco
    public List<FamilyMember> getMembersByParentesco(String parentesco) {
        return repository.findByParentesco(parentesco);
    }

    // Obtener integrantes por sexo
    public List<FamilyMember> getMembersBySexo(String sexo) {
        return repository.findBySexo(sexo);
    }

    // Crear nuevo integrante
    public FamilyMember createMember(FamilyMember member) {
        return repository.save(member);
    }

    // Actualizar integrante
    public FamilyMember updateMember(Integer id, FamilyMember memberDetails) {
        Optional<FamilyMember> optionalMember = repository.findById(id);
        
        if (optionalMember.isPresent()) {
            FamilyMember member = optionalMember.get();
            
            if (memberDetails.getNombre() != null) {
                member.setNombre(memberDetails.getNombre());
            }
            if (memberDetails.getApellido() != null) {
                member.setApellido(memberDetails.getApellido());
            }
            if (memberDetails.getFechaNacimiento() != null) {
                member.setFechaNacimiento(memberDetails.getFechaNacimiento());
            }
            if (memberDetails.getTelefono() != null) {
                member.setTelefono(memberDetails.getTelefono());
            }
            if (memberDetails.getDireccion() != null) {
                member.setDireccion(memberDetails.getDireccion());
            }
            if (memberDetails.getParentesco() != null) {
                member.setParentesco(memberDetails.getParentesco());
            }
            if (memberDetails.getSexo() != null) {
                member.setSexo(memberDetails.getSexo());
            }
            if (memberDetails.getNacionalidad() != null) {
                member.setNacionalidad(memberDetails.getNacionalidad());
            }
            if (memberDetails.getFoto() != null) {
                member.setFoto(memberDetails.getFoto());
            }
            
            return repository.save(member);
        }
        return null;
    }

    // Eliminar integrante
    public boolean deleteMember(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // Contar total de integrantes
    public long countMembers() {
        return repository.count();
    }
}
