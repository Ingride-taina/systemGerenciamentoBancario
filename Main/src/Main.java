//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Banco bancoBB = new Banco();
        // observação: teste feito/enviado sem o telefone !
        Cliente cliente1= new Cliente("08038668367","Juliana","","JulianaCosta@gmail.com");
        Cliente cliente2= new Cliente("00008888","Barbara","99885-4660","BarbaraSilva@gmail.com");

        Conta contaCli1= new Conta(1,003, 500.00);
        Conta contaCli2 = new Conta(2,004, 200.00);

        if (!cliente1.validaLogin(cliente1)) {
            System.out.println("Cliente inválido. Operação cancelada.");
            return;
        }

        bancoBB.getContas().add(contaCli1);
        bancoBB.getContas().add(contaCli2);

        bancoBB.transferencia(1, 2, 100.0);
    }
}