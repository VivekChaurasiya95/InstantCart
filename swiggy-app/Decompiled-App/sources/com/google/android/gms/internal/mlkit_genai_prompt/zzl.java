package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzl extends zzaoo implements zzapo {
    private static final zzl zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private float zzh;
    private float zzi;
    private float zzj;

    static {
        zzl zzlVar = new zzl();
        zzb = zzlVar;
        zzaoo.zzt(zzl.class, zzlVar);
    }

    private zzl() {
    }

    public static zzl zzf() {
        return zzb;
    }

    public final float zza() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaoo
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaoo.zzq(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzd", "zze", zzarb.zza(), "zzf", zzaqz.zza(), "zzg", zzaqx.zza(), "zzh", "zzi", "zzj"});
        }
        if (i3 == 3) {
            return new zzl();
        }
        zzk zzkVar = null;
        if (i3 == 4) {
            return new zzj(zzkVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final float zzc() {
        return this.zzh;
    }

    public final float zzd() {
        return this.zzj;
    }

    public final int zzg() {
        int iZzb = zzaqx.zzb(this.zzg);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }

    public final int zzh() {
        int iZzb = zzaqz.zzb(this.zzf);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }

    public final int zzi() {
        int iZzb = zzarb.zzb(this.zze);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }
}
