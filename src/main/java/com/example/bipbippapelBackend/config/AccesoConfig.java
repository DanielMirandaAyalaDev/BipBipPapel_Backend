package com.example.bipbippapelBackend.config;

import com.example.bipbippapelBackend.model.UsuarioModel;
import com.example.bipbippapelBackend.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AccesoConfig implements WebMvcConfigurer, HandlerInterceptor {
    private final UsuarioService usuarios;
    private static final String BASE = "/bipbippapel/v1/";
    private static final String PANEL = "/BipBipPapel/html/Administrador.html";

    public AccesoConfig(UsuarioService usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registro) {
        registro.addInterceptor(this).addPathPatterns(BASE + "**", PANEL);
    }

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String metodo = req.getMethod();
        if ("OPTIONS".equals(metodo)) return true;
        String ruta = String.valueOf(req.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE));
        boolean lectura = "GET".equals(metodo) || "HEAD".equals(metodo);
        boolean panel = !ruta.startsWith(BASE);
        boolean sesion = ruta.equals(BASE + "usuarios/sesion");
        if (lectura && (ruta.startsWith(BASE + "findAllProductos") ||
                ruta.startsWith(BASE + "findAllCategorias"))) return true;

        res.setHeader("Cache-Control", "no-store");
        if ("POST".equals(metodo) && (ruta.equals(BASE + "usuarios") ||
                ruta.equals(BASE + "mensajes-contacto") || ruta.equals(BASE + "findAllOrders") ||
                ruta.equals(BASE + "findAllOrderDetails"))) return true;

        // Las escrituras con sesión solo se aceptan desde el mismo origen.
        String origen = req.getHeader("Origin");
        if (!lectura && origen != null && !origen.equals(req.getScheme() + "://" + req.getHeader("Host"))) {
            res.setStatus(403);
            return false;
        }
        if (sesion && !lectura) return true;

        HttpSession actual = req.getSession(false);
        Long id = actual == null ? null : (Long) actual.getAttribute("usuarioId");
        UsuarioModel usuario = id == null ? null : usuarios.buscar(id);
        if (usuario == null || (!sesion && !usuarios.esAdmin(usuario))) {
            if (panel) res.sendRedirect(req.getContextPath() + "/BipBipPapel/html/login.html");
            else res.setStatus(usuario == null ? 401 : 403);
            return false;
        }
        if (!sesion && ruta.startsWith(BASE + "usuarios") && !usuarios.gestionaRoles(usuario)) {
            res.setStatus(403);
            return false;
        }
        req.setAttribute("usuarioActual", usuario);
        return true;
    }
}
