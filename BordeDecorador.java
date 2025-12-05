public class BordeDecorador extends VentanaDecorador{
    
    public BordeDecorador(Ventana ventana) {
        super(ventana);
    }

    @Override
    public void dibujar(){
        super.dibujar();
        agregarBorde();
    }

    private void agregarBorde() {
        System.out.println("Agregar borde a la ventana");
    }
}
