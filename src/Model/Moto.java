package Model;

public class Moto extends Veiculo{
    private int cilindradas;
    private String categoria;
    private boolean partidaEletrica;
    
    public Moto(){}
    
    public Moto(String marca, String modelo, String placa, int ano, double valor,
                int cilindradas, String categoria, boolean partida){
        super(marca, modelo, placa, ano, valor);
        setCilindradas(cilindradas);
        setCategoria(categoria);
        this.partidaEletrica = partida;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        if(cilindradas <= 0)
            throw new IllegalArgumentException("Cilindradas precisa ser maior que zero");
        
        this.cilindradas = cilindradas;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if(categoria == null || categoria.isBlank())
            throw new IllegalArgumentException("Categoria não pode ser vazio");
        
        this.categoria = categoria;
    }

    public boolean isPartidaEletrica() {
        return partidaEletrica;
    }

    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }
    
    @Override
    public EnumTipoVeiculo getTipoVeiculo(){
        return EnumTipoVeiculo.MOTO;
    }
    
    @Override 
    public String toString(){
        return super.toString() +
              "\ncilindradas: " +
                cilindradas +
                "\ncategoria: " +
                categoria +
                "\nPartida Elétrica: " +
          (partidaEletrica ? "SIM" : "NÃO") ;
    }
}
