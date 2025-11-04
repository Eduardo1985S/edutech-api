package com.escola.controller;

import com.escola.dto.CursoDTO;
import com.escola.model.Curso.NivelCurso;
import com.escola.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
@Tag(name = "Cursos", description = "Gerenciamento de cursos")
@SecurityRequirement(name = "bearerAuth")
public class CursoController {
    
    private final CursoService cursoService;

    @PostMapping
    @Operation(summary = "Criar novo curso")
    public ResponseEntity<CursoDTO> criar(@Valid @RequestBody CursoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todos os cursos")
    public ResponseEntity<List<CursoDTO>> listarTodos() {
        return ResponseEntity.ok(cursoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar curso por ID")
    public ResponseEntity<CursoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar cursos por nome")
    public ResponseEntity<List<CursoDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(cursoService.buscarPorNome(nome));
    }

    @GetMapping("/nivel/{nivel}")
    @Operation(summary = "Buscar cursos por nível")
    public ResponseEntity<List<CursoDTO>> buscarPorNivel(@PathVariable NivelCurso nivel) {
        return ResponseEntity.ok(cursoService.buscarPorNivel(nivel));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar curso")
    public ResponseEntity<CursoDTO> atualizar(@PathVariable Long id, @Valid @RequestBody CursoDTO dto) {
        return ResponseEntity.ok(cursoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar curso")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        cursoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
