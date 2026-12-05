package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.analytics.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
@Deprecated
public final class zzfc {
    private static volatile d zza = new zzcw();

    public static d zza() {
        return zza;
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zzb(String str, Object obj) {
        String string;
        zzfd zzfdVarZza = zzfd.zza();
        if (zzfdVarZza != null) {
            zzfdVarZza.zzJ(str, obj);
        } else if (zzf(3)) {
            if (obj != null) {
                StringBuilder sbZ = l.z(str, ":");
                sbZ.append((String) obj);
                string = sbZ.toString();
            } else {
                string = str;
            }
            LogInstrumentation.e((String) zzew.zzc.zzb(), string);
        }
        d dVar = zza;
        if (dVar != null) {
            dVar.error(str);
        }
    }

    public static void zzc(d dVar) {
        zza = dVar;
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zzd(String str) {
        zzfd zzfdVarZza = zzfd.zza();
        if (zzfdVarZza != null) {
            zzfdVarZza.zzN(str);
        } else if (zzf(0)) {
            LogInstrumentation.v((String) zzew.zzc.zzb(), str);
        }
        d dVar = zza;
        if (dVar != null) {
            dVar.verbose(str);
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zze(String str) {
        zzfd zzfdVarZza = zzfd.zza();
        if (zzfdVarZza != null) {
            zzfdVarZza.zzQ(str);
        } else if (zzf(2)) {
            LogInstrumentation.w((String) zzew.zzc.zzb(), str);
        }
        d dVar = zza;
        if (dVar != null) {
            dVar.warn(str);
        }
    }

    public static boolean zzf(int i2) {
        return zza != null && zza.getLogLevel() <= i2;
    }
}
