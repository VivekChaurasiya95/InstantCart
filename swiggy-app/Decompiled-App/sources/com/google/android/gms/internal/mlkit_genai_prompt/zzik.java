package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class zzik {
    public static final zzik zza;
    private final boolean zzb;
    private final boolean zzc = false;
    private final zzki zzd;
    private final zzki zze;

    static {
        zzil zzilVar = null;
        zzij zzijVar = new zzij(zzilVar);
        zzijVar.zzb();
        zza = zzijVar.zzd();
        zzij zzijVar2 = new zzij(zzilVar);
        zzijVar2.zzb();
        zzijVar2.zza(new zzii());
        zzijVar2.zzd();
        zzij zzijVar3 = new zzij(zzilVar);
        zzijVar3.zzc();
        zzijVar3.zzd();
    }

    public /* synthetic */ zzik(boolean z, boolean z2, zzki zzkiVar, zzki zzkiVar2, zzil zzilVar) {
        this.zzb = z;
        this.zzd = zzkiVar;
        this.zze = zzkiVar2;
    }

    public static /* bridge */ /* synthetic */ boolean zza(zzik zzikVar) {
        boolean z = zzikVar.zzc;
        return false;
    }

    public static /* bridge */ /* synthetic */ int zzc(zzik zzikVar, Context context, zzin zzinVar) {
        zzki zzkiVar = zzikVar.zzd;
        int size = zzkiVar.size();
        int i2 = 0;
        while (i2 < size) {
            int iZza = ((zzio) zzkiVar.get(i2)).zza(context, zzinVar, zzikVar.zzb) - 1;
            i2++;
            if (iZza == 1) {
                return 2;
            }
        }
        return 3;
    }

    public static /* bridge */ /* synthetic */ int zzd(zzik zzikVar, Context context, String str) {
        zzki zzkiVar = zzikVar.zze;
        int size = zzkiVar.size();
        int i2 = 0;
        while (i2 < size) {
            int iZza = ((zzif) zzkiVar.get(i2)).zza();
            int i3 = iZza - 1;
            if (iZza == 0) {
                throw null;
            }
            i2++;
            if (i3 == 0) {
                return 1;
            }
            if (i3 == 1) {
                return 2;
            }
        }
        return 3;
    }
}
