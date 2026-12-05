package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzkg {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzkk zzc;

    private zzkg() {
        this.zzb = zzd;
    }

    public static zzkg zza(byte[] bArr, int i2, int i3, boolean z) {
        zzkf zzkfVar = new zzkf(bArr, i3);
        try {
            zzkfVar.zza(i3);
            return zzkfVar;
        } catch (zzlk e2) {
            c.q(e2);
            return null;
        }
    }

    public static int zze(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public abstract double zza() throws IOException;

    public abstract int zza(int i2) throws zzlk;

    public abstract float zzb() throws IOException;

    public abstract void zzb(int i2) throws zzlk;

    public abstract int zzc();

    public abstract void zzc(int i2);

    public abstract int zzd() throws IOException;

    public abstract boolean zzd(int i2) throws IOException;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    public abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zzjs zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;

    public static long zza(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }
}
