package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzapv extends zzanc implements RandomAccess {
    private static final Object[] zza;
    private static final zzapv zzb;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] objArr = new Object[0];
        zza = objArr;
        zzb = new zzapv(objArr, 0, false);
    }

    public zzapv() {
        this(zza, 0, true);
    }

    public static zzapv zze() {
        return zzb;
    }

    private static int zzf(int i2) {
        return Math.max(((i2 * 3) / 2) + 1, 10);
    }

    private final String zzg(int i2) {
        return w.g(i2, this.zzd, "Index:", ", Size:");
    }

    private final void zzh(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            kotlinx.io.a.i(zzg(i2));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            kotlinx.io.a.i(zzg(i2));
            return;
        }
        int i4 = i2 + 1;
        Object[] objArr = this.zzc;
        int length = objArr.length;
        if (i3 < length) {
            System.arraycopy(objArr, i2, objArr, i4, i3 - i2);
        } else {
            Object[] objArr2 = new Object[zzf(length)];
            System.arraycopy(this.zzc, 0, objArr2, 0, i2);
            System.arraycopy(this.zzc, i2, objArr2, i4, this.zzd - i2);
            this.zzc = objArr2;
        }
        this.zzc[i2] = obj;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i2 = this.zzd;
        if (i2 != list.size()) {
            return false;
        }
        if (!(obj instanceof zzapv)) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (!this.zzc[i3].equals(list.get(i3))) {
                    return false;
                }
            }
            return true;
        }
        zzapv zzapvVar = (zzapv) obj;
        for (int i4 = 0; i4 < i2; i4++) {
            if (!this.zzc[i4].equals(zzapvVar.zzc[i4])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        zzh(i2);
        return this.zzc[i2];
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = this.zzd;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode = (iHashCode * 31) + this.zzc[i3].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        zza();
        zzh(i2);
        Object[] objArr = this.zzc;
        Object obj = objArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        zza();
        zzh(i2);
        Object[] objArr = this.zzc;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaos
    public final /* bridge */ /* synthetic */ zzaos zzd(int i2) {
        if (i2 >= this.zzd) {
            return new zzapv(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        kotlinx.io.a.w();
        return null;
    }

    private zzapv(Object[] objArr, int i2, boolean z) {
        super(z);
        this.zzc = objArr;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzanc, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zza();
        int i2 = this.zzd;
        int length = this.zzc.length;
        if (i2 == length) {
            this.zzc = Arrays.copyOf(this.zzc, zzf(length));
        }
        Object[] objArr = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
