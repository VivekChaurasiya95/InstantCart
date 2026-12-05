package in.swiggy.swiggylytics.core.eventHandler;

import com.amazonaws.waf.mobilesdk.j.f;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.EventMetaIds;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.utils.EventTimestampUtils;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;
import io.reactivex.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventStorage;", "Lin/swiggy/swiggylytics/core/eventHandler/IEventStorage;", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CommonEventStorage implements IEventStorage {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MetaStore f85402c = MetaStore.COMMON;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CommonEventsDatabase f85403a;
    public final CustomEventType b;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/CommonEventStorage$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    public CommonEventStorage(CommonEventsDatabase commonEventsDatabase, CustomEventType customEventType) {
        customEventType.getClass();
        this.f85403a = commonEventsDatabase;
        this.b = customEventType;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final int a() {
        return this.f85403a.x().a();
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final void b() {
        RxSwiggylytics.a(new f(this, 9), io.reactivex.schedulers.f.f86927c).subscribe();
    }

    public final void c(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        CommonEventTable[] commonEventTableArr = new CommonEventTable[size];
        arrayList.toArray(commonEventTableArr);
        for (int i2 = 0; i2 < size; i2++) {
            CommonEventTable commonEventTable = commonEventTableArr[i2];
            if (commonEventTable != null) {
                commonEventTable.f85412j = z;
            }
        }
        this.f85403a.x().h((CommonEventTable[]) x.v(commonEventTableArr).toArray(new CommonEventTable[0]));
        DbEventMetadataTracker.f85577a.getClass();
        DbEventMetadataTracker dbEventMetadataTracker = DbEventMetadataTracker.Companion.b;
        if (z && dbEventMetadataTracker.getF85590e()) {
            dbEventMetadataTracker.d(f85402c, EventMetaIds.a(arrayList));
        }
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final int d() {
        return this.f85403a.x().i(this.b);
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final j e(int i2) {
        j jVarSubscribeOn = j.fromCallable(new a(this, i2, 0)).subscribeOn(io.reactivex.schedulers.f.f86927c);
        jVarSubscribeOn.getClass();
        return jVarSubscribeOn;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        c(new ArrayList(arrayList), false);
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final void g(Batch batch) {
        batch.getClass();
        ArrayList arrayList = batch.f85615a;
        if (arrayList.size() > 0) {
            m(arrayList);
        }
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final j h(final long j2) {
        j jVarSubscribeOn = j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.eventHandler.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CommonEventStorage commonEventStorage = this;
                CommonEventsDatabase commonEventsDatabase = commonEventStorage.f85403a;
                int i2 = 0;
                long j3 = j2;
                if (j3 <= 0) {
                    MetaStore metaStore = CommonEventStorage.f85402c;
                    return 0;
                }
                List<CommonEventTable> listK = commonEventsDatabase.x().k(commonEventStorage.b);
                if (listK.isEmpty()) {
                    return 0;
                }
                ArrayList arrayList = new ArrayList();
                for (CommonEventTable commonEventTable : listK) {
                    long jB = EventTimestampUtils.b(commonEventTable.f85406d);
                    if (jB > 0 && jB < j3) {
                        arrayList.add(Integer.valueOf(commonEventTable.f85404a));
                    }
                }
                if (!arrayList.isEmpty()) {
                    int iG = 0;
                    while (i2 < arrayList.size()) {
                        int iMin = Math.min(i2 + 500, arrayList.size());
                        iG += commonEventsDatabase.x().g(arrayList.subList(i2, iMin));
                        i2 = iMin;
                    }
                    i2 = iG;
                }
                return Integer.valueOf(i2);
            }
        }).subscribeOn(io.reactivex.schedulers.f.f86927c);
        jVarSubscribeOn.getClass();
        return jVarSubscribeOn;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final j i(int i2) {
        j jVarSubscribeOn = j.fromCallable(new b(this, i2, 0)).subscribeOn(io.reactivex.schedulers.f.f86927c);
        jVarSubscribeOn.getClass();
        return jVarSubscribeOn;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final int j() {
        return this.f85403a.x().f();
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final j k(Batch batch) {
        batch.getClass();
        j jVarSubscribeOn = j.fromCallable(new com.airbnb.lottie.e(14, batch, this)).subscribeOn(io.reactivex.schedulers.f.f86927c);
        jVarSubscribeOn.getClass();
        return jVarSubscribeOn;
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final int l() {
        return this.f85403a.x().l(this.b);
    }

    @Override // in.swiggy.swiggylytics.core.eventHandler.IEventStorage
    public final void m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CommonEventTable commonEventTableA = CommonEventTable.Companion.a((Event) it.next(), this.b);
            commonEventTableA.f85412j = false;
            arrayList3.add(commonEventTableA);
        }
        RxSwiggylytics.a(new in.swiggy.android.analytics.appsflyer.j(this, arrayList3, arrayList2), io.reactivex.schedulers.f.f86927c).subscribe();
    }
}
