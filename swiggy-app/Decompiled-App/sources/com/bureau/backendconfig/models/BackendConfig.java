package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bureau/backendconfig/models/BackendConfig;", "", "epochExpiryTimeSeconds", "", "source", "", "configExpirySeconds", "", "featureFlags", "Lcom/bureau/backendconfig/models/FeatureFlags;", "eventSampleRate", "(JLjava/lang/String;ILcom/bureau/backendconfig/models/FeatureFlags;I)V", "getConfigExpirySeconds", "()I", "getEpochExpiryTimeSeconds", "()J", "getEventSampleRate", "getFeatureFlags", "()Lcom/bureau/backendconfig/models/FeatureFlags;", "getSource", "()Ljava/lang/String;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackendConfig {
    private final int configExpirySeconds;
    private final long epochExpiryTimeSeconds;
    private final int eventSampleRate;

    @NotNull
    private final FeatureFlags featureFlags;

    @NotNull
    private final String source;

    public /* synthetic */ BackendConfig(long j2, String str, int i2, FeatureFlags featureFlags, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? -1L : j2, (i4 & 2) != 0 ? "default" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? BackendConfigKt.getDefaultFeatureFlags() : featureFlags, (i4 & 16) != 0 ? 30 : i3);
    }

    public final int getConfigExpirySeconds() {
        return this.configExpirySeconds;
    }

    public final long getEpochExpiryTimeSeconds() {
        return this.epochExpiryTimeSeconds;
    }

    public final int getEventSampleRate() {
        return this.eventSampleRate;
    }

    @NotNull
    public final FeatureFlags getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public BackendConfig(long j2, @NotNull String str, int i2, @NotNull FeatureFlags featureFlags, int i3) {
        str.getClass();
        featureFlags.getClass();
        this.epochExpiryTimeSeconds = j2;
        this.source = str;
        this.configExpirySeconds = i2;
        this.featureFlags = featureFlags;
        this.eventSampleRate = i3;
    }

    public BackendConfig() {
        this(0L, null, 0, null, 0, 31, null);
    }
}
