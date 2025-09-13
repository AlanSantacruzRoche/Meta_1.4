/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class TwilioPlantilla implements Plantilla {
    private String estilo = "normal";
    
    @Override
    public String aplicarPlantilla(String mensaje) {
        // SMS tiene limitación de caracteres, plantillas más simples
        switch (estilo.toLowerCase()) {
            case "urgente":
                return "URGENTE: " + mensaje;
            case "promocional":
                return "PROMO: " + mensaje;
            default:
                return mensaje;
        }
    }
    
    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
