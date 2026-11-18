
public class BotonPiso extends Boton {
    private int numeroPiso; //Piso actual
    private String estado;
    
    public BotonPiso(boolean presionado, boolean iluminado, int numeroPiso, String estado){
        super(presionado, iluminado);
        this.numeroPiso = numeroPiso;
        this.estado = estado;
    }
    
    public int getNumeroPiso(){
        return numeroPiso;
    }

    public String getEstado(){
        return estado;
    }
    
    public void presionarBoton(){
        presionado = true;
        iluminado = true;
        if(estado.equals(estado)){
            estado = "subir";
        }else {
            estado = "bajar";
        }
    }

    public String toString(){
        return "BotonPiso [ presionado: " + presionado + " iluminado: " + iluminado + " Piso: " + numeroPiso + " estado: " + estado + "]";
    }
    
}
    

