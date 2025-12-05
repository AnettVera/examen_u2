package exu.demo.dis_server.dto;

public class Dto {
    private Double a;
    private Double b;

    public Dto(Double a, Double b) {
        this.a = a;
        this.b = b;
    }

    public Dto() {
    }

    public Double getA() {
        return a;
    }

    public void setA(Double a) {
        this.a = a;
    }

    public Double getB() {
        return b;
    }

    public void setB(Double b) {
        this.b = b;
    }
}
