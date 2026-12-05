package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85549a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f85549a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f85549a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((SwiggylyticsCore) obj).t();
                return new Object();
            case 1:
                SwiggylyticsCore swiggylyticsCore = (SwiggylyticsCore) obj;
                ILogger iLogger = swiggylyticsCore.b;
                swiggylyticsCore.t();
                try {
                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore.e();
                    HashMap map = new HashMap();
                    map.put("timestamp_ms", Long.valueOf(System.currentTimeMillis()));
                    SwiggylyticsCore.r(map, dbCountSnapshotE);
                    swiggylyticsCore.f("swiggylytics_app_launch_db_snapshot", map);
                    swiggylyticsCore.f85505e.getClass();
                    int iA = EventStorage.f85499c.x().a();
                    swiggylyticsCore.f85506f.getClass();
                    int iA2 = NonConfigEventStorage.f85501c.x().a();
                    int iC = swiggylyticsCore.p.c();
                    int i3 = iA + iA2 + iC;
                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE2 = swiggylyticsCore.e();
                    if (i3 > 0) {
                        iLogger.d("SwiggylyticsCore", "Flipped is_in_memory claims on startup eventStorage=" + iA + " nonConfig=" + iA2 + " common=" + iC);
                    }
                    swiggylyticsCore.j(i3, iA, iA2, iC, dbCountSnapshotE, dbCountSnapshotE2, swiggylyticsCore.h().intValue(), swiggylyticsCore.g());
                    break;
                } catch (Exception e2) {
                    swiggylyticsCore.f85512l.set(false);
                    iLogger.e("SwiggylyticsCore", "Failed startup DB snapshot / claim release: " + e2.getMessage());
                    iLogger.b(e2);
                }
                return new Object();
            default:
                Batch batch = (Batch) obj;
                MetaStore metaStore = NonConfigEventStorage.f85500a;
                Iterator it = batch.f85615a.iterator();
                while (it.hasNext()) {
                    NonConfigEventStorage.f85501c.x().c(((Event) it.next()).j());
                }
                DbEventMetadataTracker.get().a(NonConfigEventStorage.f85500a, batch.f85615a);
                return Boolean.TRUE;
        }
    }
}
