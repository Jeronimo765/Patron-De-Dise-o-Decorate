public class SombraDecorador extends VentanaDecorador {
    public SombraDecorador(Ventana ventana) {
        super(ventana);
    }

    @Override
    public void dibujar() {
        super.dibujar();
        agregarSombra();
    }

    private void agregarSombra() {
        System.out.println("Agregando Sombra");
    }
}
