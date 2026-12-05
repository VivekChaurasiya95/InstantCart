package com.google.android.gms.internal.gtm;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.c;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfi {
    final /* synthetic */ zzfj zza;
    private final String zzb;
    private final long zzc;

    public /* synthetic */ zzfi(zzfj zzfjVar, String str, long j2, zzfh zzfhVar) {
        this.zza = zzfjVar;
        c0.f("monitoring");
        c0.a(j2 > 0);
        this.zzb = "monitoring";
        this.zzc = j2;
    }

    private final long zzd() {
        return this.zza.zza.getLong(zzf(), 0L);
    }

    private final String zze() {
        return this.zzb.concat(":count");
    }

    private final String zzf() {
        return this.zzb.concat(":start");
    }

    private final void zzg() {
        ((c) this.zza.zzC()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zza.zza.edit();
        editorEdit.remove(zze());
        editorEdit.remove(zzb());
        editorEdit.putLong(zzf(), jCurrentTimeMillis);
        editorEdit.commit();
    }

    public final Pair zza() {
        long jAbs;
        long jZzd = zzd();
        if (jZzd == 0) {
            jAbs = 0;
        } else {
            ((c) this.zza.zzC()).getClass();
            jAbs = Math.abs(jZzd - System.currentTimeMillis());
        }
        long j2 = this.zzc;
        if (jAbs < j2) {
            return null;
        }
        if (jAbs > j2 + j2) {
            zzg();
            return null;
        }
        String string = this.zza.zza.getString(zzb(), null);
        long j3 = this.zza.zza.getLong(zze(), 0L);
        zzg();
        if (string == null || j3 <= 0) {
            return null;
        }
        return new Pair(string, Long.valueOf(j3));
    }

    public final String zzb() {
        return this.zzb.concat(":value");
    }

    public final void zzc(String str) {
        if (zzd() == 0) {
            zzg();
        }
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            try {
                long j2 = this.zza.zza.getLong(zze(), 0L);
                if (j2 <= 0) {
                    SharedPreferences.Editor editorEdit = this.zza.zza.edit();
                    editorEdit.putString(zzb(), str);
                    editorEdit.putLong(zze(), 1L);
                    editorEdit.apply();
                    return;
                }
                long leastSignificantBits = UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
                long j3 = j2 + 1;
                long j4 = Long.MAX_VALUE / j3;
                SharedPreferences.Editor editorEdit2 = this.zza.zza.edit();
                if (leastSignificantBits < j4) {
                    editorEdit2.putString(zzb(), str);
                }
                editorEdit2.putLong(zze(), j3);
                editorEdit2.apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
