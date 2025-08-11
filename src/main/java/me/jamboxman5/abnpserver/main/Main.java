package me.jamboxman5.abnpserver.main;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryonet.*;
import me.jamboxman5.abnpserver.packets.Login;
import me.jamboxman5.abnpserver.packets.Move;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        Server server = new Server();
        Kryo kryo = server.getKryo();

        kryo.register(Login.class);
        kryo.register(Move.class);

        server.addListener(new Listener() {
            public void received(Connection conn, Object obj) {
                if (obj instanceof Login) {
                    Login login = (Login) obj;
                    System.out.println("User connected: " + login.username);
                }
                if (obj instanceof Move) {
                    Move move = (Move) obj;
                    System.out.println("Move: " + move.x + "," + move.y + " | " + move.rotation);
                }
            }
        });

        server.bind(54555, 54777);
        server.start();
        System.out.println("SERVER STARTED!");
    }
}