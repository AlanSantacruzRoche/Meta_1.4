/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class SendGridFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new SendGridNotificador();
    }
    
    @Override
    public Configurador crearConfigurador() {
        return new SendGridConfigurador();
    }
    
    @Override
    public Plantilla crearPlantilla() {
        return new SendGridPlantilla();
    }
}
