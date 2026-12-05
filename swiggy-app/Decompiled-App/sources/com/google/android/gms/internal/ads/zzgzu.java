package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
final class zzgzu implements zzhab {
    private final zzhab[] zza;

    public zzgzu(zzhab... zzhabVarArr) {
        this.zza = zzhabVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final zzhaa zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzhab zzhabVar = this.zza[i2];
            if (zzhabVar.zzc(cls)) {
                return zzhabVar.zzb(cls);
            }
        }
        kotlinx.io.a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final boolean zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
