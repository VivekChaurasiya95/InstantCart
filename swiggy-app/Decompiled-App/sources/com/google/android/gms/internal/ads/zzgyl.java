package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzgyl implements zzhab {
    private static final zzgyl zza = new zzgyl();

    private zzgyl() {
    }

    public static zzgyl zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final zzhaa zzb(Class cls) {
        if (!zzgys.class.isAssignableFrom(cls)) {
            c.t("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzhaa) zzgys.zzbh(cls.asSubclass(zzgys.class)).zzbO();
        } catch (Exception e2) {
            b.c("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhab
    public final boolean zzc(Class cls) {
        return zzgys.class.isAssignableFrom(cls);
    }
}
