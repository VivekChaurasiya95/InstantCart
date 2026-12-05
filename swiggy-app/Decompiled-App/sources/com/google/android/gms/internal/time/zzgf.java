package com.google.android.gms.internal.time;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzgf extends zzfs {
    private static final Set zza;
    private static final zzfb zzb;
    private static final zzgc zzc;
    private final String zzd;
    private final Level zze;
    private final Set zzf;
    private final zzfb zzg;
    private final int zzh;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzdd.zza, zzeg.zza, zzeh.zza)));
        zza = setUnmodifiableSet;
        zzb = zzfe.zza(setUnmodifiableSet).zzd();
        zzc = new zzgc();
    }

    public /* synthetic */ zzgf(String str, String str2, boolean z, int i2, Level level, Set set, zzfb zzfbVar, zzge zzgeVar) {
        super(str2);
        this.zzd = zzfx.zza("", str2, true);
        this.zzh = 2;
        this.zze = level;
        this.zzf = set;
        this.zzg = zzfbVar;
    }

    public static zzgc zzf() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    public static void zzi(zzen zzenVar, String str, int i2, Level level, Set set, zzfb zzfbVar) {
        StringBuilder sb;
        String string;
        Boolean bool = (Boolean) zzenVar.zzg().zzc(zzeh.zza);
        if (bool == null || !bool.booleanValue()) {
            zzfm zzfmVarZzh = zzfm.zzh(zzfp.zzf(), zzenVar.zzg());
            boolean z = zzenVar.zzj().intValue() < level.intValue();
            if (z) {
                sb = new StringBuilder();
                if (zzeo.zza(2, zzenVar.zzf(), sb)) {
                    sb.append(" ");
                }
                if (z) {
                    zzei.zzb(zzenVar, sb);
                    int i3 = zzfq.zza;
                    zzem zzemVar = new zzem("[CONTEXT ", " ]", sb);
                    zzfmVarZzh.zzc(zzfbVar, zzemVar);
                    zzemVar.zzb();
                } else {
                    zzei.zzb(zzenVar, sb);
                    int i4 = zzfq.zza;
                    zzem zzemVar2 = new zzem("[CONTEXT ", " ]", sb);
                    zzfmVarZzh.zzc(zzfbVar, zzemVar2);
                    zzemVar2.zzb();
                }
                string = sb.toString();
            } else {
                int i5 = zzfq.zza;
                if (zzenVar.zzh() == null && zzfmVarZzh.zza() <= set.size() && set.containsAll(zzfmVarZzh.zzb())) {
                    string = zzer.zza(zzenVar.zzi());
                } else {
                    sb = new StringBuilder();
                    if (zzeo.zza(2, zzenVar.zzf(), sb)) {
                        sb.append(" ");
                    }
                    if (z || zzenVar.zzh() == null) {
                        zzei.zzb(zzenVar, sb);
                        int i6 = zzfq.zza;
                        zzem zzemVar3 = new zzem("[CONTEXT ", " ]", sb);
                        zzfmVarZzh.zzc(zzfbVar, zzemVar3);
                        zzemVar3.zzb();
                    } else {
                        sb.append("(REDACTED) ");
                        sb.append(zzenVar.zzh().zzb());
                    }
                    string = sb.toString();
                }
            }
            Throwable th = (Throwable) zzenVar.zzg().zzc(zzdd.zza);
            int iZzb = zzfx.zzb(zzenVar.zzj());
            if (iZzb == 2) {
                LogInstrumentation.v(str, string, th);
                return;
            }
            if (iZzb == 3) {
                LogInstrumentation.d(str, string, th);
                return;
            }
            if (iZzb == 4) {
                LogInstrumentation.i(str, string, th);
            } else if (iZzb != 5) {
                LogInstrumentation.e(str, string, th);
            } else {
                LogInstrumentation.w(str, string, th);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final void zzb(zzen zzenVar) {
        zzi(zzenVar, this.zzd, 2, this.zze, this.zzf, this.zzg);
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final boolean zzc(Level level) {
        String str = this.zzd;
        int iZzb = zzfx.zzb(level);
        return Log.isLoggable(str, iZzb) || Log.isLoggable("all", iZzb);
    }
}
