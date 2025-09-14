package Formulario.form;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;


public class IngresoEstudiantes {
    private JPanel panel;       // este es el panel raíz de tu GUI form
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JButton btnRegistrar;
    private JButton btnRegistrarNota;
    private JTextField txtNombreEstudiante;
    private JTextField txtGrado;
    private JTextField txtMateria;
    private JTextField txtNota;
    private JButton btnMostrar;
    private JComboBox<RegistrarNota> comboEstudiantes; //

    private java.util.List<RegistrarNota> listaNotas = new ArrayList<>();



    public IngresoEstudiantes() {
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String edadStr = txtEdad.getText().trim();
                String direccion = txtDireccion.getText();
                String telefono = txtTelefono.getText();

                if (nombre.isEmpty() || !nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
                    JOptionPane.showMessageDialog(panel,
                            "El nombre es obligatorio y solo puede contener letras y espacios ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Edad numero entero positivo, entre 5 y 30
                int edad;
                try {
                    edad = Integer.parseInt(edadStr);
                    if (edad < 5 || edad > 30) {
                        JOptionPane.showMessageDialog(panel,
                                "La edad debe estar entre 5 y 30 años ❌",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel,
                            "La edad debe ser un número válido ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                //  Direccion obligatoria mínimo 10 caracteres
                if (direccion.isEmpty() || direccion.length() < 10) {
                    JOptionPane.showMessageDialog(panel,
                            "La dirección es obligatoria y debe tener al menos 10 caracteres ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(panel,
                        "Estudiante registrado:\n" +
                                "Nombre: " + nombre +
                                "\nEdad: " + edadStr +
                                "\nDirección: " + direccion +
                                "\nTeléfono: " + telefono);
            }
        });

        btnRegistrarNota.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                String grado = txtGrado.getText().trim();
                String materia = txtMateria.getText().trim();
                String notaStr = txtNota.getText().trim();
                double notaFinal;

                JOptionPane.showMessageDialog(panel, "Nota registrada: \n" + " nombre: " + nombre + "\n grado: " + grado + "\n materia: " + materia + "\n nota: " + notaStr);

                if (nombre.isEmpty() || !nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
                    JOptionPane.showMessageDialog(panel,
                            "El nombre es obligatorio y solo puede contener letras y espacios ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    notaFinal = Double.parseDouble(notaStr);

                    if (notaFinal < 0 || notaFinal > 10) {
                        JOptionPane.showMessageDialog(panel,
                                "La nota final debe estar en el rango de 0 a 10 ❌",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel,
                            "La nota final es obligatoria y debe ser un número válido ❌",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }



                JOptionPane.showMessageDialog(panel, "Estudiante registrado con éxito ✅", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                // Crear registro y agregar a lista y combo
                RegistrarNota registro = new RegistrarNota(nombre, grado, materia, notaFinal);
                comboEstudiantes.addItem(registro); //
                listaNotas.add(registro);

                // Limpiar campos
                txtNombre.setText("");
                txtGrado.setText("");
                txtMateria.setText("");
                txtNota.setText("");






            }
        });
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


                    }
                });
            }


            public static void main(String[] args) {
            }

            public JPanel getPanel() {
                return panel;
            }

        }


