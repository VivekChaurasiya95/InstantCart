package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public class h1 extends m1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f88096c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(g1 g1Var) {
        super(true);
        boolean z = true;
        R(g1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m1.b;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        r rVar = qVar instanceof r ? (r) qVar : null;
        if (rVar == null) {
            z = false;
            break;
        }
        m1 m1VarI = rVar.i();
        while (!m1VarI.K()) {
            q qVar2 = (q) atomicReferenceFieldUpdater.get(m1VarI);
            r rVar2 = qVar2 instanceof r ? (r) qVar2 : null;
            if (rVar2 == null) {
                z = false;
                break;
            }
            m1VarI = rVar2.i();
        }
        this.f88096c = z;
    }

    @Override // kotlinx.coroutines.m1
    public final boolean K() {
        return this.f88096c;
    }

    @Override // kotlinx.coroutines.m1
    public final boolean L() {
        return true;
    }

    public final void i0() {
        W(Unit.f87273a);
    }
}
