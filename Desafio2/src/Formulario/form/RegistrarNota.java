package Formulario.form;

public class RegistrarNota {
        private String nombre;
        private String grado;
        private String materia;
        private double nota;

        // Constructor que recibe los cuatro campos
        public RegistrarNota(String nombre, String grado, String materia, double nota) {
            this.nombre = nombre;
            this.grado = grado;
            this.materia = materia;
            this.nota = nota;
        }

        @Override
        public String toString() {
            return "Nombre: " + nombre + " | Grado: " + grado + " | Materia: " + materia + " | Nota: " + nota;

    }
    }