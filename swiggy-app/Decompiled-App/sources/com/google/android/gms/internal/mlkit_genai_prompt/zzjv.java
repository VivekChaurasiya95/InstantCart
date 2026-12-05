package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzjv extends zzjy {
    private static final zzjv zzb = new zzjv();

    private zzjv() {
        super("");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "+∞";
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy, java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzjy zzjyVar) {
        return zzjyVar == this ? 0 : 1;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final void zzc(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final void zzd(StringBuilder sb) {
        sb.append("+∞)");
    }
}
