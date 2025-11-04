package com.escola.service;

import com.escola.dto.CursoDTO;
import com.escola.exception.ResourceNotFoundException;
import com.escola.model.Curso;
import com.escola.model.Curso.NivelCurso;
import com.escola.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CursoService {
    private final CursoRepository cursoRepository;

    @Transactional
    public CursoDTO criar(CursoDTO dto) {
        Curso curso = toEntity(dto);
        curso = cursoRepository.save(curso);
        return toDTO(curso);
    }

    public List<CursoDTO> listarTodos() {
        return cursoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CursoDTO buscarPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com id: " + id));
        return toDTO(curso);
    }

    public List<CursoDTO> buscarPorNome(String nome) {
        return cursoRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<CursoDTO> buscarPorNivel(NivelCurso nivel) {
        return cursoRepository.findByNivel(nivel).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CursoDTO atualizar(Long id, CursoDTO dto) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com id: " + id));
        
        curso.setNome(dto.getNome());
        curso.setDescricao(dto.getDescricao());
        curso.setCargaHoraria(dto.getCargaHoraria());
        curso.setNivel(dto.getNivel());
        
        curso = cursoRepository.save(curso);
        return toDTO(curso);
    }

    @Transactional
    public void deletar(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso não encontrado com id: " + id);
        }
        cursoRepository.deleteById(id);
    }

    private CursoDTO toDTO(Curso curso) {
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNome(curso.getNome());
        dto.setDescricao(curso.getDescricao());
        dto.setCargaHoraria(curso.getCargaHoraria());
        dto.setNivel(curso.getNivel());
        return dto;
    }

    private Curso toEntity(CursoDTO dto) {
        Curso curso = new Curso();
        curso.setNome(dto.getNome());
        curso.setDescricao(dto.getDescricao());
        curso.setCargaHoraria(dto.getCargaHoraria());
        curso.setNivel(dto.getNivel());
        return curso;
    }
}
