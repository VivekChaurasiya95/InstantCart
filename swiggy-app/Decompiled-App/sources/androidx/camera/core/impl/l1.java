package androidx.camera.core.impl;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1494a = new AtomicBoolean(false);
    public final m1 b;

    public l1(m1 m1Var) {
        this.b = m1Var;
    }

    @Override // androidx.camera.core.impl.m1
    public final void a(o1 o1Var, SessionConfig$SessionError sessionConfig$SessionError) {
        if (this.f1494a.get()) {
            return;
        }
        this.b.a(o1Var, sessionConfig$SessionError);
    }

    public final void b() {
        this.f1494a.set(true);
    }
}
