package org.mobilenativefoundation.store.cache5;

/* JADX INFO: loaded from: classes8.dex */
public class r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f90416a;

    public r(Object obj) {
        this.f90416a = obj;
    }

    @Override // org.mobilenativefoundation.store.cache5.s
    public final boolean a() {
        return true;
    }

    @Override // org.mobilenativefoundation.store.cache5.s
    public final void b(Object obj) {
    }

    @Override // org.mobilenativefoundation.store.cache5.s
    public final Object get() {
        return this.f90416a;
    }

    @Override // org.mobilenativefoundation.store.cache5.s
    public int getWeight() {
        return 1;
    }

    @Override // org.mobilenativefoundation.store.cache5.s
    public final s c() {
        return this;
    }
}
