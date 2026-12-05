package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p3 extends n3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21558d;

    public p3(u3 u3Var) {
        super(u3Var);
        this.f21537c.r++;
    }

    public final void A() {
        if (this.f21558d) {
            defpackage.e.f("Can't initialize twice");
            return;
        }
        B();
        this.f21537c.s++;
        this.f21558d = true;
    }

    public abstract boolean B();

    public final void z() {
        if (this.f21558d) {
            return;
        }
        defpackage.e.f("Not initialized");
    }
}
