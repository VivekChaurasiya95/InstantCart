package androidx.compose.runtime;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6526a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f6528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.q0 f6529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f6530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f6531g;

    public g0(i0 i0Var, long j2, boolean z, boolean z2, androidx.appcompat.app.w wVar) {
        this.f6531g = i0Var;
        this.f6526a = j2;
        this.b = z;
        this.f6527c = z2;
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        this.f6529e = new androidx.collection.q0();
        this.f6530f = new ParcelableSnapshotMutableState(androidx.compose.runtime.internal.k.f6578g, w0.f6821d);
    }

    public final androidx.collection.q0 A() {
        return this.f6529e;
    }

    public final void B(androidx.compose.runtime.internal.k kVar) {
        ((w2) this.f6530f).setValue(kVar);
    }

    @Override // androidx.compose.runtime.q
    public final void a(s sVar, Function2 function2) {
        this.f6531g.b.a(sVar, function2);
    }

    @Override // androidx.compose.runtime.q
    public final androidx.collection.q0 b(s sVar, j2 j2Var, Function2 function2) {
        return this.f6531g.b.b(sVar, j2Var, function2);
    }

    @Override // androidx.compose.runtime.q
    public final void c(b1 b1Var) {
        this.f6531g.b.c(b1Var);
    }

    @Override // androidx.compose.runtime.q
    public final void d() {
        this.f6531g.A--;
    }

    @Override // androidx.compose.runtime.q
    public final boolean e() {
        return this.f6531g.b.e();
    }

    @Override // androidx.compose.runtime.q
    public final boolean f() {
        return this.b;
    }

    @Override // androidx.compose.runtime.q
    public final boolean g() {
        return this.f6527c;
    }

    @Override // androidx.compose.runtime.q
    public final long h() {
        return this.f6526a;
    }

    @Override // androidx.compose.runtime.q
    public final p i() {
        return this.f6531g.f6545h;
    }

    @Override // androidx.compose.runtime.q
    public final androidx.compose.runtime.internal.k j() {
        return (androidx.compose.runtime.internal.k) ((w2) this.f6530f).getValue();
    }

    @Override // androidx.compose.runtime.q
    public final CoroutineContext k() {
        return this.f6531g.b.k();
    }

    @Override // androidx.compose.runtime.q
    public final boolean l() {
        return this.f6531g.b.l();
    }

    @Override // androidx.compose.runtime.q
    public final void m(b1 b1Var) {
        this.f6531g.b.m(b1Var);
    }

    @Override // androidx.compose.runtime.q
    public final void n(s sVar) {
        i0 i0Var = this.f6531g;
        i0Var.b.n(i0Var.f6545h);
        i0Var.b.n(sVar);
    }

    @Override // androidx.compose.runtime.q
    public final void o(b1 b1Var, a1 a1Var, b bVar) {
        this.f6531g.b.o(b1Var, a1Var, bVar);
    }

    @Override // androidx.compose.runtime.q
    public final a1 p(b1 b1Var) {
        return this.f6531g.b.p(b1Var);
    }

    @Override // androidx.compose.runtime.q
    public final androidx.collection.q0 q(s sVar, j2 j2Var, androidx.collection.q0 q0Var) {
        return this.f6531g.b.q(sVar, j2Var, q0Var);
    }

    @Override // androidx.compose.runtime.q
    public final void r(Set set) {
        HashSet hashSet = this.f6528d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f6528d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // androidx.compose.runtime.q
    public final void s(i0 i0Var) {
        this.f6529e.a(i0Var);
    }

    @Override // androidx.compose.runtime.q
    public final void t(y1 y1Var) {
        this.f6531g.b.t(y1Var);
    }

    @Override // androidx.compose.runtime.q
    public final void u(s sVar) {
        this.f6531g.b.u(sVar);
    }

    @Override // androidx.compose.runtime.q
    public final h v(Function0 function0) {
        return this.f6531g.b.v(function0);
    }

    @Override // androidx.compose.runtime.q
    public final void w() {
        this.f6531g.A++;
    }

    @Override // androidx.compose.runtime.q
    public final void x(i0 i0Var) {
        HashSet<Set> hashSet = this.f6528d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                i0Var.getClass();
                set.remove(i0Var.C());
            }
        }
        if (i0Var != null) {
            this.f6529e.l(i0Var);
        }
    }

    @Override // androidx.compose.runtime.q
    public final void y(s sVar) {
        this.f6531g.b.y(sVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void z() {
        androidx.collection.q0 q0Var = this.f6529e;
        if (q0Var.h()) {
            HashSet hashSet = this.f6528d;
            if (hashSet != null) {
                Object[] objArr = q0Var.b;
                long[] jArr = q0Var.f2188a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    i0 i0Var = (i0) objArr[(i2 << 3) + i4];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(i0Var.C());
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
            q0Var.b();
        }
    }
}
