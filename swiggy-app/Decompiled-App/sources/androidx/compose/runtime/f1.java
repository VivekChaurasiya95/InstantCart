package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 extends m2 {
    public final androidx.collection.p0 b = com.bumptech.glide.d.B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6521c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.q0 f6522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.p0 f6523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.activity.f0 f6524f;

    public f1() {
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        this.f6522d = new androidx.collection.q0();
        this.f6523e = new androidx.collection.p0();
        androidx.compose.animation.core.g0 g0Var = new androidx.compose.animation.core.g0(this, 11);
        androidx.compose.runtime.snapshots.m.e(androidx.compose.runtime.snapshots.m.f6748a);
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            androidx.compose.runtime.snapshots.m.f6754h = CollectionsKt.k0(g0Var, androidx.compose.runtime.snapshots.m.f6754h);
        }
        this.f6524f = new androidx.activity.f0(g0Var, 1);
    }

    @Override // androidx.compose.runtime.m2
    public final void a(kotlinx.coroutines.channels.p pVar) {
        this.f6521c.add(new d1(pVar));
    }

    @Override // androidx.compose.runtime.m2
    public final void b() {
        synchronized (this.f6615a) {
            try {
                ArrayList arrayList = this.f6521c;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    e1 e1Var = (e1) arrayList.get(i2);
                    if (e1Var instanceof c1) {
                        com.bumptech.glide.d.s(this.b, ((c1) e1Var).f6290a, ((c1) e1Var).b);
                    } else {
                        if (!(e1Var instanceof d1)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        com.bumptech.glide.d.r0(this.b, ((d1) e1Var).f6428a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6521c.clear();
    }

    @Override // androidx.compose.runtime.m2
    public final void c() {
        this.f6524f.d();
        this.f6521c.clear();
        this.f6523e.a();
        synchronized (this.f6615a) {
            this.b.a();
        }
    }

    @Override // androidx.compose.runtime.m2
    public final Function1 d(kotlinx.coroutines.channels.p pVar) {
        androidx.collection.p0 p0Var = this.f6523e;
        Function1 iVar = (Function1) p0Var.g(pVar);
        if (iVar == null) {
            iVar = new androidx.activity.compose.i(23, this, pVar);
            int iF = p0Var.f(pVar);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = p0Var.f2183c;
            Object obj = objArr[iF];
            p0Var.b[iF] = pVar;
            objArr[iF] = iVar;
        }
        return iVar;
    }

    @Override // androidx.compose.runtime.m2
    public final void e(kotlinx.coroutines.channels.e eVar) {
        this.f6523e.k(eVar);
        a(eVar);
        b();
    }

    public final void f(Object obj, kotlinx.coroutines.channels.p pVar) {
        this.f6521c.add(new c1(obj, pVar));
    }
}
