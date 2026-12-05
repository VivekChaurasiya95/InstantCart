package in.swiggy.android.mxn.grid.viewmodels.itemcollection;

import android.graphics.drawable.Drawable;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.discovery.reorder.p;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mxn.n;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.utils.k;
import in.swiggy.android.widget.restaurant.commons.services.i;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59628a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f59628a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextMessage message;
        String strP0;
        String strP1;
        List<MenuItem> menuItems;
        String str;
        SwiggyOneLogo logoCtx;
        Integer badgeType;
        Integer badgeType2;
        Drawable drawableF;
        int i2 = this.f59628a;
        boolean z = false;
        z = false;
        z = false;
        boolean z2 = false;
        size = 0;
        int size = 0;
        z = false;
        z = false;
        boolean z3 = false;
        z = false;
        z = false;
        String logo = null;
        f fVar = this.b;
        switch (i2) {
            case 0:
                return fVar.f59635a.getRestaurant();
            case 1:
                OrderabilityCommunication orderabilityCommunication = fVar.M0().orderabilityCommunication;
                if (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) {
                    return null;
                }
                return message.getText();
            case 2:
                int i3 = fVar.f59640g;
                in.swiggy.android.commons.utils.contextservice.c cVar = fVar.f59644k;
                if (cVar != null) {
                    return Integer.valueOf(kotlin.math.c.b(k.d(i3, cVar)));
                }
                Intrinsics.l("contextService");
                throw null;
            case 3:
                return Boolean.valueOf(!StringsKt.T(com.bumptech.glide.f.u(fVar.M0())));
            case 4:
                if (((Boolean) fVar.Y.getF87262a()).booleanValue() && (strP0 = fVar.P0()) != null && (!StringsKt.T(strP0))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                if (!((Boolean) fVar.Y.getF87262a()).booleanValue() && (strP1 = fVar.P0()) != null && (!StringsKt.T(strP1))) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 6:
                Lazy lazy = fVar.W;
                Lazy lazy2 = fVar.X;
                String str2 = (String) lazy2.getF87262a();
                ObservableField observableField = fVar.c0;
                ObservableField observableField2 = fVar.Z;
                if (str2 != null && str2.length() != 0) {
                    observableField2.f(Icon.GENERIC_INFO_12_DP);
                    observableField.f(IconColor.COLOR_NEGATIVE);
                    return (String) lazy2.getF87262a();
                }
                if (!com.google.android.play.core.appupdate.b.v0((String) lazy.getF87262a())) {
                    return "";
                }
                observableField2.f(Icon.OFFER_16_DP);
                observableField.f(IconColor.COLOR_PRIMARY);
                if (((Boolean) fVar.P.getF87262a()).booleanValue()) {
                    String str3 = (String) lazy.getF87262a();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String lowerCase = str3.toLowerCase(locale);
                    lowerCase.getClass();
                    return l.o(x.i(lowerCase), " + ");
                }
                String str4 = (String) lazy.getF87262a();
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String lowerCase2 = str4.toLowerCase(locale2);
                lowerCase2.getClass();
                return x.i(lowerCase2);
            case 7:
                return fVar.f59635a.getMarkerComms().getText();
            case 8:
                return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(fVar.f59635a.getMarkerComms().getTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            case 9:
                in.swiggy.android.itemcollection.quicks.analytics.a aVarF0 = fVar.F0();
                HashMap map = fVar.E;
                aVarF0.h(fVar.L, fVar.M0(), fVar.f59635a, fVar.f59636c, fVar.x);
                if (fVar.f59639f) {
                    Object obj = fVar.M0().requestContexts;
                    if (obj == null) {
                        obj = EmptyList.f87280a;
                    }
                    HashMap mapE = p0.e(new Pair("restaurant_request_context", obj));
                    if (!map.isEmpty()) {
                        mapE.put("nav_search_meta_map", map);
                    }
                    in.swiggy.android.listingkit.interfaces.k kVar = fVar.o;
                    if (kVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    kVar.c(mapE, "menu", fVar.M0().mId);
                } else {
                    fVar.f59635a.setAreAllItemsVisible(true);
                    fVar.Q0();
                }
                return Unit.f87273a;
            case 10:
                ObservableBoolean observableBooleanI0 = fVar.I0();
                String str5 = fVar.M0().mId;
                str5.getClass();
                i iVar = fVar.f59645l;
                if (iVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.a aVar = fVar.n;
                if (aVar == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = fVar.t;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k kVar2 = fVar.o;
                if (kVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                io.reactivex.internal.disposables.a aVar3 = fVar.p;
                if (aVar3 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                p pVar = fVar.u;
                if (pVar == null) {
                    Intrinsics.l("reOrderOnSearchRepository");
                    throw null;
                }
                in.swiggy.android.rx.favorite.usecase.c cVar2 = new in.swiggy.android.rx.favorite.usecase.c(observableBooleanI0, str5, iVar, aVar, aVar2, kVar2, aVar3, new r1(fVar.x1, fVar.y1, fVar.K0()), pVar, new c(fVar, 24), null, 1024);
                cVar2.a();
                return cVar2;
            case 11:
                return Boolean.valueOf(fVar.M0().sla.iconType == IconType.ICON_TYPE_EXPRESS);
            case 12:
                fVar.D.f(true);
                ((in.swiggy.android.rx.favorite.usecase.c) fVar.A1.getF87262a()).b();
                return Unit.f87273a;
            case 13:
                in.swiggy.android.itemcollection.quicks.analytics.a aVarF1 = fVar.F0();
                HashMap map2 = fVar.E;
                aVarF1.g(fVar.b, fVar.f59635a, fVar.P0(), (String) fVar.c1.getF87262a(), fVar.f59636c, fVar.x, fVar.I0().b);
                aVarF1.b(fVar.M0(), fVar.b, fVar.f59635a.getWidgetId(), fVar.f59636c);
                Object obj2 = fVar.M0().requestContexts;
                if (obj2 == null) {
                    obj2 = EmptyList.f87280a;
                }
                HashMap mapE2 = p0.e(new Pair("restaurant_request_context", obj2));
                if (!map2.isEmpty()) {
                    mapE2.put("nav_search_meta_map", map2);
                }
                in.swiggy.android.listingkit.interfaces.k kVar3 = fVar.o;
                if (kVar3 != null) {
                    kVar3.c(mapE2, "menu", fVar.M0().mId);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 14:
                return fVar.K0().getString(in.swiggy.android.itemcollection.d.show_more_action_text);
            case 15:
                String strP2 = fVar.P0();
                if (strP2 == null) {
                    strP2 = "";
                }
                if (strP2.length() == 0) {
                    return fVar.K0().d(in.swiggy.android.itemcollection.d.quicks_header_description_a11y_no_offers, fVar.M0().mName, fVar.M0().o());
                }
                in.swiggy.android.mvvm.services.k kVarK0 = fVar.K0();
                int i4 = in.swiggy.android.itemcollection.d.quicks_header_description_a11y;
                String str6 = fVar.M0().mName;
                String strO = fVar.M0().o();
                String strP3 = fVar.P0();
                return kVarK0.d(i4, str6, strO, x.p(strP3 != null ? strP3 : "", " +", false) ? l.o(fVar.P0(), " one benefits") : fVar.P0());
            case 16:
                return fVar.K0().getString(in.swiggy.android.itemcollection.d.view_full_menu_a11y_cta);
            case 17:
                return new ObservableBoolean(fVar.M0().isFavourite);
            case 18:
                ItemCollectionModel itemCollectionModel = fVar.f59635a;
                int size2 = itemCollectionModel.getMenuItems().size();
                MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
                if (menuItemsWithSectionTitle != null && (menuItems = menuItemsWithSectionTitle.getMenuItems()) != null) {
                    size = menuItems.size();
                }
                return Integer.valueOf(size2 + size);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return fVar.M0().mName;
            case 20:
                String strO2 = fVar.M0().o();
                return strO2 == null ? "" : strO2;
            case 21:
                int iN = fVar.K0().n(g.dimen_42dp);
                HashMap mapE3 = p0.e(new Pair("widgetId", fVar.f59635a.getWidgetId()));
                in.swiggy.android.commons.utils.contextservice.c cVar3 = fVar.f59644k;
                if (cVar3 != null) {
                    return ((in.swiggy.android.commons.utils.contextservice.b) cVar3).z(iN, iN, fVar.M0().mImagePath, !fVar.M0().q(), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar3).r() : null, mapE3, false, false);
                }
                Intrinsics.l("contextService");
                throw null;
            case 22:
                return fVar.M0().t() ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            case 23:
                return Boolean.valueOf(fVar.M0().q());
            case 24:
                in.swiggy.android.analytics.interfaces.a aVar4 = fVar.t;
                if (aVar4 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarQ = aVar4.q(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY, "click-favorite-button-item", fVar.M0().mId, String.valueOf(fVar.b + 1), JSONObjectInstrumentation.toString(new JSONObject(o0.b(new Pair("Favorite", Boolean.valueOf(!fVar.I0().b))))));
                cVarQ.getClass();
                return cVarQ;
            case 25:
                SwiggyOneInfo swiggyOneInfo = fVar.M0().swiggyOneInfo;
                if (swiggyOneInfo != null && (logoCtx = swiggyOneInfo.getLogoCtx()) != null) {
                    logo = logoCtx.getLogo();
                }
                if (logo != null && logo.length() != 0 && ((str = (String) fVar.X.getF87262a()) == null || str.length() == 0)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 26:
                SwiggyOneInfo swiggyOneInfo2 = fVar.M0().swiggyOneInfo;
                if (swiggyOneInfo2 == null || (badgeType = swiggyOneInfo2.getBadgeType()) == null) {
                    return "";
                }
                String string = (!((Boolean) fVar.P.getF87262a()).booleanValue() || badgeType.intValue() == 2) ? "" : fVar.K0().getString(n.benefits);
                return string == null ? "" : string;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Restaurant restaurantM0 = fVar.M0();
                ObservableInt observableInt = fVar.R;
                SwiggyOneInfo swiggyOneInfo3 = restaurantM0.swiggyOneInfo;
                if (swiggyOneInfo3 != null && (badgeType2 = swiggyOneInfo3.getBadgeType()) != null) {
                    int iIntValue = badgeType2.intValue();
                    if (!((Boolean) fVar.P.getF87262a()).booleanValue()) {
                        observableInt.f(fVar.K0().n(g.dimen_8dp));
                        drawableF = fVar.K0().f(in.swiggy.dls.componentkit.f.ic_one_8dp);
                    } else if (iIntValue == 2) {
                        observableInt.f(fVar.K0().n(g.dimen_8dp));
                        drawableF = fVar.K0().f(in.swiggy.dls.componentkit.f.ic_one_lite_8dp);
                    } else if (iIntValue == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) {
                        if (fVar.f59639f) {
                            observableInt.f(fVar.K0().n(g.dimen_12dp));
                        } else {
                            observableInt.f(fVar.K0().n(g.dimen_14dp));
                        }
                        drawableF = fVar.K0().f(in.swiggy.android.dls.i.dls_ck_one_blck_star);
                    } else {
                        observableInt.f(fVar.K0().n(g.dimen_8dp));
                        drawableF = fVar.K0().f(in.swiggy.dls.componentkit.f.ic_one_8dp);
                    }
                    if (drawableF != null) {
                        return drawableF;
                    }
                }
                Drawable drawableF2 = fVar.K0().f(in.swiggy.dls.componentkit.f.ic_one_8dp);
                observableInt.f(fVar.K0().n(g.dimen_8dp));
                return drawableF2;
            case 28:
                int iN2 = fVar.K0().n(h.spacing_medium);
                in.swiggy.android.commons.utils.contextservice.c cVar4 = fVar.f59644k;
                if (cVar4 != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.l(cVar4, iN2, iN2, fVar.f59635a.getMarkerComms().getIconImageId(), null, 56);
                }
                Intrinsics.l("contextService");
                throw null;
            default:
                return fVar.f59635a.getMarkerComms().getIconTintColor();
        }
    }
}
