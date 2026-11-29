// package com.denvi;

// import org.springframework.context.annotation.Configuration;
// import org.springframework.web.socket.config.annotation.EnableWebSocket;
// import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
// import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

// @Configuration
// @EnableWebSocket
// public class WebSocketConfig implements WebSocketConfigurer {

//     private final EjecucionHandler handler;

//     public WebSocketConfig(EjecucionHandler handler) {
//         this.handler = handler;
//     }

//     @Override
//     public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
//         registry.addHandler(handler, "/ws/ejecutar")
//                 .setAllowedOriginPatterns("http://localhost:*", "http://127.0.0.1:*");
//     }
// }

// package com.denvi;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.web.socket.config.annotation.EnableWebSocket;
// import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
// import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

// @Configuration
// @EnableWebSocket
// public class WebSocketConfig implements WebSocketConfigurer {

//     private final EjecucionHandler handler;
//     private final String[] origenes;

//     public WebSocketConfig(EjecucionHandler handler,
//                            @Value("${denvi.origenes-permitidos:*}") String[] origenes) {
//         this.handler = handler;
//         this.origenes = origenes;
//     }

//     @Override
//     public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
//         registry.addHandler(handler, "/ws/ejecutar")
//                 .setAllowedOriginPatterns(origenes);
//     }
// }

package com.denvi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.server.standard.ServletServerContainerFactoryBean;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final EjecucionHandler handler;
    private final String[] origenes;

    public WebSocketConfig(EjecucionHandler handler,
                           @Value("${denvi.origenes-permitidos:*}") String[] origenes) {
        this.handler = handler;
        this.origenes = origenes;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/ws/ejecutar")
                .setAllowedOriginPatterns(origenes);
    }

    /** Sube el limite de mensaje (por defecto Tomcat acepta solo 8 KB). */
    @Bean
    public ServletServerContainerFactoryBean createWebSocketContainer() {
        ServletServerContainerFactoryBean c = new ServletServerContainerFactoryBean();
        c.setMaxTextMessageBufferSize(EjecucionHandler.MAX_MENSAJE);
        c.setMaxBinaryMessageBufferSize(EjecucionHandler.MAX_MENSAJE);
        c.setMaxSessionIdleTimeout(10 * 60 * 1000L);
        return c;
    }
}