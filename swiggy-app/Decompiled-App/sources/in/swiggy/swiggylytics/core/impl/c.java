package in.swiggy.swiggylytics.core.impl;

import in.swiggy.swiggylytics.core.metadata.MetaStore;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85534a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i2, int i3) {
        this.f85534a = i3;
        this.b = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f85534a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                int iK = EventStorage.f85499c.x().k() - i3;
                if (iK > 0) {
                    return Integer.valueOf(EventStorage.f85499c.x().r(iK));
                }
                return 0;
            case 1:
                int iK2 = NonConfigEventStorage.f85501c.x().k() - i3;
                if (iK2 > 0) {
                    return Integer.valueOf(NonConfigEventStorage.f85501c.x().r(iK2));
                }
                return 0;
            case 2:
                MetaStore metaStore = NonConfigEventStorage.f85500a;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(NonConfigEventStorage.f85501c.x().p(i3));
                NonConfigEventStorage.d(arrayList, true);
                return arrayList;
            default:
                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(NonConfigEventStorage.f85501c.x().e(i3));
                NonConfigEventStorage.d(arrayList2, true);
                return arrayList2;
        }
    }

    public /* synthetic */ c(NonConfigEventStorage nonConfigEventStorage, int i2, int i3) {
        this.f85534a = i3;
        this.b = i2;
    }
}
