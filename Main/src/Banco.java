import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Banco {

    private List<Cliente> Clientes;
    private List<Conta> Contas;

    public List<Cliente> getClientes() {
        return Clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        Clientes = clientes;
    }

    public List<Conta> getContas() {
        return Contas;
    }

    public void setContas(List<Conta> contas) {
        Contas = contas;
    }

    public Banco() {
        this.Clientes = new ArrayList<>();
        this.Contas = new ArrayList<>();
    }

    public Cliente buscarCliente(String cpf) {
        for (Cliente cliente : Clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
    }

    public Conta buscarConta(Integer numero, int agencia) {
        for (Conta conta : Contas) {
            if (conta.getNumero() == numero && conta.getAgencia() == agencia) {
                return conta;
            }
        }
        return null;
    }

    /* transferir(int numeroOrigem, int numeroDestino, double valor) – realiza uma transferência entre contas, verificando a existência e o saldo.*/
    public void transferencia(Integer numeroOrigem, Integer numeroDestino, double valor) {
        Conta contaDestino = null;
        for (Conta conta : Contas) {
            if (conta.getNumero() == numeroDestino) {
                contaDestino = conta;
                System.out.println("conta destino encontrada" );
                break;
            }
        }
        Conta contaOrigem=null;
        for (Conta conta : Contas) {
            if (conta.getNumero() == numeroOrigem) {
                contaOrigem=conta;
                System.out.println("conta origem encontrada");
                break;
            }
        }
        if(contaDestino==null || contaOrigem== null){
            System.out.println("ERRO / Verifique se há conta origem ou destino existente");
        }else{
            if (contaOrigem.getSaldo()<valor){
                System.out.println("ERRO / Saldo insuficiente ");
            }
            else{
                contaOrigem.Sacar(valor);
                contaDestino.Depositar(valor);
                System.out.println("Transferencia feita com sucesso");
            }
        }
    }
}