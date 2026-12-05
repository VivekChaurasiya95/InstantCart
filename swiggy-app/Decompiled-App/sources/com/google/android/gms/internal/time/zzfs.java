package com.google.android.gms.internal.time;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public abstract class zzfs extends zzep {
    private final String zza;

    public zzfs(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.time.zzep
    public void zza(RuntimeException runtimeException, zzen zzenVar) {
        LogInstrumentation.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public String zzd() {
        return this.zza;
    }
}
