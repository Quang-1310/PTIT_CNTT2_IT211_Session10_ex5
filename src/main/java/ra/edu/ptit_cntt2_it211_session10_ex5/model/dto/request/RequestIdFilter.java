package ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.request;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@Slf4j
public class RequestIdFilter extends OncePerRequestFilter {
    private static final String REQUEST_ID = "requestId";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String requestId = UUID.randomUUID().toString();

        try {
            MDC.put(REQUEST_ID, requestId);
            response.setHeader("X-Request-Id", requestId);

            log.info("Bắt đầu request: method={}, uri={}",
                    request.getMethod(), request.getRequestURI());

            filterChain.doFilter(request, response);

            log.info("Kết thúc request: method={}, uri={}, status={}",
                    request.getMethod(), request.getRequestURI(), response.getStatus());

        } finally {
            MDC.clear();
        }
    }
}
