
package viagem;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import javax.swing.JOptionPane;
        

public class Viagem {

    public static void main(String[] args) {
        
        int opcao = JOptionPane.showConfirmDialog(null, "Deseja planejar uma viagem ?");
        if (opcao != 0) {
        JOptionPane.showMessageDialog(null, "Programa encerrado");
        return;
    }
        String nome = JOptionPane.showInputDialog("Nome:");
        String data = JOptionPane.showInputDialog("Data de Viagem:(dd/MM/yyyy)");
        String diaStr = JOptionPane.showInputDialog("Dias de viagem: ");
        String valorStr = JOptionPane.showInputDialog("Valor por dia: ");
        
        int dias = Integer.parseInt(diaStr);
        double valor = Double.parseDouble(valorStr);
        
        DateTimeFormatter formato = DateTimeFormatter .ofPattern("dd/MM/yyyy");
        LocalDate dataViagem = LocalDate.parse(data, formato);
        LocalDate hoje = LocalDate.now();
        
        double total = dias * valor;
        
        String situacao;
        String diasFaltando;
        
        if (dataViagem.isBefore(hoje)){
            situacao = "Passada";
        }else if (dataViagem.isEqual(hoje)){
            situacao = "Hoje";
        }else{
            situacao = "Futura";
            
            long faltam = ChronoUnit.DAYS.between(hoje, dataViagem);
            diasFaltando = "\nFaltam " + faltam + "dias.";

        }
            long faltam = ChronoUnit.DAYS.between(hoje, dataViagem);
            diasFaltando = "\nFaltam " + faltam + "dias.";

        
        JOptionPane.showMessageDialog(null,
                nome + ", sua viagem será em " + data + "\nDias: " + dias +
                "\nTotal: R$ " + total + "\nSituacao: " + situacao + "\n"+diasFaltando);
        
    }
}
