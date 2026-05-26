package io.zeebe.http;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ZeebeHttpWorkerConfig {

    @Value("${ENV_VARS_URL:#{null}}")
    private String environmentVariablesUrl;

    @Value("${ENV_VARS_RELOAD_RATE:15000}")
    private Integer environmentVariablesReloadIntervalMs;

    @Value("${ENV_VARS_M2M_BASE_URL:#{null}}")
    private String environmentVariablesM2mBaseUrl;

    @Value("${ENV_VARS_M2M_CLIENT_ID:#{null}}")
    private String environmentVariablesM2mClientId;

    @Value("${ENV_VARS_M2M_CLIENT_SECRET:@null}")
    private String environmentVariablesM2mClientSecret;

    @Value("${ENV_VARS_M2M_AUDIENCE:#{null}}")
    private String environmentVariablesM2mAudience;

    @Value("${LOCAL_ENV_VARS_PREFIX:ZEEBE_ENV_}")
    private String localEnvironmentVariablesPrefix;

    @Value("${LOCAL_ENV_VARS_REMOVE_PREFIX:true}")
    private Boolean removeLocalEnvironmentVariablesPrefix;

    public boolean isEnvironmentVariableUrlSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvironmentVariablesUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getEnvironmentVariablesReloadInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnvironmentVariablesM2mBaseUrlSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvironmentVariablesM2mBaseUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvironmentVariablesM2mClientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvironmentVariablesM2mClientSecret() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvironmentVariablesM2mAudience() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalEnvironmentVariablesPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean removeLocalEnvironmentVariablesPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
