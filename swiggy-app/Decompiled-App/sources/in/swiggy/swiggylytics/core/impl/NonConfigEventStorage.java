package in.swiggy.swiggylytics.core.impl;

import android.content.Context;
import androidx.work.impl.b0;
import in.swiggy.swiggylytics.core.interfaces.IEventStorage;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.EventMetaIds;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.store.EventTable;
import in.swiggy.swiggylytics.core.store.NonConfigAppDatabase;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class NonConfigEventStorage implements IEventStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MetaStore f85500a = MetaStore.NON_CONFIG;
    public static NonConfigEventStorage b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static NonConfigAppDatabase f85501c;

    public static NonConfigEventStorage b(Context context) {
        if (b == null) {
            b = new NonConfigEventStorage();
            f85501c = NonConfigAppDatabase.z(context);
        }
        return b;
    }

    public static void d(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        EventTable[] eventTableArr = new EventTable[size];
        arrayList.toArray(eventTableArr);
        for (int i2 = 0; i2 < size; i2++) {
            eventTableArr[i2].f85670k = z;
        }
        f85501c.x().j(eventTableArr);
        DbEventMetadataTracker dbEventMetadataTracker = DbEventMetadataTracker.get();
        if (z && dbEventMetadataTracker.isEnabled()) {
            dbEventMetadataTracker.d(f85500a, EventMetaIds.b(arrayList));
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventStorage
    public final void a(Event event) {
        RxSwiggylytics.a(new f(event, 1), BoundedSchedulers.a()).subscribe();
    }

    public final synchronized void c(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                EventTable eventTableA = EventTable.a((Event) it.next());
                eventTableA.f85670k = false;
                arrayList3.add(eventTableA);
            }
            EventTable[] eventTableArr = new EventTable[arrayList3.size()];
            arrayList3.toArray(eventTableArr);
            RxSwiggylytics.a(new b0(6, eventTableArr, arrayList2), BoundedSchedulers.a()).subscribe();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventStorage
    public final void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        d(arrayList, false);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IEventStorage
    public final void g(Batch batch) {
        if (batch != null) {
            ArrayList arrayList = batch.f85615a;
            if (arrayList.size() > 0) {
                c(arrayList);
            }
        }
    }
}
