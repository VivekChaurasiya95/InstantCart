package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class y extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21721c;

    public y(f1 f1Var) {
        super(f1Var);
        ((f1) this.b).E++;
    }

    public final void A() {
        if (this.f21721c) {
            defpackage.e.f("Can't initialize twice");
        } else {
            if (B()) {
                return;
            }
            ((f1) this.b).G.incrementAndGet();
            this.f21721c = true;
        }
    }

    public abstract boolean B();

    public final void z() {
        if (this.f21721c) {
            return;
        }
        defpackage.e.f("Not initialized");
    }
}
