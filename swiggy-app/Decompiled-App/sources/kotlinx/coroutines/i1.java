package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i1 extends kotlinx.coroutines.internal.i implements q0, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m1 f88098d;

    @Override // kotlinx.coroutines.d1
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.d1
    public final p1 c() {
        return null;
    }

    @Override // kotlinx.coroutines.q0
    public final void dispose() {
        m1 m1VarI = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m1.f88162a;
            Object obj = atomicReferenceFieldUpdater.get(m1VarI);
            if (obj instanceof i1) {
                if (obj != this) {
                    return;
                }
                s0 s0Var = n.f88171j;
                while (!atomicReferenceFieldUpdater.compareAndSet(m1VarI, obj, s0Var)) {
                    if (atomicReferenceFieldUpdater.get(m1VarI) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof d1) || ((d1) obj).c() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = kotlinx.coroutines.internal.i.f88117a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof kotlinx.coroutines.internal.o) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                obj2.getClass();
                kotlinx.coroutines.internal.i iVar = (kotlinx.coroutines.internal.i) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = kotlinx.coroutines.internal.i.f88118c;
                kotlinx.coroutines.internal.o oVar = (kotlinx.coroutines.internal.o) atomicReferenceFieldUpdater3.get(iVar);
                if (oVar == null) {
                    oVar = new kotlinx.coroutines.internal.o(iVar);
                    atomicReferenceFieldUpdater3.set(iVar, oVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, oVar)) {
                        iVar.e();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    public g1 getParent() {
        return i();
    }

    public final m1 i() {
        m1 m1Var = this.f88098d;
        if (m1Var != null) {
            return m1Var;
        }
        Intrinsics.l("job");
        throw null;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    @Override // kotlinx.coroutines.internal.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + f0.a(this) + "[job@" + f0.a(i()) + ']';
    }
}
