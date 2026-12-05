package androidx.core.view;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends n2 {
    @Override // androidx.core.view.n2, com.facebook.appevents.cloudbridge.c
    public final boolean B() {
        return (this.f9978c.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // androidx.core.view.n2, com.facebook.appevents.cloudbridge.c
    public final void e0() {
        this.f9978c.setSystemBarsBehavior(2);
    }
}
