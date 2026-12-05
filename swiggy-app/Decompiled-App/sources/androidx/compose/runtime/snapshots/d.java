package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f6710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f6711f;

    public d(long j2, j jVar, Function1 function1, f fVar) {
        super(j2, jVar);
        this.f6710e = function1;
        this.f6711f = fVar;
        fVar.k();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void c() {
        f fVar = this.f6711f;
        if (this.f6717c) {
            return;
        }
        if (this.b != fVar.g()) {
            a();
        }
        fVar.l();
        this.f6717c = true;
        synchronized (m.f6749c) {
            o();
        }
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final Function1 e() {
        return this.f6710e;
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
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void l() {
        t.e();
        throw null;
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
        return new d(this.b, this.f6716a, m.k(function1, this.f6710e, true), this.f6711f);
    }
}
