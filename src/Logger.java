import java.time.LocalDateTime;

public class Logger {
    //Atributo privado estático para guardar la única instancia
    private static Logger instanciaUnica;
    //Constructor privado para evitar que usen 'new Logger()' afuera
    private Logger(){
        System.out.println("\nSistema de Log inicializado.");
    }
    //Metodo estático de acceso público
    public static Logger getLogger(){
        //Si la instancia es nula, nadie la creó todavía
        if(instanciaUnica == null){
            instanciaUnica = new Logger();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo público para registrar mensajes indicando su nivel de severidad (INFO, WARNING, ERROR)
    public void registrar(String nivel, String mensaje){
        LocalDateTime timestamp = LocalDateTime.now(); //Obtiene la fecha y hora actual
        System.out.println("[" +timestamp+ "] [" +nivel+ "] " +mensaje);
    }
}
