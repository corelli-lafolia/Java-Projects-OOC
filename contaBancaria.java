import java.util.Random;

public class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;

    ContaBancaria (String titular){
        Random gerador = new Random();
        this.numeroConta = String.valueOf(gerador.nextInt(100));
        setNome (titular);
        this.saldo = 0.0;
    }
    
    public String getConta (){
        return numeroConta;
    }

    public String getNome (){
        return titular;
    }


    public void setNome (String titular){
        this.titular = titular;
    }
    
    public double getSaldo (){
        return saldo;
    }

    public void depositar (double valor){
        if (valor > 0){
            this.saldo = saldo + valor;
        }
    }
        
    public double sacar(double valor){
        if (valor > 0 && this.saldo >= valor){
            this.saldo = saldo - valor;
            return valor;
        } else {
            System.out.println("erro");
            return 0.0;
        }    
    }

    public static void main(String[] args){

        ContaBancaria Julio = new ContaBancaria("Julio");
        System.out.println(Julio.getConta());
        System.out.println(Julio.getNome());
        System.out.println(Julio.getSaldo());
        Julio.depositar(200);
        System.out.println(Julio.getSaldo());
        Julio.sacar(150);
        System.out.println(Julio.getSaldo());
    

    
    }

}