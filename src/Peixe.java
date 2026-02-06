public class Peixe extends Animal{
    private String corEscama;
    @Override
    public void locomover() {
        System.out.println("estou me alimentando");
    }

    @Override
    public void alimentar() {
        System.out.println("estou me alimentado");
    }

    @Override
    public void emitirSom() {
        System.out.println("fazendo braulho do peixe");

    }
    //metodo proprio
    public void soltarBolha(){
        System.out.println("soltando bolhas" );
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}
