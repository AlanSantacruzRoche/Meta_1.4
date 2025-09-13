/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class FirebaseConfigurador implements Configurador {
    private String projectId;
    private String serverKey;
    
    @Override
    public void configurar(String[] parametros) {
        this.projectId = parametros[0];
        this.serverKey = parametros[1];
    }
    
    @Override
    public String obtenerConfiguracion() {
        return "Firebase - Project ID: " + projectId + ", Server Key: " + serverKey;
    }
}