package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends i1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f88177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f88178f;

    public /* synthetic */ p(m mVar, int i2) {
        this.f88177e = i2;
        this.f88178f = mVar;
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        switch (this.f88177e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        int i2 = this.f88177e;
        m mVar = this.f88178f;
        switch (i2) {
            case 0:
                Throwable thR = mVar.r(i());
                if (mVar.z()) {
                    kotlin.coroutines.d dVar = mVar.f88159d;
                    dVar.getClass();
                    kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVar;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f88104h;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(eVar);
                        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.internal.f.b;
                        if (Intrinsics.e(obj, lVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(eVar, lVar, thR)) {
                                if (atomicReferenceFieldUpdater.get(eVar) != lVar) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(eVar, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(eVar) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                mVar.b(thR);
                if (!mVar.z()) {
                    mVar.p();
                }
                break;
            default:
                kotlin.k kVar = Result.b;
                mVar.resumeWith(Unit.f87273a);
                break;
        }
    }
}
