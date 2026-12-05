package in.swiggy.android.feature.menuv2.viewmodel;

import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.t;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49589a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f49589a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        Integer position;
        Integer position2;
        switch (this.f49589a) {
            case 0:
                Restaurant restaurant = (Restaurant) obj;
                MenuItem menuItem = (MenuItem) obj2;
                restaurant.getClass();
                menuItem.getClass();
                f fVar = this.b;
                fVar.O = new in.swiggy.android.widget.restaurant.commons.k(restaurant, new MenuItemFullDetailsViewModelV2$initDataModel$1$1(0, fVar, f.class, "onRestaurantClick", "onRestaurantClick()V", 0), null, fVar.f4(), null, fVar.g4(), fVar.a4(), fVar.K, false, null, fVar.H, fVar.J, fVar.I, false, null, null, null, null, null, 1033772);
                ObservableInt observableInt = fVar.T;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = fVar.q4().getCart();
                observableInt.f(cart != null ? cart.c0(menuItem) : 0);
                fVar.N = new in.swiggy.android.dish.dishviewmodels.j(restaurant, menuItem, fVar.V3(), fVar.f4(), fVar.T, new t(fVar, 3), (int) fVar.f4().s(in.swiggy.android.dls.h.spacing_small), (int) fVar.f4().s(in.swiggy.android.dls.h.spacing_x_large));
                break;
            default:
                String str3 = (String) obj;
                AnalyticsData analyticsData = (AnalyticsData) obj2;
                str3.getClass();
                analyticsData.getClass();
                String context = analyticsData.getContext();
                if (context != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(context);
                        jSONObject.put("Source", "Half_Card");
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        context = string;
                    } catch (JSONException e2) {
                        w.l("SearchUtils", e2);
                    }
                    str = context;
                } else {
                    str = "-";
                }
                f fVar2 = this.b;
                HashMap map = fVar2.S;
                int iIntValue = 9999;
                if (map == null || map.isEmpty()) {
                    in.swiggy.android.analytics.interfaces.a aVarB4 = fVar2.b4();
                    int iIntValue2 = 9999;
                    String screenName = analyticsData.getScreenName();
                    String value = analyticsData.getValue();
                    str2 = value != null ? value : "-";
                    AnalyticsData analyticsData2 = fVar2.R;
                    if (analyticsData2 != null && (position = analyticsData2.getPosition()) != null) {
                        iIntValue2 = position.intValue();
                    }
                    cVarF = aVarB4.f(iIntValue2, screenName, str3, str2, str);
                } else {
                    in.swiggy.android.analytics.interfaces.a aVarB5 = fVar2.b4();
                    String screenName2 = analyticsData.getScreenName();
                    String value2 = analyticsData.getValue();
                    str2 = value2 != null ? value2 : "-";
                    AnalyticsData analyticsData3 = fVar2.R;
                    if (analyticsData3 != null && (position2 = analyticsData3.getPosition()) != null) {
                        iIntValue = position2.intValue();
                    }
                    cVarF = aVarB5.s(screenName2, str3, str2, iIntValue, str, fVar2.S);
                }
                fVar2.b4().d(cVarF);
                break;
        }
        return Unit.f87273a;
    }
}
