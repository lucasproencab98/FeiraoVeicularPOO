package Model;

import java.io.Serializable;

public class Endereco implements Serializable{
    private String logradouro, bairro, cidade, estado, cep, complemento;
    private int numero;
    
    public Endereco(){}
    
    public Endereco(String logradouro, String bairro, String cidade, String estado, String cep, String complemento, int numero){
        setLogradouro(logradouro);
        this.bairro = bairro;
        setCidade(cidade);
        this.estado = estado;
        this.cep = cep;
        this.complemento = complemento;
        setNumero(numero);
    }
    
    public String getLogradouro(){
        return this.logradouro;
    }
    
    public void setLogradouro(String l){
        if(l == null || l.isBlank())
            throw new IllegalArgumentException("Logradouro não pode ser vazio");
        this.logradouro = l;
    }
    
    public String getBairro(){
        return this.bairro;
    }
    
    public void setBairro(String b){
        this.bairro = b;
    }

    public String getCidade(){
        return this.cidade;
    }
    
    public void setCidade(String c){
        if(c == null || c.isBlank())
            throw new IllegalArgumentException("Cidade  não pode ser vazio");
        this.cidade = c;
    }
    
    public String getEstado(){
        return this.estado;
    }
    
    public void setEstado(String e){
        this.estado = e;
    }
    
    public String getCep(){
        return this.cep;
    }
    
    public void setCep(String c){
        this.cep = c;
    }
    
    public String getComplemento(){
        return this.complemento;
    }
    
    public void setComplemento(String c){
        this.complemento = c;
    }
    
    public int getNumero(){
        return this.numero;
    }
    
    public void setNumero(int n){
        if(n<0)
            throw new IllegalArgumentException("O numero não pode ser negativo");
        this.numero = n;
    }
    
    @Override
    public String toString(){
        return logradouro + ", " + numero + "-" + complemento +"\n" + bairro + ", " + cidade + "-" + estado + "\n" + cep;
    }
    
}
