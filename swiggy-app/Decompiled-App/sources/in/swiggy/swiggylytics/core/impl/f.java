package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.store.EventTable;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85537a;
    public final /* synthetic */ Event b;

    public /* synthetic */ f(Event event, int i2) {
        this.f85537a = i2;
        this.b = event;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f85537a;
        Event event = this.b;
        switch (i2) {
            case 0:
                MetaStore metaStore = EventStorage.f85498a;
                EventTable eventTableA = EventTable.a(event);
                eventTableA.f85670k = false;
                EventStorage.f85499c.x().h(eventTableA);
                DbEventMetadataTracker.get().c(EventStorage.f85498a, Collections.singletonList(event));
                break;
            default:
                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                EventTable eventTableA2 = EventTable.a(event);
                eventTableA2.f85670k = false;
                NonConfigEventStorage.f85501c.x().h(eventTableA2);
                DbEventMetadataTracker.get().c(NonConfigEventStorage.f85500a, Collections.singletonList(event));
                break;
        }
        return new Object();
    }
}
