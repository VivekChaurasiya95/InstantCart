package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzc extends zzaoo implements zzapo {
    private static final zzc zzb;
    private int zzd;
    private int zze;

    static {
        zzc zzcVar = new zzc();
        zzb = zzcVar;
        zzaoo.zzt(zzc.class, zzcVar);
    }

    private zzc() {
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzaqv.zza()});
        }
        if (i3 == 3) {
            return new zzc();
        }
        zzb zzbVar = null;
        if (i3 == 4) {
            return new zza(zzbVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
