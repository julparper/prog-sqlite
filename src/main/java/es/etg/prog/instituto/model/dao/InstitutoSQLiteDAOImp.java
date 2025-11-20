package es.etg.prog.instituto.model.dao;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;

public class InstitutoSQLiteDAOImp implements InstitutoDAO{

    private static final String DATABASE_NAME = "mybasedatos.db";
    private static final String JDBC_URL = "jdbc:sqlite:%s";

    private Connection conn;

    public InstitutoSQLiteDAOImp() throws Exception{
        URL resource = InstitutoSQLiteDAOImp.class.getResource(DATABASE_NAME);
        String path = new File(resource.toURI()).getAbsolutePath(); 
        String url = String.format(JDBC_URL, path);
        conn = DriverManager.getConnection(url);
    }

    @Override
    public List<Alumno> listarAlumnos() throws SQLException{
        final String query = "SELECT nombre, apellido, edad FROM alumno";

        List<Alumno> alumnos = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            int edad = rs.getInt("edad");

            Alumno a = new Alumno(nombre, apellido, edad);
            alumnos.add(a);
        }
        rs.close();
        ps.close();

        return alumnos;
    }

    @Override
    public List<Alumno> listarAlumnos( int edad) throws SQLException {
        final String query = "SELECT nombre, apellido, edad FROM alumno where edad = ?";

        List<Alumno> alumnos = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, edad);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            int e = rs.getInt("edad");

            Alumno a = new Alumno(nombre, apellido, e);
            alumnos.add(a);
        }
        rs.close();
        ps.close();

        return alumnos;
    }

    @Override
    public int insertar(Alumno a) throws SQLException{
        
        int numRegistrosActualizados = 0;
        final String sql = "INSERT INTO alumno VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, a.getNombre());
        ps.setString(2, a.getApellido());
        ps.setInt(3, a.getEdad());

        numRegistrosActualizados = ps.executeUpdate();
        ps.close();

        return numRegistrosActualizados;
    }

    @Override
    public int insertar(List<Alumno> alumnos) throws SQLException {
        final String sql = "INSERT INTO alumno VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        for(Alumno a:alumnos){
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setInt(3, a.getEdad());

            //Añade a la lista de ejecución ese insert
            ps.addBatch();
        }

        //Quito el autocommit por si falla algún insert que no haga ninguno.
        conn.setAutoCommit(false);
        ps.executeBatch();
        conn.setAutoCommit(true);
        
        ps.close();
        return alumnos.size();
    }

    @Override
    public int actualizar( Alumno a) throws SQLException {
        int numRegistrosActualizados = 0;
        final String sql = "UPDATE alumno SET edad = ? where nombre = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, a.getEdad());
        ps.setString(2, a.getNombre());

        numRegistrosActualizados = ps.executeUpdate();

        ps.close();
        return numRegistrosActualizados;
    }

    @Override
    public int borrar( Alumno a) throws SQLException {
        int numRegistrosActualizados = 0;
        final String sql = "DELETE FROM alumno where nombre = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, a.getNombre());

        numRegistrosActualizados = ps.executeUpdate();

        ps.close();
        return numRegistrosActualizados;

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
