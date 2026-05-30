package hust.soict.ite6.aims.screen;

import hust.soict.ite6.aims.cart.*;
import hust.soict.ite6.aims.media.*;
import hust.soict.ite6.aims.media.Playable;
import hust.soict.ite6.aims.store.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StoreScreen extends JFrame {
    private Store store;
    private Cart cart;

    public StoreScreen(Store store, Cart cart){
        this.store = store;
        this.cart = cart;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setVisible(true);
        setTitle("Store");
        setSize(1024, 768);
}

    public class MediaStore extends JPanel{
        private Media media;
        public MediaStore(Media media){

            this.media = media;
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

            JLabel title = new JLabel(media.getTitle());
            title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
            title.setAlignmentX(CENTER_ALIGNMENT);

            JLabel cost = new JLabel("" + media.getCost() + " $");
            cost.setAlignmentX(CENTER_ALIGNMENT);

            JPanel container = new JPanel();
            container.setLayout(new FlowLayout(FlowLayout.CENTER));

            container.add(new JButton("Add to cart"));
            if(media instanceof Playable){
                container.add(new JButton("Play"));
            }

            this.add(Box.createVerticalGlue());
            this.add(title);
            this.add(cost);
            this.add(Box.createVerticalGlue());
            this.add(container);

            this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }
    }

    JPanel createNorth(){
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    JMenuBar createMenuBar(){

        JMenu menu = new JMenu("Options");

        JMenu smUpdateStore = new JMenu("Update Store");
        JMenuItem itemAddBook = new JMenuItem("Add Book");
        JMenuItem itemAddDVD = new JMenuItem("Add DVD");
        JMenuItem itemAddCD = new JMenuItem("Add CD");

        menu.add(new JMenuItem("View store"));
        JMenuItem cart = new JMenuItem("View cart");
        cart.addActionListener(new ViewCartListener());
        menu.add(cart);

        itemAddBook.addActionListener(new AddBookListener());
        itemAddDVD.addActionListener(new AddDVDListener());
        itemAddCD.addActionListener(new AddCDListener());

        smUpdateStore.add(itemAddBook);
        smUpdateStore.add(itemAddDVD);
        smUpdateStore.add(itemAddCD);
        menu.add(smUpdateStore);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);

        return menuBar;
    }

    JPanel createHeader(){

        JPanel header  = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        JButton cart = new JButton("View cart");
        cart.addActionListener(new ViewCartListener());

        cart.setPreferredSize(new Dimension(100, 50));
        cart.setMaximumSize(new Dimension(100, 50));

        header.add(Box.createRigidArea(new Dimension(10,10)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(cart);
        header.add(Box.createRigidArea(new Dimension(10, 10)));

        return header;
    }

    JPanel createCenter(){

        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3,3,2,2));

        ArrayList<Media> mediaInStore = store.getItemsInStore();
        for(int i = 0; i < 9; i++){
            MediaStore cell = new MediaStore(mediaInStore.get(i));
            center.add(cell);
        }

        return center;
    }

    public class ViewCartListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent evt) {
            new CartScreen(cart, store);
        }
    }

    public class AddBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new AddBookScreen(store, cart);
            dispose();
        }
    }

    public class AddDVDListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new AddDVDScreen(store, cart);
            dispose();
        }
    }

    public class AddCDListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            new AddCDScreen(store, cart);
            dispose();
        }
    }
}