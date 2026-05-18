import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "127.0.0.1";

        try (Socket tcpSocket = new Socket(serverAddress, 6000)) {
            PrintWriter out = new PrintWriter(tcpSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(tcpSocket.getInputStream()));
            
            out.println("Привіт від клієнта по TCP!");
            String response = in.readLine();
            System.out.println("Відповідь: " + response);
        } catch (IOException e) {
            System.out.println("Помилка ТСР клієнта: " + e.getMessage());
        }

        try (DatagramSocket udpSocket = new DatagramSocket()) {
            String message = "Привіт від клієнта по UDP!";
            byte[] sendData = message.getBytes();
            InetAddress address = InetAddress.getByName(serverAddress);
            
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, address, 5001);
            udpSocket.send(sendPacket);

            byte[] receiveBuffer = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            udpSocket.receive(receivePacket);
            String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Відповідь: " + response);
        } catch (IOException e) {
            System.out.println("Помилка UDP клієнта: " + e.getMessage());
        }
    }
}