public class Main {
    public static void main(String[] args){
        //Obtenemos la única instancia del logger
        Logger log1 = Logger.getLogger();
        //Registramos diferentes eventos con sus niveles
        log1.registrar("INFO", "La aplicación arrancó correctamente.");
        log1.registrar("WARNING","El uso de memoria superó el 85%.");
        log1.registrar("ERROR","No se puede conectar con la base de datos.");
    }
}
