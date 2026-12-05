package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f87769a;

    public d(c[] cVarArr) {
        this.f87769a = cVarArr;
    }

    public final void a() {
        for (c cVar : this.f87769a) {
            q0 q0Var = cVar.f87721f;
            if (q0Var == null) {
                Intrinsics.l("handle");
                throw null;
            }
            q0Var.dispose();
        }
    }

    @Override // kotlinx.coroutines.k
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f87769a + ']';
    }
}
