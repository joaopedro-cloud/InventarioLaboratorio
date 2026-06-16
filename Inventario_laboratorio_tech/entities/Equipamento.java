package atividadeFileeBuffered.Inventario_laboratorio_tech.entities;

public class Equipamento {
    private int id;
    private String marca;


    public Equipamento(int id, String marca) {
        this.id = id;
        this.marca = marca;
    }


    public String formatarParaRelatorio() {
        return "ID: " + id + " | Marca: " + marca + " | Tipo: Equipamento Genérico";
    }


    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return formatarParaRelatorio();
    }
}
