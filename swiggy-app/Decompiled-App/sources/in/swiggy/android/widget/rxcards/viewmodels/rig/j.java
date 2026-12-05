package in.swiggy.android.widget.rxcards.viewmodels.rig;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.p0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends i {
    public final ObservableBoolean U;
    public LambdaSubscriber V;
    public final boolean W;
    public final String X;
    public final String Y;
    public final String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, in.swiggy.android.listingkit.interfaces.k kVar, int i2, HashMap map, RequestContextMetadata requestContextMetadata, String str, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, boolean z, boolean z2, AnalyticsData analyticsData2) {
        super(listingMenuItem, restaurant, analyticsData, bVar, aVar, aVar2, aVar3, aVar4, kVar, i2, map, requestContextMetadata, str, aVar5, z, z2, analyticsData2);
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.U = new ObservableBoolean(false);
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        this.W = h0.c0(listingMenuItem.getMenuItem(), restaurant);
        String strA = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        this.X = strA == null ? "" : strA;
        String strD = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        this.Y = strD != null ? strD : "";
        this.Z = listingMenuItem.getMenuItem().j();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.i
    public final void b(Integer num, String str) {
        LinkedHashMap linkedHashMap;
        String strK = this.f78061a.getMenuItem().k();
        AnalyticsData analyticsData = this.f78062c;
        String screenName = analyticsData.getScreenName();
        String str2 = screenName == null ? "" : screenName;
        String value = analyticsData.getValue();
        String str3 = value == null ? "" : value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = d("direct");
        Map<String, String> extraData = analyticsData.getExtraData();
        strK.getClass();
        ICartService iCartService = this.t;
        IFeatureFlags iFeatureFlags = this.z;
        Restaurant restaurant = this.b;
        String strValueOf = String.valueOf(h0.u(restaurant, iCartService, iFeatureFlags));
        strValueOf.getClass();
        if (extraData == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            linkedHashMap2.put("extra_offer_price", strK);
            linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
            linkedHashMap = linkedHashMap2;
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.q.s(str2, str, str3, iIntValue, strD, linkedHashMap);
        cVarS.getClass();
        boolean zEquals = str.equals("click-item-image");
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        if ((zEquals || StringsKt.K(str, "click-item-add", false)) && this.o) {
            RequestContextMetadata contextMetadata = ((RestaurantEntity) this.P.getF87262a()).getContextMetadata();
            HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
            this.T.getClass();
            aVar.b(com.google.android.gms.measurement.internal.v.n(cVarS, highPriorityMetaData, restaurant));
        }
        aVar.d(cVarS);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.i
    public final void c() {
        Boolean boolQ = ((in.swiggy.android.repositories.saveablecontexts.f) this.y).Q();
        boolean zU = h0.u(this.b, this.t, this.z);
        this.U.f(zU);
        super.c();
        in.swiggy.dls.componentkit.menuitem.j jVar = this.F;
        if (jVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        if (this.W) {
            String str = this.Z;
            str.getClass();
            jVar.y = h0.A(str, this.X, this.Y, zU, boolQ.booleanValue(), false);
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.i, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.V);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) this.t.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(20, new a0(this, 12)), new in.swiggy.android.widget.rdg.compose.factory.b(21, new p0(19)));
        this.V = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78064e);
    }
}
