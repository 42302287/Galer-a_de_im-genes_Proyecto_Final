/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.galeriadeimagenesfx;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AgregarController {

    @FXML
    private TextField txtRuta;

    @FXML
    private TextField txtTitulo;

    // Control de estado para edición
    private int indiceAEditar = -1;
    private boolean esModificacion = false;

    /**
     * Este método lo llama GaleriaController cuando presionas el lápiz verde.
     * Rellena los campos con los datos actuales para poder modificarlos.
     */
    public void prepararParaModificar(String ruta, String titulo, int indice) {
        this.indiceAEditar = indice;
        this.esModificacion = true;

        if (txtRuta != null) {
            txtRuta.setText(ruta);
        }
        if (txtTitulo != null) {
            txtTitulo.setText(titulo);
        }
    }

    @FXML
    private void agregar() {
        String ruta = txtRuta.getText().trim();
        String titulo = txtTitulo.getText().trim();

        if (ruta.isEmpty()) {
            System.out.println("Ruta vacía");
            return;
        }
        if (titulo.isEmpty()) {
            titulo = "Sin título";
        }

        // Normalizar ruta si es externa
        if ((ruta.endsWith(".jpg") || ruta.endsWith(".png") || ruta.endsWith(".jpeg"))
                && !ruta.startsWith("http")
                && !ruta.startsWith("https")
                && !ruta.startsWith("file:")
                && !ruta.startsWith("/")) {

            ruta = "file:/" + ruta.replace("\\", "/");
        }

        // REVISAR SI ESTAMOS MODIFICANDO O AGREGANDO
        if (esModificacion) {
            // Validamos que el índice siga siendo correcto
            if (indiceAEditar >= 0 && indiceAEditar < GaleriaController.listaDeImagenes.size()) {
                // Guardamos de forma sincronizada los dos valores modificados
                GaleriaController.listaDeImagenes.set(indiceAEditar, ruta);
                GaleriaController.listaDeTitulos.set(indiceAEditar, titulo); // <-- ACTUALIZA EL NOMBRE REAL
                System.out.println("Se modificó: " + titulo + " -> " + ruta);
            }
        } else {
            // Lógica para Agregar una nueva imagen desde cero
            GaleriaController.listaDeImagenes.add(0, ruta);
            GaleriaController.listaDeTitulos.add(0, titulo); // <-- Agrega su título al inicio

            // Limitar a 20 imágenes
            if (GaleriaController.listaDeImagenes.size() > 20) {
                GaleriaController.listaDeImagenes.remove(GaleriaController.listaDeImagenes.size() - 1);
                GaleriaController.listaDeTitulos.remove(GaleriaController.listaDeTitulos.size() - 1);
            }
        }

        // Refrescar la galería principal de forma inmediata
        if (GaleriaController.instancia != null) {
            GaleriaController.instancia.mostrar6ImagenesAleatorias();
        }

        cerrar();
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) txtRuta.getScene().getWindow();
        stage.close();
    }
}
