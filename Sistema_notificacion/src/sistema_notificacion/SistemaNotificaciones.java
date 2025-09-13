/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_notificacion;

/**
 *
 * @author Asus TUF
 */
public class SistemaNotificaciones {
    private NotificacionFactory factoryPrincipal;
    private NotificacionFactory factoryRespaldo;
    private Notificador notificador;
    private Configurador configurador;
    private Plantilla plantilla;
    private boolean usandoRespaldo = false;
    
    public SistemaNotificaciones(NotificacionFactory factoryPrincipal, NotificacionFactory factoryRespaldo) {
        this.factoryPrincipal = factoryPrincipal;
        this.factoryRespaldo = factoryRespaldo;
    }
    
    public void inicializar() {
        this.notificador = factoryPrincipal.crearNotificador();
        this.configurador = factoryPrincipal.crearConfigurador();
        this.plantilla = factoryPrincipal.crearPlantilla();
    }
    
    public void configurarSistema(String[] parametros) {
        configurador.configurar(parametros);
        System.out.println("Configuración: " + configurador.obtenerConfiguracion());
    }
    
    public void enviarNotificacion(String destinatario, String mensaje) {
        enviarNotificacionConRespaldo(destinatario, mensaje, false);
    }
    
    private void enviarNotificacionConRespaldo(String destinatario, String mensaje, boolean yaIntentoRespaldo) {
        if (notificador.verificarConexion()) {
            String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeFormateado);
            
            // Si estábamos usando respaldo y ahora funciona el principal, volvemos
            if (usandoRespaldo && !yaIntentoRespaldo) {
                System.out.println("✅ Proveedor principal restaurado, volviendo al servicio principal");
                cambiarAFactoryPrincipal();
            }
        } else {
            if (!yaIntentoRespaldo && factoryRespaldo != null) {
                System.out.println("❌ Error: Proveedor principal no disponible, cambiando a respaldo...");
                cambiarAFactoryRespaldo();
                enviarNotificacionConRespaldo(destinatario, mensaje, true);
            } else {
                System.out.println("❌ Error: Ningún proveedor disponible para enviar la notificación");
            }
        }
    }
    
    private void cambiarAFactoryRespaldo() {
        this.notificador = factoryRespaldo.crearNotificador();
        this.plantilla = factoryRespaldo.crearPlantilla();
        this.usandoRespaldo = true;
        System.out.println("🔄 Cambiado a proveedor de respaldo");
    }
    
    private void cambiarAFactoryPrincipal() {
        this.notificador = factoryPrincipal.crearNotificador();
        this.plantilla = factoryPrincipal.crearPlantilla();
        this.usandoRespaldo = false;
    }
    
    public void probarPlantilla(String mensaje) {
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }
    
    public void mostrarEstado() {
        System.out.println("Estado actual: " + (usandoRespaldo ? "Usando proveedor de respaldo" : "Usando proveedor principal"));
        System.out.println(configurador.obtenerConfiguracion());
    }
}
