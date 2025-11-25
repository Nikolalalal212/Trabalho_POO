public class Main {

    public static void main(String[] args) {
        
        System.out.println("=========================================");
        System.out.println("          TESTE DE ESTRUTURA POO         ");
        System.out.println("=========================================");

       
        System.out.println("\n### 1. CRIAÇÃO E EXIBIÇÃO DO CLIENTE ###");
       
        Cliente cliente = new Cliente("C001", "Ana Silva", "Rua das Flores, 123", "91988776655");
        cliente.exibirInfo();
        
       
        System.out.println("\n--- Atualizando Endereço ---");
        cliente.setEnd("Avenida Principal, 456");
        System.out.println("Novo Endereço: " + cliente.getEnd());
        
        
        System.out.println("\n### 2. CRIAÇÃO E EXIBIÇÃO DO FUNCIONÁRIO ###");
        Funcionario funcionario = new Funcionario("F100", "Beto Junior", "Gerente de Logística", 5500.00, "GL-100");
        funcionario.exibirInfo();
        
     
        System.out.println("\n--- Tentativa de Salário Inválido ---");
        funcionario.setSalario(-100.00);
        System.out.println("Salário Atual: " + funcionario.getSalario());
        
      
        System.out.println("\n### 3. CRIAÇÃO E RASTREIO DA ENCOMENDA ###");
      
        Encomenda encomenda = new Encomenda(1001, 5.8, "São Paulo - SP", cliente.getNome()); 
       
        encomenda.exibirDetalhes();
        

        System.out.println("\n--- Atualizando Status ---");
        encomenda.atualizarStatus("Em Rota de Entrega");
        System.out.println("Novo Status: " + encomenda.getStatus());
        
       
        System.out.println("\n--- Alterando Peso e Recalculando Frete ---");
        encomenda.setPeso(10.0);
        encomenda.exibirDetalhes();


        System.out.println("=========================================");
        System.out.println("        TESTE CONCLUÍDO COM SUCESSO      ");
        System.out.println("=========================================");
    }
}