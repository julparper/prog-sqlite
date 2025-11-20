package es.etg.prog.instituto.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

import es.etg.prog.instituto.model.dao.InstitutoDAO;
import es.etg.prog.instituto.model.dao.InstitutoDAOFactory;
import es.etg.prog.instituto.model.dao.Modo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(OrderAnnotation.class)
public class InstitutoMariaDBDAOImpTest {

    private static InstitutoDAO dao;

    private final int EDAD_TEST = 55;
    private Alumno alumno = new Alumno("nuevo", "nuevo", EDAD_TEST);
    private Alumno alumnoActualizado = new Alumno("nuevo", "nuevo", 10);
    
    private Alumno alumnoBatch1 = new Alumno("nuevo1", "nuevo", 1);
    private Alumno alumnoBatch2 = new Alumno("nuevo2", "nuevo", 1);
    private Alumno alumnoBatch3 = new Alumno("nuevo3", "nuevo", 1);


    @BeforeAll
    public static void init() throws Exception{
        dao = InstitutoDAOFactory.obtenerDAO(Modo.MARIADB);
    }


    @Test
    @Order(10)
    public void crearTablaAlumnoTest() throws Exception{
        dao.crearTablaAlumno();

        assertTrue(true);
    }

    @Test
    @Order(99)
    public void borrarTablaAlumnoTest() throws Exception{
        dao.eliminarTablaAlumno();

        assertTrue(true);
    }



    @Test
    @Order(35)
    public void listarAlumnosTest() throws Exception{
        int noEsperado = 0;

        List<Alumno> alumnos = dao.listarAlumnos();

        assertNotEquals(noEsperado, alumnos.size());
    }

    @Test
    @Order(39)
    public void listarAlumnosEdadTest() throws Exception{
        int noEsperado = 0;

        List<Alumno> alumnos = dao.listarAlumnos( EDAD_TEST);

        assertNotEquals(noEsperado, alumnos.size());
    }


    @Test
    @Order(30)
    public void insertarTest() throws Exception{
        int esperado = 1;
        int real = 0;

        real = dao.insertar( alumno);

        assertEquals(esperado, real);
    }

    @Test
    @Order(25)
    public void insertarBatchTest() throws Exception{
        int esperado = 3;
        int real = 0;


        List<Alumno> lista = new ArrayList<>();
        lista.add(alumnoBatch1);
        lista.add(alumnoBatch2);
        lista.add(alumnoBatch3);

        real = dao.insertar( lista);

        assertEquals(esperado, real);
    }

    @Test
    @Order(40)
    public void actualizarTest() throws Exception{
        int esperado = 1;
        int real = 0;
        real = dao.actualizar( alumnoActualizado);

        assertEquals(esperado, real);
    }

    @Test
    @Order(50)
    public void borrarTest() throws Exception{
        int esperado = 1;
        int real = 0;


        real = dao.borrar( alumnoActualizado);

        assertEquals(esperado, real);
    }
}
