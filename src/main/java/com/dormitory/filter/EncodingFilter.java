package com.dormitory.filter;

import javax.servlet.*;
import java.io.IOException;

/**
 * Filter thiết lập encoding UTF-8 cho request/response
 * Hỗ trợ hiển thị tiếng Việt đúng cách
 */
public class EncodingFilter implements Filter {

    private String encoding = "UTF-8";

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        String configEncoding = filterConfig.getInitParameter("encoding");
        if (configEncoding != null) {
            encoding = configEncoding;
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding(encoding);
        response.setCharacterEncoding(encoding);

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Cleanup nếu cần
    }
}
