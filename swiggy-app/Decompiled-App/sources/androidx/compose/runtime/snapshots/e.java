package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f6713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6714f;

    public e(long j2, j jVar, Function1 function1) {
        super(j2, jVar);
        this.f6713e = function1;
        this.f6714f = 1;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void c() {
        if (this.f6717c) {
            return;
        }
        l();
        this.f6717c = true;
        synchronized (m.f6749c) {
            o();
        }
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final Function1 e() {
        return this.f6713e;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final boolean f() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final Function1 i() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void k() {
        this.f6714f++;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void l() {
        int i2 = this.f6714f - 1;
        this.f6714f = i2;
        if (i2 == 0) {
            a();
        }
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void m() {
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void n(c0 c0Var) {
        v0 v0Var = m.f6748a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final f u(Function1 function1) {
        m.c(this);
        return new d(this.b, this.f6716a, m.k(function1, this.f6713e, true), this);
    }
}
