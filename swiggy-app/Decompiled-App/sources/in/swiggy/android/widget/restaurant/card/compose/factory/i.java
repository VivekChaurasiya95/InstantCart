package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76884a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f76885c;

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f76884a = i2;
        this.b = obj;
        this.f76885c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f76884a;
        Object obj2 = this.f76885c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.analytics.attribution.b) ((in.swiggy.android.listingkit.interfaces.e) obj).a(((in.swiggy.android.widget.compose.kit.h) obj3).f69877a, (ListingCardEntity) obj2);
            default:
                in.swiggy.android.listingkit.interfaces.x xVar = (in.swiggy.android.listingkit.interfaces.x) obj2;
                String str = (String) obj;
                str.getClass();
                if (((w) obj3).o()) {
                    xVar.c(null, "deeplink", str);
                }
                return Unit.f87273a;
        }
    }
}
