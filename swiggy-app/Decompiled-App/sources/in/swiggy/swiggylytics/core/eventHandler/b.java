package in.swiggy.swiggylytics.core.eventHandler;

import in.swiggy.swiggylytics.core.metadata.MetaStore;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85441a;
    public final /* synthetic */ CommonEventStorage b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f85442c;

    public /* synthetic */ b(CommonEventStorage commonEventStorage, int i2, int i3) {
        this.f85441a = i3;
        this.b = commonEventStorage;
        this.f85442c = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f85441a;
        int i3 = 1;
        int i4 = this.f85442c;
        CommonEventStorage commonEventStorage = this.b;
        switch (i2) {
            case 0:
                return (List) commonEventStorage.f85403a.u(new androidx.compose.foundation.relocation.b(new b(commonEventStorage, i4, i3), 17));
            default:
                MetaStore metaStore = CommonEventStorage.f85402c;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(commonEventStorage.f85403a.x().m(i4, commonEventStorage.b));
                commonEventStorage.c(arrayList, true);
                return arrayList;
        }
    }
}
