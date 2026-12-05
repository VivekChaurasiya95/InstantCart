package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzdf extends zzdk {
    private final int zza;

    public zzdf(int i2) {
        this.zza = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzdk) && this.zza == ((zzdk) obj).zza();
    }

    public final int hashCode() {
        return this.zza ^ 1000003;
    }

    public final String toString() {
        return l.r(new StringBuilder("TokenInfo{tokenCount="), this.zza, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdk
    public final int zza() {
        return this.zza;
    }
}
