package iuh.fit.se.tuan03.Bai03;




import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Locale;

public class LocaleFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String lang = req.getParameter("lang");
        if (lang != null) {
            if (lang.equals("vi")) {
                req.getSession().setAttribute("locale", new Locale("vi", "VN"));
            } else if (lang.equals("en")) {
                req.getSession().setAttribute("locale", new Locale("en", "US"));
            } else {
                req.getSession().setAttribute("locale", new Locale("en", "US"));
            }
        } else if (req.getSession().getAttribute("locale") == null) {
            req.getSession().setAttribute("locale", new Locale("en", "US"));
        }
        chain.doFilter(req, res);
    }

    @Override
    public void destroy() {}
}