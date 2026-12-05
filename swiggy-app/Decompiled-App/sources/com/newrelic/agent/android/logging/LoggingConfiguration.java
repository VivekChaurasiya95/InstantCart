package com.newrelic.agent.android.logging;

import com.appsflyer.internal.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class LoggingConfiguration {

    @SerializedName("enabled")
    boolean enabled;

    @SerializedName(FirebaseAnalytics.Param.LEVEL)
    LogLevel level;

    public LoggingConfiguration(boolean z, LogLevel logLevel) {
        this.enabled = z;
        this.level = logLevel;
    }

    public LogLevel getLogLevel() {
        return this.level;
    }

    public boolean getLoggingEnabled() {
        return this.enabled;
    }

    public void setConfiguration(LoggingConfiguration loggingConfiguration) {
        this.enabled = loggingConfiguration.enabled;
        this.level = loggingConfiguration.level;
    }

    public void setLogLevel(LogLevel logLevel) {
        this.level = logLevel;
    }

    public boolean setLoggingEnabled(boolean z) {
        this.enabled = z;
        return z;
    }

    public String toString() {
        return k.h("\"LoggingConfiguration\" {\"enabled\"=", ", \"level\"=\"", String.valueOf(this.level), this.enabled, "\"}");
    }

    public LoggingConfiguration() {
        this(false, LogLevel.NONE);
    }

    public void setConfiguration(AgentConfiguration agentConfiguration) {
        setConfiguration(agentConfiguration.getLogReportingConfiguration());
    }
}
