package com.google.android.gms.internal.gtm;

import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzxi {
    private static final zzxg zza = new zzxh();
    private static final zzxg zzb;

    static {
        zzxg zzxgVar = null;
        try {
            zzxgVar = (zzxg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        zzb = zzxgVar;
    }

    public static zzxg zza() {
        zzxg zzxgVar = zzb;
        if (zzxgVar != null) {
            return zzxgVar;
        }
        e.f("Protobuf runtime is not correctly loaded.");
        return null;
    }

    public static zzxg zzb() {
        return zza;
    }
}
