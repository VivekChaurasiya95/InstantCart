package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends in.swiggy.android.network.interceptors.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f23056d = new Object[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23057e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23058f;

    public final void I(Object obj) {
        obj.getClass();
        L(this.f23057e + 1);
        Object[] objArr = this.f23056d;
        int i2 = this.f23057e;
        this.f23057e = i2 + 1;
        objArr[i2] = obj;
    }

    public final void J(List list) {
        list.getClass();
        if (list instanceof Collection) {
            List list2 = list;
            L(list2.size() + this.f23057e);
            if (list2 instanceof ImmutableCollection) {
                this.f23057e = ((ImmutableCollection) list2).b(this.f23057e, this.f23056d);
                return;
            }
        }
        c(list);
    }

    public final ImmutableList K() {
        this.f23058f = true;
        return ImmutableList.i(this.f23057e, this.f23056d);
    }

    public final void L(int i2) {
        Object[] objArr = this.f23056d;
        if (objArr.length < i2) {
            this.f23056d = Arrays.copyOf(objArr, in.swiggy.android.network.interceptors.v.l(objArr.length, i2));
            this.f23058f = false;
        } else if (this.f23058f) {
            this.f23056d = Arrays.copyOf(objArr, objArr.length);
            this.f23058f = false;
        }
    }

    @Override // in.swiggy.android.network.interceptors.v
    public final /* bridge */ /* synthetic */ in.swiggy.android.network.interceptors.v b(Object obj) {
        I(obj);
        return this;
    }
}
