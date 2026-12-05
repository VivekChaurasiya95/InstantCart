package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzani extends zzanj {
    final /* synthetic */ zzanp zza;
    private int zzb;
    private final int zzc;

    public zzani(zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        this.zza = zzanpVar;
        this.zzb = 0;
        this.zzc = zzanpVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanl
    public final byte zza() {
        int i2 = this.zzb;
        if (i2 < this.zzc) {
            this.zzb = i2 + 1;
            return this.zza.zza(i2);
        }
        retrofit2.b.a();
        return (byte) 0;
    }
}
