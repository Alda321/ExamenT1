package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void listarTodos() {
        Usuario usuario = new Usuario(5L, "Carlos Ramirez", "carlos.ramirez@mail.com", "USER", true);

        when(usuarioRepository.findAll()).thenReturn(Collections.singletonList(usuario));

        var lista = usuarioService.listarTodos();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void buscarPorId_Exitoso() {
        Usuario usuario = new Usuario(5L, "Carlos Ramirez", "carlos.ramirez@mail.com", "USER", true);

        when(usuarioRepository.findById(5L)).thenReturn(Optional.of(usuario));

        var resultado = usuarioService.buscarPorId(5L);

        assertTrue(resultado.isPresent());
        assertEquals("Carlos Ramirez", resultado.get().getNombre());
    }

    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(null, "Lucia Torres", "lucia.torres@correo.pe", "SUPERVISOR", true);

        when(usuarioRepository.existsByEmail("lucia.torres@correo.pe")).thenReturn(false);

        when(usuarioRepository.save(usuario))
                .thenReturn(new Usuario(10L, "Lucia Torres", "lucia.torres@correo.pe", "SUPERVISOR", true));

        var creado = usuarioService.crear(usuario);

        assertNotNull(creado);
        assertEquals(10L, creado.getId());
        assertEquals("Lucia Torres", creado.getNombre());
    }
}
