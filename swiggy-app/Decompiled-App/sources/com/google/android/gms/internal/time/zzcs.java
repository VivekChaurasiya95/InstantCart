package com.google.android.gms.internal.time;

import com.google.android.gms.internal.time.zzdn;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzcs<API extends zzdn<API>> {
    private final zzep zza;

    public zzcs(zzep zzepVar) {
        this.zza = zzepVar;
    }

    private static void zzb(String str, zzen zzenVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(zzenVar.zze() / Constants.Network.MAX_PAYLOAD_SIZE)));
        sb.append(": logging error [");
        zzeo.zza(1, zzenVar.zzf(), sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    public abstract zzdn zza(Level level);

    public final zzdn zzc() {
        return zza(Level.WARNING);
    }

    public final void zzd(zzen zzenVar) {
        try {
            zzhh zzhhVarZzc = zzhh.zzc();
            try {
                if (zzhhVarZzc.zzb() <= 100) {
                    this.zza.zzb(zzenVar);
                } else {
                    zzb("unbounded recursion in log statement", zzenVar);
                }
                zzhhVarZzc.close();
            } catch (Throwable th) {
                if (zzhhVarZzc != null) {
                    try {
                        zzhhVarZzc.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (RuntimeException e2) {
            try {
                this.zza.zza(e2, zzenVar);
            } catch (zzeq e3) {
                throw e3;
            } catch (RuntimeException e4) {
                zzb(w.m(e4.getClass().getName(), ComposeSessionReplayConstants.Formats.COLON_SPACE, e4.getMessage()), zzenVar);
                try {
                    e4.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    public final boolean zze(Level level) {
        return this.zza.zzc(level);
    }
}
