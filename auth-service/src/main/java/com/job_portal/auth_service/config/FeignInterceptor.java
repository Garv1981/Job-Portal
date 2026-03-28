package com.job_portal.auth_service.config;

//public class FeignInterceptor {
//}

//package com.job_portal.auth_service.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class FeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {

        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attrs != null) {
            HttpServletRequest request = attrs.getRequest();

            String email = request.getHeader("X-User-Email");
//            System.out.print("feign email: "+email);
            if (email != null) {
                template.header("X-User-Email", email);
            }
        }
    }
}