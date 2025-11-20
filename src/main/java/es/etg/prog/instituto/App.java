package es.etg.prog.instituto;

import java.util.List;

import es.etg.prog.instituto.model.Alumno;
import es.etg.prog.instituto.model.dao.InstitutoDAO;
import es.etg.prog.instituto.model.dao.InstitutoDAOFactory;
import es.etg.prog.instituto.model.dao.Modo;

/**
 * JavaFX App
 */
public class App {

    public static final String MSG_LISTA = "Se han encontrado %s alumnos";
    public static void main(String[] args) throws Exception {

        //Ejecutar mejor desde las pruebas
        // Este ejemplo es para sqlite

        InstitutoDAO dao = InstitutoDAOFactory.obtenerDAO(Modo.SQLITE);

        // La linea anterior se puede sustituir por:
        // InstitutoDAO dao = new InstitutoSQLiteDAOImp()
        
        //READ
        List<Alumno> lista = dao.listarAlumnos();

        System.out.println(String.format(MSG_LISTA, lista.size()));

        

    }

}