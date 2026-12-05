package in.swiggy.android.commonapp.databinding;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b5 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31315a;
    public in.swiggy.android.feature.search.instamart.h b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31315a) {
            case 0:
                in.swiggy.android.feature.search.instamart.h hVar = this.b;
                in.swiggy.android.analytics.interfaces.a aVar = hVar.f50414g;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "search-pl", "click-IM-click-full-store", "-", hVar.a().getInstamartCartStoreId());
                in.swiggy.android.analytics.interfaces.a aVar2 = hVar.f50414g;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar2.d(cVarF);
                in.swiggy.android.listingkit.interfaces.k kVar = hVar.f50415h;
                if (kVar != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", "swiggy://stores/instamart?v=1", null, 4);
                    return null;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            default:
                in.swiggy.android.feature.search.instamart.h hVar2 = this.b;
                in.swiggy.android.analytics.interfaces.a aVar3 = hVar2.f50414g;
                if (aVar3 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarF2 = aVar3.f(9999, "search-pl", "click-IM-proceed-to-check-out", "-", hVar2.a().getInstamartCartStoreId());
                in.swiggy.android.analytics.interfaces.a aVar4 = hVar2.f50414g;
                if (aVar4 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar4.d(cVarF2);
                in.swiggy.android.listingkit.interfaces.k kVar2 = hVar2.f50415h;
                if (kVar2 != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, "deeplink", "swiggy://stores/instamart/cart?entryId=1&entryName=globalsearchcheckout&v=1", null, 4);
                    return null;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
        }
    }
}
