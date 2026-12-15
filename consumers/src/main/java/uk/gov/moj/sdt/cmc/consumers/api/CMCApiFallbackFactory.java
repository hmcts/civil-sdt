package uk.gov.moj.sdt.cmc.consumers.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * Logs the Feign failure before delegating to {@link CMCApiFallback}. Without this, claim
 * creation can appear to succeed (empty {@code ClaimResponse}) while civil-service was never called.
 */
@Component
public class CMCApiFallbackFactory implements FallbackFactory<CMCApi> {

    private static final Logger LOGGER = LoggerFactory.getLogger(CMCApiFallbackFactory.class);

    private final CMCApiFallback fallback;

    public CMCApiFallbackFactory(CMCApiFallback fallback) {
        this.fallback = fallback;
    }

    @Override
    public CMCApi create(Throwable cause) {
        LOGGER.error("CMCApi Feign call failed; using mock fallback. Cause: {}",
                     cause == null ? "unknown" : cause.toString(),
                     cause);
        return fallback;
    }
}
