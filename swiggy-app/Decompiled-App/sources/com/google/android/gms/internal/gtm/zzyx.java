package com.google.android.gms.internal.gtm;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzyx implements zzze {
    private final zzze[] zza;

    public zzyx(zzze... zzzeVarArr) {
        this.zza = zzzeVarArr;
    }

    @Override // com.google.android.gms.internal.gtm.zzze
    public final zzzd zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzze zzzeVar = this.zza[i2];
            if (zzzeVar.zzc(cls)) {
                return zzzeVar.zzb(cls);
            }
        }
        a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.gtm.zzze
    public final boolean zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
