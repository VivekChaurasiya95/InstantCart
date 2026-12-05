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
final class zzjq extends zzjm<Boolean> implements zzll<Boolean>, zzmx, RandomAccess {
    private boolean[] zza;
    private int zzb;

    static {
        new zzjq(new boolean[0], 0, false);
    }

    public zzjq() {
        this(new boolean[10], 0, true);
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
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzb)) {
            a.i(zzc(i2));
            return;
        }
        boolean[] zArr = this.zza;
        if (i3 < zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[a1.d(i3, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            System.arraycopy(this.zza, i2, zArr2, i2 + 1, this.zzb - i2);
            this.zza = zArr2;
        }
        this.zza[i2] = zBooleanValue;
        this.zzb++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zza();
        zzle.zza(collection);
        if (!(collection instanceof zzjq)) {
            return super.addAll(collection);
        }
        zzjq zzjqVar = (zzjq) collection;
        int i2 = zzjqVar.zzb;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzb;
        if (Integer.MAX_VALUE - i3 < i2) {
            c.e();
            return false;
        }
        int i4 = i3 + i2;
        boolean[] zArr = this.zza;
        if (i4 > zArr.length) {
            this.zza = Arrays.copyOf(zArr, i4);
        }
        System.arraycopy(zzjqVar.zza, 0, this.zza, this.zzb, zzjqVar.zzb);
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
        if (!(obj instanceof zzjq)) {
            return super.equals(obj);
        }
        zzjq zzjqVar = (zzjq) obj;
        if (this.zzb != zzjqVar.zzb) {
            return false;
        }
        boolean[] zArr = zzjqVar.zza;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            if (this.zza[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        return Boolean.valueOf(zzb(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZza = 1;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            iZza = (iZza * 31) + zzle.zza(this.zza[i2]);
        }
        return iZza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.zza[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i2) {
        zza();
        zzd(i2);
        boolean[] zArr = this.zza;
        boolean z = zArr[i2];
        int i3 = this.zzb;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, (i3 - i2) - 1);
        }
        this.zzb--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zza();
        if (i3 < i2) {
            a.i("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.zza;
        System.arraycopy(zArr, i3, zArr, i2, this.zzb - i3);
        this.zzb -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        zzd(i2);
        boolean[] zArr = this.zza;
        boolean z = zArr[i2];
        zArr[i2] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    public final void zza(boolean z) {
        zza();
        int i2 = this.zzb;
        boolean[] zArr = this.zza;
        if (i2 == zArr.length) {
            boolean[] zArr2 = new boolean[a1.d(i2, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i2);
            this.zza = zArr2;
        }
        boolean[] zArr3 = this.zza;
        int i3 = this.zzb;
        this.zzb = i3 + 1;
        zArr3[i3] = z;
    }

    public final boolean zzb(int i2) {
        zzd(i2);
        return this.zza[i2];
    }

    private zzjq(boolean[] zArr, int i2, boolean z) {
        super(z);
        this.zza = zArr;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzll<Boolean> zza(int i2) {
        if (i2 >= this.zzb) {
            return new zzjq(Arrays.copyOf(this.zza, i2), this.zzb, true);
        }
        a.w();
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Boolean) obj).booleanValue());
        return true;
    }
}
