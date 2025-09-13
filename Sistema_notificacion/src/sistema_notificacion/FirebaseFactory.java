/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class FirebaseFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new FirebaseNotificador();
    }
    
    @Override
    public Configurador crearConfigurador() {
        return new FirebaseConfigurador();
    }
    
    @Override
    public Plantilla crearPlantilla() {
        return new FirebasePlantilla();
    }
}
