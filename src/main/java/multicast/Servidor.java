package multicast;

import java.net.*;
import java.nio.charset.StandardCharsets;

public class Servidor {

    public static void main(String[] args) {
        // Declaramos la direccion y el puerto del grupo multicast
        String direccion = "225.0.0.1";
        int puerto = 5000;

        // Usamos try with resources para asegurarnos de que el socket se cierra automáticamente
        try (MulticastSocket socket = new MulticastSocket()) {

            InetAddress grupo = InetAddress.getByName(direccion);

            while (true) {

                String mensaje = "Alerta: Aviso interno de la red local";

                // Usamos UTF-8 para codificar el mensaje en bytes y evitar problemas con caracteres especiales
                byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);

                DatagramPacket paquete = new DatagramPacket(
                        datos,
                        datos.length,
                        grupo,
                        puerto
                );

                // Enviamos el paquete al grupo multicast
                socket.send(paquete);

                System.out.println("Mensaje enviado: \n" + mensaje);

                Thread.sleep(5000);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
