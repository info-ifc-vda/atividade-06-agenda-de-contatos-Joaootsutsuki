import java.util.ArrayList;
import java.util.List;

public class Contato {

    private String nome;
    private List<Telefone> telefones;
    private List<Email> emails;

    public Contato(String nome) {
        this.nome = nome;
        this.telefones = new ArrayList<>();
        this.emails = new ArrayList<>();
    }

    public String getNome() {
        return this.nome;
    }

    public void adicionarTelefone(Telefone telefone) {
        telefones.add(telefone);
    }

    public void adicionarEmail(Email email) {
        emails.add(email);
    }

    public List<Telefone> getTelefones() {
        return this.telefones;
    }

    public List<Email> getEmails() {
        return this.emails;
    }
}
