/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando push notification a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push notification enviada exitosamente via OneSignal");
    }
    
    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexión API...");
        return Math.random() > 0.2;
    }
}