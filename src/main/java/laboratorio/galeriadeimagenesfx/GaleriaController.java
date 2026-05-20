/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laboratorio.galeriadeimagenesfx;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;
import java.util.Random;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.geometry.Insets;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

import javafx.scene.control.Label;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class GaleriaController {

    @FXML
    private GridPane grdGaleria;

    @FXML
    private ImageView imgAgregar;

    public static ArrayList<String> listaDeImagenes
            = new ArrayList<>();

    private ArrayList<String> imagenesMostradas
            = new ArrayList<>();

    private ArrayList<Double> mbMostrados
            = new ArrayList<>();

    private ArrayList<String> categoriaMostradas
            = new ArrayList<>();

    private ArrayList<Long> bytesMostrados
            = new ArrayList<>();

    private ArrayList<String> fechaMostradas
            = new ArrayList<>();

    public static GaleriaController instancia;
    private int indice;

    @FXML
    public void initialize() {

        instancia = this;

        grdGaleria.setHgap(20);
        grdGaleria.setVgap(20);

        cargarImagenes();

        mostrar6ImagenesAleatorias();
    }

    private void cargarImagenes() {

        if (!listaDeImagenes.isEmpty()) {
            return;
        }

        try {

            File carpeta = new File(
                    "src/main/resources/laboratorio/galeriadeimagenesfx/imagenes"
            );

            File[] archivos = carpeta.listFiles();

            if (archivos != null) {

                for (File archivo : archivos) {

                    String nombre = archivo.getName();

                    if (nombre.endsWith(".jpg")
                            || nombre.endsWith(".png")
                            || nombre.endsWith(".jpeg")) {

                        String ruta
                                = "/laboratorio/galeriadeimagenesfx/imagenes/"
                                + nombre;

                        listaDeImagenes.add(ruta);
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void mostrar6ImagenesAleatorias() {

        imagenesMostradas.clear();

        mbMostrados.clear();

        categoriaMostradas.clear();

        bytesMostrados.clear();

        fechaMostradas.clear();

        grdGaleria.getChildren().clear();

        int columna = 0;

        int fila = 0;

        String[] categorias = {
            "Naturaleza",
            "Montañas",
            "Bosque",
            "Nocturno",
            "Lagos",
            "Paisaje"
        };

        int limite = Math.min(6, listaDeImagenes.size());

        for (indice = 0; indice < limite; indice++) {

            try {

                String ruta = listaDeImagenes.get(indice);

                Image imagen;

                if (ruta.startsWith("http")
                        || ruta.startsWith("https")
                        || ruta.startsWith("file:")) {

                    imagen = new Image(ruta);

                } else {

                    imagen = new Image(
                            getClass().getResourceAsStream(ruta)
                    );
                }

                ImageView imageView = new ImageView(imagen);

                imageView.setFitWidth(320);

                imageView.setFitHeight(200);

                imageView.setPreserveRatio(false);

                imageView.setPickOnBounds(true);

                imageView.setStyle(
                        "-fx-cursor: hand;"
                );

                double tamañoMB
                        = 1 + (Math.random() * 9);

                long tamañoBytes
                        = (long) (tamañoMB * 1024 * 1024);

                String categoria
                        = categorias[indice % categorias.length];

                String fecha
                        = "0" + ((indice % 9) + 1) + "/05/2026";

                imagenesMostradas.add(ruta);

                mbMostrados.add(tamañoMB);

                categoriaMostradas.add(categoria);

                bytesMostrados.add(tamañoBytes);

                fechaMostradas.add(fecha);

                int indiceSeleccionado = indice;

                imageView.setOnMouseClicked(event -> {

                    abrirVisor(indiceSeleccionado);

                });

                Label lblTitulo
                        = new Label("Título: " + (indice + 1));

                Label lblFecha
                        = new Label("Fecha: " + fecha);

                Label lblCategoria
                        = new Label("Categoría: " + categoria);

                Label lblMB
                        = new Label(
                                String.format(
                                        "Tamaño: %.2f MB",
                                        tamañoMB
                                )
                        );

                Label lblBytes
                        = new Label("Bytes: " + tamañoBytes);

                VBox tarjeta = new VBox();

                tarjeta.setSpacing(8);

                tarjeta.setPadding(new Insets(10));

                tarjeta.setPrefWidth(340);

                tarjeta.setPrefHeight(360);

                tarjeta.getStyleClass().add("tarjeta");

                tarjeta.getChildren().addAll(
                        imageView,
                        lblTitulo,
                        lblFecha,
                        lblCategoria,
                        lblMB,
                        lblBytes
                );

                grdGaleria.add(
                        tarjeta,
                        columna,
                        fila
                );

                columna++;

                if (columna == 3) {

                    columna = 0;

                    fila++;

                }

            } catch (Exception e) {

                e.printStackTrace();

            }

        }

    }

    private void abrirVisor(int indiceSeleccionado) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/laboratorio/galeriadeimagenesfx/visor.fxml"
                    )
            );

            Parent root = loader.load();

            visorController controller
                    = loader.getController();

            controller.iniciarDatos(
                    imagenesMostradas,
                    mbMostrados,
                    categoriaMostradas,
                    bytesMostrados,
                    fechaMostradas,
                    indiceSeleccionado
            );

            Stage stage = new Stage();

            stage.setTitle("Visor");

            // Fondo transparente
            stage.initStyle(StageStyle.TRANSPARENT);

            Scene scene = new Scene(root);

            // Hace transparente la escena
            scene.setFill(null);

            stage.setScene(scene);

            // Maximizar
            stage.setMaximized(true);

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    @FXML
    private void abrirVentanaAgregar() {

        try {

            FXMLLoader loader
                    = new FXMLLoader(
                            getClass().getResource(
                                    "/laboratorio/galeriadeimagenesfx/agregarImagen.fxml"
                            )
                    );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setTitle(
                    "Agregar Nueva Imagen"
            );

            stage.initModality(
                    Modality.APPLICATION_MODAL
            );

            stage.setScene(
                    new Scene(root)
            );

            stage.showAndWait();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    @FXML
    private void eliminarImagen() {

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Eliminar imagen");

        alerta.setHeaderText("¿Eliminar imagen?");

        alerta.setContentText(
                "¿Estás seguro de que deseas eliminar la imagen?\n"
                + "Esta acción no se puede deshacer."
        );

        ButtonType btnCancelar
                = new ButtonType("CANCELAR", ButtonBar.ButtonData.CANCEL_CLOSE);

        ButtonType btnEliminar
                = new ButtonType("ELIMINAR", ButtonBar.ButtonData.OK_DONE);

        alerta.getButtonTypes().setAll(
                btnCancelar,
                btnEliminar
        );

        Optional<ButtonType> resultado
                = alerta.showAndWait();

        if (resultado.isPresent()
                && resultado.get() == btnEliminar) {

            listaDeImagenes.remove(indice);

            mostrar6ImagenesAleatorias();

            System.out.println("Imagen eliminada");
        }

    }

}