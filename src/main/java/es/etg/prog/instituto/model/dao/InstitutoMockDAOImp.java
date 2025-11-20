package es.etg.prog.instituto.model.dao;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;

public class InstitutoMockDAOImp implements InstitutoDAO{


    @Override
    public List<Alumno> listarAlumnos() throws SQLException{
        List<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("test1", "test1", 1));
        alumnos.add(new Alumno("test2", "test2", 2));

        return alumnos;
    }

    @Override
    public int insertar(Alumno a) throws SQLException{
        return 1;
    }

    @Override
    public int actualizar( Alumno a) throws SQLException {
        return 1;
    }

    @Override
    public int borrar( Alumno a) throws SQLException {
        return 1;
    }

    @Override
    public List<Alumno> listarAlumnos(int edad) throws SQLException {
        return listarAlumnos();
    }

    @Override
    public int insertar(List<Alumno> alumnos) throws SQLException {
        return insertar( new Alumno(null, null, 0));
    }

    @Override
    public void crearTablaAlumno() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearTablaAlumno'");
    }

    @Override
    public void eliminarTablaAlumno() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarTablaAlumno'");
    }
    
}
