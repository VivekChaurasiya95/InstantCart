package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzlj extends zzkp {
    static final zzlj zza;
    private static final Object[] zzd;
    final transient Object[] zzb;
    final transient Object[] zzc;
    private final transient int zze;
    private final transient int zzf;
    private final transient int zzg;

    static {
        Object[] objArr = new Object[0];
        zzd = objArr;
        zza = new zzlj(objArr, 0, objArr, 0, 0);
    }

    public zzlj(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.zzb = objArr;
        this.zze = i2;
        this.zzc = objArr2;
        this.zzf = i3;
        this.zzg = i4;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.zzc;
            if (objArr.length != 0) {
                int iZza = zzka.zza(obj.hashCode());
                while (true) {
                    int i2 = iZza & this.zzf;
                    Object obj2 = objArr[i2];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iZza = i2 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzd().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zza(Object[] objArr, int i2) {
        Object[] objArr2 = this.zzb;
        int i3 = this.zzg;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp, com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    /* JADX INFO: renamed from: zze */
    public final zzlp iterator() {
        return zzd().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkd
    public final Object[] zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp
    public final zzki zzi() {
        return zzki.zzj(this.zzb, this.zzg);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzkp
    public final boolean zzk() {
        return true;
    }
}
