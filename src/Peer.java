import javax.jmdns.ServiceInfo;
import java.io.*;
import java.net.Socket;

interface MessageCallback {
    void process(String msg);
}

public class Peer {
    private String name;
    private Socket socket;
    public void connect(ServiceInfo serviceInfo) {
        name = serviceInfo.getName();
        String hostAddress = serviceInfo.getHostAddresses()[0];
        int port = serviceInfo.getPort();
        try {
            socket = new Socket(hostAddress, port);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendMessage(String msg) {
        OutputStream stream;
        try {
            stream = socket.getOutputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(stream));

        try {
            writer.write(msg);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void addMessagesListener(MessageCallback callback) {
        InputStream stream;
        try {
            stream = socket.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));

        new Thread(() -> {
            try {
                String receivedMessage;
                while ((receivedMessage = reader.readLine()) != null) {
                    callback.process(receivedMessage);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public String getName() {
        return name;
    }
}
