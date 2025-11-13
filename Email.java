public class Email {
    private String endereco;
    private String rotulo;

    public Email(String _endereco, String _rotulo) {
        this.endereco = _endereco;
        this.rotulo = _rotulo;
    }

    public String getEndereco() {
        return this.endereco;
    }

    public String getRotulo() {
        return this.rotulo;
    }

}