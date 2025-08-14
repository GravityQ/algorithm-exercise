package nio;

import java.io.*;
import java.net.Socket;

public class SocketClient {
    public static void main(String[] args) {

        String serverName = "127.0.0.1";
        int port = Integer.parseInt("12345");
        System.out.println("连接到主机：" + serverName + " ，端口号：" + port);
        try {
            Socket client = new Socket(serverName, port);
            System.out.println("远程主机地址：" + client.getRemoteSocketAddress());
            OutputStream outputStream = client.getOutputStream();
            DataOutputStream out = new DataOutputStream(outputStream);
            out.writeUTF("Hello from" + client.getLocalSocketAddress());
            InputStream fromServer = client.getInputStream();
            DataInputStream in = new DataInputStream(fromServer);
            System.out.println("服务器响应:" + in.readUTF());
            client.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
