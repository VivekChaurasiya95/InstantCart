package androidx.room;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends h {
    public final /* synthetic */ o b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String[] strArr, o oVar) {
        super(strArr);
        this.b = oVar;
    }

    @Override // androidx.room.h
    public final void b(Set set) {
        set.getClass();
        androidx.arch.core.executor.b bVarK0 = androidx.arch.core.executor.b.K0();
        final o oVar = this.b;
        Runnable runnable = new Runnable() { // from class: androidx.room.y
            @Override // java.lang.Runnable
            public final void run() {
                o oVar2 = oVar;
                boolean zHasActiveObservers = oVar2.hasActiveObservers();
                if (oVar2.f11833d.compareAndSet(false, true) && zHasActiveObservers) {
                    kotlinx.coroutines.n.w(oVar2.f11831a.i(), oVar2.f11836g, null, new RoomTrackingLiveData$invalidated$1(oVar2, null), 2);
                }
            }
        };
        if (bVarK0.L0()) {
            runnable.run();
        } else {
            bVarK0.M0(runnable);
        }
    }
}
