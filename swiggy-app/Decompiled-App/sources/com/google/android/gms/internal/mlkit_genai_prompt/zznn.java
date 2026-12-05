package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes.dex */
final class zznn implements zzns {
    private final int zza;
    private final zznr zzb;

    public zznn(int i2, zznr zznrVar) {
        this.zza = i2;
        this.zzb = zznrVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzns.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzns)) {
            return false;
        }
        zzns zznsVar = (zzns) obj;
        return this.zza == zznsVar.zza() && this.zzb.equals(zznsVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzns
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzns
    public final zznr zzb() {
        return this.zzb;
    }
}
