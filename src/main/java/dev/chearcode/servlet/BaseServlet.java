package dev.chearcode.servlet;

import dev.chearcode.config.ApplicationContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class BaseServlet extends HttpServlet {
    private static final String JSP_DIRECTORY = "/WEB-INF/jsp/";
    private static final String PATH_DELIMITER = "/";
    private static final String JSP_EXTENSION = ".jsp";
    private static final String PARAMETER_PREFIX = "?";
    private static final String PARAMETER_EQUAL = "=";
    private static final String PARAMETER_DELIMITER = "&";
    private ApplicationContext applicationContext;

    @Override
    public void init() throws ServletException {
        super.init();
        this.applicationContext =
                (ApplicationContext) getServletContext().getAttribute(ApplicationContext.class.getSimpleName());
        injectDependencies();
    }

    protected void injectDependencies() {
    }

    protected <T> T getBean(Class<T> beanClass) {
        return applicationContext.getBean(beanClass);
    }

    protected void forwardTo(
            String pageName,
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.getRequestDispatcher(JSP_DIRECTORY + pageName + JSP_EXTENSION)
                .forward(request, response);
    }

    protected void redirectTo(
            String subPath,
            Map<String, ?> requestParameters,
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String parameters = buildParameters(requestParameters);
        response.sendRedirect(request.getContextPath() + PATH_DELIMITER + subPath + parameters);
    }

    private String buildParameters(Map<String, ?> requestParameters) {
        if (requestParameters.isEmpty()) {
            return "";
        }

        return PARAMETER_PREFIX +
               requestParameters.entrySet().stream()
                       .filter(this::isValidEntry)
                       .map(this::buildParameter)
                       .collect(Collectors.joining(PARAMETER_DELIMITER));
    }

    private boolean isValidEntry(Map.Entry<String, ?> entry) {
        return isNotEmpty(entry.getKey()) && isNotEmpty(entry.getValue());
    }

    private boolean isNotEmpty(Object object) {
        return object != null && !object.toString().isBlank();
    }

    private String buildParameter(Map.Entry<String, ?> parameterEntry) {
        String encodedKey = encodeForUrl(parameterEntry.getKey());
        String encodedValue = encodeForUrl(parameterEntry.getValue().toString());

        return encodedKey + PARAMETER_EQUAL + encodedValue;
    }

    private String encodeForUrl(String raw) {
        return URLEncoder.encode(raw, StandardCharsets.UTF_8);
    }
}
