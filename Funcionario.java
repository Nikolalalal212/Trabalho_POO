public class Funcionario extends Pessoa {
    

    private String cargo;
    private double salario;
    private String idFuncionario;

   
    public Funcionario(String id, String nome, String cargo, double salario, String idFuncionario){
        super(id, nome);
        setCargo(cargo);
        setSalario(salario);
        setIdFuncionario(idFuncionario);
    }

   

    
    public String getCargo(){
        if(cargo == null || cargo.isEmpty()){
            return "Cargo não cadastrado!";
        }
        return cargo;
    }

    public void setCargo(String cargo){
        if(cargo == null || cargo.isEmpty()){
            System.out.println("Cargo não atriubuido!");
            return;
        }
        this.cargo = cargo;
    }

  
    public double getSalario(){
        return salario;
    }

    public void setSalario(double salario){
        if(salario <= 0){
            System.out.println("Salário inválido! Não pode ser menor ou igual a zero.");
            return;
        }
        this.salario = salario;
    }

   
    public String getIdFuncionario(){
        if(idFuncionario == null || idFuncionario.isEmpty()){
            return "ID do funcionário não cadastrado!";
        }
        return idFuncionario;
    }

    public void setIdFuncionario(String idFuncionario){
        if(idFuncionario == null || idFuncionario.isEmpty()){
            System.out.println("ID do funcionário inválido!");
            return;
        }
        this.idFuncionario = idFuncionario;
    }

    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cargo: " + getCargo());
        System.out.println("Salário: " + getSalario());
        System.out.println("ID do Funcionário: " + getIdFuncionario());
    }

}
