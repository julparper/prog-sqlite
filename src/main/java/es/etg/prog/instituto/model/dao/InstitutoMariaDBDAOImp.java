package es.etg.prog.instituto.model.dao;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import es.etg.prog.instituto.model.Alumno;

public class InstitutoMariaDBDAOImp implements InstitutoDAO {

    private Connection conn;

    private final String URL = "jdbc:mariadb://localhost:3306/%s?user=%s&password=%s";
    private final String DATABASE_NAME = "instituto";
    private final String DATABASE_USER = "root";
    private final String DATABASE_PASS = "secret";

    public InstitutoMariaDBDAOImp() throws Exception{

        conn = DriverManager.getConnection(String.format(URL, DATABASE_NAME, DATABASE_USER, DATABASE_PASS));
    }

    @Override
    public void crearTablaAlumno() throws Exception {
        final String SQL  = "CREATE TABLE alumno(  "+
                                " nombre VARCHAR(255) PRIMARY KEY,"+
                                " apellido VARCHAR(255),"+
                                " edad INT"+
                            " )";

        Statement st = conn.createStatement();
        st.execute(SQL);
        st.close();
    }

    @Override
    public void eliminarTablaAlumno() throws Exception {
        final String SQL  = "DROP TABLE alumno";

        Statement st = conn.createStatement();
        st.execute(SQL);
        st.close();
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


    
}
