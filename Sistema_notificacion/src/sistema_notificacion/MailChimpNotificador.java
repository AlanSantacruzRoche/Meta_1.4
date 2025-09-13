/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class MailChimpNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[MailChimp] Enviando email a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Email enviado exitosamente via MailChimp");
    }
    
    @Override
    public boolean verificarConexion() {
        System.out.println("[MailChimp] Verificando conexión API...");
        return Math.random() > 0.2;
    }
}