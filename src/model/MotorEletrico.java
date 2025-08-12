package model;

public class MotorEletrico extends Equipamento{

    private double potencia;

    public MotorEletrico() {
        super();
        this.potencia = 0.0;
    }

    public MotorEletrico(String codigo, String nome, int quantidade , double preco, double potencia) {
        super(codigo, nome, quantidade, preco);
        this.potencia = potencia;
    }

    @Override
     public String toString(){
        return "|| Codigo    : "+ codigo+
                "\n|| Nome      : " + nome+
                "\n|| Quantidade: "+quantidade+
                "\n|| Preço     : " + preco+
                "\n|| Potencia  : "+ potencia+"||---------------------------------------------||";
    }
}
