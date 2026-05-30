package hust.soict.ite6.aims.screen;

import hust.soict.ite6.aims.cart.Cart;
import hust.soict.ite6.aims.store.Store;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javax.swing.*;
import java.io.IOException;

public class AddCDScreen extends JFrame {
    private Store store;
    private Cart cart;

    public AddCDScreen(Store store, Cart cart){
        super();

        this.store = store;
        this.cart = cart;

        JFXPanel fxPanel = new JFXPanel();
        this.add(fxPanel);

        this.setTitle("Add CD");
        this.setSize(800, 600);
        this.setVisible(true);
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                try{
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("hust/soict/ite6/aims/screen/addCD.fxml"));
                    AddCDScreenController controller = new AddCDScreenController(store, cart);
                    loader.setController(controller);
                    Parent root = loader.load();
                    fxPanel.setScene(new Scene(root));
                }catch (IOException e){
                    e.printStackTrace();
                }
            }
        });
    }
}
