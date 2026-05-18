import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(6000)) {
                System.out.println("ТСР сервер запущено на порту 6000");
                while (true) {
                    try (Socket clientSocket = serverSocket.accept()) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                        
                        String message = in.readLine();
                        System.out.println("Отримано по TCP: " + message);
                        
                        out.println("TCP відповідь від сервера");
                    }
                }
            } catch (IOException e) {
                System.out.println("Помилка ТСР сервера: " + e.getMessage());
            }
        }).start();

        new Thread(() -> {
            try (DatagramSocket udpSocket = new DatagramSocket(5001)) {
                System.out.println("UDP сервер запущено на порту 5001");
                byte[] receiveBuffer = new byte[1024];
                while (true) {
                    DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                    udpSocket.receive(receivePacket);
                    String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
                    System.out.println("Отримано по UDP: " + message);
                    
                    String response = "UDP відповідь від сервера";
                    byte[] sendData = response.getBytes();
                    DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, receivePacket.getAddress(), receivePacket.getPort());
                    udpSocket.send(sendPacket);
                }
            } catch (IOException e) {
                System.out.println("Помилка UDP сервера: " + e.getMessage());
            }
        }).start();
    }
}