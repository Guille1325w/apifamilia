package com.example.APIFAMILIA.repository;

import com.example.APIFAMILIA.model.FamilyMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Integer> {
    List<FamilyMember> findByApellido(String apellido);
    List<FamilyMember> findByParentesco(String parentesco);
    List<FamilyMember> findByNombre(String nombre);
    List<FamilyMember> findBySexo(String sexo);
}
