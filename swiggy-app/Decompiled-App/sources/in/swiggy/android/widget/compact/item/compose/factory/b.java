package in.swiggy.android.widget.compact.item.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.h3;
import androidx.work.impl.model.p;
import com.google.android.gms.measurement.internal.v;
import in.swiggy.android.commons.utils.AppType;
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
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemDietaryClassification;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemOfferKind;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemRatingGradientDirection;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemRatingLayout;
import in.swiggy.android.widget.rig.compose.factory.s;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlin.text.w;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f69658a;
    public final in.swiggy.android.mndutils.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f69659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f69660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f69662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MenuItemV2Entity f69663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f69664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.reactivex.disposables.b f69665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f69666j;

    /* JADX WARN: Code duplicated, block: B:131:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0360  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    public b(h hVar, h3 h3Var, in.swiggy.android.mndutils.n nVar, j jVar, in.swiggy.android.dochatbot.databinding.b bVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2) {
        String strValueOf;
        boolean z;
        String str;
        in.swiggy.android.widget.compact.item.compose.kit.f fVar;
        boolean z2;
        CompactItemRatingGradientDirection compactItemRatingGradientDirection;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar;
        in.swiggy.dls.componentkit.menuitem.rating.c cVar2;
        String str2;
        aVar.getClass();
        this.f69658a = hVar;
        this.b = nVar;
        this.f69659c = jVar;
        this.f69660d = bVar;
        this.f69661e = aVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(0);
        this.f69662f = q0VarA;
        RestaurantEntity restaurantEntity = new RestaurantEntity(hVar.b.getRestaurant(), null, null, null, null, null, false, null, null, 510, null);
        restaurantEntity.setContextMetadata(hVar.f69682k);
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(hVar.b, null, true, null, null, null, null, 96, null);
        ListingMenuItem listingMenuItem = hVar.b;
        String str3 = listingMenuItem.getMenuItem().mId;
        str3 = str3 == null ? "" : str3;
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        String str4 = str3;
        CTA cta = restaurantEntity.getCta();
        in.swiggy.android.menucommons.generator.b bVar2 = new in.swiggy.android.menucommons.generator.b();
        Map map = hVar.f69681j;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str4, menuScrollConfig, cta, bVar2, restaurantEntity, map != null ? new HashMap(map) : null));
        this.f69663g = menuItemV2Entity;
        e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA);
        MenuItem menuItem = hVar.b.getMenuItem();
        String strM = menuItem.mIsInStock ? null : menuItem.m();
        boolean z3 = hVar.f69674c.q() && (strM == null || strM.length() == 0);
        boolean zU = menuItem.u();
        Map map2 = hVar.f69681j;
        String str5 = map2 != null ? (String) map2.get("tab_name") : null;
        boolean zEquals = (str5 == null ? "" : str5).equals("Dishes");
        String strF = zU ? menuItem.f() : menuItem.h();
        String str6 = menuItem.rating;
        if (str6 == null) {
            strValueOf = null;
        } else {
            str6 = str6.length() <= 0 ? null : str6;
            if (str6 != null) {
                Float fG = w.g(str6);
                strValueOf = String.valueOf(fG != null ? fG.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                strValueOf = null;
            }
        }
        String strD = (strValueOf == null || (str2 = menuItem.ratingCountV2) == null || str2.length() == 0) ? null : ((in.swiggy.android.mvvm.services.k) h3Var.b).d(n.compact_item_rating_count, menuItem.ratingCountV2);
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) h3Var.b;
        int i2 = n.compact_item_rating_count;
        in.swiggy.android.menucommons.utils.a aVar3 = AppTypeRatingConfig.Companion;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) h3Var.f713f)).a();
        aVar3.getClass();
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, i2, in.swiggy.android.menucommons.utils.a.a(appTypeA));
        if (eVarA != null) {
            float f2 = eVarA.f81141a;
            in.swiggy.dls.componentkit.menuitem.rating.d dVar = eVarA.f81150k;
            String str7 = eVarA.f81142c;
            TextColor textColor = eVarA.f81143d;
            TextColor textColor2 = eVarA.f81144e;
            TextColor textColor3 = eVarA.f81145f;
            z = true;
            in.swiggy.dls.componentkit.menuitem.rating.b bVar3 = eVarA.f81146g;
            str = null;
            List list = bVar3 != null ? bVar3.f81133a : null;
            List list2 = list == null ? EmptyList.f87280a : list;
            GradientDrawable.Orientation orientation = bVar3 != null ? bVar3.b : null;
            switch (orientation == null ? -1 : i.f69685a[orientation.ordinal()]) {
                case -1:
                case 8:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                    break;
                case 0:
                default:
                    p.j();
                    throw null;
                case 1:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.TOP_TO_BOTTOM;
                    break;
                case 2:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                    break;
                case 3:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.RIGHT_TO_LEFT;
                    break;
                case 4:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                    break;
                case 5:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.BOTTOM_TO_TOP;
                    break;
                case 6:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                    break;
                case 7:
                    compactItemRatingGradientDirection = CompactItemRatingGradientDirection.LEFT_TO_RIGHT;
                    break;
            }
            CompactItemRatingGradientDirection compactItemRatingGradientDirection2 = compactItemRatingGradientDirection;
            Integer num = eVarA.f81147h;
            TextStyleV2 textStyleV2 = eVarA.f81148i;
            TextStyleV2 textStyleV3 = eVarA.f81149j;
            Integer num2 = dVar != null ? dVar.f81137a : null;
            int iA = h3Var.a(num2 != null ? num2.intValue() : in.swiggy.dls.componentkit.e.rating_v2_card_height);
            Integer num3 = dVar != null ? dVar.b : null;
            int iA2 = h3Var.a(num3 != null ? num3.intValue() : in.swiggy.android.dls.h.spacing_small);
            Integer num4 = dVar != null ? dVar.f81138c : null;
            int iA3 = h3Var.a(num4 != null ? num4.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
            in.swiggy.android.widget.compact.item.compose.kit.h hVar2 = (dVar == null || (cVar2 = dVar.f81139d) == null) ? new in.swiggy.android.widget.compact.item.compose.kit.h(h3Var.a(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), h3Var.a(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), h3Var.a(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 4, 0) : new in.swiggy.android.widget.compact.item.compose.kit.h(h3Var.a(cVar2.f81134a), h3Var.a(cVar2.f81135c), h3Var.a(cVar2.b), h3Var.a(cVar2.f81136d));
            in.swiggy.android.widget.compact.item.compose.kit.h hVar3 = (dVar == null || (cVar = dVar.f81140e) == null) ? new in.swiggy.android.widget.compact.item.compose.kit.h(h3Var.a(in.swiggy.android.dls.h.spacing_xxx_small), 0, 0, 14, 0) : new in.swiggy.android.widget.compact.item.compose.kit.h(h3Var.a(cVar.f81134a), h3Var.a(cVar.f81135c), h3Var.a(cVar.b), h3Var.a(cVar.f81136d));
            boolean z4 = eVarA.f81152m;
            in.swiggy.dls.componentkit.menuitem.rating.a aVar4 = eVarA.f81151l;
            String str8 = aVar4 != null ? aVar4.f81131c : null;
            fVar = new in.swiggy.android.widget.compact.item.compose.kit.f(f2, str7, textColor, textColor2, textColor3, list2, compactItemRatingGradientDirection2, num, textStyleV2, textStyleV3, iA, iA2, iA3, hVar2, hVar3, z4, !(str8 == null || str8.length() == 0));
        } else {
            zU = zU;
            z = true;
            str = null;
            fVar = null;
        }
        String str9 = hVar.f69673a;
        String str10 = menuItem.mId;
        if (str10 != null) {
            str10 = StringsKt.T(str10) ? str : str10;
            str10 = str10 == null ? hVar.f69673a : str10;
        }
        String str11 = str10;
        String str12 = menuItem.mName;
        String str13 = str12 == null ? "" : str12;
        String str14 = menuItem.mImagePath;
        String str15 = str14 != null ? str14 : "";
        in.swiggy.android.dls.imageloading.a aVar5 = new in.swiggy.android.dls.imageloading.a((x.x(str15, "http://", false) || x.x(str15, "https://", false)) ? (in.swiggy.android.commonapp.search.compose.result.filters.i) h3Var.f714g : in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) h3Var.f712e, false, null, null, false, false, 511), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(h3Var, 10));
        in.swiggy.android.commons.liteListing.h hVar4 = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.widget.compact.item.compose.kit.g gVar = new in.swiggy.android.widget.compact.item.compose.kit.g(aVar5, str15, str12, in.swiggy.android.commons.liteListing.g.f31891a.b);
        CompactItemDietaryClassification compactItemDietaryClassification = menuItem.mIsVeg ? CompactItemDietaryClassification.VEG : CompactItemDietaryClassification.NON_VEG;
        String strH = zU ? menuItem.h() : str;
        CompactItemRatingLayout compactItemRatingLayout = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) h3Var.f713f)).a() == AppType.Swiggy ? CompactItemRatingLayout.GRADIENT : CompactItemRatingLayout.NORMAL;
        String str16 = menuItem.imageOverlayText;
        String str17 = (str16 == null || str16.length() <= 0) ? str : str16;
        CompactItemOfferKind compactItemOfferKind = menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH ? CompactItemOfferKind.DEAL_RUSH : CompactItemOfferKind.STANDARD;
        if (menuItem.y()) {
            String strM2 = menuItem.m();
            strM2.getClass();
            if (StringsKt.T(strM2)) {
                z2 = z;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f69664h = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.compact.item.compose.kit.i(str9, str11, str13, gVar, compactItemDietaryClassification, strF, strH, zEquals, strValueOf, strD, fVar, compactItemRatingLayout, str17, compactItemOfferKind, z3, strM, z2, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) h3Var.f713f)).a()) == ThemeType.POP ? z : false, hVar.f69674c.mId, hVar.n, e0VarD)));
    }

    public final void a() {
        h hVar = this.f69658a;
        AnalyticsData analyticsData = hVar.f69675d;
        b(analyticsData != null ? analyticsData.getPosition() : null, "click-item-add");
        MenuItem menuItem = hVar.b.getMenuItem();
        Restaurant restaurant = hVar.f69674c;
        menuItem.getClass();
        restaurant.getClass();
        ((in.swiggy.android.listingkit.interfaces.x) this.b.f57224c).j(menuItem, restaurant, MenuItem.NON_VEG);
    }

    public final void b(Integer num, String str) {
        String value;
        h hVar = this.f69658a;
        AnalyticsData analyticsData = hVar.f69675d;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "";
        }
        String str2 = value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = this.f69660d.d(hVar, "direct");
        in.swiggy.android.analytics.interfaces.a aVar = this.f69661e;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(iIntValue, screenName, str, str2, strD);
        cVarF.getClass();
        if (hVar.o && (str.equals("click-item-add") || str.equals("click-item-image"))) {
            RequestContextMetadata requestContextMetadata = hVar.f69682k;
            aVar.b(v.n(cVarF, requestContextMetadata != null ? requestContextMetadata.getHighPriorityMetaData() : null, hVar.f69674c));
        }
        aVar.d(cVarF);
    }

    public final void c(boolean z) {
        s sVar;
        String string;
        Object failure;
        q0 q0Var = this.f69662f;
        int iIntValue = ((Number) q0Var.getValue()).intValue();
        h hVar = this.f69658a;
        ListingMenuItem listingMenuItem = hVar.b;
        MenuItem menuItem = listingMenuItem.getMenuItem();
        Restaurant restaurant = hVar.f69674c;
        menuItem.getClass();
        int iC0 = this.b.d(restaurant).getCart().c0(menuItem);
        if (iIntValue != iC0) {
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            j jVar = this.f69659c;
            in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) jVar.f69688c;
            menuItem2.getClass();
            if (iIntValue != iC0) {
                if (iIntValue < iC0 && iC0 == 1) {
                    string = kVar.getString(n.compact_item_added_short);
                } else if (iIntValue < iC0) {
                    string = kVar.d(n.compact_item_added_description, menuItem2.mName, Integer.valueOf(iC0));
                } else {
                    string = iC0 == 0 ? kVar.getString(n.compact_item_removed_short) : kVar.d(n.compact_item_removed_description, menuItem2.mName, Integer.valueOf(iC0));
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) jVar.b;
                try {
                    kotlin.k kVar2 = Result.b;
                    failure = in.swiggy.android.widget.rxcards.viewmodels.rig.c.class;
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = j.class;
                }
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M((Class) failure, string);
            }
        }
        Integer numValueOf = Integer.valueOf(iC0);
        q0Var.getClass();
        q0Var.l(null, numValueOf);
        if (z && iC0 > 0 && (sVar = hVar.p.f69672c) != null) {
            in.swiggy.android.analytics.attribution.b bVar = hVar.f69676e;
            if (bVar != null) {
                this.f69661e.k(bVar);
            }
            int i2 = sVar.f77576a;
            MenuItemV2Entity menuItemV2Entity = this.f69663g;
            switch (i2) {
                case 0:
                    menuItemV2Entity.getClass();
                    sVar.b.Q0(menuItemV2Entity);
                    break;
                default:
                    menuItemV2Entity.getClass();
                    sVar.b.Q0(menuItemV2Entity);
                    break;
            }
        }
    }
}
