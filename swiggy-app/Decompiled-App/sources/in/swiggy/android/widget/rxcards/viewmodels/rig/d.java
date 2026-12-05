package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.widget.rig.compose.p0;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c implements in.swiggy.android.listingkit.interfaces.o {
    public final boolean M;
    public final ObservableBoolean N;
    public LambdaSubscriber O;
    public final boolean P;
    public final String Q;
    public final String R;
    public final String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, in.swiggy.android.listingkit.interfaces.k kVar, int i2, String str, HashMap map, RequestContextMetadata requestContextMetadata, String str2, boolean z, boolean z2, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, boolean z3) {
        super(listingMenuItem, restaurant, analyticsData, bVar, aVar, aVar2, aVar3, aVar4, kVar, i2, str, map, requestContextMetadata, str2, z, aVar5, z3);
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.M = z2;
        this.N = new ObservableBoolean(false);
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        this.P = h0.c0(listingMenuItem.getMenuItem(), restaurant);
        String strA = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        this.Q = strA == null ? "" : strA;
        String strD = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        this.R = strD != null ? strD : "";
        this.S = listingMenuItem.getMenuItem().j();
    }

    @Override // in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
        in.swiggy.android.mvvm.services.k kVar = this.u;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
        int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        int iN5 = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp);
        int iN6 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_148dp);
        int iN7 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_148dp);
        String str = this.f78047a.getMenuItem().mName;
        if (this.J) {
            int i3 = iN7 - iN5;
            float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_14dp);
            Typeface typefaceA = this.y.a(Font.DLSGilroyMedium);
            float fK = kVar.k(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            typefaceA.getClass();
            int lineCount = 1;
            if (i3 > 0) {
                TextPaint textPaint = new TextPaint();
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(fS);
                textPaint.setTypeface(typefaceA);
                textPaint.setLetterSpacing(fK);
                lineCount = new StaticLayout(str, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            iN6 += (lineCount < 2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_17dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_35dp)) + iN4;
        }
        if (this.K) {
            iN6 += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_22dp) + iN;
        }
        int iN8 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp) + iN3 + iN6;
        return this.P ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_23dp) + iN2 + iN8 : iN8;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.c
    public final void e(HashMap map) {
        AnalyticsData analyticsData = this.f78048c;
        f(analyticsData.getPosition(), "click-item-image");
        in.swiggy.android.dishkit.interfaces.a aVar = this.f78053h;
        if (aVar != null) {
            AnalyticsData analyticsDataCopyWithModifiedContext = analyticsData.copyWithModifiedContext(d(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE));
            aVar.F(this.f78047a, this.f78058m, analyticsDataCopyWithModifiedContext, (224 & 64) != 0 ? null : null, this.b, map, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : null, (224 & 128) != 0 ? false : false);
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.c
    public final void f(Integer num, String str) {
        LinkedHashMap linkedHashMap;
        String strK = this.f78047a.getMenuItem().k();
        AnalyticsData analyticsData = this.f78048c;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "";
        }
        String str2 = value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = d("direct");
        Map<String, String> extraData = analyticsData.getExtraData();
        strK.getClass();
        String strValueOf = String.valueOf(h0.u(this.b, this.s, this.x));
        strValueOf.getClass();
        if (extraData == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            linkedHashMap2.put("extra_offer_price", strK);
            linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
            linkedHashMap = linkedHashMap2;
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.v.s(screenName, str, str2, iIntValue, strD, linkedHashMap);
        cVarS.getClass();
        this.v.d(cVarS);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.c, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.O);
        a0 a0VarI = this.s.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a());
        in.swiggy.android.widget.rdg.compose.factory.b bVar = new in.swiggy.android.widget.rdg.compose.factory.b(16, new in.swiggy.android.widget.menu.header.compose.a0(this, 11));
        int i2 = 17;
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) a0VarI.l(bVar, new in.swiggy.android.widget.rdg.compose.factory.b(i2, new p0(i2)));
        this.O = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78050e);
    }
}
