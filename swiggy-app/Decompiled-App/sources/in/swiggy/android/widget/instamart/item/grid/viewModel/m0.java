package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends q1 implements in.swiggy.android.listingkit.interfaces.s {
    public final IMProductWithAnalytics k2;
    public final AnalyticsData l2;
    public final Function0 m2;
    public final in.swiggy.android.discovery.usecases.i1 n2;
    public final in.swiggy.android.widget.instamart.item.dependencies.a o2;
    public final boolean p2;
    public final String q2;
    public final ObservableBoolean r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, LinkedHashMap linkedHashMap, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.discovery.usecases.i1 i1Var, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function2, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3) {
        Variation variation;
        super(iMProductWithAnalytics, analyticsData, new in.swiggy.android.widget.grid.open.item.v4.compose.a(4), new androidx.compose.animation.graphics.res.e(16), function1, kVar, i2, i3, aVar, str, linkedHashMap, businessLine, bVar, function0, aVar2, cVar, WidgetVariant.DEFAULT, new in.swiggy.android.nux.databinding.a0((byte) 0, 9), kVar2, cVar2, function2, observableInt, aVar3, false, z, z2);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.k2 = iMProductWithAnalytics;
        this.l2 = analyticsData;
        this.m2 = function0;
        this.n2 = i1Var;
        this.o2 = aVar3;
        this.p2 = z3;
        InstamartProduct instamartProduct = this.j2;
        if (!in.swiggy.android.dagger.n0.A(instamartProduct)) {
            Iterator<T> it = instamartProduct.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = instamartProduct.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        String itemId = variation != null ? variation.getItemId() : null;
        itemId = itemId == null ? "" : itemId;
        this.q2 = itemId;
        this.r2 = new ObservableBoolean(i1Var.f42851g.containsKey(itemId));
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.o2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.dls.im.componentkit.items.w V0(Variation variation) {
        Price price;
        SalePrice salePrice;
        Price price2;
        SalePrice salePrice2;
        String spinId = variation != null ? variation.getSpinId() : null;
        if (spinId == null) {
            spinId = "";
        }
        String str = spinId;
        double offerPrice = (variation == null || (price2 = variation.getPrice()) == null || (salePrice2 = price2.getSalePrice()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : salePrice2.getOfferPrice();
        Integer numValueOf = Integer.valueOf((variation == null || (price = variation.getPrice()) == null || (salePrice = price.getSalePrice()) == null) ? 0 : (int) salePrice.getOfferPrice());
        in.swiggy.android.discovery.usecases.i1 i1Var = this.n2;
        i1Var.getClass();
        String str2 = this.q2;
        str2.getClass();
        return new in.swiggy.dls.im.componentkit.items.w(numValueOf, i1Var.f42851g.containsKey(str2), i1Var.f42852h, new k0(this, str, offerPrice, variation, 1), new f(this, 5), false, null, this.p2, 96);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void k1(View view) {
        ArrayList arrayListX = null;
        Map mapZ1 = z1(EventType.CLICK, null);
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = this.l2;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        businessLine.getClass();
        if (mapZ1 != null) {
            HashMap mapR = androidx.appcompat.widget.a1.r(mapZ1);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        }
        ArrayList arrayList = arrayListX;
        IMProductWithAnalytics iMProductWithAnalytics = this.k2;
        Pair pair = new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId());
        String frontSpinId = iMProductWithAnalytics.getFrontSpinId();
        if (frontSpinId == null) {
            frontSpinId = "";
        }
        in.swiggy.android.listingkit.interfaces.k.q(this.f74185k, "OPEN_MINI_PDP", null, kotlin.collections.p0.e(pair, new Pair("INSTAMART_SPIN_ID", frontSpinId)), arrayList, 2);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        n0Var.getClass();
        int iP2 = super.p2(n0Var);
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        boolean z = this.p2;
        if (wVar != null && !z) {
            return N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + iP2;
        }
        if (!z) {
            return iP2;
        }
        int i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp;
        return iP2 - N2(i2, i2);
    }
}
