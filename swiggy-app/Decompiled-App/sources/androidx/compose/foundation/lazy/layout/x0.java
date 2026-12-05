package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements androidx.compose.ui.layout.q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4086a;
    public final z0 b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x0 f4089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4090f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4087c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f4091g = androidx.compose.runtime.t.p(null);

    public x0(Object obj, z0 z0Var) {
        this.f4086a = obj;
        this.b = z0Var;
    }

    public final x0 a() {
        x0 x0Var;
        if (this.f4090f) {
            androidx.compose.foundation.internal.a.c("Pin should not be called on an already disposed item ");
        }
        if (this.f4088d == 0) {
            this.b.f4098a.add(this);
            androidx.compose.ui.layout.q1 q1Var = (androidx.compose.ui.layout.q1) ((w2) this.f4091g).getValue();
            if (q1Var != null) {
                x0Var = (x0) q1Var;
                x0Var.a();
            } else {
                x0Var = null;
            }
            this.f4089e = x0Var;
        }
        this.f4088d++;
        return this;
    }

    public final void b() {
        if (this.f4090f) {
            return;
        }
        if (this.f4088d <= 0) {
            androidx.compose.foundation.internal.a.c("Release should only be called once");
        }
        int i2 = this.f4088d - 1;
        this.f4088d = i2;
        if (i2 == 0) {
            this.b.f4098a.remove(this);
            x0 x0Var = this.f4089e;
            if (x0Var != null) {
                x0Var.b();
            }
            this.f4089e = null;
        }
    }
}
