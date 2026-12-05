package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o1 extends androidx.compose.animation.core.v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21545c;

    public o1(f1 f1Var) {
        super(f1Var);
        ((f1) this.b).E++;
    }

    public final void w() {
        if (this.f21545c) {
            return;
        }
        defpackage.e.f("Not initialized");
    }

    public final void x() {
        if (this.f21545c) {
            defpackage.e.f("Can't initialize twice");
        } else {
            if (y()) {
                return;
            }
            ((f1) this.b).G.incrementAndGet();
            this.f21545c = true;
        }
    }

    public abstract boolean y();
}
