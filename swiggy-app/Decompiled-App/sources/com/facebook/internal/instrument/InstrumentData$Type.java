package com.facebook.internal.instrument;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"com/facebook/internal/instrument/InstrumentData$Type", "", "Lcom/facebook/internal/instrument/InstrumentData$Type;", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "getLogPrefix", "logPrefix", "Unknown", "Analysis", "AnrReport", "CrashReport", "CrashShield", "ThreadCheck", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum InstrumentData$Type {
    Unknown,
    Analysis,
    AnrReport,
    CrashReport,
    CrashShield,
    ThreadCheck;

    @NotNull
    public final String getLogPrefix() {
        int i2 = a.f16281a[ordinal()];
        if (i2 == 1) {
            return "analysis_log_";
        }
        if (i2 == 2) {
            return "anr_log_";
        }
        if (i2 == 3) {
            return "crash_log_";
        }
        if (i2 != 4) {
            return i2 != 5 ? "Unknown" : "thread_check_log_";
        }
        return "shield_log_";
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        int i2 = a.f16281a[ordinal()];
        if (i2 == 1) {
            return "Analysis";
        }
        if (i2 == 2) {
            return "AnrReport";
        }
        if (i2 == 3) {
            return "CrashReport";
        }
        if (i2 != 4) {
            return i2 != 5 ? "Unknown" : "ThreadCheck";
        }
        return "CrashShield";
    }
}
