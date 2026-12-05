package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzld implements zzmi {
    private static final zzld zza = new zzld();

    private zzld() {
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final zzmj zza(Class<?> cls) {
        if (!zzlc.class.isAssignableFrom(cls)) {
            c.t("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzmj) zzlc.zza(cls.asSubclass(zzlc.class)).zza(zzlc.zze.zzc, (Object) null, (Object) null);
        } catch (Exception e2) {
            b.c("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final boolean zzb(Class<?> cls) {
        return zzlc.class.isAssignableFrom(cls);
    }

    public static zzld zza() {
        return zza;
    }
}
