package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
public class zzbef {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbef(String str, Object obj, int i2) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i2;
    }

    public static zzbef zza(String str, double d2) {
        return new zzbef(str, Double.valueOf(d2), 3);
    }

    public static zzbef zzb(String str, long j2) {
        return new zzbef(str, Long.valueOf(j2), 2);
    }

    public static zzbef zzc(String str, String str2) {
        return new zzbef("gad:dynamite_module:experiment_id", "", 4);
    }

    public static zzbef zzd(String str, boolean z) {
        return new zzbef(str, Boolean.valueOf(z), 1);
    }

    public final Object zze() {
        zzbfk zzbfkVarZza = zzbfm.zza();
        if (zzbfkVarZza == null) {
            if (zzbfm.zzb() != null) {
                zzbfm.zzb().zza();
            }
            return this.zzb;
        }
        int i2 = this.zzc - 1;
        if (i2 == 0) {
            return zzbfkVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i2 == 1) {
            return zzbfkVarZza.zzc(this.zza, ((Long) this.zzb).longValue());
        }
        String str = this.zza;
        return i2 != 2 ? zzbfkVarZza.zzd(str, (String) this.zzb) : zzbfkVarZza.zzb(str, ((Double) this.zzb).doubleValue());
    }
}
