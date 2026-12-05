package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.s0;
import androidx.compose.runtime.y0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    @Override // androidx.compose.runtime.snapshots.b
    public final b C(Function1 function1, Function1 function2) {
        return (b) ((f) m.e(new l(0, new s0(2, function1, function2))));
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void c() {
        synchronized (m.f6749c) {
            o();
        }
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void k() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void l() {
        t.e();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final void m() {
        m.a();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.f
    public final f u(Function1 function1) {
        return (e) ((f) m.e(new l(0, new y0(1, function1))));
    }

    @Override // androidx.compose.runtime.snapshots.b
    public final in.swiggy.android.network.interceptors.v w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
