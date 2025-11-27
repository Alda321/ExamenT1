package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepository tareaRepository;

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private TareaService tareaService;

    // PREGUNTA 4.a
    @Test
    void listarTodos() {
        Usuario usuario = new Usuario(2L, "Carlos Medina", "carlos.medina@mail.com", "USER", true);

        Proyecto proyecto = new Proyecto(
                2L,
                "Plataforma Educativa",
                "Sistema para gestión académica",
                LocalDate.now().minusDays(5),
                LocalDate.now().plusDays(40),
                usuario,
                true
        );

        Tarea tarea = new Tarea(
                2L,
                "Configurar seguridad",
                "Implementar roles y permisos",
                "EN_PROCESO",
                "MEDIA",
                proyecto,
                true
        );

        when(tareaRepository.findAll()).thenReturn(Collections.singletonList(tarea));

        var lista = tareaService.listarTodos();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        verify(tareaRepository, times(1)).findAll();
    }

    // PREGUNTA 4.b
    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(3L, "Lucia Torres", "lucia.torres@mail.com", "ADMIN", true);

        Proyecto proyecto = new Proyecto(
                3L,
                "Sistema Contable",
                "Gestión financiera empresarial",
                LocalDate.now(),
                LocalDate.now().plusMonths(2),
                usuario,
                true
        );

        Tarea nueva = new Tarea(
                null,
                "Generar reportes",
                "Crear reportes mensuales",
                "PENDIENTE",
                "ALTA",
                proyecto,
                true
        );

        when(proyectoRepository.findById(3L)).thenReturn(Optional.of(proyecto));

        when(tareaRepository.save(any(Tarea.class))).thenAnswer(invocation -> {
            Tarea t = invocation.getArgument(0);
            t.setId(3L);
            return t;
        });

        var creada = tareaService.crear(nueva);

        assertNotNull(creada);
        assertEquals(3L, creada.getId());
        assertEquals("Generar reportes", creada.getTitulo());
    }

    // PREGUNTA 4.c
    @Test
    void crear_EstadoInvalido() {
        Tarea tarea = new Tarea(
                null,
                "Tarea incorrecta",
                "Estado inválido para prueba",
                "ESTADO_FALSO",
                "BAJA",
                null,
                true
        );

        assertThrows(RuntimeException.class, () -> tareaService.crear(tarea));
    }
}
