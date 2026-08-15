package io.github.vikr4m.hrms.auth.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;


@Getter
@Setter
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    public String secret;

    private long accessTokenExpiration;
}
