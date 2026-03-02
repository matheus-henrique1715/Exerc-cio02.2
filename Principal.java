package view;
import javax.swing.JOptionPane;

import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int dividendo, divisor;
		dividendo = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do dividendo: "));
		divisor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do divisor: "));
		System.out.println("O resto da divisão de " + dividendo + " por " + divisor + " é igual a " + operacao.divisao(dividendo, divisor));
	}

}
