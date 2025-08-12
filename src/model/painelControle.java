package model;

public class painelControle extends Equipamento{

    private String tensao;

    public painelControle() {
        super();
        this.tensao = "";
    }

    public painelControle(String codigo, String nome, int quantidade, double preco, String tensao) {
        super(codigo, nome, quantidade, preco);
        this.tensao = tensao;
    }

    public String getTensao() {
        return tensao;
    }

    public void setTensao(String tensao) {
        this.tensao = tensao;
    }
    @Override
    public String toString(){
        return "|| Codigo    : "+ codigo+
                "\n|| Nome      : " + nome+
                "\n|| Quantidade: "+quantidade+
                "\n|| Preço     : " + preco+
                "\n|| Tensao    : "+ tensao+"||---------------------------------------------||";
    }
}
