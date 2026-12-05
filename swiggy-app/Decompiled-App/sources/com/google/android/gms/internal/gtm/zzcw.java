package com.google.android.gms.internal.gtm;

import com.google.android.gms.analytics.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcw implements d {
    private int zza = 2;
    private boolean zzb;

    public final void error(Exception exc) {
    }

    @Override // com.google.android.gms.analytics.d
    public final int getLogLevel() {
        return this.zza;
    }

    public final void info(String str) {
    }

    public final void setLogLevel(int i2) {
        this.zza = i2;
        if (this.zzb) {
            return;
        }
        zzev zzevVar = zzew.zzc;
        LogInstrumentation.i((String) zzevVar.zzb(), "Logger is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag." + ((String) zzevVar.zzb()) + " DEBUG");
        this.zzb = true;
    }

    @Override // com.google.android.gms.analytics.d
    public final void verbose(String str) {
    }

    @Override // com.google.android.gms.analytics.d
    public final void warn(String str) {
    }

    @Override // com.google.android.gms.analytics.d
    public final void error(String str) {
    }
}
