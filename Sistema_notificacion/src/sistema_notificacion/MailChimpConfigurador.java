/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class MailChimpConfigurador implements Configurador {
    private String apiKey;
    private String servidor;
    
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.servidor = parametros[1];
    }
    
    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - API Key: " + apiKey + ", Servidor: " + servidor;
    }
}