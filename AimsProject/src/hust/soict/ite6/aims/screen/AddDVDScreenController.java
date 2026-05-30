package hust.soict.ite6.aims.screen;

import hust.soict.ite6.aims.cart.Cart;
import hust.soict.ite6.aims.media.DigitalVideoDisc;
import hust.soict.ite6.aims.store.Store;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;

public class AddDVDScreenController {

    private Store store;
    private Cart cart;

    @FXML
    private MenuItem btnAddBook;

    @FXML
    private MenuItem btnAddCD;

    @FXML
    private Button btnAddDVD;

    @FXML
    private Button btnClear;

    @FXML
    private MenuItem btnViewCart;

    @FXML
    private MenuItem btnViewStore;

    @FXML
    private TextField txtFieldCategory;

    @FXML
    private TextField txtFieldCost;

    @FXML
    private TextField txtFieldDirector;

    @FXML
    private TextField txtFieldLength;

    @FXML
    private TextField txtFieldTitle;

    public AddDVDScreenController(Store store, Cart cart){
        super();
        this.store = store;
        this.cart = cart;
    }

    @FXML
    void btnAddBookPressed(ActionEvent event) {
        new AddBookScreen(store, cart);
    }

    @FXML
    void btnAddCDPressed(ActionEvent event) {
        new AddCDScreen(store, cart);
    }

    @FXML
    void btnAddDVDPressed(ActionEvent event) {
        String title = txtFieldTitle.getText();
        String category = txtFieldCategory.getText();
        String director = txtFieldDirector.getText();
        String lengthStr = txtFieldLength.getText();
        String costStr = txtFieldCost.getText();

        if (title.isEmpty()) {
            showAlert("Error", "Title cannot be empty!");
            return;
        }

        try {
            float cost = Float.parseFloat(costStr);
            int length = Integer.parseInt(lengthStr);
            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);

            showAlert("Success", "DVD added to store successfully!");
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Cost and Length must be numbers!");
        }
    }

    @FXML
    void btnClearPressed(ActionEvent event) {
        clearFields();
    }

    @FXML
    void btnViewCartPressed(ActionEvent event) {
        new CartScreen(cart, store);
    }

    @FXML
    void btnViewStorePressed(ActionEvent event) {
        new StoreScreen(store, cart);
    }

    private void clearFields() {
        txtFieldTitle.setText("");
        txtFieldCategory.setText("");
        txtFieldDirector.setText("");
        txtFieldLength.setText("");
        txtFieldCost.setText("");
    }

    private void showAlert(String header, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Notification");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

}
