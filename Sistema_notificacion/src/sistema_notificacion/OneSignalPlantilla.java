/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class OneSignalPlantilla implements Plantilla {
    private String estilo = "normal";
    
    @Override
    public String aplicarPlantilla(String mensaje) {
        switch (estilo.toLowerCase()) {
            case "urgente":
                return "⚡ IMPORTANTE: " + mensaje;
            case "promocional":
                return "💎 ESPECIAL: " + mensaje;
            default:
                return "📱 " + mensaje;
        }
    }
    
    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
