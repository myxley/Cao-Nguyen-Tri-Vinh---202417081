package hust.soict.ite6.aims.screen;

import hust.soict.ite6.aims.cart.Cart;
import hust.soict.ite6.aims.store.Store;
import hust.soict.ite6.aims.media.Book;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class AddBookScreenController {
    private Store store;
    private Cart cart;
    private ArrayList<String> tempAuthors = new ArrayList<>();

    @FXML
    private Button btnAddAuthor;

    @FXML
    private Button btnAddBook;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnClearAllAuthors;

    @FXML
    private MenuItem btnAddCD;

    @FXML
    private MenuItem btnAddDVD;

    @FXML
    private MenuItem btnViewCart;

    @FXML
    private TextField txtFieldAuthors;

    @FXML
    private TextField txtFieldCategory;

    @FXML
    private TextField txtFieldCost;

    @FXML
    private TextField txtFieldTitle;

    @FXML
    private MenuItem btnViewStore;

    public AddBookScreenController(Store store, Cart cart){
        super();
        this.store = store;
        this.cart = cart;
    }

    @FXML
    void btnAddAuthorPressed(ActionEvent evt){
        String authorName = txtFieldAuthors.getText();

        if(authorName.isEmpty()){
            showAlert("Error", "Please enter an author name!");
            return;
        }

        tempAuthors.add(authorName);
        txtFieldAuthors.setText("");
        showAlert("Success", "Author '" + authorName + "' added! (Current authors: " + tempAuthors.size() + ")");
    }

    @FXML
    void btnClearAllAuthorsPressed(ActionEvent event) {
        tempAuthors.clear();
        txtFieldAuthors.setText("");
        showAlert("Info", "All authors have been cleared!");
    }

    @FXML
    void btnAddBookPressed(ActionEvent event) {
        String title = txtFieldTitle.getText();
        String category = txtFieldCategory.getText();
        String costStr = txtFieldCost.getText();
        ArrayList<String> authors = tempAuthors;

        if (title.isEmpty()) {
            showAlert("Error", "Title cannot be empty!");
            return;
        }

        try {
            float cost = Float.parseFloat(costStr);
            Book cd = new Book(title, category, cost, authors);
            store.addMedia(cd);

            showAlert("Success", "Book added successfully with " + tempAuthors.size() + " authors!");
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Error", "Cost must be a number!");
        }
    }

    @FXML
    void btnClearPressed(ActionEvent event) {
        clearFields();
    }

    @FXML
    void btnViewStorePressed(ActionEvent event) {
        new StoreScreen(store, cart);
    }

    @FXML
    void btnAddCDPressed(ActionEvent event) {
        new AddCDScreen(store, cart);
    }

    @FXML
    void btnAddDVDPressed(ActionEvent event) {
        new AddDVDScreen(store, cart);
    }

    @FXML
    void btnViewCartPressed(ActionEvent event) {
        new CartScreen(cart, store);
    }

    void clearFields() {
        txtFieldTitle.setText("");
        txtFieldCategory.setText("");
        txtFieldCost.setText("");
        txtFieldAuthors.setText("");
        tempAuthors.clear();
    }

    void showAlert(String header, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Notification");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
