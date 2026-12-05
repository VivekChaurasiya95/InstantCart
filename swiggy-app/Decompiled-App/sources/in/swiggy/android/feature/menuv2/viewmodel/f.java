package in.swiggy.android.feature.menuv2.viewmodel;

import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.viewmodels.e {
    public final in.swiggy.android.feature.menuv2.service.b F;
    public final in.swiggy.android.feature.menuv2.fragment.a G;
    public final IFeatureFlags H;
    public final in.swiggy.android.commonsui.utils.dls.i I;
    public final in.swiggy.android.commonsui.utils.dls.j J;
    public final in.swiggy.android.apputils.configurablerating.b K;
    public final ICartServiceProvider L;
    public AnalyticsData M;
    public in.swiggy.android.dish.dishviewmodels.j N;
    public in.swiggy.android.widget.restaurant.commons.k O;
    public MenuItem P;
    public Restaurant Q;
    public AnalyticsData R;
    public HashMap S;
    public final ObservableInt T;
    public final ObservableInt U;
    public final ObservableInt V;
    public final Lazy W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.feature.menuv2.service.b bVar, in.swiggy.android.feature.menuv2.fragment.a aVar, in.swiggy.android.tejas.feature.relevance.b bVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.mvvm.e eVar, in.swiggy.android.apputils.configurablerating.b bVar3, AppType appType, ICartServiceProvider iCartServiceProvider) {
        super(bVar, null, bVar2, eVar, appType, iCartServiceProvider);
        bVar.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        eVar.getClass();
        bVar3.getClass();
        appType.getClass();
        this.F = bVar;
        this.G = aVar;
        this.H = iFeatureFlags;
        this.I = iVar;
        this.J = jVar;
        this.K = bVar3;
        this.L = iCartServiceProvider;
        this.T = new ObservableInt(0);
        this.U = new ObservableInt();
        this.V = new ObservableInt();
        this.W = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(20));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        w1 w1Var = (w1) this.E.f57536a;
        in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
        w1Var.d0(kVar);
        kVar.init();
        io.reactivex.disposables.a aVar = this.v;
        ICartService iCartServiceQ4 = q4();
        MenuItem menuItem = this.P;
        aVar.b(iCartServiceQ4.subscribeMenuItemChanged(menuItem != null ? menuItem.mId : null).i(io.reactivex.android.schedulers.b.a()).l(new b(6, new a(this, 3)), new b(7, new c(2))));
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) V3()).b.d();
        ObservableInt observableInt = this.V;
        observableInt.f(iD);
        this.U.f((int) (((double) observableInt.b) / 1.519d));
        Restaurant restaurant = this.Q;
        MenuItem menuItem2 = this.P;
        e eVar = new e(this, 0);
        if (restaurant == null || menuItem2 == null) {
            return;
        }
        eVar.invoke(restaurant, menuItem2);
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("menu_details");
            this.P = serializable != null ? (MenuItem) serializable : null;
            Serializable serializable2 = bundle.getSerializable("restaurant");
            this.Q = serializable2 != null ? (Restaurant) serializable2 : null;
            Serializable serializable3 = bundle.getSerializable("item_analytics_data");
            this.R = serializable3 != null ? (AnalyticsData) serializable3 : null;
            Serializable serializable4 = bundle.getSerializable("restaurant_analytics_data");
            this.M = serializable4 != null ? (AnalyticsData) serializable4 : null;
            Serializable serializable5 = bundle.getSerializable("extra_data");
            this.S = serializable5 != null ? (HashMap) serializable5 : null;
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.c cVarT;
        HashMap map = this.S;
        if (map == null || map.isEmpty()) {
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            Restaurant restaurant = this.Q;
            cVarT = aVarB4.t("menu", "impression-expanded-recommended-view", restaurant != null ? restaurant.mId : null, 9999);
        } else {
            in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
            Restaurant restaurant2 = this.Q;
            cVarT = aVarB5.v(9999, "menu", "impression-expanded-recommended-view", restaurant2 != null ? restaurant2.mId : null, this.S);
        }
        b4().a(cVarT);
    }

    public final ICartService q4() {
        String str;
        Restaurant restaurant = this.Q;
        String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        return this.L.getCartService(new CartServiceProviderContext(string, null, 2, null));
    }

    public final void r4(int i2, String str) {
        AnalyticsData analyticsData = this.R;
        if (analyticsData != null) {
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
            } else {
                context = null;
            }
            String str2 = context;
            HashMap map = this.S;
            b4().d((map == null || map.isEmpty()) ? b4().f(i2, analyticsData.getScreenName(), l.o(analyticsData.getClickObjectName(), str), analyticsData.getValue(), str2) : b4().s(analyticsData.getScreenName(), l.o(analyticsData.getClickObjectName(), str), analyticsData.getValue(), i2, str2, this.S));
        }
    }
}
