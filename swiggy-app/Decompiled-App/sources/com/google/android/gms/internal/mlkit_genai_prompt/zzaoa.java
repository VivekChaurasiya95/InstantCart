package com.google.android.gms.internal.mlkit_genai_prompt;

import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes4.dex */
final class zzaoa {
    private final Object zza;
    private final int zzb;

    public zzaoa(Object obj, int i2) {
        this.zza = obj;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaoa)) {
            return false;
        }
        zzaoa zzaoaVar = (zzaoa) obj;
        return this.zza == zzaoaVar.zza && this.zzb == zzaoaVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) + this.zzb;
    }
}
