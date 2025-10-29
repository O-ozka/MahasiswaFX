import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMahasiswaFX extends Application {
    @Override
    public void start(Stage stage) {

        // Label dan TextField untuk Nama
        Label lblNama = new Label("Nama:");
        TextField tfNama = new TextField();

        // Label dan Textfile untuk NIM
        Label lblNim = new Label("Nim:");
        TextField tfNim = new TextField();

        // Label dan Textfile untuk Jurusan 
        Label lblJurusan = new Label("Jurusan:");
        TextField tfJurusan = new TextField();

        // Tombol
        Button btnTampilkan = new Button("Tampilkan Data");

        // TextArea untuk hasil ouput
        TextArea taOutput = new TextArea();
        taOutput.setEditable(false);

        btnTampilkan.setOnAction(e -> {
            String nama = tfNama.getText();
            String nim = tfNim.getText();
            String jurusan = tfJurusan.getText();

            if (nama.isEmpty() || nim.isEmpty() || jurusan.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Tidak Lengkap");
                alert.setHeaderText("Data Belum Lengkap");
                alert.setContentText("Pastikan semua kolom (Nama, NIM, Jurusan) sudah diisi!");
                alert.showAndWait();
                return; // hentikan proses
            }

            if (!nim.matches("\\d{10}")) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Format NIM Salah");
                alert.setHeaderText("NIM Tidak Valid");
                alert.setContentText("NIM harus berupa angka dan terdiri dari 10 digit!");
                alert.showAndWait();
                return;
            }

             if (!jurusan.matches("[a-zA-Z ]{3,}")) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Format Jurusan Salah");
                alert.setHeaderText("Jurusan Tidak Valid");
                alert.setContentText("Jurusan harus terdiri dari huruf dan minimal 3 karakter!");
                alert.showAndWait();
                return;
            }

            Mahasiswa m = new Mahasiswa(nama, nim, jurusan);

            String hasil = "=== Data Mahasiswa ===\n"
                        + "Nama     : " + m.getNama() + "\n"
                        + "NIM      : " + m.getNim() + "\n"
                        + "Jurusan  : " + m.getJurusan();

            taOutput.setText(hasil);
        });


        // Layout menampung komponen
        VBox layout = new VBox(10); 
        layout.getChildren().addAll(
            lblNama, tfNama,
            lblNim, tfNim,
            lblJurusan, tfJurusan,
            btnTampilkan, taOutput
        );

        // Scene dan Stage
        Scene scene = new Scene(layout, 400, 500);
        stage.setTitle("Form Mahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
