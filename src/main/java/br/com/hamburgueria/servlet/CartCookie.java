package br.com.hamburgueria.servlet;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Keeps the cart (product id and quantity only) in a cookie, so it survives when the
 * request reaches another container. Prices always come from the database.
 */
class CartCookie {

    static final int QUANTIDADE_MAXIMA = 50;
    private static final String NOME = "cart";
    private static final int ITENS_MAXIMOS = 40;

    private CartCookie() {
    }

    static Map<UUID, Integer> ler(HttpServletRequest req) {
        Map<UUID, Integer> itens = new LinkedHashMap<>();
        if (req.getCookies() == null) {
            return itens;
        }
        for (Cookie cookie : req.getCookies()) {
            if (!NOME.equals(cookie.getName())) {
                continue;
            }
            for (String item : cookie.getValue().split("\\.")) {
                String[] partes = item.split("_");
                try {
                    int quantidade = Integer.parseInt(partes[1]);
                    if (quantidade > 0 && itens.size() < ITENS_MAXIMOS) {
                        itens.put(UUID.fromString(partes[0]), Math.min(quantidade, QUANTIDADE_MAXIMA));
                    }
                } catch (RuntimeException e) {
                    // item inválido no cookie: ignora
                }
            }
        }
        return itens;
    }

    static void gravar(HttpServletRequest req, HttpServletResponse resp, Map<UUID, Integer> itens) {
        String valor = itens.entrySet().stream()
                .map(item -> item.getKey() + "_" + item.getValue())
                .collect(Collectors.joining("."));
        boolean https = req.isSecure() || "https".equals(req.getHeader("X-Forwarded-Proto"));
        resp.addHeader("Set-Cookie", NOME + "=" + valor + "; Path=/; Max-Age=" + (itens.isEmpty() ? 0 : 604800)
                + "; HttpOnly; SameSite=Lax" + (https ? "; Secure" : ""));
    }
}
