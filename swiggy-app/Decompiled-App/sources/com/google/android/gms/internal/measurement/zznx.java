package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class zznx<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t);

    public abstract B zza();

    public abstract T zza(T t, T t2);

    public abstract void zza(B b, int i2, int i3);

    public abstract void zza(B b, int i2, long j2);

    public abstract void zza(B b, int i2, zzjs zzjsVar);

    public abstract void zza(B b, int i2, T t);

    public abstract void zza(T t, zzos zzosVar) throws IOException;

    public abstract boolean zza(zzna zznaVar);

    public final boolean zza(B b, zzna zznaVar, int i2) throws IOException {
        int iZzd = zznaVar.zzd();
        int i3 = iZzd >>> 3;
        int i4 = iZzd & 7;
        if (i4 == 0) {
            zzb(b, i3, zznaVar.zzl());
            return true;
        }
        if (i4 == 1) {
            zza(b, i3, zznaVar.zzk());
            return true;
        }
        if (i4 == 2) {
            zza((Object) b, i3, zznaVar.zzp());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw zzlk.zza();
            }
            zza((Object) b, i3, zznaVar.zzf());
            return true;
        }
        B bZza = zza();
        int i5 = 4 | (i3 << 3);
        int i6 = i2 + 1;
        if (i6 >= zza) {
            throw zzlk.zzh();
        }
        while (zznaVar.zzc() != Integer.MAX_VALUE && zza(bZza, zznaVar, i6)) {
        }
        if (i5 != zznaVar.zzd()) {
            throw zzlk.zzb();
        }
        zza(b, i3, zze(bZza));
        return true;
    }

    public abstract int zzb(T t);

    public abstract void zzb(B b, int i2, long j2);

    public abstract void zzb(T t, zzos zzosVar) throws IOException;

    public abstract void zzb(Object obj, B b);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t);

    public abstract T zzd(Object obj);

    public abstract T zze(B b);

    public abstract void zzf(Object obj);
}
