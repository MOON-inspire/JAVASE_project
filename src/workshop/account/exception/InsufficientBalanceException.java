package workshop.account.exception;

public class InsufficientBalanceException extends Exception {
	
	/*
	 * Account의 전역(balance)가 부족할 떄 사용되는 사용자정의 Exception 클래스 
	 */
	private int currentBalance;
	public InsufficientBalanceException(String errorMessage, int currentBalance) {
		super(errorMessage);
		this.currentBalance = currentBalance;
	}
	
	public int getCurrentBalance() {
		return currentBalance;
	}
}
