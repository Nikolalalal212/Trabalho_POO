public abstract class Pessoa {
    // ---- VARIAVEIS ----
    private String id;
    private String nome;

    // ---- CONSTRUTOR DA PESSOA ----
    public Pessoa(String id, String nome) {
        setId(id);
        setNome(nome);
    }

    // ---- ENCAPSULAMENTOS ----

    // ---- ID ----
    public String getId() {
        if (id == null || id.isEmpty()) {
            return "ID não cadastrado!";
        }
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            System.out.println("ID inválido!");
            return;
        }
        this.id = id;
    }

    // ---- NOME ----
    public String getNome() {
        if (nome == null || nome.isEmpty()) {
            return "Nome não cadastrado!";
        }
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            System.out.println("Nome inválido!");
            return;
        }
        this.nome = nome;
    }

    // ---- EXIBIÇÃO ----
    public void exibirInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
    }
}

