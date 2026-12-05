package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzi extends zzaoo implements zzapo {
    private static final zzi zzb;
    private int zzd;
    private boolean zze;

    static {
        zzi zziVar = new zzi();
        zzb = zziVar;
        zzaoo.zzt(zzi.class, zziVar);
    }

    private zzi() {
    }

    public static zzi zzc() {
        return zzb;
    }

    public static zzi zzd(byte[] bArr, zzaob zzaobVar) throws zzaou {
        return (zzi) zzaoo.zzm(zzb, bArr, zzaobVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzi();
        }
        zzh zzhVar = null;
        if (i3 == 4) {
            return new zzg(zzhVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final boolean zze() {
        return this.zze;
    }
}
