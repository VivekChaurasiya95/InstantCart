package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import defpackage.w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzgyj extends zzgww implements RandomAccess, zzgyz, zzham {
    private static final float[] zza;
    private static final zzgyj zzb;
    private float[] zzc;
    private int zzd;

    static {
        float[] fArr = new float[0];
        zza = fArr;
        zzb = new zzgyj(fArr, 0, false);
    }

    public zzgyj() {
        this(zza, 0, true);
    }

    public static zzgyj zze() {
        return zzb;
    }

    private static int zzj(int i2) {
        return Math.max(((i2 * 3) / 2) + 1, 10);
    }

    private final String zzk(int i2) {
        return w.g(i2, this.zzd, "Index:", ", Size:");
    }

    private final void zzl(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            kotlinx.io.a.i(zzk(i2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        float fFloatValue = ((Float) obj).floatValue();
        zzdJ();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            kotlinx.io.a.i(zzk(i2));
            return;
        }
        int i4 = i2 + 1;
        float[] fArr = this.zzc;
        int length = fArr.length;
        if (i3 < length) {
            System.arraycopy(fArr, i2, fArr, i4, i3 - i2);
        } else {
            float[] fArr2 = new float[zzj(length)];
            System.arraycopy(this.zzc, 0, fArr2, 0, i2);
            System.arraycopy(this.zzc, i2, fArr2, i4, this.zzd - i2);
            this.zzc = fArr2;
        }
        this.zzc[i2] = fFloatValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdJ();
        byte[] bArr = zzgzf.zzb;
        collection.getClass();
        if (!(collection instanceof zzgyj)) {
            return super.addAll(collection);
        }
        zzgyj zzgyjVar = (zzgyj) collection;
        int i2 = zzgyjVar.zzd;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzd;
        if (Integer.MAX_VALUE - i3 < i2) {
            c.e();
            return false;
        }
        int i4 = i3 + i2;
        float[] fArr = this.zzc;
        if (i4 > fArr.length) {
            this.zzc = Arrays.copyOf(fArr, i4);
        }
        System.arraycopy(zzgyjVar.zzc, 0, this.zzc, this.zzd, zzgyjVar.zzd);
        this.zzd = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgyj)) {
            return super.equals(obj);
        }
        zzgyj zzgyjVar = (zzgyj) obj;
        if (this.zzd != zzgyjVar.zzd) {
            return false;
        }
        float[] fArr = zzgyjVar.zzc;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            if (Float.floatToIntBits(this.zzc[i2]) != Float.floatToIntBits(fArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzl(i2);
        return Float.valueOf(this.zzc[i2]);
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.zzc[i2]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i2 = this.zzd;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.zzc[i3] == fFloatValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        zzdJ();
        zzl(i2);
        float[] fArr = this.zzc;
        float f2 = fArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(fArr, i2 + 1, fArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zzdJ();
        if (i3 < i2) {
            kotlinx.io.a.i("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.zzc;
        System.arraycopy(fArr, i3, fArr, i2, this.zzd - i3);
        this.zzd -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zzdJ();
        zzl(i2);
        float[] fArr = this.zzc;
        float f2 = fArr[i2];
        fArr[i2] = fFloatValue;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    public final float zzd(int i2) {
        zzl(i2);
        return this.zzc[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgze
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzgyz zzf(int i2) {
        if (i2 >= this.zzd) {
            return new zzgyj(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        kotlinx.io.a.w();
        return null;
    }

    public final void zzh(float f2) {
        zzdJ();
        int i2 = this.zzd;
        int length = this.zzc.length;
        if (i2 == length) {
            float[] fArr = new float[zzj(length)];
            System.arraycopy(this.zzc, 0, fArr, 0, this.zzd);
            this.zzc = fArr;
        }
        float[] fArr2 = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        fArr2[i3] = f2;
    }

    public final void zzi(int i2) {
        int length = this.zzc.length;
        if (i2 <= length) {
            return;
        }
        if (length == 0) {
            this.zzc = new float[Math.max(i2, 10)];
            return;
        }
        while (length < i2) {
            length = zzj(length);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzgyj(float[] fArr, int i2, boolean z) {
        super(z);
        this.zzc = fArr;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgww, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Float) obj).floatValue());
        return true;
    }
}
