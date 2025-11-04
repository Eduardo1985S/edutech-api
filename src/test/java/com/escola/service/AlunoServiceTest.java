package com.escola.service;

import com.escola.dto.AlunoDTO;
import com.escola.exception.DuplicateResourceException;
import com.escola.exception.ResourceNotFoundException;
import com.escola.model.Aluno;
import com.escola.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @InjectMocks
    private AlunoService alunoService;

    private AlunoDTO alunoDTO;
    private Aluno aluno;

    @BeforeEach
    void setUp() {
        alunoDTO = new AlunoDTO();
        alunoDTO.setNome("João Silva");
        alunoDTO.setEmail("joao@email.com");
        alunoDTO.setCpf("12345678900");
        alunoDTO.setDataNascimento(LocalDate.of(2000, 1, 1));

        aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("João Silva");
        aluno.setEmail("joao@email.com");
        aluno.setCpf("12345678900");
        aluno.setDataNascimento(LocalDate.of(2000, 1, 1));
    }

    @Test
    void deveCriarAlunoComSucesso() {
        when(alunoRepository.existsByEmail(anyString())).thenReturn(false);
        when(alunoRepository.existsByCpf(anyString())).thenReturn(false);
        when(alunoRepository.save(any(Aluno.class))).thenReturn(aluno);

        AlunoDTO resultado = alunoService.criar(alunoDTO);

        assertNotNull(resultado);
        assertEquals("João Silva", resultado.getNome());
        assertEquals("joao@email.com", resultado.getEmail());
        assertEquals("12345678900", resultado.getCpf());
        verify(alunoRepository, times(1)).save(any(Aluno.class));
    }

    @Test
    void deveLancarExcecaoQuandoEmailJaExiste() {
        when(alunoRepository.existsByEmail(anyString())).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            alunoService.criar(alunoDTO);
        });

        verify(alunoRepository, never()).save(any(Aluno.class));
    }

    @Test
    void deveLancarExcecaoQuandoCPFJaExiste() {
        when(alunoRepository.existsByEmail(anyString())).thenReturn(false);
        when(alunoRepository.existsByCpf(anyString())).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            alunoService.criar(alunoDTO);
        });

        verify(alunoRepository, never()).save(any(Aluno.class));
    }

    @Test
    void deveBuscarAlunoPorId() {
        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));

        AlunoDTO resultado = alunoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("João Silva", resultado.getNome());
        verify(alunoRepository, times(1)).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoAlunoNaoEncontrado() {
        when(alunoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            alunoService.buscarPorId(1L);
        });
    }

    @Test
    void deveListarTodosOsAlunos() {
        Aluno aluno2 = new Aluno();
        aluno2.setId(2L);
        aluno2.setNome("Maria Santos");
        aluno2.setEmail("maria@email.com");
        aluno2.setCpf("98765432100");
        aluno2.setDataNascimento(LocalDate.of(1999, 5, 15));

        when(alunoRepository.findAll()).thenReturn(Arrays.asList(aluno, aluno2));

        List<AlunoDTO> resultado = alunoService.listarTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(alunoRepository, times(1)).findAll();
    }

    @Test
    void deveAtualizarAlunoComSucesso() {
        AlunoDTO alunoAtualizado = new AlunoDTO();
        alunoAtualizado.setNome("João Silva Atualizado");
        alunoAtualizado.setEmail("joao@email.com");
        alunoAtualizado.setCpf("12345678900");
        alunoAtualizado.setDataNascimento(LocalDate.of(2000, 1, 1));

        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));
        when(alunoRepository.existsByEmail(anyString())).thenReturn(false);
        when(alunoRepository.save(any(Aluno.class))).thenReturn(aluno);

        AlunoDTO resultado = alunoService.atualizar(1L, alunoAtualizado);

        assertNotNull(resultado);
        verify(alunoRepository, times(1)).save(any(Aluno.class));
    }

    @Test
    void deveDeletarAlunoComSucesso() {
        when(alunoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(alunoRepository).deleteById(1L);

        assertDoesNotThrow(() -> alunoService.deletar(1L));
        verify(alunoRepository, times(1)).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarAlunoInexistente() {
        when(alunoRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            alunoService.deletar(1L);
        });

        verify(alunoRepository, never()).deleteById(1L);
    }

    @Test
    void deveBuscarAlunoPorCpf() {
        when(alunoRepository.findByCpf("12345678900")).thenReturn(Optional.of(aluno));

        AlunoDTO resultado = alunoService.buscarPorCpf("12345678900");

        assertNotNull(resultado);
        assertEquals("12345678900", resultado.getCpf());
        verify(alunoRepository, times(1)).findByCpf("12345678900");
    }

    @Test
    void deveBuscarAlunosPorNome() {
        when(alunoRepository.findByNomeContainingIgnoreCase("João")).thenReturn(Arrays.asList(aluno));

        List<AlunoDTO> resultado = alunoService.buscarPorNome("João");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("João Silva", resultado.get(0).getNome());
        verify(alunoRepository, times(1)).findByNomeContainingIgnoreCase("João");
    }
}
