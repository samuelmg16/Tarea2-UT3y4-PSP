package multicast;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class Cliente {

    public static void main(String[] args) {

        // Declaramos la direccion y el puerto del grupo multicast
        String direccion = "225.0.0.1";
        int puerto = 5000;

        // Usamos try with resources para asegurarnos de que el socket se cierra automáticamente
        try (MulticastSocket socket = new MulticastSocket(puerto)) {

            InetAddress grupo = InetAddress.getByName(direccion);

            // Nos unimos al grupo multicast
            socket.joinGroup(grupo);

            System.out.println("Receptor de alertas iniciado");
            System.out.println("Esperando alertas...");

            // Bucle infinito para recibir las alertas
            while (true) {

                byte[] datos = new byte[1024];

                // Creamos un paquete para recibir los datos
                DatagramPacket paquete = new DatagramPacket(
                        datos,
                        datos.length
                );

                // Recibimos el paquete del grupo multicast
                socket.receive(paquete);

                // Convertimos los datos recibidos a String usando UTF-8 para evitar problemas con caracteres especiales
                String mensaje = new String(
                        paquete.getData(),
                        paquete.getOffset(),
                        // Usamos getLength() para obtener la longitud correcta del mensaje
                        // De esta forma no vemos los 1024 bytes entre los que se verian caracteres vacios
                        // Tan solo vemos el mensaje que se ha enviado
                        paquete.getLength(),
                        // De nuevo usamos UTF-8 para decodificar correctamente el mensaje y evitar problemas
                        StandardCharsets.UTF_8
                );

                System.out.println("Mensaje recibido: \n" + mensaje);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
