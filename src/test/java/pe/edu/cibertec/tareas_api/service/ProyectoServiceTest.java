package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProyectoService proyectoService;

    // PREGUNTA 3.a
    @Test
    void listarTodos() {
        Usuario usuario = new Usuario(5L, "María Quispe", "maria.quispe@mail.com", "USER", true);

        Proyecto proyecto = new Proyecto(
                5L,
                "App de Inventarios",
                "Sistema para control de stock",
                LocalDate.of(2023, 9, 1),
                LocalDate.of(2024, 3, 30),
                usuario,
                true
        );

        when(proyectoRepository.findAll()).thenReturn(Collections.singletonList(proyecto));

        var lista = proyectoService.listarTodos();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        verify(proyectoRepository, times(1)).findAll();
    }

    // PREGUNTA 3.b
    @Test
    void buscarPorId_Exitoso() {
        Usuario usuario = new Usuario(6L, "José Ramirez", "jose.ramirez@mail.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                6L,
                "Plataforma Comercial",
                "Sistema de ventas online",
                LocalDate.of(2024, 2, 1),
                LocalDate.of(2024, 8, 1),
                usuario,
                true
        );

        when(proyectoRepository.findById(6L)).thenReturn(Optional.of(proyecto));

        var resultado = proyectoService.buscarPorId(6L);

        assertTrue(resultado.isPresent());
        assertEquals("Plataforma Comercial", resultado.get().getNombre());
    }

    // PREGUNTA 3.c
    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(7L, "Andrea Salazar", "andrea.salazar@mail.com", "USER", true);

        Proyecto nuevo = new Proyecto(
                null,
                "Sistema Logístico",
                "Gestión de envíos y transportes",
                LocalDate.of(2024, 4, 1),
                LocalDate.of(2024, 12, 1),
                usuario,
                true
        );

        when(usuarioRepository.findById(7L)).thenReturn(Optional.of(usuario));

        when(proyectoRepository.save(any(Proyecto.class))).thenAnswer(i -> {
            Proyecto p = i.getArgument(0);
            p.setId(7L);
            return p;
        });

        var creado = proyectoService.crear(nuevo);

        assertNotNull(creado);
        assertEquals(7L, creado.getId());
        assertEquals("Sistema Logístico", creado.getNombre());
    }

    // PREGUNTA 3.d
    @Test
    void crear_FechaInvalida() {
        Usuario usuario = new Usuario(8L, "Pedro Castillo", "pedro.castillo@mail.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                null,
                "Proyecto Fallido",
                "Fechas incorrectas",
                LocalDate.of(2024, 11, 20),
                LocalDate.of(2024, 3, 10), // fechaFin menor a fechaInicio
                usuario,
                true
        );

        assertThrows(RuntimeException.class, () -> proyectoService.crear(proyecto));
    }
}
