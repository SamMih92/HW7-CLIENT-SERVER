import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {
        String serverIP = "localhost";
        int serverPort = 8089;

        try(Socket socket = new Socket(serverIP, serverPort)) {
            System.out.println("Успешное подключение");
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String greeting = in.readLine();
            System.out.println("Сервер: " + greeting);

            String name = "Semen Mikhailov";
            out.println(name);
            System.out.println("Отправили: " + name);

            String response = in.readLine();
            System.out.println("Сервер: " + response);

        } catch (IOException e) {
            System.err.println("Ошибка подключения: " + e.getMessage());
        }
    }
}
