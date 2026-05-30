package Controllers;

import DAO.RequestDAO;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.*;

/**
 * Controlador que gestiona las peticiones de la base de datos 
 * relacionadas con el inventario de productos y el acceso de usuarios.
 */
public class DB_Peticiones implements RequestDAO {
    
    // Conexión global a la base de datos
    Conexion conexion = new Conexion();
    Connection connection = conexion.Conexion();
    
    /**
     * Inserta un nuevo producto en la tabla 'productos'.
     */
    @Override
    public void NewProducto(String nombre, String descripcion, int cantidad) {
        try {
            String sql = "INSERT INTO productos (Nombre_Producto, Descripcion_Producto, Cantidad) VALUES (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            
            ps.executeUpdate();
            System.out.println("El producto se ha añadido correctamente al inventario");
            
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en el controlador " + e.getMessage());
        }
    }

    /**
     * Llena un JTable de la interfaz gráfica con todos los productos registrados.
     * Configura el ordenamiento y las columnas correspondientes.
     */
    @Override 
    public void ShowProducto(JTable table) {
        DefaultTableModel model = new DefaultTableModel();
        
        // Permite ordenar la tabla haciendo clic en las cabeceras de columna
        TableRowSorter<TableModel> orderTable = new TableRowSorter<TableModel>(model);
        table.setRowSorter(orderTable);
        
        String sql = "SELECT * FROM productos";
        
        // Estructura de las columnas de la tabla en la UI
        model.addColumn("ID");
        model.addColumn("Productos");
        model.addColumn("Descripcion");
        model.addColumn("Cantidad");
        table.setModel(model);
        
        String[] data = new String[4];
        Statement st;
        try {
            st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            // Recorre los resultados de la BD y los agrega fila por fila al modelo
            while (rs.next()) {
                data[0] = rs.getString(1);
                data[1] = rs.getString(2);
                data[2] = rs.getString(3);
                data[3] = rs.getString(4);
                model.addRow(data);           
            }
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en el controlador " + e.getLocalizedMessage()); 
        }
    }

    /**
     * Actualiza los datos de un producto existente utilizando su ID.
     */
    @Override
    public void UpdateProducto(String nombre, String descripcion, int cantidad, int id) {
        try {
            String sql = "UPDATE productos set Nombre_Producto= ?, Descripcion_Producto = ?, Cantidad = ? WHERE idproductos = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setInt(4, id);
            
            ps.executeUpdate();
            System.out.println("Actualizacion realizada");
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en el controlador " + e.getMessage());
        }
    }
    
    /**
     * Elimina de forma permanente un producto mediante su ID.
     */
    @Override
    public void DeleteProducto(int id) {
        try {
            String sql = "DELETE FROM productos WHERE ID_Productos = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            
            ps.executeUpdate();
            System.out.println("Elimincaion Ejecutada");
           
        } catch (SQLException e) {
            System.out.println("Ha ocurrido un error en el controlador " + e.getMessage());
        }
    }
    
    /**
     * Valida las credenciales de un usuario.
     * @return El ID del rol del usuario si las credenciales son correctas; null si no coincide.
     */
    public Integer LoginUsuario(String usuario, String contrasena) {
        Integer rol = null;

        try {
            String sql = "SELECT ID_Rol FROM usuarios WHERE Nombre =? AND Contrasena =? ";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            // Si el usuario existe, extraemos su rol asignado
            if (rs.next()) {
                rol = rs.getInt("ID_Rol");       
            } 
        } catch (SQLException e) {
            System.out.println("Error en Login: " + e.getMessage());
        }
        
        return rol; 
    }
}
