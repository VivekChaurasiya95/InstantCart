package com.amazonaws.waf.mobilesdk.token;

import com.amazonaws.waf.mobilesdk.publicmodel.getApplicationIntegrationURL;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.internal.c;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import kotlinx.io.a;
import lombok.Generated;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class WAFConfiguration {
    private long SDKError;
    private String WAFToken;
    private String e1;
    private URL findFromException;
    private getApplicationIntegrationURL getMaxErrorTokenRefreshDelayMSec;
    private String getMetricName;
    private boolean getTokenRefreshDelaySec;
    private String getValue;
    private boolean isTokenNullOrEmpty;
    private boolean toString;
    private long valueOf;
    private int values;

    public interface ApplicationIntegrationURL {
        DomainName applicationIntegrationURL(String str);

        DomainName applicationIntegrationURL(URL url);
    }

    public interface Build {
        Build backgroundRefreshEnabled(boolean z);

        WAFConfiguration build();

        Build continueRetryAfterLimitReached(boolean z);

        Build deviceIdProvider(getApplicationIntegrationURL getapplicationintegrationurl);

        Build maxErrorTokenRefreshDelayMSec(long j2);

        Build maxRetryCount(Integer num);

        Build setTokenCookie(boolean z);

        Build tokenCookiePath(String str);

        Build tokenRefreshDelaySec(long j2);
    }

    public interface DomainName {
        Build domainName(String str);
    }

    private WAFConfiguration(WAFConfigurationBuilder wAFConfigurationBuilder) {
        if (wAFConfigurationBuilder.valueOf > 300 || wAFConfigurationBuilder.valueOf < 88) {
            a.m("Token Refresh delay must be >= %d and <= %d seconds but found %d", new Object[]{88L, 300L, Long.valueOf(wAFConfigurationBuilder.valueOf)});
            throw null;
        }
        if (wAFConfigurationBuilder.values <= 0 || wAFConfigurationBuilder.values > 30000) {
            a.m("Max retry delay must be > 0 and <= %d milli seconds", new Object[]{30000L});
            throw null;
        }
        try {
            if (wAFConfigurationBuilder.SDKError != null) {
                String str = wAFConfigurationBuilder.SDKError;
                this.e1 = str.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? str.substring(0, str.length() - 1) : str;
                this.findFromException = new URL(this.e1);
            } else {
                if (wAFConfigurationBuilder.findFromException == null) {
                    throw new IllegalArgumentException("Mandatory field Application Integration URL is missing");
                }
                String string = wAFConfigurationBuilder.findFromException.toString();
                this.e1 = string.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? string.substring(0, string.length() - 1) : string;
                this.findFromException = new URL(this.e1);
            }
            String str2 = wAFConfigurationBuilder.getValue;
            try {
                URI uri = new URI(str2);
                if (uri.getScheme() != null) {
                    throw new IllegalArgumentException("Domain Name isn't valid as it contains scheme");
                }
                if (uri.getQuery() != null && !uri.getQuery().isEmpty()) {
                    throw new IllegalArgumentException("Domain Name isn't valid as it contains query");
                }
                URI uri2 = new URI("http://".concat(String.valueOf(str2)));
                if (uri2.getPath() != null && !uri2.getPath().isEmpty()) {
                    throw new IllegalArgumentException("Domain Name isn't valid as it contains path");
                }
                if (uri2.getPort() != -1) {
                    throw new IllegalArgumentException("Domain Name isn't valid as it contains port");
                }
                if (!wAFConfigurationBuilder.isTokenNullOrEmpty.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                    c.t("tokenCookiePath should start with /");
                    throw null;
                }
                this.WAFToken = wAFConfigurationBuilder.getValue;
                StringBuilder sb = new StringBuilder(CLConstants.DOT_SALT_DELIMETER);
                sb.append(wAFConfigurationBuilder.getValue);
                this.getValue = sb.toString();
                this.toString = wAFConfigurationBuilder.toString;
                this.getMetricName = wAFConfigurationBuilder.isTokenNullOrEmpty;
                this.valueOf = wAFConfigurationBuilder.valueOf;
                if (wAFConfigurationBuilder.e1 == null) {
                    wAFConfigurationBuilder.e1 = Integer.MAX_VALUE;
                } else if (wAFConfigurationBuilder.e1.intValue() < 0 || wAFConfigurationBuilder.e1.intValue() > 100) {
                    a.m("Max retry before return callback must be < %d and >=  0", new Object[]{100});
                    throw null;
                }
                this.values = wAFConfigurationBuilder.e1.intValue();
                this.SDKError = wAFConfigurationBuilder.values;
                this.isTokenNullOrEmpty = wAFConfigurationBuilder.WAFToken;
                this.getTokenRefreshDelaySec = wAFConfigurationBuilder.getMetricName;
                this.getMaxErrorTokenRefreshDelayMSec = wAFConfigurationBuilder.builder;
            } catch (URISyntaxException e2) {
                a.t("Domain Name provided isn't a valid URI string", e2);
                throw null;
            }
        } catch (MalformedURLException e3) {
            a.t("Found malformed application integration url", e3);
            throw null;
        }
    }

    public static ApplicationIntegrationURL builder() {
        return new WAFConfigurationBuilder((byte) 0);
    }

    @Generated
    public String getApplicationIntegrationURL() {
        return this.e1;
    }

    @Generated
    public URL getApplicationIntegrationURLObject() {
        return this.findFromException;
    }

    @Generated
    public String getCookieDomain() {
        return this.getValue;
    }

    @Generated
    public getApplicationIntegrationURL getDeviceIdProvider() {
        return this.getMaxErrorTokenRefreshDelayMSec;
    }

    @Generated
    public String getDomainName() {
        return this.WAFToken;
    }

    @Generated
    public long getMaxErrorTokenRefreshDelayMSec() {
        return this.SDKError;
    }

    @Generated
    public int getMaxRetryCount() {
        return this.values;
    }

    @Generated
    public String getTokenCookiePath() {
        return this.getMetricName;
    }

    @Generated
    public long getTokenRefreshDelaySec() {
        return this.valueOf;
    }

    @Generated
    public boolean isBackgroundRefreshEnabled() {
        return this.isTokenNullOrEmpty;
    }

    @Generated
    public boolean isContinueRetryAfterLimitReached() {
        return this.getTokenRefreshDelaySec;
    }

    @Generated
    public boolean isSetTokenCookie() {
        return this.toString;
    }

    public static class WAFConfigurationBuilder implements ApplicationIntegrationURL, Build, DomainName {
        private String SDKError;
        private boolean WAFToken;
        private getApplicationIntegrationURL builder;
        private Integer e1;
        private URL findFromException;
        private boolean getMetricName;
        private String getValue;
        private String isTokenNullOrEmpty;
        private boolean toString;
        private long valueOf;
        private long values;

        private WAFConfigurationBuilder() {
            this.valueOf = 88L;
            this.values = 5000L;
            this.WAFToken = true;
            this.toString = true;
            this.isTokenNullOrEmpty = RemoteSettings.FORWARD_SLASH_STRING;
            this.getMetricName = true;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.ApplicationIntegrationURL
        public DomainName applicationIntegrationURL(String str) {
            this.SDKError = str;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfiguration build() {
            return new WAFConfiguration(this, (byte) 0);
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder deviceIdProvider(getApplicationIntegrationURL getapplicationintegrationurl) {
            if (getapplicationintegrationurl != null) {
                this.builder = getapplicationintegrationurl;
                return this;
            }
            c.t("deviceIdProvider must not be null. To use the SDK's default AndroidID-based provider, omit this builder call instead of passing null.");
            return null;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.ApplicationIntegrationURL
        public DomainName applicationIntegrationURL(URL url) {
            this.findFromException = url;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder backgroundRefreshEnabled(boolean z) {
            this.WAFToken = z;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder continueRetryAfterLimitReached(boolean z) {
            this.getMetricName = z;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.DomainName
        public WAFConfigurationBuilder domainName(String str) {
            this.getValue = str;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder maxErrorTokenRefreshDelayMSec(long j2) {
            this.values = j2;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder maxRetryCount(Integer num) {
            this.e1 = num;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder setTokenCookie(boolean z) {
            this.toString = z;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder tokenCookiePath(String str) {
            this.isTokenNullOrEmpty = str;
            return this;
        }

        @Override // com.amazonaws.waf.mobilesdk.token.WAFConfiguration.Build
        public WAFConfigurationBuilder tokenRefreshDelaySec(long j2) {
            this.valueOf = j2;
            return this;
        }

        public /* synthetic */ WAFConfigurationBuilder(byte b) {
            this();
        }
    }

    public /* synthetic */ WAFConfiguration(WAFConfigurationBuilder wAFConfigurationBuilder, byte b) {
        this(wAFConfigurationBuilder);
    }
}
