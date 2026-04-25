package cn.edu.zsc.shixun_backend.vo;

/**
 * 登录成功返回给前端（不含密码）。
 */
public class LoginVO {
    private String token;
    private String account;
    private String username;

    public LoginVO() {
    }

    public LoginVO(String token, String account, String username) {
        this.token = token;
        this.account = account;
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
