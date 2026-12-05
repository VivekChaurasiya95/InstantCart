package com.newrelic.agent.android.logging;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class LogReportingConfiguration extends LoggingConfiguration {

    @SerializedName("expiration_period")
    Long expirationPeriod;

    @SerializedName("data_report_period")
    Long harvestPeriod;

    @SerializedName("sampling_rate")
    double sampleRate;
    volatile boolean samplingOverride;
    static Double sampleSeed = Double.valueOf(100.0d);
    static final long DEFAULT_HARVEST_PERIOD = 30;
    static final long DEFAULT_EXPIRATION_PERIOD = 172800;

    public LogReportingConfiguration(boolean z, LogLevel logLevel, long j2, long j3, double d2) {
        super(z, logLevel);
        this.samplingOverride = false;
        this.harvestPeriod = Long.valueOf(j2);
        this.expirationPeriod = Long.valueOf(j3);
        this.sampleRate = Math.min(100.0d, Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d2));
    }

    public static Double reseed() {
        Double dValueOf = Double.valueOf(Math.round((Math.random() * 100.0d) * 1000000.0d) / 1000000.0d);
        sampleSeed = dValueOf;
        return dValueOf;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LogReportingConfiguration) {
            LogReportingConfiguration logReportingConfiguration = (LogReportingConfiguration) obj;
            if (this.enabled == logReportingConfiguration.enabled && this.level.equals(logReportingConfiguration.level) && this.sampleRate == logReportingConfiguration.sampleRate) {
                return true;
            }
        }
        return false;
    }

    public long getExpirationPeriod() {
        return this.expirationPeriod.longValue();
    }

    public long getHarvestPeriod() {
        return this.harvestPeriod.longValue();
    }

    @Override // com.newrelic.agent.android.logging.LoggingConfiguration
    public boolean getLoggingEnabled() {
        return this.enabled;
    }

    public boolean getLoggingEnabledAndSessionSampled() {
        return this.enabled && isSampled();
    }

    public boolean isSampled() {
        return this.samplingOverride || sampleSeed.doubleValue() <= this.sampleRate;
    }

    public boolean isSamplingOverridden() {
        return this.samplingOverride;
    }

    public void setConfiguration(LogReportingConfiguration logReportingConfiguration) {
        super.setConfiguration((LoggingConfiguration) logReportingConfiguration);
        this.enabled = logReportingConfiguration.enabled;
        this.level = logReportingConfiguration.level;
        this.sampleRate = logReportingConfiguration.sampleRate;
    }

    public void setSamplingOverride(boolean z) {
        this.samplingOverride = z;
    }

    @Override // com.newrelic.agent.android.logging.LoggingConfiguration
    public String toString() {
        boolean z = this.enabled;
        String strValueOf = String.valueOf(this.level);
        Long l2 = this.harvestPeriod;
        Long l3 = this.expirationPeriod;
        double d2 = this.sampleRate;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("{\"enabled\"=", ",\"level\"=\"", strValueOf, z, "\",\"data_report_period\"=");
        sbH.append(l2);
        sbH.append(",\"expiration_period\"=");
        sbH.append(l3);
        sbH.append(",\"sampling_rate\"=");
        return com.airbnb.lottie.compose.a.p(sbH, d2, "}");
    }

    public LogReportingConfiguration(boolean z, LogLevel logLevel) {
        this(z, logLevel, DEFAULT_HARVEST_PERIOD, DEFAULT_EXPIRATION_PERIOD, sampleSeed.doubleValue());
    }

    public LogReportingConfiguration() {
        this(false, LogLevel.NONE);
    }
}
