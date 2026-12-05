package in.juspay.airborne.ota;

import androidx.work.m;
import in.swiggy.swiggylytics.core.impl.EventStorage;
import in.swiggy.swiggylytics.core.impl.NonConfigEventStorage;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27530a;

    public /* synthetic */ h(int i2) {
        this.f27530a = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f27530a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return new m();
            case 2:
                MetaStore metaStore = EventStorage.f85498a;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(EventStorage.f85499c.x().u());
                EventStorage.d(arrayList, true);
                return arrayList;
            case 3:
                MetaStore metaStore2 = EventStorage.f85498a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(EventStorage.f85499c.x().t());
                EventStorage.d(arrayList2, true);
                return arrayList2;
            case 4:
                EventStorage.f85499c.x().v();
                return new Object();
            case 5:
                EventStorage.f85499c.x().n();
                return new Boolean(true);
            case 6:
                EventStorage.f85499c.x().i();
                return new Object();
            default:
                NonConfigEventStorage.f85501c.x().q();
                return new Object();
        }
    }
}
