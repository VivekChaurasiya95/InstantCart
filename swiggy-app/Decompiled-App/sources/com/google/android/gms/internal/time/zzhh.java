package com.google.android.gms.internal.time;

import java.io.Closeable;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhh implements Closeable {
    private static final ThreadLocal zza = new zzhg();
    private int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzhh zzc() {
        zzhh zzhhVarZzd = zzd();
        int i2 = zzhhVarZzd.zzb + 1;
        zzhhVarZzd.zzb = i2;
        if (i2 != 0) {
            return zzhhVarZzd;
        }
        a.d("Overflow of RecursionDepth (possible error in core library)");
        return null;
    }

    private static zzhh zzd() {
        return (zzhh) zza.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.zzb;
        if (i2 > 0) {
            this.zzb = i2 - 1;
        } else {
            a.d("Mismatched calls to RecursionDepth (possible error in core library)");
        }
    }

    public final int zzb() {
        return this.zzb;
    }
}
