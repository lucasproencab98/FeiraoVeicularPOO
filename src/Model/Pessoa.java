package Model;

import java.io.Serializable;

public abstract class Pessoa implements Serializable{
    private String nome, sobrenome, cpf, telefone;
    private Endereco endereco;
    
    public Pessoa(){}
    
    public Pessoa(String nome, String sobrenome, String cpf, String telefone, Endereco endereco){
        setNome(nome);
        setSobrenome(sobrenome);
        setCpf(cpf);
        this.telefone = telefone;
        setEndereco(endereco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome não pode ser vazio");
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        if(sobrenome == null || sobrenome.isBlank())
            throw new IllegalArgumentException("Sobrenome não pode ser vazio");
        
        this.sobrenome = sobrenome;
    }

    public String getCpf() {
        return cpf;
    }

     public void setCpf(String cpf) {
        if(cpf == null || !cpf.matches("[0-9]{11}"))
            throw new IllegalArgumentException("CPF precisa ter onze dígitos numéricos");
        
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        if(endereco == null)
            throw new IllegalArgumentException("Endereço não pode ser nulo");
        
        this.endereco = endereco;
    }
    
    @Override
    public String toString(){
        return nome + " " + sobrenome + "\n" + cpf + "\n" + telefone + "\n" + endereco;
    }
    
}
