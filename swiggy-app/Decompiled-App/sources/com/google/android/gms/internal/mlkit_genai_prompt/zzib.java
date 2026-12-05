package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzib extends zzaoo implements zzapo {
    private static final zzib zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzib zzibVar = new zzib();
        zzb = zzibVar;
        zzaoo.zzt(zzib.class, zzibVar);
    }

    private zzib() {
    }

    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzib();
        }
        zzie zzieVar = null;
        if (i3 == 4) {
            return new zzia(zzieVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int zzc() {
        return this.zze;
    }
}
