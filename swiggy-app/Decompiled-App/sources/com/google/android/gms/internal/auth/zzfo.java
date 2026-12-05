package com.google.android.gms.internal.auth;

import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzfo implements zzfv {
    private final zzfv[] zza;

    public zzfo(zzfv... zzfvVarArr) {
        this.zza = zzfvVarArr;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final zzfu zzb(Class cls) {
        zzfv[] zzfvVarArr = this.zza;
        for (int i2 = 0; i2 < 2; i2++) {
            zzfv zzfvVar = zzfvVarArr[i2];
            if (zzfvVar.zzc(cls)) {
                return zzfvVar.zzb(cls);
            }
        }
        a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final boolean zzc(Class cls) {
        zzfv[] zzfvVarArr = this.zza;
        for (int i2 = 0; i2 < 2; i2++) {
            if (zzfvVarArr[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
