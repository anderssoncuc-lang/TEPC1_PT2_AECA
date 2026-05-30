
package GUI;

// Importaciones de las clases necesarias para el manejo de base de datos, 
// la interfaz gráfica (Swing), fuentes y eventos.
import Controllers.DB_Peticiones;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase Registro que hereda de JFrame para crear la ventana de registro de usuarios.
 */
public class Registrarse extends javax.swing.JFrame {
    
    // Instancia del controlador de la base de datos para manejar las peticiones (registro).
    DB_Peticiones peticiones = new DB_Peticiones();

    /**
     * Constructor de la clase. Inicializa los componentes de la interfaz gráfica.
     */
    public Registro() {
        initComponents();
    }

    /**
     * Método encargado de inicializar, configurar y posicionar todos los 
     * componentes visuales (etiquetas, campos de texto, botones y layouts).
     */
    private void initComponents() {
        // Creación e instanciación de los componentes de la interfaz.
        label1 = new JLabel();
        textField1 = new JTextField();
        label2 = new JLabel();
        label3 = new JLabel();
        textField2 = new JTextField();
        button1 = new JButton();

        // Configuración para que la aplicación se cierre por completo al cerrar esta ventana.
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Configuración estética de la etiqueta del título (label1)
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 48));
        label1.setText("Registrarse");

        // Configuración de la etiqueta de usuario (label2)
        label2.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label2.setText("Usuario:");

        // Configuración de la etiqueta de contraseña (label3)
        label3.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label3.setText("Contraseña:");

        // Configuración del botón de registro (button1) y asignación de su evento de clic
        button1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 14));
        button1.setText("Registrarse");
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });

        // Configuración del diseño (Layout) de la ventana usando GroupLayout
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        // Definición de la distribución Horizontal de los componentes
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(label1, GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                    .addComponent(label3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(textField2, GroupLayout.PREFERRED_SIZE, 705, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(label2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(textField1, GroupLayout.PREFERRED_SIZE, 705, GroupLayout.PREFERRED_SIZE))))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(289, 289, 289)
                            .addComponent(button1, GroupLayout.PREFERRED_SIZE, 196, GroupLayout.PREFERRED_SIZE)))
                    .addGap(0, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        // Definición de la distribución Vertical de los componentes
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(label1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(label2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textField1, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(label3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textField2, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(button1, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        // Ajusta el tamaño de la ventana automáticamente al tamaño de los componentes definidos
        pack();
    }

    /**
     * Evento que se ejecuta al hacer clic en el botón "Registrarse".
     * Extrae los textos, valida que no estén vacíos y envía los datos a la base de datos.
     */
    private void button1ActionPerformed(ActionEvent evt) {
        String usuario = textField1.getText();
        String contrasena = textField2.getText();

        // Validación básica: si algún campo está vacío, interrumpe el proceso.
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            System.out.println("Campos vacíos");
            return;
        }

        // Si los campos son válidos, invoca el método del controlador para registrar al usuario.
        peticiones.RegistrarUsuario(usuario, contrasena);
    }

    /**
     * Método principal (Main) que arranca la aplicación e inicializa el hilo de la interfaz.
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Hace visible la ventana de registro
                new Registro().setVisible(true);
            }
        });
    }

    // Declaración de las variables de la interfaz gráfica (Swing)
    private JButton button1;
    private JLabel label1;
    private JLabel label2;
    private JLabel label3;
    private JTextField textField1;
    private JTextField textField2;
}

 
    
}
