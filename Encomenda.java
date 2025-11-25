public class Encomenda {

   
    private static final double TAXA_POR_KG = 2.5; 

    private int id;
    private double peso;
    private String destino;
    private String status;
    private double valorFrete;
    private String cliente;

    
    public Encomenda(int id, double peso, String destino, String cliente) {
        this.id = id;
        this.peso = peso;
        this.destino = destino;
        this.cliente = cliente;
        this.status = "Registrada"; // 
        this.valorFrete = calcularFrete();
    }

    public double calcularFrete() {
    
      
        return this.peso * TAXA_POR_KG;
    }

  
    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }

   
    public void exibirDetalhes() {
        System.out.println("====== Detalhes da Encomenda ======");
        System.out.println("ID: " + id);
        System.out.println("Cliente: " + cliente);
        System.out.println("Destino: " + destino);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Valor do Frete: R$" + valorFrete);
        System.out.println("Status: " + status);
        System.out.println("===================================");
    }


    public int getId() { return id; }
    public double getPeso() { return peso; }
    public String getDestino() { return destino; }
    public String getStatus() { return status; }
    public double getValorFrete() { return valorFrete; }
    public String getCliente() { return cliente; }

    public void setPeso(double peso) {
        this.peso = peso;
    
        this.valorFrete = calcularFrete(); 
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
}