package com.google.common.collect;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends androidx.core.view.j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f23085c;

    public t0(androidx.core.view.j1 j1Var) {
        super(j1Var);
        this.f23085c = new HashSet(in.swiggy.android.instamart_widgets.di.a.j(this.f9954a));
        for (int i2 = 0; i2 < this.f9954a; i2++) {
            HashSet hashSet = this.f23085c;
            Object obj = ((Object[]) this.b)[i2];
            Objects.requireNonNull(obj);
            hashSet.add(obj);
        }
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.j1 a(Object obj) {
        obj.getClass();
        if (this.f23085c.add(obj)) {
            b(obj);
        }
        return this;
    }

    @Override // androidx.core.view.j1
    public final ImmutableSet c() {
        int i2 = this.f9954a;
        if (i2 == 0) {
            int i3 = ImmutableSet.b;
            return RegularImmutableSet.f23000i;
        }
        if (i2 != 1) {
            return new JdkBackedImmutableSet(this.f23085c, ImmutableList.i(this.f9954a, (Object[]) this.b));
        }
        Object obj = ((Object[]) this.b)[0];
        Objects.requireNonNull(obj);
        int i4 = ImmutableSet.b;
        return new SingletonImmutableSet(obj);
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.j1 d() {
        return new t0(this);
    }
}
