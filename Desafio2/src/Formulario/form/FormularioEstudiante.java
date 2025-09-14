package Formulario.form;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class FormularioEstudiante {
    private JPanel panel;
    private JButton btnRegistrar;
    private JButton btnLogin;
    private JTextField txtUsuario;
    private JTextField txtNombreUsuario;
    private JPasswordField txtContraseña; // mejor que JTextField
    private JTextField txtNuevaContraseña;
    private JLabel lblContraseña;

    public FormularioEstudiante() {
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String usuario = txtUsuario.getText();
                String password = String.valueOf(txtContraseña.getPassword());

                if (usuario.equals("admin") && password.equals("1234")) {
                    JOptionPane.showMessageDialog(panel, "Acceso exitoso ✅");

                    JFrame frame = new JFrame("Ingreso de Estudiantes");
                    frame.setContentPane(new IngresoEstudiantes().getPanel());
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.pack();
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                    SwingUtilities.getWindowAncestor(panel).dispose();


                } else {
                    JOptionPane.showMessageDialog(panel, "Usuario o contraseña incorrectos ❌");
                }
            }
        });
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre =  txtNombreUsuario.getText();
                String password = txtNuevaContraseña.getText();

                if (nombre.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(panel,
                            "Usuario y contraseña no pueden estar vacíos ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (password.length() < 8) {
                    JOptionPane.showMessageDialog(panel,
                            "La contraseña debe tener al menos 8 caracteres ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Si pasa validaciones
                JOptionPane.showMessageDialog(panel,
                        "Usuario registrado exitosamente ✅\nUsuario: " + nombre,
                        "Registro exitoso",
                        JOptionPane.INFORMATION_MESSAGE);
                JFrame frame = new JFrame("Ingreso de Estudiantes");
                frame.setContentPane(new IngresoEstudiantes().getPanel()); //
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                SwingUtilities.getWindowAncestor(panel).dispose();

            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Login");
        frame.setContentPane(new FormularioEstudiante().getPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}








