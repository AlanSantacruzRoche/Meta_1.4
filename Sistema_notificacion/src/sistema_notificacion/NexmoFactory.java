/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class NexmoFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new NexmoNotificador();
    }
    
    @Override
    public Configurador crearConfigurador() {
        return new NexmoConfigurador();
    }
    
    @Override
    public Plantilla crearPlantilla() {
        return new NexmoPlantilla();
    }
}