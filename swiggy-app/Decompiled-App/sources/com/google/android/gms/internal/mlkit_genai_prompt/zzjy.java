package com.google.android.gms.internal.mlkit_genai_prompt;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzjy implements Comparable, Serializable {
    final Comparable zza = "";

    public zzjy(Comparable comparable) {
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzjy) {
            try {
                if (compareTo((zzjy) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza */
    public int compareTo(zzjy zzjyVar) {
        if (zzjyVar == zzjx.zzb) {
            return 1;
        }
        if (zzjyVar == zzjv.zzb) {
            return -1;
        }
        Comparable comparable = zzjyVar.zza;
        int i2 = zzlb.zzc;
        int iCompareTo = "".compareTo("");
        return iCompareTo != 0 ? iCompareTo : Boolean.compare(this instanceof zzjw, zzjyVar instanceof zzjw);
    }

    public abstract void zzc(StringBuilder sb);

    public abstract void zzd(StringBuilder sb);
}
