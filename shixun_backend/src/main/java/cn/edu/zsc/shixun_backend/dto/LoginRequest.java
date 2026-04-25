package cn.edu.zsc.shixun_backend.dto;

/**
 * 前端 POST JSON：{ "account": "123456", "password": "123456" }
 */
public class LoginRequest {
    private String account;
    private String password;

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
