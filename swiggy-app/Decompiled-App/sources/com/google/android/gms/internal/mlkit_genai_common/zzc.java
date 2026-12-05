package com.google.android.gms.internal.mlkit_genai_common;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzc extends zzb {
    private final Object zza;

    public zzc(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzc) {
            return this.zza.equals(((zzc) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return w.D("Optional.of(", this.zza.toString(), ")");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_common.zzb
    public final Object zza(Object obj) {
        return this.zza;
    }
}
