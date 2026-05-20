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

    @FXML
    private void agregar() {

        String ruta = txtRuta.getText().trim();
        String titulo = txtTitulo.getText().trim();

        if (ruta.isEmpty()) {
            System.out.println("Ruta vacia");
            return;
        }

        // Normalizar ruta si es local
        if ((ruta.endsWith(".jpg") || ruta.endsWith(".png") || ruta.endsWith(".jpeg"))
                && !ruta.startsWith("http")
                && !ruta.startsWith("https")
                && !ruta.startsWith("file:")) {

            ruta = "file:/" + ruta.replace("\\", "/");
        }

        // Agregar a la lista del visor
        GaleriaController.listaDeImagenes.add(0, ruta);
        if (GaleriaController.instancia != null) {

            GaleriaController.instancia
                    .mostrar6ImagenesAleatorias();

        }

        // Limitar a 20 imágenes
        if (GaleriaController.listaDeImagenes.size() > 20) {
            GaleriaController.listaDeImagenes
                    .remove(GaleriaController.listaDeImagenes.size() - 1);
        }

        System.out.println("Se agrego: " + titulo + " -> " + ruta);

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
