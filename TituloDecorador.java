public class TituloDecorador extends VentanaDecorador {

    public TituloDecorador(Ventana ventana) {
        super(ventana);
    }

    @Override
    public void dibujar() {
        super.dibujar();
        agregarTitulo();
    }

    private void agregarTitulo() {
        System.out.println(("Agregando barra de titulo"));
    }
}
