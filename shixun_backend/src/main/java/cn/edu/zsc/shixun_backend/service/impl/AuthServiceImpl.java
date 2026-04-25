package cn.edu.zsc.shixun_backend.service.impl;

import cn.edu.zsc.shixun_backend.dto.LoginRequest;
import cn.edu.zsc.shixun_backend.service.AuthService;
import cn.edu.zsc.shixun_backend.vo.LoginVO;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthServiceImpl implements AuthService {

    private static final String DEMO_ACCOUNT = "123456";
    private static final String DEMO_PASSWORD = "123456";
    private static final long TOKEN_TTL_SECONDS = 24 * 60 * 60;

    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    @Override
    public LoginVO login(LoginRequest request) {
        if (request == null) {
            return null;
        }
        String account = request.getAccount() == null ? "" : request.getAccount().trim();
        String password = request.getPassword() == null ? "" : request.getPassword();
        if (!DEMO_ACCOUNT.equals(account) || !DEMO_PASSWORD.equals(password)) {
            return null;
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        LoginVO vo = new LoginVO(token, DEMO_ACCOUNT, "演示用户");
        sessions.put(token, new Session(vo, Instant.now().plusSeconds(TOKEN_TTL_SECONDS)));
        return vo;
    }

    @Override
    public LoginVO verifyToken(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        Session s = sessions.get(token);
        if (s == null) {
            return null;
        }
        if (s.expiresAt.isBefore(Instant.now())) {
            sessions.remove(token);
            return null;
        }
        return s.vo;
    }

    @Override
    public void logout(String token) {
        if (token != null) {
            sessions.remove(token);
        }
    }

    private static final class Session {
        final LoginVO vo;
        final Instant expiresAt;

        Session(LoginVO vo, Instant expiresAt) {
            this.vo = vo;
            this.expiresAt = expiresAt;
        }
    }
}
