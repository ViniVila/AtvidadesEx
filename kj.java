// Classe que representa um Usuário
class Usuario {
    String nome;
    String email;
    int idade;

    // Construtor
    public Usuario(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    // Método para exibir dados
    public void exibirDados() {
        System.out.println("Usuário: " + nome + " - " + email + " (" + idade + " anos)");
    }
}

// Classe principal
public class kj {
    public static void main(String[] args) {

        // Criando objetos (instâncias)
        Usuario usuario1 = new Usuario("João", "joao@email.com", 20);
        Usuario usuario2 = new Usuario("Maria", "maria@email.com", 22);

        // Exibindo dados
        usuario1.exibirDados();
        usuario2.exibirDados();
    }
}
