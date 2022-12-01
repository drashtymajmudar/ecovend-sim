package RCM;

import javax.swing.JOptionPane;

public class CashPayment extends PaymentProcessTemplate{
	

	public void dispenseMoney() {
		JOptionPane.showMessageDialog(view,
			    "This is cash of $"+view.rcmMachine.getCurrentBill().getTotalAmount(),
			    "Claim your money.",
			    JOptionPane.PLAIN_MESSAGE);
	}
}
