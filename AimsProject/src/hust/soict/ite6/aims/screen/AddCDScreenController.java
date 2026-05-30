package hust.soict.ite6.aims.screen;

import hust.soict.ite6.aims.cart.Cart;
import hust.soict.ite6.aims.media.CompactDisc;
import hust.soict.ite6.aims.media.Track;
import hust.soict.ite6.aims.store.Store;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

import java.util.ArrayList;

public class AddCDScreenController {
    private Store store;
    private Cart cart;
    private ArrayList<Track> tempTracks = new ArrayList<>();

    @FXML
    private MenuItem btnAddBook;

    @FXML
    private Button btnAddCD;

    @FXML
    private MenuItem btnAddDVD;

    @FXML
    private Button btnAddTrack;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnClearAllTracks;

    @FXML
    private MenuItem btnViewCart;

    @FXML
    private MenuItem btnViewStore;

    @FXML
    private TextField txtFieldArtist;

    @FXML
    private TextField txtFieldCategory;

    @FXML
    private TextField txtFieldCost;

    @FXML
    private TextField txtFieldDirector;

    @FXML
    private TextField txtFieldTitle;

    @FXML
    private TextField txtFieldTracks;

    public AddCDScreenController(Store store, Cart cart){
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
        String title = txtFieldTitle.getText();
        String category = txtFieldCategory.getText();
        String director = txtFieldDirector.getText();
        String costStr = txtFieldCost.getText();
        String artist = txtFieldArtist.getText();
        ArrayList<Track> tracks = tempTracks;

        if (title.isEmpty()) {
            showAlert("Error", "Title cannot be empty!");
            return;
        }

        try {
            float cost = Float.parseFloat(costStr);
            CompactDisc cd = new CompactDisc(title, category, cost, director, artist, tracks);
            store.addMedia(cd);

            showAlert("Success", "Compact Disc added successfully with " + tempTracks.size() + " tracks!");
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Error", "Cost must be a number!");
        }
    }

    @FXML
    void btnAddDVDPressed(ActionEvent event) {
        new AddDVDScreen(store, cart);
    }

    @FXML
    void btnAddTrackPressed(ActionEvent event) {
        String trackTitle = txtFieldTracks.getText();

        if(trackTitle.isEmpty()){
            showAlert("Error", "Please enter a track title!");
            return;
        }

        TextInputDialog dialog = new TextInputDialog("0");
        dialog.setTitle("Track Length");
        dialog.setHeaderText("Enter length for track: " + trackTitle);
        dialog.setContentText("Length (seconds):");

        dialog.showAndWait().ifPresent(lengthStr -> {
            try {
                int length = Integer.parseInt(lengthStr);

                Track track = new Track(trackTitle, length);
                tempTracks.add(track);

                txtFieldTracks.setText("");
                showAlert("Success", "Track '" + trackTitle + "' added! (Current tracks: " + tempTracks.size() + ")");

            } catch (NumberFormatException e) {
                showAlert("Error", "Invalid length entered!");
            }
        });
    }

    @FXML
    void btnClearAllTracksPressed(ActionEvent event) {
        tempTracks.clear();
        txtFieldTracks.setText("");
        showAlert("Info", "All tracks have been cleared!");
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

    void clearFields() {
        txtFieldTitle.setText("");
        txtFieldCategory.setText("");
        txtFieldDirector.setText("");
        txtFieldCost.setText("");
        txtFieldArtist.setText("");
        txtFieldTracks.setText("");
        tempTracks.clear();

    }

    void showAlert(String header, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Notification");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
