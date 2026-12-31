/**
 * @Date 2025/07/25
 * @Copyright: All rights Reserved, Designed By GatePay
 */
package com.gatepay.infrastructure;


import com.gatepay.common.GatePayConstants;
import com.gatepay.infrastructure.security.Credential;

import java.time.Duration;


/**
 * @Description GatePay配置类
 * @Author ZJ-BE
 * @Date 2025/07/25
 */
public class GatePayConfig {

    private String scheme;
    private String endPoint;
    private Duration timeout;
    private String clientId;
    private Credential credential;
    /**
     * 仅用于本地/开发环境：跳过 TLS 证书链校验。生产环境必须保持 false（默认）。
     */
    private boolean insecureSkipTlsVerify;

    public GatePayConfig(String endPoint, long timeoutInSeconds, String clientId, Credential credential) {
        this.scheme = GatePayConstants.SCHEME_HTTPS;
        this.endPoint = endPoint;
        this.timeout = Duration.ofSeconds(timeoutInSeconds);
        this.clientId = clientId;
        this.credential = credential;
    }


    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public Duration getTimeout() {
        return timeout;
    }

    public void setTimeout(Duration timeout) {
        this.timeout = timeout;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public Credential getCredential() {
        return credential;
    }

    public void setCredential(Credential credential) {
        this.credential = credential;
    }

    public boolean isInsecureSkipTlsVerify() {
        return insecureSkipTlsVerify;
    }

    public void setInsecureSkipTlsVerify(boolean insecureSkipTlsVerify) {
        this.insecureSkipTlsVerify = insecureSkipTlsVerify;
    }
}
