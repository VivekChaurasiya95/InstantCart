package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzg extends Exception {
    private final int zza;

    public zzg(int i2, String str) {
        super(str);
        this.zza = i2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    public final g zza() {
        if (getCause() == null) {
            LogInstrumentation.w("UserMessagingPlatform", super.getMessage());
        } else {
            LogInstrumentation.w("UserMessagingPlatform", super.getMessage(), getCause());
        }
        return new g(super.getMessage());
    }

    public zzg(int i2, String str, Throwable th) {
        super(str, th);
        this.zza = i2;
    }
}
