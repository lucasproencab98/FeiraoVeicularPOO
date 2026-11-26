package Model;

import java.io.Serializable;

public abstract class Veiculo implements Serializable{
    private String marca, modelo, placa;
    private int ano;
    private double valor;
    
    public Veiculo(){}
    
    public Veiculo(String marca, String modelo, String placa, int ano, double valor){
        setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setAno(ano);
        setValor(valor);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if(marca == null || marca.isBlank())
            throw new IllegalArgumentException("Marca não pode ficar vazia");
        
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo == null || modelo.isBlank())
            throw new IllegalArgumentException("Modelo não pode ficar vazio");
        
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if(placa == null || placa.isBlank())
            throw new IllegalArgumentException("Placa não pode ficar vazia");
        
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if(ano <= 0)
            throw new IllegalArgumentException("Ano do veículo precisa ser maior que zero");
        
        this.ano = ano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if(valor <= 0)
            throw new IllegalArgumentException("Valor do veículo deve ser maior que zero");
        this.valor = valor;
    }
    
    public abstract EnumTipoVeiculo getTipoVeiculo(); 
    
    @Override
     public String toString(){
        return marca + " " + modelo + "\n" + placa + "\n" + ano + "\n" + valor;
    }
    
}
