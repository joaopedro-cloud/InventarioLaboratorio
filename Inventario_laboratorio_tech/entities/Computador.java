package atividadeFileeBuffered.Inventario_laboratorio_tech.entities;

public class Computador extends Equipamento {

        private String processador;
        private String memoria;

        public Computador(int id, String marca,
                          String processador,
                          String memoria) {
            super(id, marca);
            this.processador = processador;
            this.memoria = memoria;
        }

        @Override
        public String formatarParaRelatorio() {
            return super.formatarParaRelatorio() +
                    ", Processador=" + processador +
                    ", Memória=" + memoria;
        }
    }
