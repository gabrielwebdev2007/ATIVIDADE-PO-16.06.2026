// Classe genérica Caixa
public class Caixa<T> {
    private T conteudo;

    public Caixa(T conteudo) {
        this.conteudo = conteudo;
    }

    public T getConteudo() {
        return conteudo;
    }

    public void setConteudo(T conteudo) {
        this.conteudo = conteudo;
    }
}

// Classe Cliente com apenas atributos
class Cliente {
    public String nome;
    public String email;
    public String sobrenome;
    public int idade;
    public String endereco;

    public Cliente(String nome, String email, String sobrenome, int idade, String endereco) {
        this.nome = nome;
        this.email = email;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.endereco = endereco;
    }
}

// Classe principal para testar
public class Main {
    public static void main(String[] args) {
        // Criando um objeto Cliente
        Cliente cliente = new Cliente("João", "joao@example.com", "Silva", 28, "Rua das Flores, 123");

        // Colocando o cliente dentro da Caixa genérica
        Caixa<Cliente> caixaCliente = new Caixa<>(cliente);

        // Acessando os atributos do cliente dentro da caixa
        System.out.println("Nome: " + caixaCliente.getConteudo().nome);
        System.out.println("Email: " + caixaCliente.getConteudo().email);
        System.out.println("Sobrenome: " + caixaCliente.getConteudo().sobrenome);
        System.out.println("Idade: " + caixaCliente.getConteudo().idade);
        System.out.println("Endereço: " + caixaCliente.getConteudo().endereco);
    }
}
