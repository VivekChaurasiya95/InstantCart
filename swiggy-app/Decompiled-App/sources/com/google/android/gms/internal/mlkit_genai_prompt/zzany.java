package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzany extends zzaoo implements zzapo {
    private static final zzany zzb;
    private long zzd;
    private int zze;

    static {
        zzany zzanyVar = new zzany();
        zzb = zzanyVar;
        zzaoo.zzt(zzany.class, zzanyVar);
    }

    private zzany() {
    }

    public static zzany zzd() {
        return zzb;
    }

    public final long zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return new zzapw(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzany();
        }
        zzanx zzanxVar = null;
        if (i3 == 4) {
            return new zzanw(zzanxVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
