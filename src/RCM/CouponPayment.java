package RCM;

import javax.swing.JOptionPane;

public class CouponPayment extends PaymentProcessTemplate{
	
	public void dispenseMoney() {
		JOptionPane.showMessageDialog(view,
			    "This is coupon of $"+view.rcmMachine.getCurrentBill().getTotalAmount(),
			    "Claim your money.",
			    JOptionPane.PLAIN_MESSAGE);
	}
}
