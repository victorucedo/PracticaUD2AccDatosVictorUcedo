package base.enums;

public enum TiposFabricante {
    MEGACORPORACION("Megacorporación"),
    STARTUP("Startup"),
    TALLERCLANDESTINO("Taller clandestino"),
    CONTRATISTAMILITAR("Contratista militar"),
    LABORATORIOBIOTECNOLOGICO("Laboratorio biotecnológico");

    private String valor;

    TiposFabricante(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
