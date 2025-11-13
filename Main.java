public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        
        Contato contato1 = new Contato("João Silva");
        contato1.adicionarTelefone(new Telefone("1234-5678", "Casa"));
        contato1.adicionarTelefone(new Telefone("9876-5432", "Celular"));
        contato1.adicionarEmail(new Email("joao.silva@email.com", "Pessoal"));
        
        agenda.adicionarContato(contato1);

        Contato contato2 = new Contato("Maria Oliveira");
        contato2.adicionarTelefone(new Telefone("1122-3344", "Trabalho"));
        contato2.adicionarEmail(new Email("maria.oliveira@empresa.com", "Trabalho"));
        
        agenda.adicionarContato(contato2);
        
        System.out.println("Lista de Contatos:");
        agenda.listarContatos();

        System.out.println("\nBuscando contato João Silva:");
        Contato encontrado = agenda.buscarContato("João Silva");
        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Contato não encontrado.");
        }

        System.out.println("\nRemovendo contato João Silva.");
        agenda.removerContato("João Silva");

        System.out.println("\nLista de Contatos após remoção:");
        agenda.listarContatos();
    }
}
