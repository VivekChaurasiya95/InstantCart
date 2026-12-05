package com.google.android.gms.internal.measurement;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzmy<E> extends zzjm<E> implements RandomAccess {
    private static final zzmy<Object> zza = new zzmy<>(new Object[0], 0, false);
    private E[] zzb;
    private int zzc;

    public zzmy() {
        this(new Object[10], 0, true);
    }

    private final String zzb(int i2) {
        return w.g(i2, this.zzc, "Index:", ", Size:");
    }

    private final void zzc(int i2) {
        if (i2 < 0 || i2 >= this.zzc) {
            a.i(zzb(i2));
        }
    }

    public static <E> zzmy<E> zzd() {
        return (zzmy<E>) zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        int i3;
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzc)) {
            a.i(zzb(i2));
            return;
        }
        E[] eArr = this.zzb;
        if (i3 < eArr.length) {
            System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
        } else {
            E[] eArr2 = (E[]) new Object[a1.d(i3, 3, 2, 1)];
            System.arraycopy(eArr, 0, eArr2, 0, i2);
            System.arraycopy(this.zzb, i2, eArr2, i2 + 1, this.zzc - i2);
            this.zzb = eArr2;
        }
        this.zzb[i2] = e2;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        zzc(i2);
        return this.zzb[i2];
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        zza();
        zzc(i2);
        E[] eArr = this.zzb;
        E e2 = eArr[i2];
        int i3 = this.zzc;
        if (i2 < i3 - 1) {
            System.arraycopy(eArr, i2 + 1, eArr, i2, (i3 - i2) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        zza();
        zzc(i2);
        E[] eArr = this.zzb;
        E e3 = eArr[i2];
        eArr[i2] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    public final /* synthetic */ zzll zza(int i2) {
        if (i2 >= this.zzc) {
            return new zzmy(Arrays.copyOf(this.zzb, i2), this.zzc, true);
        }
        a.w();
        return null;
    }

    private zzmy(E[] eArr, int i2, boolean z) {
        super(z);
        this.zzb = eArr;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzjm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        zza();
        int i2 = this.zzc;
        E[] eArr = this.zzb;
        if (i2 == eArr.length) {
            this.zzb = (E[]) Arrays.copyOf(eArr, ((i2 * 3) / 2) + 1);
        }
        E[] eArr2 = this.zzb;
        int i3 = this.zzc;
        this.zzc = i3 + 1;
        eArr2[i3] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }
}
