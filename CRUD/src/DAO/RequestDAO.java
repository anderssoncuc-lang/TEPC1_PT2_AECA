package DAO;
import javax.swing.JTable;
public interface RequestDAO {
    void NewProducto (String nombre, String descripcion, int cantidad);
    void ShowProducto (JTable table) ;
    void UpdateProducto (String nombre, String descripcion, int cantidad, int id);
    void DeleteProducto (int id);
}
