package base.enums;

public enum TiposImplante {
    NEURAL("Neural"),
    CORPORAL("Corporal"),
    OCULAR("Ocular");

    private String valor;

    TiposImplante(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
