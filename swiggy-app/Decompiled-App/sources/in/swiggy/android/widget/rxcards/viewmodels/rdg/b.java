package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.text.Spanned;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.q;
import in.swiggy.dls.componentkit.menuitem.s;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends i {
    public final int A0;
    public final Lazy A1;
    public final HashMap C0;
    public final Lazy C1;
    public final in.swiggy.android.dishkit.interfaces.a Z;
    public final int c0;
    public final RequestContextMetadata c1;
    public final Lazy e1;
    public final Lazy g1;
    public final String p0;
    public final Lazy p1;
    public LambdaSubscriber x1;
    public MenuItemV2Entity y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, int i2, String str, CTA cta, int i3, in.swiggy.android.listingkit.handlers.a aVar4, in.swiggy.android.analytics.attribution.b bVar, String str2, boolean z, HashMap map, HashMap map2, RequestContextMetadata requestContextMetadata, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, String str3) {
        super(listingMenuItem, restaurant, analyticsData, aVar, aVar2, aVar3, kVar, i2, str, cta, i3, aVar4, bVar, str2, z, map, aVar5, str3);
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        str.getClass();
        aVar5.getClass();
        str3.getClass();
        this.Z = aVar3;
        this.c0 = i2;
        this.p0 = str;
        this.A0 = i3;
        this.C0 = map2;
        this.c1 = requestContextMetadata;
        this.e1 = LazyKt.lazy(new a(this, 1));
        this.g1 = LazyKt.lazy(new a(this, 2));
        this.p1 = LazyKt.lazy(new a(this, 3));
        this.A1 = LazyKt.lazy(new in.swiggy.android.widget.menu.filter.badge.compose.b(13, listingMenuItem, this));
        this.C1 = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(12));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.i
    public final in.swiggy.android.menucommons.generator.b i() {
        return (in.swiggy.android.menucommons.generator.b) this.C1.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0095  */
    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.i, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.w.getCart();
        cart.getClass();
        this.G = cart;
        ListingMenuItem listingMenuItem = this.f78019a;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, this.f78020c, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, listingMenuItem.getMenuItem().menuScrollConfig, this.b.redirectionCta, i(), (RestaurantEntity) this.A1.getF87262a(), this.C0));
        this.y1 = menuItemV2Entity;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        menuItem.getClass();
        in.swiggy.android.mvvm.services.k kVar = this.u;
        kVar.getClass();
        IFeatureFlags iFeatureFlags = this.A;
        iFeatureFlags.getClass();
        in.swiggy.android.repositories.interfaces.b bVar = this.z;
        bVar.getClass();
        String str2 = menuItem.rating;
        float fR = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (str2 != null) {
            fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str2);
        }
        menuItem.rating.getClass();
        String str3 = menuItem.ratingCountV2;
        if (str3 == null) {
            str3 = "";
        }
        String value = iFeatureFlags.getValue("item_ratings");
        if (value == null) {
            value = "true";
        }
        if (com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false))) {
            String str4 = menuItem.rating;
            str4.getClass();
            if (str4.length() > 0) {
            }
        }
        if (str3.length() > 0) {
            kVar.d(d0.dish_rating_cont_with_bracket_separator, str3);
        }
        in.swiggy.android.repositories.saveablecontexts.h hVar = (in.swiggy.android.repositories.saveablecontexts.h) bVar;
        String strB = hVar.b("item_dish_rating", "unfilled");
        if (strB.equals("filled") || strB.equals("unfilled")) {
        }
        hVar.b("item_dish_rating", "unfilled").equals("filled");
        in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        RatingInfoSize ratingInfoSize = (4080 & 32) != 0 ? RatingInfoSize.Normal : null;
        if ((4080 & 64) != 0 && 3.0f <= fR) {
            int i2 = (fR > 4.0f ? 1 : (fR == 4.0f ? 0 : -1));
        }
        TextStyleV2 textStyleV2 = (4080 & 256) != 0 ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : null;
        TextColor textColor = (4080 & 512) != 0 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : null;
        ratingInfoSize.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        h();
        p();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.i
    public final void n() {
        Map widgetAttributes;
        in.swiggy.android.analytics.attribution.b bVar = this.f78030m;
        if (bVar != null) {
            in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
            LinkedHashMap linkedHashMap = (additionalEventDetails == null || (widgetAttributes = additionalEventDetails.getWidgetAttributes()) == null) ? new LinkedHashMap() : new LinkedHashMap(widgetAttributes);
            linkedHashMap.put("item_id", this.f78019a.getMenuItem().mId);
            in.swiggy.android.analytics.attribution.a additionalEventDetails2 = bVar.getAdditionalEventDetails();
            this.t.k(in.swiggy.android.analytics.attribution.b.a(bVar, additionalEventDetails2 == null ? null : new in.swiggy.android.analytics.attribution.a(additionalEventDetails2.getFilter(), additionalEventDetails2.getSort(), additionalEventDetails2.getVPos(), additionalEventDetails2.getHPos(), additionalEventDetails2.getAdType(), additionalEventDetails2.getExtras(), additionalEventDetails2.getExtraContext(), additionalEventDetails2.getParentSrw(), additionalEventDetails2.getExtras2(), additionalEventDetails2.getWidgetId(), additionalEventDetails2.getRequestId(), additionalEventDetails2.getAdsCid(), additionalEventDetails2.getSubSection(), linkedHashMap), 47));
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.i
    public final void o(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        AnalyticsData analyticsData = this.f78020c;
        in.swiggy.android.analytics.gtm.c cVarI = this.t.i(analyticsData != null ? analyticsData.getScreenName() : null, str, w.m(this.b.mId, "~", this.f78019a.getMenuItem().mId), str2, f(str2, str3, str4), analyticsData != null ? analyticsData.getExtraData() : null);
        cVarI.getClass();
        this.t.d(cVarI);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rdg.i
    public final void p() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.x1);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) this.w.subscribeMenuItemChanged(this.f78019a.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(6, new a0(this, 8)), new in.swiggy.android.widget.rdg.compose.factory.b(7, new p0(14)));
        this.x1 = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78021d);
    }

    public final c0 q() {
        boolean z;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h bVar;
        Spanned spannedP;
        String strH;
        String string = this.L ? this.u.getString(in.swiggy.android.commonsui.ui.n.customization_available) : "";
        int i2 = 1;
        int i3 = 0;
        boolean z2 = this.O;
        if (z2) {
            z = z2;
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new g(this, i2), new g(this, i3), new HorizontalRDGItemViewModelToing$createDataModel$actionBtn$1(0, this, b.class, "launchCart", "launchCart()V", 0), string, ThemeType.TOING, (AddItemButtonV2Variant) null, 96);
        } else {
            z = z2;
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.N);
        }
        ListingMenuItem listingMenuItem = this.f78019a;
        if (listingMenuItem.getMenuItem().u()) {
            spannedP = listingMenuItem.getMenuItem().o();
            strH = listingMenuItem.getMenuItem().h();
        } else {
            spannedP = listingMenuItem.getMenuItem().p();
            strH = "";
        }
        Spanned spanned = spannedP;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        String str = listingMenuItem.getMenuItem().mImagePath;
        s sVar = null;
        String str2 = (str == null || str.length() == 0) ? null : listingMenuItem.getMenuItem().mImagePath;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        Integer numValueOf = Integer.valueOf(i3);
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        if (dishImageBadge != null) {
            sVar = new s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, numValueOf, numValueOf, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25)));
        }
        s sVar2 = sVar;
        String str3 = listingMenuItem.getMenuItem().mName;
        str3.getClass();
        q qVar = new q(str3, spanned, g(), null, null, null, null, null, null, null, in.swiggy.android.accounts.utils.b.F(listingMenuItem.getMenuItem().offerCategory), listingMenuItem.getMenuItem().offerHeader, listingMenuItem.getMenuItem().offerSubHeader, null, 0, 102392);
        String str4 = str2 == null ? "" : str2;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        Integer num = (Integer) this.K.b;
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a("", "");
        List<DishImageBadge> list2 = listingMenuItem.getMenuItem().imageBadges;
        list2.getClass();
        return new c0(qVar, str4, dVar, sVar2, null, num, bVar, aVar, new a(this, i3), strH, null, false, null, j(), null, androidx.camera.core.impl.utils.executor.i.v(list2), null, kotlin.collections.p0.e(new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.s.b()))), Integer.valueOf(((Number) this.e1.getF87262a()).intValue()), Integer.valueOf(((Number) this.g1.getF87262a()).intValue()), Boolean.valueOf(!z), null, null, 0, null, null, null, null, textStyleV2, null, 0, null, null, null, null, null, null, null, null, 0, -4015616, 16382);
    }
}
