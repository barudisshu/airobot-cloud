package com.airobot.common.core.utils

import org.springframework.http.server.reactive.ServerHttpResponse
import reactor.core.publisher.Mono

public object ServerUtils {
  public fun webFluxResponseWriter(
    response: ServerHttpResponse,
    value: Any,
  ): Mono<Void> = TODO()
}
