package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends r0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f23094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f23095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23096h;

    public w0(Comparator comparator) {
        this.f23079d = null;
        comparator.getClass();
        this.f23094f = comparator;
        this.f23095g = new Object[4];
        this.f23096h = 0;
    }

    @Override // com.google.common.collect.r0
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ r0 b(Object obj) {
        L(obj);
        return this;
    }

    @Override // com.google.common.collect.r0
    public final void K() {
        Object[] objArr = this.f23095g;
        this.f23095g = Arrays.copyOf(objArr, objArr.length);
    }

    public final void L(Object obj) {
        obj.getClass();
        if (this.f23080e) {
            K();
            this.f23080e = false;
        }
        if (this.f23096h == this.f23095g.length) {
            N();
            int i2 = this.f23096h;
            int iL = in.swiggy.android.network.interceptors.v.l(i2, i2 + 1);
            Object[] objArr = this.f23095g;
            if (iL > objArr.length) {
                this.f23095g = Arrays.copyOf(objArr, iL);
            }
        }
        Object[] objArr2 = this.f23095g;
        int i3 = this.f23096h;
        this.f23096h = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // com.google.common.collect.r0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet J() {
        N();
        int i2 = this.f23096h;
        Comparator comparator = this.f23094f;
        if (i2 == 0) {
            return ImmutableSortedSet.w(comparator);
        }
        this.f23080e = true;
        return new RegularImmutableSortedSet(ImmutableList.i(this.f23096h, this.f23095g), comparator);
    }

    public final void N() {
        int i2 = this.f23096h;
        if (i2 == 0) {
            return;
        }
        Object[] objArr = this.f23095g;
        Comparator comparator = this.f23094f;
        Arrays.sort(objArr, 0, i2, comparator);
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int i5 = this.f23096h;
            Object[] objArr2 = this.f23095g;
            if (i3 >= i5) {
                Arrays.fill(objArr2, i4, i5, (Object) null);
                this.f23096h = i4;
                return;
            }
            int iCompare = comparator.compare(objArr2[i4 - 1], objArr2[i3]);
            if (iCompare < 0) {
                Object[] objArr3 = this.f23095g;
                objArr3[i4] = objArr3[i3];
                i4++;
            } else if (iCompare > 0) {
                throw new AssertionError("Comparator " + comparator + " compare method violates its contract");
            }
            i3++;
        }
    }

    @Override // com.google.common.collect.r0, in.swiggy.android.network.interceptors.v
    public final /* bridge */ /* synthetic */ in.swiggy.android.network.interceptors.v b(Object obj) {
        L(obj);
        return this;
    }
}
