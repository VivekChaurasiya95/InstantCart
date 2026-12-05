package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.constraintlayout.core.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9859c;

    public d(int i2) {
        super(i2);
        this.f9859c = new Object();
    }

    @Override // androidx.constraintlayout.core.e, androidx.core.util.c
    public final boolean a(Object obj) {
        boolean zA;
        obj.getClass();
        synchronized (this.f9859c) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // androidx.constraintlayout.core.e, androidx.core.util.c
    public final Object acquire() {
        Object objAcquire;
        synchronized (this.f9859c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }
}
