package GUI;

// Importamos el controlador de la base de datos y los componentes de la interfaz
import Controllers.DB_Peticiones;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends javax.swing.JFrame {
    // Instancia para conectar con la base de datos
    DB_Peticiones peticiones = new DB_Peticiones();
    
    // Constructor: Lo primero que se ejecuta al crear la ventana
    public Login(){
        initComponents(); // Llama al método que dibuja la interfaz
    }
    
    // Método para inicializar y configurar todos los componentes visuales
    private void initComponents(){
        // 1. Creamos los objetos (componentes gráficos)
        label1 = new JLabel();
        textField1 = new JTextField();
        label2 = new JLabel();
        label3 = new JLabel();
        textField2 = new JPasswordField();
        button1 = new JButton();
        
        // Configura que el programa se cierre por completo al dar clic en la 'X'
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        
        // Configuración del título principal "Login"
        label1.setHorizontalAlignment(SwingConstants.CENTER); // Centra el texto
        label1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 48));
        label1.setText("Login");
        
        // Configuración de la etiqueta de "Usuario"
        label2.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label2.setText("Usuario");
        
        // Configuración de la etiqueta de "Contraseña"
        label3.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label3.setText("Contraseña");
        
        // Configuración del botón de ingreso
        button1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 14));
        button1.setText("Ingresar");
        
        // Oyente de eventos: Detecta cuando haces clic en el botón
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                button1ActionPerformed(evt); // Ejecuta la lógica de logueo
            }
        });
        
        // 2. Arquitectura del Layout (Diseño y posiciones en la ventana)
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        // Distribución Horizontal (Alineación a lo ancho)
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(label1, GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(label2)
                    .addComponent(textField1, GroupLayout.DEFAULT_SIZE, 705, Short.MAX_VALUE)
                    .addComponent(label3)
                    .addComponent(textField2))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(300, Short.MAX_VALUE)
                .addComponent(button1, GroupLayout.PREFERRED_SIZE, 196, GroupLayout.PREFERRED_SIZE)
                .addGap(294, 294, 294))
        );

        // Distribución Vertical (Alineación de arriba a abajo)
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(label1)
                .addGap(27, 27, 27)
                .addComponent(label2)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textField1, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(label3)
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textField2, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(button1, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack(); // Ajusta la ventana al tamaño de los componentes
    }

    // Lógica que se activa al presionar el botón "Ingresar"
    private void button1ActionPerformed(ActionEvent evt) {
        String usuario = textField1.getText(); // Captura el texto del usuario
        String contrasena = new String(textField2.getPassword()); // Convierte los caracteres ocultos a String
        
        // Consulta en la base de datos si las credenciales son válidas y obtiene su Rol
        Integer rol = peticiones.LoginUsuario(usuario, contrasena);
        
        if (rol != null) { // Si el usuario existe...
            if (rol == 1) {
                new Inicio_GUI().setVisible(true); // Si es Admin (Rol 1), abre la pantalla de inicio
            } else if (rol == 2) {
                // Espacio reservado para futuras vistas si el rol es de usuario común
            }
            this.dispose(); // Cierra la pantalla de Login actual
        } else {
            // Si el login falla, muestra un mensaje de alerta flotante
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    // Método Main: El motor de arranque que ejecuta la aplicación
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true); // Hace que la ventana de Login sea visible
            }
        });
    }

    // Declaración de las variables de la interfaz (Lista de materiales)
    private JButton button1;
    private JLabel label1;
    private JLabel label2;
    private JLabel label3;
    private JTextField textField1;
    private JPasswordField textField2;
}
