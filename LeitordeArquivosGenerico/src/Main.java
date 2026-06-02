import interfaces.LeitorArquivo;
import leitores.LeitorCSV;
import leitores.LeitorJSON;
import leitores.LeitorTXT;
import service.ProcessadorArquivos;

public class Main {

    public static void main(String[] args) {

        ProcessadorArquivos processador = new ProcessadorArquivos();

        LeitorArquivo txt = new LeitorTXT();
        LeitorArquivo csv = new LeitorCSV();
        LeitorArquivo json = new LeitorJSON();

        processador.processar(txt, "documento.txt");
        processador.processar(csv, "clientes.csv");
        processador.processar(json, "configuracoes.json");
    }
}