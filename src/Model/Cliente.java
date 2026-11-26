package Model;

import java.io.Serializable;

//SERIALIZAABLE ja foi implementada na classe mae
public class Cliente extends Pessoa{
    private EnumTipoVeiculo tipoVeiculoDesejado;
    private double valorMinimo, valorMaximo;
    
    public Cliente(){}
    
    public Cliente (String nome, String sobrenome, String cpf, String telefone, Endereco endereco,
                    EnumTipoVeiculo tipoVeiculoDesejado, double valorMaximo, double valorMinimo){
        super(nome, sobrenome, cpf, telefone, endereco);
        setTipoVeiculoDesejado(tipoVeiculoDesejado);
        setValorMaximo(valorMaximo);
        setValorMinimo(valorMinimo);
    }

    public EnumTipoVeiculo getTipoVeiculoDesejado() {
        return tipoVeiculoDesejado;
    }

    public void setTipoVeiculoDesejado(EnumTipoVeiculo tipoVeiculoDesejado) {
        if(tipoVeiculoDesejado == null)
            throw new IllegalArgumentException("Tipo de veículo não pode ser vazio");
        
        this.tipoVeiculoDesejado = tipoVeiculoDesejado;
    }

    public double getValorMinimo() {
        return valorMinimo;
    }

    public void setValorMinimo(double valorMinimo) {
        if(valorMinimo < 0)
            throw new IllegalArgumentException("Valor mínimo não pode ser menor que ZERO");
        
        if(valorMinimo >= getValorMaximo())
             throw new IllegalArgumentException("Valor mínimo não pode ser maior que valor máximo");
            
        this.valorMinimo = valorMinimo;
    }

    public double getValorMaximo() {
        return valorMaximo;
    }

    public void setValorMaximo(double valorMaximo) {
        if(valorMaximo < 0)
            throw new IllegalArgumentException("Valor máximo não pode ser menor que ZERO");
        
        if(valorMaximo <= getValorMinimo())
             throw new IllegalArgumentException("Valor máximo não pode ser menor que valor mínimo");
            
        this.valorMaximo = valorMaximo;
    }
    
    @Override
    public String toString(){
        return super.toString() + 
                           "\n" +
           "Veículo desejado: " + 
            tipoVeiculoDesejado + 
                           "\n" +
               "Valor mínimo: " + 
                    valorMinimo + 
                           "\n" +
               "Valor máximo: " + 
                     valorMaximo;
    }
   
}
