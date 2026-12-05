package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88117a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88118c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean d(i iVar, int i2) {
        while (true) {
            i iVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            if (iVarE == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    iVarE = (i) obj;
                    if (!iVarE.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVarE);
                }
            }
            if (iVarE instanceof h) {
                return (((h) iVarE).f88116d & i2) == 0 && iVarE.d(iVar, i2);
            }
            atomicReferenceFieldUpdater.set(iVar, iVarE);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f88117a;
            atomicReferenceFieldUpdater2.set(iVar, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(iVarE, this, iVar)) {
                    iVar.f(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(iVarE) == this);
        }
    }

    public final i e() {
        i iVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            i iVar2 = (i) atomicReferenceFieldUpdater2.get(this);
            iVar = iVar2;
            while (true) {
                i iVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f88117a;
                    obj = atomicReferenceFieldUpdater.get(iVar);
                    if (obj == this) {
                        if (iVar2 != iVar) {
                            while (!atomicReferenceFieldUpdater2.compareAndSet(this, iVar2, iVar)) {
                                if (atomicReferenceFieldUpdater2.get(this) != iVar2) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    if (h()) {
                        return null;
                    }
                    if (!(obj instanceof o)) {
                        obj.getClass();
                        iVar3 = iVar;
                        iVar = (i) obj;
                    } else {
                        if (iVar3 != null) {
                            break;
                        }
                        iVar = (i) atomicReferenceFieldUpdater2.get(iVar);
                    }
                }
                i iVar4 = ((o) obj).f88130a;
                while (!atomicReferenceFieldUpdater.compareAndSet(iVar3, iVar, iVar4)) {
                    if (atomicReferenceFieldUpdater.get(iVar3) != iVar) {
                        break;
                    }
                }
                iVar = iVar3;
            }
        }
        return iVar;
    }

    public final void f(i iVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            i iVar2 = (i) atomicReferenceFieldUpdater.get(iVar);
            if (f88117a.get(this) != iVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(iVar, iVar2, this)) {
                    if (h()) {
                        iVar.e();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(iVar) == iVar2);
        }
    }

    public final i g() {
        Object obj = f88117a.get(this);
        o oVar = obj instanceof o ? (o) obj : null;
        if (oVar != null) {
            return oVar.f88130a;
        }
        obj.getClass();
        return (i) obj;
    }

    public boolean h() {
        return f88117a.get(this) instanceof o;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1
            {
                super(this, f0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
            }

            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.h
            public final Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + f0.a(this);
    }
}
