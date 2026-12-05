package com.google.android.gms.internal.measurement;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzma implements zzmi {
    private zzmi[] zza;

    public zzma(zzmi... zzmiVarArr) {
        this.zza = zzmiVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final zzmj zza(Class<?> cls) {
        for (zzmi zzmiVar : this.zza) {
            if (zzmiVar.zzb(cls)) {
                return zzmiVar.zza(cls);
            }
        }
        a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final boolean zzb(Class<?> cls) {
        for (zzmi zzmiVar : this.zza) {
            if (zzmiVar.zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
