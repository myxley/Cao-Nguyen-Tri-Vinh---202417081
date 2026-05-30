package hust.soict.ite6.aims.screen;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import hust.soict.ite6.aims.cart.Cart;
import hust.soict.ite6.aims.media.Media;
import hust.soict.ite6.aims.media.Playable;
import javafx.application.Platform;
import javafx.scene.control.Alert;

import javax.naming.LimitExceededException;
import javax.swing.*;

public class MediaStore extends JPanel {
    private Media media;
    private Cart cart;

    public MediaStore(Media media, Cart cart){
        this.media = media;
        this.cart = cart;

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + "$");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton btnAddToCart = new JButton("Add to cart");
        container.add(btnAddToCart);
        btnAddToCart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Platform.runLater(new Runnable() {
                    @Override
                    public void run() {
                        try{
                            cart.addMedia(media);
                        } catch (LimitExceededException e){
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("The number of medias has reached limit!");
                            alert.setHeaderText(e.getMessage());
                            alert.showAndWait();
                        }
                    }
                });
            }
        });

        if(media instanceof Playable){
            JButton playButton = new JButton("Play");
            container.add(playButton);
            playButton.addActionListener(new PlayListener());
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    }

    public class PlayListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent evt){
            try{
                ((Playable)media).play();
                JOptionPane.showMessageDialog(null, "Playing" + media.getTitle());

            } catch (PlayerException e){
                JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal DVD Length", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
