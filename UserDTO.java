package in.hrushiit.dto;

import java.time.LocalDate;

public class UserDTO {
	private int userId;
    private String userName;
    private String userEmail;
    private String userPassword;
    private String userPhoneno;
    private LocalDate userDob;
    
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	public String getUserPhoneno() {
		return userPhoneno;
	}
	public void setUserPhoneno(String userPhoneno) {
		this.userPhoneno = userPhoneno;
	}
	public LocalDate getUserDob() {
		return userDob;
	}
	public void setUserDob(LocalDate userDob) {
		this.userDob = userDob;
	}
		
}
