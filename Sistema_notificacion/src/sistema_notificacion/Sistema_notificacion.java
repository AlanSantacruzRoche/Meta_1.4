   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class Sistema_notificacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE NOTIFICACIONES MULTIPLATAFORMA ===\n");
        
        // Prueba con Email (SendGrid + MailChimp como respaldo)
        probarEmail();
        
        // Prueba con SMS (Twilio + Nexmo como respaldo)
        probarSMS();
        
        // Prueba con Push (Firebase + OneSignal como respaldo)
        probarPush();
        
        // Prueba de manejo de fallos
        probarManejoFallos();
    }
    
    private static void probarEmail() {
        System.out.println("🔹 === PRUEBA EMAIL (SendGrid con MailChimp respaldo) ===");
        
        NotificacionFactory factoryPrincipal = new SendGridFactory();
        NotificacionFactory factoryRespaldo = new MailChimpFactory();
        
        SistemaNotificaciones sistema = new SistemaNotificaciones(factoryPrincipal, factoryRespaldo);
        sistema.inicializar();
        
        String[] configEmail = {"SG-123456", "miempresa.com"};
        sistema.configurarSistema(configEmail);
        
        System.out.println("\n--- Probando Plantilla ---");
        sistema.probarPlantilla("Su pedido ha sido enviado");
        
        System.out.println("\n--- Enviando Notificación ---");
        sistema.enviarNotificacion("cliente@email.com", "Su orden #1234 está lista");
        
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
    
    private static void probarSMS() {
        System.out.println("🔹 === PRUEBA SMS (Twilio con Nexmo respaldo) ===");
        
        NotificacionFactory factoryPrincipal = new TwilioFactory();
        NotificacionFactory factoryRespaldo = new NexmoFactory();
        
        SistemaNotificaciones sistema = new SistemaNotificaciones(factoryPrincipal, factoryRespaldo);
        sistema.inicializar();
        
        String[] configSMS = {"AC123456", "auth_token_123", "+1234567890"};
        sistema.configurarSistema(configSMS);
        
        System.out.println("\n--- Probando Plantilla ---");
        sistema.probarPlantilla("Código de verificación: 123456");
        
        System.out.println("\n--- Enviando Notificación ---");
        sistema.enviarNotificacion("+987654321", "Su código de verificación es: 789456");
        
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
    
    private static void probarPush() {
        System.out.println("🔹 === PRUEBA PUSH (Firebase con OneSignal respaldo) ===");
        
        NotificacionFactory factoryPrincipal = new FirebaseFactory();
        NotificacionFactory factoryRespaldo = new OneSignalFactory();
        
        SistemaNotificaciones sistema = new SistemaNotificaciones(factoryPrincipal, factoryRespaldo);
        sistema.inicializar();
        
        String[] configPush = {"mi-proyecto-123", "server-key-abc"};
        sistema.configurarSistema(configPush);
        
        System.out.println("\n--- Probando Plantilla ---");
        sistema.probarPlantilla("Nueva actualización disponible");
        
        System.out.println("\n--- Enviando Notificación ---");
        sistema.enviarNotificacion("device_token_xyz", "¡Tienes un nuevo mensaje!");
        
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
    
    private static void probarManejoFallos() {
        System.out.println("🔹 === PRUEBA MANEJO DE FALLOS ===");
        
        NotificacionFactory factoryPrincipal = new SendGridFactory();
        NotificacionFactory factoryRespaldo = new MailChimpFactory();
        
        SistemaNotificaciones sistema = new SistemaNotificaciones(factoryPrincipal, factoryRespaldo);
        sistema.inicializar();
        
        String[] configEmail = {"SG-123456", "miempresa.com"};
        sistema.configurarSistema(configEmail);
        
        System.out.println("\n--- Intentando envíos múltiples (algunos fallarán) ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("\n🔸 Intento #" + i);
            sistema.enviarNotificacion("test@email.com", "Mensaje de prueba #" + i);
            sistema.mostrarEstado();
        }
        
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
    
    // Método auxiliar para obtener factory (mantenido para compatibilidad)
    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "email-mailchimp":
                return new MailChimpFactory();
            case "sms-twilio":
                return new TwilioFactory();
            case "sms-nexmo":
                return new NexmoFactory();
            case "push-firebase":
                return new FirebaseFactory();
            case "push-onesignal":
                return new OneSignalFactory();
            default:
                throw new IllegalArgumentException("Combinación no soportada: " + plataforma + "-" + proveedor);
        }
    }
    
}
