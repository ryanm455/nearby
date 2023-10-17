import javax.jmdns.*;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.InetAddress;
import java.util.ArrayList;

public class UserList extends JFrame {
    private final ArrayList<Peer> peers;
    private JPanel panel1;
    private JList list1;
    private JTabbedPane tabbedPane1;

    public UserList() {
        this.peers = new ArrayList<>();

        setTitle("Users");
        setSize(300, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel1);

        initComponents();
        initMessager();
    }

    private void initComponents() {
        list1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                Peer peer = peers.get(list1.locationToIndex(e.getPoint()));

                Chat secondFrame = new Chat(peer);
                secondFrame.setVisible(true);
            }
        });
    }

    public void initMessager() {
        try (JmDNS jmdns = JmDNS.create(InetAddress.getLocalHost())) {

            // Register a service for your messenger
            ServiceInfo serviceInfo = ServiceInfo.create("_http._tcp.local.", "MyMessenger", 1234, "message=Hello World");
            jmdns.registerService(serviceInfo);

            jmdns.addServiceListener("_http._tcp.local.", new SampleListener());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("Initialised messenger!");
    }

    private void connectToPeer(ServiceInfo serviceInfo) {
        Peer peer = new Peer();

        peer.connect(serviceInfo);
        peer.addMessagesListener((msg -> System.out.println("Msg: " + msg)));
        peers.add(peer);
        list1.add(new JLabel(peer.getName()));
    }

    private class SampleListener implements ServiceListener {
        @Override
        public void serviceAdded(ServiceEvent event) {
            System.out.println("Service added: " + event.getInfo());
            connectToPeer(event.getInfo());
        }

        @Override
        public void serviceRemoved(ServiceEvent event) {
            System.out.println("Service removed: " + event.getInfo());
        }

        @Override
        public void serviceResolved(ServiceEvent event) {
            System.out.println("Service resolved: " + event.getInfo());
        }
    }
}
