package in.swiggy.android.feature.menuv2.viewmodel;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuItemFullDetailsViewModelV2$initDataModel$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f fVar = (f) this.receiver;
        AnalyticsData analyticsData = fVar.M;
        String clickObjectName = analyticsData != null ? analyticsData.getClickObjectName() : null;
        AnalyticsData analyticsData2 = fVar.M;
        e eVar = new e(fVar, 1);
        if (clickObjectName != null && analyticsData2 != null) {
            eVar.invoke(clickObjectName, analyticsData2);
        }
        Restaurant restaurant = fVar.Q;
        if (restaurant != null) {
            Object obj = restaurant.requestContexts;
            if (obj == null) {
                obj = EmptyList.f87280a;
            }
            HashMap mapE = p0.e(new Pair("restaurant_request_context", obj));
            in.swiggy.android.menucommons.generator.b bVar = (in.swiggy.android.menucommons.generator.b) fVar.W.getF87262a();
            in.swiggy.android.menucommons.generator.a aVar = new in.swiggy.android.menucommons.generator.a(new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null), null);
            bVar.getClass();
            String strA = in.swiggy.android.menucommons.generator.b.a(aVar, null);
            in.swiggy.android.feature.home.viewmodel.delegates.a aVar2 = (in.swiggy.android.feature.home.viewmodel.delegates.a) fVar.G.invoke();
            aVar2.getClass();
            aVar2.r("deeplink", strA, mapE, null, null);
        }
        return Unit.f87273a;
    }
}
