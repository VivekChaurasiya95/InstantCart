package in.swiggy.android.dish.pdp.viewmodels;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dishkit.v;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuItemFullDetailsViewModelV4$init$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnalyticsData analyticsData;
        Map<String, String> mapC;
        String clickObjectName;
        Integer position;
        String context;
        String value;
        h hVar = (h) this.receiver;
        Restaurant restaurant = hVar.f43767h;
        if (restaurant != null) {
            RestaurantEntity restaurantEntity = new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null);
            if ((((in.swiggy.android.dependencyconfig.d) hVar.R3()).a() == AppType.Toing ? true : hVar.Z) && (analyticsData = hVar.Y) != null) {
                String screenName = analyticsData.getScreenName();
                String str = screenName == null ? "-" : screenName;
                AnalyticsData analyticsData2 = hVar.Y;
                String str2 = (analyticsData2 == null || (value = analyticsData2.getValue()) == null) ? "-" : value;
                AnalyticsData analyticsData3 = hVar.Y;
                String str3 = (analyticsData3 == null || (context = analyticsData3.getContext()) == null) ? "-" : context;
                AnalyticsData analyticsData4 = hVar.Y;
                int iIntValue = (analyticsData4 == null || (position = analyticsData4.getPosition()) == null) ? 9999 : position.intValue();
                AnalyticsData analyticsData5 = hVar.Y;
                if (analyticsData5 == null || (mapC = analyticsData5.getExtraData()) == null) {
                    mapC = p0.c();
                }
                Map<String, String> map = mapC;
                AnalyticsData analyticsData6 = hVar.Y;
                hVar.c4().d(hVar.c4().s(str, (analyticsData6 == null || (clickObjectName = analyticsData6.getClickObjectName()) == null) ? "-" : clickObjectName, str2, iIntValue, str3, map));
            }
            restaurantEntity.setContextMetadata(hVar.A0);
            in.swiggy.android.menucommons.generator.b bVar = (in.swiggy.android.menucommons.generator.b) hVar.m2.getF87262a();
            in.swiggy.android.menucommons.generator.a aVar = new in.swiggy.android.menucommons.generator.a(restaurantEntity, hVar.c0);
            bVar.getClass();
            String strA = in.swiggy.android.menucommons.generator.b.a(aVar, null);
            in.swiggy.android.dish.impl.a aVar2 = hVar.D;
            aVar2.getClass();
            aVar2.f43725a.setValue(new l(new v(strA)));
        }
        return Unit.f87273a;
    }
}
