package Model;

public class Carro extends Veiculo {
    private int quantportas;
    private boolean cambio;
    private String carroceria;
    
    public Carro(){}
    
    public Carro(String marca, String modelo, String placa, int ano, double valor,
                 int quantPortas, boolean cambio, String carroceria){
        super(marca, modelo, placa, ano, valor);
        setQuantportas(quantPortas);
        this.cambio = cambio;
        setCarroceria(carroceria);
    }

    public int getQuantportas() {
        return quantportas;
    }

    public void setQuantportas(int quantportas) {
        if(quantportas <= 0)
            throw new IllegalArgumentException("Deve ser maior que zero");
        
        this.quantportas = quantportas;
    }

    public boolean isCambio() {
        return cambio;
    }

    public void setCambio(boolean cambio) {
        this.cambio = cambio;
    }

    public String getCarroceria() {
        return carroceria;
    }

    public void setCarroceria(String carroceria) {
        if(carroceria == null || carroceria.isBlank())
            throw new IllegalArgumentException("Carroceria não pode ser vazio");
        this.carroceria = carroceria;
    }
    
    @Override
     public EnumTipoVeiculo getTipoVeiculo(){
         return EnumTipoVeiculo.CARRO;
    }
    
    @Override
    public String toString(){
        return super.toString() + "\n" +
           "Portas: " + quantportas + "\n" +
           //OPERADOR TERNARIO, facilita para exibir booleanos
           //A primeira condição é o TRUE e a segunda o FALSE
                // condição ? valorSeTrue : valorSeFalse
           "Câmbio: " + (cambio ? "Automático" : "Manual") + "\n" +
           "Carroceria: " + carroceria;
    }
}
