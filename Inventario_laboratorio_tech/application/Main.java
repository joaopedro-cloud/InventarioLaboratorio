package atividadeFileeBuffered.Inventario_laboratorio_tech.application;

import atividadeFileeBuffered.Inventario_laboratorio_tech.entitie.ProcessadorInventario;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE INVENTÁRIO - LABORATÓRIO TECH ===\n");


        ProcessadorInventario processador = new ProcessadorInventario();


        System.out.println("Lendo arquivo: entrada_inventario.txt\n");
        processador.processarArquivo("entrada_inventario.txt");


        processador.exibirEquipamentosValidos();


        System.out.println("\n=== GERANDO ARQUIVOS ===");
        processador.gerarRelatorioValido("relatorio_valido.txt");
        processador.gerarLogErros("log_erros.txt");

        System.out.println("\n=== PROCESSAMENTO FINALIZADO ===");
        System.out.println("Verifique os arquivos: relatorio_valido.txt e log_erros.txt");
    }
}
