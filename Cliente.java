public class Cliente extends Pessoa {

   
    private String end;
    private String tel; // 

   

    public Cliente(String id, String nome, String end, String tel) { 
        super(id, nome);  
        setEnd(end);
        setTel(tel);
    }


    public String getEnd() {
        if (end == null || end.isEmpty()) {
            return "Endereço não cadastrado!";
        }
        return end;
    }
    
    public void setEnd(String end) {
        if (end == null || end.isEmpty()) {
            System.out.println("Endereço inválido!");
            return;
        }
        this.end = end;
    }
    

    public String getTel() {
        if (tel == null || tel.isEmpty()) {
            System.out.println("Telefone não cadastrado!");
            return "Não informado"; 
        }
        return tel;
    }

    public void setTel(String tel) { 
        if (tel == null || tel.isEmpty()) {
            System.out.println("Telefone inválido!");
            return;
        }
        this.tel = tel;
    }

    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Endereço: " + getEnd());
        System.out.println("Telefone: " + getTel());
    }
}