package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.compose.runtime.y2;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53820a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o0(Object obj, int i2) {
        this.f53820a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53820a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                v0.n((String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.k((y2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                ((e1) obj3).a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                in.swiggy.android.compose.screen.host.g2 g2Var = (in.swiggy.android.compose.screen.host.g2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((e1) g2Var.f34949a).a(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                g2 g2Var2 = (g2) obj3;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                listingCardEntity.getClass();
                in.swiggy.android.dochatbot.databinding.b bVar = g2Var2.f53719g;
                InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = g2Var2.f53716d;
                String str = instamartDiscoveryLandingEntity.f33945h;
                String str2 = instamartDiscoveryLandingEntity.b;
                String strF = g2Var2.f53721i.f(StoreType.PRIMARY);
                if (strF == null) {
                    strF = instamartDiscoveryLandingEntity.f33940c;
                }
                RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
                MapBuilder mapBuilderK = d0.k(str2, strF, contextMetadata != null ? contextMetadata.getRequestId() : null);
                List list = instamartDiscoveryLandingEntity.t;
                list.getClass();
                return bVar.g(listingCardEntity, iIntValue2, str, mapBuilderK, kotlin.collections.p0.c(), new o(list, 3), null, g2Var2.y1, g2Var2.o, false);
        }
    }

    public /* synthetic */ o0(Object obj, int i2, int i3) {
        this.f53820a = i3;
        this.b = obj;
    }
}
