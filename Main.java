public class Main {
    public static void main(String[] args) {

        Ventana ventana = new VentanaSimple();

        ventana = new BordeDecorador(ventana);
        ventana = new SombraDecorador(ventana);
        ventana = new TituloDecorador(ventana);

        ventana.dibujar();
    }
}
