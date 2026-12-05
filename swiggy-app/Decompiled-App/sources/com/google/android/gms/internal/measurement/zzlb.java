package com.google.android.gms.internal.measurement;

import androidx.appcompat.widget.a1;
import com.google.gson.internal.c;
import defpackage.w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzlb extends zzjm<Float> implements zzll<Float>, zzmx, RandomAccess {
    private float[] zza;
    private int zzb;

    static {
        new zzlb(new float[0], 0, false);
    }

    public zzlb() {
        this(new float[10], 0, true);
    }

    private final String zzc(int i2) {
        return w.g(i2, this.zzb, "Index:", ", Size:");
    }

    private final void zzd(int i2) {
        if (i2 < 0 || i2 >= this.zzb) {
            a.i(zzc(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzb)) {
            a.i(zzc(i2));
            return;
        }
        float[] fArr = this.zza;
        if (i3 < fArr.length) {
            System.arraycopy(fArr, i2, fArr, i2 + 1, i3 - i2);
        } else {
            float[] fArr2 = new float[a1.d(i3, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            System.arraycopy(this.zza, i2, fArr2, i2 + 1, this.zzb - i2);
            this.zza = fArr2;
        }
        this.zza[i2] = fFloatValue;
        this.zzb++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        zza();
        zzle.zza(collection);
        if (!(collection instanceof zzlb)) {
            return super.addAll(collection);
        }
        zzlb zzlbVar = (zzlb) collection;
        int i2 = zzlbVar.zzb;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzb;
        if (Integer.MAX_VALUE - i3 < i2) {
            c.e();
            return false;
        }
        int i4 = i3 + i2;
        float[] fArr = this.zza;
        if (i4 > fArr.length) {
            this.zza = Arrays.copyOf(fArr, i4);
        }
        System.arraycopy(zzlbVar.zza, 0, this.zza, this.zzb, zzlbVar.zzb);
        this.zzb = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzlb)) {
            return super.equals(obj);
        }
        zzlb zzlbVar = (zzlb) obj;
        if (this.zzb != zzlbVar.zzb) {
            return false;
        }
        float[] fArr = zzlbVar.zza;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            if (Float.floatToIntBits(this.zza[i2]) != Float.floatToIntBits(fArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        return Float.valueOf(zzb(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.zza[i2]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.zza[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zza();
        zzd(i2);
        float[] fArr = this.zza;
        float f2 = fArr[i2];
        int i3 = this.zzb;
        if (i2 < i3 - 1) {
            System.arraycopy(fArr, i2 + 1, fArr, i2, (i3 - i2) - 1);
        }
        this.zzb--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zza();
        if (i3 < i2) {
            a.i("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.zza;
        System.arraycopy(fArr, i3, fArr, i2, this.zzb - i3);
        this.zzb -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        zzd(i2);
        float[] fArr = this.zza;
        float f2 = fArr[i2];
        fArr[i2] = fFloatValue;
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    public final void zza(float f2) {
        zza();
        int i2 = this.zzb;
        float[] fArr = this.zza;
        if (i2 == fArr.length) {
            float[] fArr2 = new float[a1.d(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.zza = fArr2;
        }
        float[] fArr3 = this.zza;
        int i3 = this.zzb;
        this.zzb = i3 + 1;
        fArr3[i3] = f2;
    }

    public final float zzb(int i2) {
        zzd(i2);
        return this.zza[i2];
    }

    private zzlb(float[] fArr, int i2, boolean z) {
        super(z);
        this.zza = fArr;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzll<Float> zza(int i2) {
        if (i2 >= this.zzb) {
            return new zzlb(Arrays.copyOf(this.zza, i2), this.zzb, true);
        }
        a.w();
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Float) obj).floatValue());
        return true;
    }
}
