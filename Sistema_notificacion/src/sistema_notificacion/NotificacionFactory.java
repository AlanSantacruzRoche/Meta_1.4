/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public interface NotificacionFactory {
    Notificador crearNotificador();
    Configurador crearConfigurador();
    Plantilla crearPlantilla();
}
