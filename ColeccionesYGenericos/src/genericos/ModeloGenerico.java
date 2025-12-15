public class ModeloGenerico<T> {
    private T Campo1;

    public ModeloGenerico(T Campo1) {
        this.Campo1 = Campo1;
    }

    public T getCampo1() {
        return Campo1;
    }

    public void setCampo1(T Campo1) {
        this.Campo1 = Campo1;
    }
}
