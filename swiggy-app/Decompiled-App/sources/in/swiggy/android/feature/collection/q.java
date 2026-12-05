package in.swiggy.android.feature.collection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48147a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48148c;

    public /* synthetic */ q(int i2, Object obj, Object obj2) {
        this.f48147a = i2;
        this.b = obj;
        this.f48148c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48147a;
        Object obj = this.f48148c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                CollectionFragment collectionFragment = (CollectionFragment) obj;
                int i3 = CollectionFragment.w2;
                String strI = ((in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) obj2).i();
                if (strI.length() <= 0) {
                    strI = null;
                }
                if (strI != null) {
                    in.swiggy.android.discovery.services.a aVar = collectionFragment.c1;
                    if (aVar == null) {
                        Intrinsics.l("clickNavigatorService");
                        throw null;
                    }
                    aVar.c(strI, null, null);
                }
                return Unit.f87273a;
            default:
                ((k0) obj2).p5((in.swiggy.android.tejas.feature.listing.collection.model.g) obj);
                return Unit.f87273a;
        }
    }
}
