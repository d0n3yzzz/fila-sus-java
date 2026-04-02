public class Senha {

private String tipo ;
private int numero ;

    public Senha(String tipo, int numero) {
        this.tipo = tipo;
        this.numero = numero;
    }

    public String getCodigo(){
        return tipo + String.format("%03d", numero);
    }


    public String getTipo() {
        return tipo;
    }
}
