package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends h {
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f11816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i iVar, z zVar) {
        super(zVar.f11815a);
        zVar.getClass();
        this.b = iVar;
        this.f11816c = new WeakReference(zVar);
    }

    @Override // androidx.room.h
    public final void b(Set set) {
        set.getClass();
        h hVar = (h) this.f11816c.get();
        if (hVar != null) {
            hVar.b(set);
            return;
        }
        i iVar = this.b;
        iVar.getClass();
        ReentrantLock reentrantLock = iVar.f11819d;
        reentrantLock.lock();
        try {
            m mVar = (m) iVar.f11818c.remove(this);
            reentrantLock.unlock();
            if (mVar != null) {
                g0 g0Var = iVar.b;
                int[] iArrA = mVar.a();
                g0Var.getClass();
                iArrA.getClass();
                if (g0Var.f11811h.e(iArrA)) {
                    androidx.room.coroutines.o.a(new InvalidationTracker$removeObserver$1(iVar, null));
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
