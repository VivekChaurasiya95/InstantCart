package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23108a;
    public final /* synthetic */ Object b;

    public z0(Object obj) {
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f23108a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f23108a) {
            retrofit2.b.a();
            return null;
        }
        this.f23108a = true;
        return this.b;
    }
}
