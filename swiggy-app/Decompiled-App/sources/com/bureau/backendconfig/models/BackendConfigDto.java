package com.bureau.backendconfig.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bureau/backendconfig/models/BackendConfigDto;", "", "configExpirySeconds", "", "featureFlags", "Lcom/bureau/backendconfig/models/FeatureFlagsDto;", "eventSampleRate", "(Ljava/lang/Integer;Lcom/bureau/backendconfig/models/FeatureFlagsDto;Ljava/lang/Integer;)V", "getConfigExpirySeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEventSampleRate", "getFeatureFlags", "()Lcom/bureau/backendconfig/models/FeatureFlagsDto;", "backendconfig_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackendConfigDto {
    private final Integer configExpirySeconds;
    private final Integer eventSampleRate;
    private final FeatureFlagsDto featureFlags;

    public /* synthetic */ BackendConfigDto(Integer num, FeatureFlagsDto featureFlagsDto, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, featureFlagsDto, (i2 & 4) != 0 ? 30 : num2);
    }

    public final Integer getConfigExpirySeconds() {
        return this.configExpirySeconds;
    }

    public final Integer getEventSampleRate() {
        return this.eventSampleRate;
    }

    public final FeatureFlagsDto getFeatureFlags() {
        return this.featureFlags;
    }

    public BackendConfigDto(Integer num, FeatureFlagsDto featureFlagsDto, Integer num2) {
        this.configExpirySeconds = num;
        this.featureFlags = featureFlagsDto;
        this.eventSampleRate = num2;
    }
}
