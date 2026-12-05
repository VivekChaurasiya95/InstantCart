package androidx.work.impl.utils;

import androidx.appcompat.app.w;
import androidx.work.impl.WorkDatabase;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12756a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12757c;

    public /* synthetic */ h(Object obj, int i2, int i3) {
        this.f12756a = i3;
        this.f12757c = obj;
        this.b = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f12756a;
        int i3 = 0;
        int i4 = this.b;
        Object obj = this.f12757c;
        switch (i2) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) ((w) obj).f330a;
                Long lI = workDatabase.y().i("next_job_scheduler_id");
                int iLongValue = lI != null ? (int) lI.longValue() : 0;
                workDatabase.y().k(new androidx.work.impl.model.d("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                if (iLongValue < 0 || iLongValue > i4) {
                    workDatabase.y().k(new androidx.work.impl.model.d("next_job_scheduler_id", 1L));
                } else {
                    i3 = iLongValue;
                }
                return Integer.valueOf(i3);
            default:
                SwiggylyticsCore swiggylyticsCore = (SwiggylyticsCore) obj;
                SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore.e();
                swiggylyticsCore.f85506f.getClass();
                swiggylyticsCore.i(dbCountSnapshotE, swiggylyticsCore.e(), 0, ((Integer) io.reactivex.j.fromCallable(new in.swiggy.swiggylytics.core.impl.c(i4, 1)).subscribeOn(BoundedSchedulers.a()).blockingFirst(0)).intValue());
                return new Object();
        }
    }
}
