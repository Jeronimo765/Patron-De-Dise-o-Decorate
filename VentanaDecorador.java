public abstract class VentanaDecorador implements Ventana{
    
    protected Ventana ventana;

    public VentanaDecorador(Ventana ventana) {
        this.ventana = ventana;
    }

    @Override
    public void dibujar() {
        ventana.dibujar();
    }
}
