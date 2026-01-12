public class Cliente {

    private int codigo;

    private String nome;

    private String endereco;

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void cadastrarEndereco(String endereco) {
        setEndereco(endereco);
    }

    public void imprimirEndereco(String endereco) {
        System.out.println(this.endereco);
    }

    public String retornarNomeCliente() {
        return "Endereço do Christian";
    }

    public int getValorTotal() {
        return 20;
    }

}
