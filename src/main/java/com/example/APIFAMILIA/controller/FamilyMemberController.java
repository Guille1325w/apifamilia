package com.example.APIFAMILIA.controller;

import com.example.APIFAMILIA.model.FamilyMember;
import com.example.APIFAMILIA.service.FamilyMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/integrantes")
@CrossOrigin(origins = "*")
public class FamilyMemberController {

    @Autowired
    private FamilyMemberService service;

    // GET: Obtener todos los integrantes de la familia
    @GetMapping
    public ResponseEntity<List<FamilyMember>> getAllMembers() {
        List<FamilyMember> members = service.getAllMembers();
        return ResponseEntity.ok(members);
    }

    // GET: Obtener un integrante por ID
    @GetMapping("/{id}")
    public ResponseEntity<FamilyMember> getMemberById(@PathVariable Integer id) {
        Optional<FamilyMember> member = service.getMemberById(id);
        if (member.isPresent()) {
            return ResponseEntity.ok(member.get());
        }
        return ResponseEntity.notFound().build();
    }

    // GET: Obtener integrantes por apellido
    @GetMapping("/search/apellido")
    public ResponseEntity<List<FamilyMember>> getMembersByApellido(@RequestParam String apellido) {
        List<FamilyMember> members = service.getMembersByApellido(apellido);
        return ResponseEntity.ok(members);
    }

    // GET: Obtener integrantes por nombre
    @GetMapping("/search/nombre")
    public ResponseEntity<List<FamilyMember>> getMembersByNombre(@RequestParam String nombre) {
        List<FamilyMember> members = service.getMembersByNombre(nombre);
        return ResponseEntity.ok(members);
    }

    // GET: Obtener integrantes por parentesco
    @GetMapping("/search/parentesco")
    public ResponseEntity<List<FamilyMember>> getMembersByParentesco(@RequestParam String parentesco) {
        List<FamilyMember> members = service.getMembersByParentesco(parentesco);
        return ResponseEntity.ok(members);
    }

    // GET: Obtener integrantes por sexo
    @GetMapping("/search/sexo")
    public ResponseEntity<List<FamilyMember>> getMembersBySexo(@RequestParam String sexo) {
        List<FamilyMember> members = service.getMembersBySexo(sexo);
        return ResponseEntity.ok(members);
    }

    // POST: Crear nuevo integrante
    @PostMapping
    public ResponseEntity<FamilyMember> createMember(@RequestBody FamilyMember member) {
        try {
            FamilyMember newMember = service.createMember(member);
            return ResponseEntity.status(HttpStatus.CREATED).body(newMember);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // PUT: Actualizar un integrante
    @PutMapping("/{id}")
    public ResponseEntity<FamilyMember> updateMember(@PathVariable Integer id, @RequestBody FamilyMember memberDetails) {
        try {
            FamilyMember updatedMember = service.updateMember(id, memberDetails);
            if (updatedMember != null) {
                return ResponseEntity.ok(updatedMember);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // DELETE: Eliminar un integrante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Integer id) {
        if (service.deleteMember(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET: Obtener el conteo total de integrantes
    @GetMapping("/count")
    public ResponseEntity<Long> countMembers() {
        long count = service.countMembers();
        return ResponseEntity.ok(count);
    }
}
