package in.swiggy.android.dish.reorder;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.f0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.j;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d {
    public LambdaSubscriber A3;
    public final ObservableBoolean B3;
    public final MenuItemV2Entity w3;
    public final io.reactivex.internal.disposables.a x3;
    public final AnalyticsData y3;
    public final int z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(MenuItemV2Entity menuItemV2Entity, io.reactivex.internal.disposables.a aVar, AnalyticsData analyticsData, int i2, String str, d0 d0Var) {
        super(menuItemV2Entity, aVar, analyticsData, i2, str, d0Var);
        aVar.getClass();
        this.w3 = menuItemV2Entity;
        this.x3 = aVar;
        this.y3 = analyticsData;
        this.z3 = i2;
        this.B3 = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.dish.dishviewmodels.c0
    public final void C4() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.A3);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) S3().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new n(new in.swiggy.android.dinersone.ui.scenes.a(this, 19), 10), new n(new f0(6), 11));
        this.A3 = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.x3);
    }

    @Override // in.swiggy.android.dish.reorder.d
    public final void E4() {
        Restaurant restaurantS = s();
        ICartService iCartServiceS3 = S3();
        d0 d0Var = this.M;
        this.B3.f(h0.u(restaurantS, iCartServiceS3, d0Var.d()));
        super.E4();
        Restaurant restaurantS2 = s();
        ICartService iCartServiceS4 = S3();
        IFeatureFlags iFeatureFlagsD = d0Var.d();
        in.swiggy.android.repositories.interfaces.a aVar = d0Var.f43522a.f43702h;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        in.swiggy.dls.componentkit.srp.d dVarY = h0.y(restaurantS2, this.f43692j, iCartServiceS4, iFeatureFlagsD, aVar, false);
        j jVar = this.u3;
        if (jVar != null) {
            jVar.y = dVarY;
        } else {
            Intrinsics.l("dataModel");
            throw null;
        }
    }

    @Override // in.swiggy.android.dish.reorder.d, in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        C4();
    }

    @Override // in.swiggy.android.dish.reorder.d, in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.y3;
    }

    @Override // in.swiggy.android.dish.reorder.d, in.swiggy.android.dish.dishviewmodels.c0, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() throws JSONException {
        Map<String, String> mapC;
        String context;
        MenuItemV2Entity menuItemV2Entity = this.w3;
        String strK = menuItemV2Entity.getData().getMenuItem().k();
        Restaurant restaurantS = s();
        ICartService iCartServiceS3 = S3();
        d0 d0Var = this.M;
        boolean zU = h0.u(restaurantS, iCartServiceS3, d0Var.d());
        AnalyticsData analyticsData = this.y3;
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        strK.getClass();
        String strValueOf = String.valueOf(zU);
        strValueOf.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapC);
        linkedHashMap.put("extra_offer_price", strK);
        linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) d0Var.a()).a())) {
            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, menuItemV2Entity.getData().getMenuItem().priceComparisonComms);
        }
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String str = menuItemV2Entity.getData().getMenuItem().mId;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        k().a(aVarK.s(screenName, "impression-item", str, this.z3, U3(context), linkedHashMap));
    }

    @Override // in.swiggy.android.dish.reorder.d, in.swiggy.android.dish.dishviewmodels.c0
    public final io.reactivex.internal.disposables.a n4() {
        return this.x3;
    }
}
