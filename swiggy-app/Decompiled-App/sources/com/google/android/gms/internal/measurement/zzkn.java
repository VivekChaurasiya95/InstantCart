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
final class zzkn extends zzjm<Double> implements zzll<Double>, zzmx, RandomAccess {
    private double[] zza;
    private int zzb;

    static {
        new zzkn(new double[0], 0, false);
    }

    public zzkn() {
        this(new double[10], 0, true);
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
        double dDoubleValue = ((Double) obj).doubleValue();
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzb)) {
            a.i(zzc(i2));
            return;
        }
        double[] dArr = this.zza;
        if (i3 < dArr.length) {
            System.arraycopy(dArr, i2, dArr, i2 + 1, i3 - i2);
        } else {
            double[] dArr2 = new double[a1.d(i3, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            System.arraycopy(this.zza, i2, dArr2, i2 + 1, this.zzb - i2);
            this.zza = dArr2;
        }
        this.zza[i2] = dDoubleValue;
        this.zzb++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        zza();
        zzle.zza(collection);
        if (!(collection instanceof zzkn)) {
            return super.addAll(collection);
        }
        zzkn zzknVar = (zzkn) collection;
        int i2 = zzknVar.zzb;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzb;
        if (Integer.MAX_VALUE - i3 < i2) {
            c.e();
            return false;
        }
        int i4 = i3 + i2;
        double[] dArr = this.zza;
        if (i4 > dArr.length) {
            this.zza = Arrays.copyOf(dArr, i4);
        }
        System.arraycopy(zzknVar.zza, 0, this.zza, this.zzb, zzknVar.zzb);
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
        if (!(obj instanceof zzkn)) {
            return super.equals(obj);
        }
        zzkn zzknVar = (zzkn) obj;
        if (this.zzb != zzknVar.zzb) {
            return false;
        }
        double[] dArr = zzknVar.zza;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            if (Double.doubleToLongBits(this.zza[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        return Double.valueOf(zzb(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZza = 1;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            iZza = (iZza * 31) + zzle.zza(Double.doubleToLongBits(this.zza[i2]));
        }
        return iZza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.zza[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zza();
        zzd(i2);
        double[] dArr = this.zza;
        double d2 = dArr[i2];
        int i3 = this.zzb;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, (i3 - i2) - 1);
        }
        this.zzb--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zza();
        if (i3 < i2) {
            a.i("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.zza;
        System.arraycopy(dArr, i3, dArr, i2, this.zzb - i3);
        this.zzb -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        zza();
        zzd(i2);
        double[] dArr = this.zza;
        double d2 = dArr[i2];
        dArr[i2] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    public final void zza(double d2) {
        zza();
        int i2 = this.zzb;
        double[] dArr = this.zza;
        if (i2 == dArr.length) {
            double[] dArr2 = new double[a1.d(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i2);
            this.zza = dArr2;
        }
        double[] dArr3 = this.zza;
        int i3 = this.zzb;
        this.zzb = i3 + 1;
        dArr3[i3] = d2;
    }

    public final double zzb(int i2) {
        zzd(i2);
        return this.zza[i2];
    }

    private zzkn(double[] dArr, int i2, boolean z) {
        super(z);
        this.zza = dArr;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzll<Double> zza(int i2) {
        if (i2 >= this.zzb) {
            return new zzkn(Arrays.copyOf(this.zza, i2), this.zzb, true);
        }
        a.w();
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Double) obj).doubleValue());
        return true;
    }
}
