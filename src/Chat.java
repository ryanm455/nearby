import javax.swing.*;

public class Chat extends JFrame {
    private final Peer peer;
    private JPanel panel1;
    private JTextArea textArea1;
    private JList list1;
    private JButton button1;
    private JButton button2;
    private JButton sendButton;

    public Chat(Peer peer) {
        this.peer = peer;

        setTitle("Chat");
        setSize(300, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(panel1);

        initComponents();
    }

    private void initComponents() {
        peer.addMessagesListener(msg -> list1.add(new JLabel(msg)));
        sendButton.addActionListener((l) -> peer.sendMessage(textArea1.getText()));
    }
}
