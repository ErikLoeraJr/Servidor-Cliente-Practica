/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package socket2;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.net.Socket;

/**
 *
 * @author erikv
 */
public class Server{
	public static void main(String[] args) {
		try{
			//Se crea un objeto server socket que especifica
			//que se pondrá a la escucha en el puerto 6013
			ServerSocket sock = new ServerSocket(6013);

			//escuchar para detectar conexiones
			//si la condición que le sigue es verdadera entonces
			//sigue iterando
			while(true){
				//el servidor se bloquea en el método accept()
				//esperando a que un cliente solicite un conexión
				//cuando se recibe una solicitud accept() devuelve un
				//socket que el servidor puede usar para comunicarse
				//con el cliente
				Socket client = sock.accept();
			
				//el servidor crea un bjeto PrintWriter
				//que se usará para comunicarse con el cliente
				//mediante este objeto el servidor escribirá en el
				//socket mediante los métodos print o println
				//stream es una secuencia de datos.
				PrintWriter pout = new
					PrintWriter(client.getOutputStream(), true);
				
				//Escribir la fecha en el socket
				pout.println("Erik Alejandro");
	
				//cerrar el socket de conexión con el cliente y reanudar
				//la escucha para detectar conexiones
				client.close();
			}
		} catch (IOException ex) {
			Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
		}//Fin del try-catch
	}//Fin del main
}//Fin del server