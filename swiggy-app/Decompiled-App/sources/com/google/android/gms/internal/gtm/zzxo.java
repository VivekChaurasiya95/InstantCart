package com.google.android.gms.internal.gtm;

import com.google.gson.internal.c;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzxo implements zzze {
    private static final zzxo zza = new zzxo();

    private zzxo() {
    }

    public static zzxo zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzze
    public final zzzd zzb(Class cls) {
        if (!zzxv.class.isAssignableFrom(cls)) {
            c.t("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzzd) zzxv.zzac(cls.asSubclass(zzxv.class)).zzb(3, null, null);
        } catch (Exception e2) {
            b.c("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzze
    public final boolean zzc(Class cls) {
        return zzxv.class.isAssignableFrom(cls);
    }
}
