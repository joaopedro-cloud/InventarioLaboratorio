package atividadeFileeBuffered.Inventario_laboratorio_tech.entities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProcessadorInventario {

    private List<Equipamento> equipamentosValidos;
    private List<String> linhasComErro;


    public ProcessadorInventario() {
        this.equipamentosValidos = new ArrayList<>();
        this.linhasComErro = new ArrayList<>();
    }


    public void processarArquivo(String arquivoEntrada) {
        BufferedReader reader = null;

        System.out.println("=== INICIANDO PROCESSAMENTO DO INVENTÁRIO ===\n");

        try {
            reader = new BufferedReader(new FileReader(arquivoEntrada));
            String linha;
            int numeroLinha = 0;

            while ((linha = reader.readLine()) != null) {
                numeroLinha++;
                System.out.println("Processando linha " + numeroLinha + ": " + linha);

                try {
                    processarLinha(linha, numeroLinha);
                } catch (Exception e) {
                    System.err.println("  ✗ ERRO: " + e.getMessage());
                    linhasComErro.add("Linha " + numeroLinha + ": " + linha + " -> " + e.getMessage());
                }
            }

            System.out.println("\n=== PROCESSAMENTO CONCLUÍDO ===");
            System.out.println("✓ Equipamentos válidos: " + equipamentosValidos.size());
            System.out.println("✗ Linhas com erro: " + linhasComErro.size());

        } catch (IOException e) {
            System.err.println("ERRO FATAL: Não foi possível ler o arquivo " + arquivoEntrada);
            System.err.println("Motivo: " + e.getMessage());
            System.err.println("Verifique se o arquivo existe no diretório correto!");
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("\nArquivo de leitura fechado com sucesso.");
                } catch (IOException e) {
                    System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
                }
            }
        }
    }


    private void processarLinha(String linha, int numeroLinha) throws Exception {
        linha = linha.trim();

        if (linha.isEmpty()) {
            throw new Exception("Linha vazia encontrada");
        }

        String[] dados = linha.split(",");

        if (dados.length < 2) {
            throw new Exception("Formato inválido - dados insuficientes");
        }

        String tipo = dados[0].trim();

        try {
            if (tipo.equals("E")) {
                if (dados.length < 3) {
                    throw new Exception("Equipamento: faltam dados (esperado: E,ID,MARCA)");
                }

                int id = Integer.parseInt(dados[1].trim());
                String marca = dados[2].trim();

                Equipamento equipamento = new Equipamento(id, marca);
                equipamentosValidos.add(equipamento);
                System.out.println("  ✓ Equipamento adicionado: ID=" + id + ", Marca=" + marca);

            } else if (tipo.equals("C")) {
                if (dados.length < 5) {
                    throw new Exception("Computador: faltam dados (esperado: C,ID,MARCA,PROCESSADOR,MEMORIA)");
                }

                int id = Integer.parseInt(dados[1].trim());
                String marca = dados[2].trim();
                String processador = dados[3].trim();
                String memoria = dados[4].trim();

                Computador computador = new Computador(id, marca, processador, memoria);
                equipamentosValidos.add(computador);
                System.out.println("  ✓ Computador adicionado: ID=" + id + ", Marca=" + marca +
                        ", Processador=" + processador + ", Memória=" + memoria);

            } else {
                throw new Exception("Tipo desconhecido: '" + tipo + "' - Permitidos: 'E' ou 'C'");
            }

        } catch (NumberFormatException e) {
            throw new Exception("ID inválido - não é um número: " + dados[1]);
        }
    }


    public void gerarRelatorioValido(String arquivoSaida) {
        BufferedWriter writer = null;

        try {
            writer = new BufferedWriter(new FileWriter(arquivoSaida));

            writer.write("=== RELATÓRIO DE INVENTÁRIO - LABORATÓRIO TECH ===");
            writer.newLine();
            writer.write("Data: " + new java.util.Date());
            writer.newLine();
            writer.write("Total de itens válidos: " + equipamentosValidos.size());
            writer.newLine();
            writer.write("===");
            writer.newLine();
            writer.newLine();

            if (equipamentosValidos.isEmpty()) {
                writer.write("NENHUM EQUIPAMENTO VÁLIDO ENCONTRADO!");
            } else {
                writer.write("LISTA DE EQUIPAMENTOS:");
                writer.newLine();
                writer.newLine();

                int contadorEquipamentos = 0;
                int contadorComputadores = 0;

                for (int i = 0; i < equipamentosValidos.size(); i++) {
                    Equipamento equipamento = equipamentosValidos.get(i);
                    writer.write((i + 1) + " - " + equipamento.formatarParaRelatorio());
                    writer.newLine();

                    if (equipamento instanceof Computador) {
                        contadorComputadores++;
                    } else {
                        contadorEquipamentos++;
                    }
                }

                writer.newLine();
                writer.write("RESUMO:");
                writer.newLine();
                writer.write("  • Equipamentos: " + contadorEquipamentos);
                writer.newLine();
                writer.write("  • Computadores: " + contadorComputadores);
                writer.newLine();
                writer.write("  • Total: " + equipamentosValidos.size());
            }

            System.out.println("\n✓ RELATÓRIO VÁLIDO gerado: " + arquivoSaida);

        } catch (IOException e) {
            System.err.println("ERRO: Não foi possível gerar o relatório " + arquivoSaida);
            System.err.println("Motivo: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar arquivo: " + e.getMessage());
                }
            }
        }
    }


    public void gerarLogErros(String arquivoLog) {
        BufferedWriter writer = null;

        try {
            writer = new BufferedWriter(new FileWriter(arquivoLog));

            writer.write("=== LOG DE ERROS DO INVENTÁRIO ===");
            writer.newLine();
            writer.write("Data: " + new java.util.Date());
            writer.newLine();
            writer.write("Total de erros: " + linhasComErro.size());
            writer.newLine();
            writer.write("=================================");
            writer.newLine();
            writer.newLine();

            if (linhasComErro.isEmpty()) {
                writer.write("NENHUM ERRO ENCONTRADO!");
            } else {
                writer.write("ERROS DETECTADOS:");
                writer.newLine();
                writer.newLine();

                for (int i = 0; i < linhasComErro.size(); i++) {
                    writer.write((i + 1) + " - " + linhasComErro.get(i));
                    writer.newLine();
                    writer.write("----------------------------------------");
                    writer.newLine();
                }
            }

            System.out.println("✓ LOG DE ERROS gerado: " + arquivoLog);

        } catch (IOException e) {
            System.err.println("ERRO: Não foi possível gerar o log " + arquivoLog);
            System.err.println("Motivo: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar arquivo: " + e.getMessage());
                }
            }
        }
    }


    public void exibirEquipamentosValidos() {
        System.out.println("\n=== EQUIPAMENTOS VÁLIDOS ===");

        if (equipamentosValidos.isEmpty()) {
            System.out.println("Nenhum equipamento válido foi instanciado.");
        } else {
            for (int i = 0; i < equipamentosValidos.size(); i++) {
                System.out.println((i + 1) + " - " + equipamentosValidos.get(i).formatarParaRelatorio());
            }
        }
    }
}