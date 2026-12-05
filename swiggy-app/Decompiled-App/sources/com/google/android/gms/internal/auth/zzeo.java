package com.google.android.gms.internal.auth;

import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzeo {
    private static final zzem zza = new zzen();
    private static final zzem zzb;

    static {
        zzem zzemVar = null;
        try {
            zzemVar = (zzem) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zzb = zzemVar;
    }

    public static zzem zza() {
        zzem zzemVar = zzb;
        if (zzemVar != null) {
            return zzemVar;
        }
        e.f("Protobuf runtime is not correctly loaded.");
        return null;
    }

    public static zzem zzb() {
        return zza;
    }
}
