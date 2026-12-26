package _01_algorithms._1_prime_or_not;

import javax.swing.JOptionPane;

public class Prime {
	public static void main(String[] args) {

		String j = JOptionPane.showInputDialog(null, "gimme a number");
		int i = Integer.parseInt(j);
		int l = i / 2;
		boolean prime = true;
		for (int k = 2; k <= l; k++) {
			if (i % k == 0) {
				prime = false;
				JOptionPane.showMessageDialog(null, "your number is not in its prime");
				break;
			} 
		}
		
		if(prime == true) {
			JOptionPane.showMessageDialog(null, "your number is in its prime");
		}

	}
}
