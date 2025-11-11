package Controller;

import Model.PemainBola;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author AERO
 */
public class PemainBolaController implements Initializable {

    // Perbarui penamaan FXML agar lebih jelas (dari txtNim/colNim ke txtId/colId)
    @FXML
    private TextField txtId; // Menggantikan txtNim
    @FXML
    private TextField txtNamaLengkap; // Menggantikan txtNama
    
    // Field baru untuk data Pemain Bola
    @FXML
    private TextField txtNegara;
    @FXML
    private TextField txtClub;

    @FXML
    private TableView<PemainBola> tvPemainBola; // Mengganti tvMahasiswa
    
    // Perbarui penamaan kolom
    @FXML
    private TableColumn<PemainBola, String> colId; // Menggantikan colNim
    @FXML
    private TableColumn<PemainBola, String> colNamaLengkap; // Menggantikan colNama
    
    // Kolom baru
    @FXML
    private TableColumn<PemainBola, String> colNegara;
    @FXML
    private TableColumn<PemainBola, String> colClub;

    private ObservableList<PemainBola> dataPemainBola; // Menggantikan dataMahasiswa
    // ...
    // ...
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dataPemainBola = FXCollections.observableArrayList();
        
        // --- Data Dummy Baru ---
        dataPemainBola.add(new PemainBola("10", "Lionel Messi", "Argentina", "Inter Miami"));
        dataPemainBola.add(new PemainBola("7", "Cristiano Ronaldo", "Portugal", "Al Nassr"));
        
        // Setup TableView Columns (Mencocokkan nama Property di Model)
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNamaLengkap.setCellValueFactory(new PropertyValueFactory<>("namaLengkap"));
        colNegara.setCellValueFactory(new PropertyValueFactory<>("asalNegara")); // Properti baru
        colClub.setCellValueFactory(new PropertyValueFactory<>("asalClub")); // Properti baru
    
        //Bind data ke TableView
        tvPemainBola.setItems(dataPemainBola);
        
        //Tambahkan Listener untuk menampilkan detail saat baris dipilih
        tvPemainBola.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> showPemainBolaDetails(newValue)); // Ganti nama method
    }

   /**
     * Listener: Menampilkan data PemainBola yang dipilih ke kolom input.
     */
    private void showPemainBolaDetails(PemainBola pemain) {
        if (pemain != null) {
            txtId.setText(pemain.getId());
            txtNamaLengkap.setText(pemain.getNamaLengkap());
            txtNegara.setText(pemain.getAsalNegara()); // Properti baru
            txtClub.setText(pemain.getAsalClub()); // Properti baru
        } else {
            txtId.setText("");
            txtNamaLengkap.setText("");
            txtNegara.setText("");
            txtClub.setText("");
        }
    }
    
@FXML
    private void handleAddPemainBola(ActionEvent event) { // Ganti nama method
        String id = txtId.getText();
        String namaLengkap = txtNamaLengkap.getText();
        String negara = txtNegara.getText(); // Input baru
        String club = txtClub.getText(); // Input baru

        if (id.isEmpty() || namaLengkap.isEmpty() || negara.isEmpty() || club.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Semua kolom data pemain bola harus diisi.");
            return;
        }

        // Gunakan konstruktor baru dengan 4 argumen
        PemainBola baru = new PemainBola(id, namaLengkap, negara, club);
        dataPemainBola.add(baru);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Pemain Bola berhasil ditambahkan.");
    }

    @FXML
    private void handleEditPemainBola(ActionEvent event) { // Ganti nama method
        PemainBola selectedPemain = tvPemainBola.getSelectionModel().getSelectedItem(); // Ganti nama TableView

        if (selectedPemain != null) {
            // Update object model menggunakan setter untuk semua 4 properti
            selectedPemain.setId(txtId.getText()); 
            selectedPemain.setNamaLengkap(txtNamaLengkap.getText()); 
            selectedPemain.setAsalNegara(txtNegara.getText());
            selectedPemain.setAsalClub(txtClub.getText());

            tvPemainBola.refresh();
            
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Pemain Bola berhasil diubah.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih Pemain Bola yang ingin diubah.");
        }
    }

    @FXML
    private void handleDeletePemainBola(ActionEvent event) { // Ganti nama method
        PemainBola selectedPemain = tvPemainBola.getSelectionModel().getSelectedItem();

        if (selectedPemain != null) {
            dataPemainBola.remove(selectedPemain);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Pemain Bola berhasil dihapus.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih Pemain Bola yang ingin dihapus.");
        }
    }
    
    // ... Metode Utilitas (clearFields & showAlert)

    private void showAlert(Alert.AlertType alertType, String input_Error, String semua_kolom_data_pemain_bola_harus_diisi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void clearFields() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
