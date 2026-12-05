package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzjx extends zzjy {
    private static final zzjx zzb = new zzjx();

    private zzjx() {
        super("");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "-∞";
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy, java.lang.Comparable
    /* JADX INFO: renamed from: zza */
    public final int compareTo(zzjy zzjyVar) {
        return zzjyVar == this ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final void zzc(StringBuilder sb) {
        sb.append("(-∞");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzjy
    public final void zzd(StringBuilder sb) {
        throw new AssertionError();
    }
}
