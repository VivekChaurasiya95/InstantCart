package in.swiggy.android.dish.dishviewmodels;

import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43720a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ x(int i2, c0 c0Var) {
        this.f43720a = i2;
        this.b = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String str;
        String str2;
        Function1 function1L2;
        int i2 = this.f43720a;
        int i3 = 26;
        int i4 = 27;
        boolean z = true;
        c0 c0Var = this.b;
        switch (i2) {
            case 0:
                c0 c0Var2 = this.b;
                return new in.swiggy.android.dls.addbutton.f(new x(i4, c0Var2), new x(i3, c0Var2), new DishViewModelV4$addButtomDataModel$2$1(0, c0Var2, c0.class, "goToCart", "goToCart()V", 0), c0Var2.f4(), c0Var2.x.b, null, 96);
            case 1:
                c0 c0Var3 = this.b;
                String strF4 = c0Var3.f4();
                x xVar = new x(i4, c0Var3);
                x xVar2 = new x(i3, c0Var3);
                DishViewModelV4$addButtonDataModelV2$2$1 dishViewModelV4$addButtonDataModelV2$2$1 = new DishViewModelV4$addButtonDataModelV2$2$1(0, c0Var3, c0.class, "goToCart", "goToCart()V", 0);
                int i5 = c0Var3.x.b;
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                if (c0Var3.M.f43533m != null) {
                    return new in.swiggy.android.dls.addbutton.g(qVar, xVar, xVar2, dishViewModelV4$addButtonDataModelV2$2$1, strF4, i5, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 260032);
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 2:
                d0 d0Var = c0Var.M;
                in.swiggy.android.dish.badge.d dVar = d0Var.n;
                if (dVar == null) {
                    Intrinsics.l("dynamicWidgetBadgeProviderFactory");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.i iVarB = d0Var.b();
                in.swiggy.android.analytics.interfaces.a aVarK = c0Var.k();
                in.swiggy.android.listingkit.interfaces.k kVar = d0Var.b;
                if (kVar != null) {
                    return dVar.a(iVarB, aVarK, kVar, d0Var.d());
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 3:
                d0 d0Var2 = c0Var.M;
                return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) d0Var2.f43522a.a()).b.d() - d0Var2.f43522a.d().n(c0Var.O2));
            case 4:
                return Boolean.valueOf(c0Var.r && c0Var.s.length() == 0 && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) c0Var.M.a()).a()));
            case 5:
                d0 d0Var3 = c0Var.M;
                return Integer.valueOf(((((in.swiggy.android.commons.utils.contextservice.b) d0Var3.f43522a.a()).b.d() - d0Var3.f43522a.d().n(in.swiggy.android.dish.e.dimen_108dp)) * 2) / 3);
            case 6:
                int iIntValue = ((Number) c0Var.P2.getF87262a()).intValue() * 2;
                return Integer.valueOf(iIntValue > 0 ? iIntValue / 3 : 0);
            case 7:
                d0 d0Var4 = c0Var.M;
                return Boolean.valueOf(StringsKt.K(((in.swiggy.android.repositories.saveablecontexts.h) d0Var4.f43522a.f()).b("browsability_xp", "old_ui"), "new_ui", false) && c0Var.L.getShowInTabLayout() && !((in.swiggy.android.commons.utils.contextservice.b) d0Var4.f43522a.a()).H());
            case 8:
                return Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.h) c0Var.M.f43522a.f()).b("browsability_xp", "old_ui").equals("new_ui_with_small_card") && c0Var.L.getShowInTabLayout());
            case 9:
                MenuItem menuItem = c0Var.f43692j;
                String strA = menuItem.a();
                return (strA == null || strA.length() == 0) ? "" : c0Var.M.f43522a.d().d(in.swiggy.android.dish.j.allergen_info, menuItem.a());
            case 10:
                d0 d0Var5 = c0Var.M;
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) d0Var5.f43522a.a()).b.d();
                if (980 <= iD && iD < 1001) {
                    iD = 1000;
                }
                int i6 = iD;
                int i7 = (int) (((double) i6) / 1.5d);
                in.swiggy.android.commons.utils.contextservice.c cVarA = d0Var5.f43522a.a();
                MenuItem menuItem2 = c0Var.f43692j;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarA).y(i7, i6, menuItem2.mImagePath, (menuItem2.mIsInStock || (str = menuItem2.outOfStockImageId) == null || str.length() == 0) ? false : true, ((in.swiggy.android.commons.utils.contextservice.b) cVarA).r(), c0Var.A1);
            case 11:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                MenuItemV2Entity menuItemV2Entity = c0Var.L;
                RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = menuItemV2Entity.getWidgetId();
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 12:
                in.swiggy.android.commons.utils.contextservice.c cVarA2 = c0Var.M.f43522a.a();
                String str3 = c0Var.f43692j.mImagePath;
                if (c0Var.r && StringsKt.T(c0Var.s)) {
                    z = false;
                }
                return in.swiggy.android.commons.utils.contextservice.c.h(cVarA2, str3, z, c0Var.A1);
            case 13:
                d0 d0Var6 = c0Var.M;
                in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.c(in.swiggy.android.commonsui.utils.dls.j.b(d0Var6.c(), c0Var.t2.b, null, null, false, false, 510), in.swiggy.android.commonsui.utils.dls.i.c(d0Var6.b(), 0, false, null, false, 31));
                if (!c0Var.v4()) {
                    List<DishImageBadge> list = c0Var.f43692j.imageBadges;
                    list.getClass();
                    cVar.a(c0Var.j4(list), c0Var.e2.b ? BadgeViewTypeVariant.EnlargedDish : BadgeViewTypeVariant.Dish);
                }
                return cVar;
            case 14:
                int iIntValue2 = ((Number) c0Var.K2.getF87262a()).intValue();
                int i8 = c0Var.J2;
                in.swiggy.android.commons.utils.contextservice.c cVarA3 = c0Var.M.f43522a.a();
                String str4 = c0Var.f43692j.mImagePath;
                str4.getClass();
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarA3;
                return bVar.C(i8, iIntValue2, bVar.r(), str4, c0Var.A1, (c0Var.r && StringsKt.T(c0Var.s)) ? false : true, true);
            case 15:
                return new t(c0Var, 0);
            case 16:
                return Boolean.valueOf(c0Var.r && c0Var.s.length() == 0 && com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) c0Var.M.a()).a()));
            case 17:
                d0 d0Var7 = c0Var.M;
                MenuItemV2Entity menuItemV2Entity2 = c0Var.L;
                in.swiggy.android.dishkit.interfaces.a aVar2 = d0Var7.f43528h;
                if (aVar2 != null && (function1L2 = aVar2.L2()) != null) {
                    function1L2.invoke(menuItemV2Entity2);
                }
                MenuItem menuItem3 = c0Var.f43692j;
                menuItemV2Entity2.getClass();
                AnalyticsData analyticsData = menuItemV2Entity2.getAnalyticsData();
                if (analyticsData != null) {
                    String context = analyticsData.getContext();
                    if (context != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(context);
                            jSONObject.put("Source", "null");
                            String string = JSONObjectInstrumentation.toString(jSONObject);
                            string.getClass();
                            context = string;
                        } catch (JSONException e2) {
                            in.swiggy.android.commons.utils.w.l("DishUtils", e2);
                        }
                        str2 = context;
                    } else {
                        str2 = "-";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h0.C(c0Var.s(), (Map) c0Var.Y2.getF87262a(), menuItem3, c0Var.S3(), d0Var7.d()));
                    if (Intrinsics.e(analyticsData.getScreenName(), "menu-search") && com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) d0Var7.a()).a())) {
                        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, menuItem3.priceComparisonComms);
                    }
                    in.swiggy.android.analytics.interfaces.a aVarK2 = c0Var.k();
                    String screenName = analyticsData.getScreenName();
                    String str5 = menuItem3.mId;
                    String str6 = str5 == null ? "-" : str5;
                    Integer position = analyticsData.getPosition();
                    c0Var.k().d(aVarK2.s(screenName, "click-item-image", str6, position != null ? position.intValue() : 9999, str2, linkedHashMap));
                }
                return Unit.f87273a;
            case 18:
                return Boolean.valueOf(c0Var.r && c0Var.s.length() > 0 && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) c0Var.M.a()).a()));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Boolean.valueOf(c0Var.r && c0Var.s.length() > 0 && com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) c0Var.M.a()).a()));
            case 20:
                return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.d().getValue("enable_full_width_in_menu_item"), false));
            case 21:
                return Float.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.mvvm.i.dimen_16dp));
            case 22:
                z = c0Var.f43692j.imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED;
                d0 d0Var8 = c0Var.M;
                return Integer.valueOf(z ? d0Var8.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_150dp) : d0Var8.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
            case 23:
                return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.d().getValue("consumer_android_badges_framework_enabled"), true));
            case 24:
                if (((Boolean) c0Var.y2.getF87262a()).booleanValue()) {
                    MenuItem menuItem4 = c0Var.f43692j;
                    z = menuItem4.enableWidgetBadges && Intrinsics.e(menuItem4.dishType, "DINEOUT_DIGITAL_ITEM");
                }
                return Boolean.valueOf(z);
            case 25:
                in.swiggy.android.commons.utils.contextservice.c cVarA4 = c0Var.M.f43522a.a();
                Lazy lazy = c0Var.x2;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarA4).z(((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), c0Var.f43692j.outOfStockImageId, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarA4).r() : null, c0Var.A1, false, false);
            case 26:
                c0Var.l2 = true;
                MenuItem menuItem5 = c0Var.f43692j;
                ((t) c0Var.b3.getF87262a()).b();
                if (c0Var.p2.b) {
                    Restaurant restaurantS = c0Var.s();
                    Restaurant restaurantS2 = c0Var.s();
                    restaurantS2.getClass();
                    in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                    if (!h0.T(restaurantS2) && restaurantS2.pocketHeroMenuPopup == null) {
                        z = false;
                    }
                    Map mapC = h0.C(restaurantS, androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(z), dVarA)), menuItem5, c0Var.S3(), c0Var.M.d());
                    String str7 = menuItem5.mId;
                    str7.getClass();
                    HashMap map = (HashMap) c0Var.q2.b;
                    String strValueOf = String.valueOf(map != null ? (Integer) map.get(menuItem5.mId) : null);
                    String str8 = c0Var.c2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = c0Var.L.getData().getRestaurant().mId;
                    c0Var.A4(str7, strValueOf, c0Var.b4(str8, str9 != null ? str9 : ""), mapC);
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                c0Var.l2 = true;
                MenuItem menuItem6 = c0Var.f43692j;
                int i9 = c0Var.x.b;
                Lazy lazy2 = c0Var.b3;
                if (i9 == 0) {
                    ((t) lazy2.getF87262a()).a();
                } else {
                    ((t) lazy2.getF87262a()).c();
                }
                if (c0Var.p2.b) {
                    Restaurant restaurantS3 = c0Var.s();
                    Restaurant restaurantS4 = c0Var.s();
                    restaurantS4.getClass();
                    in.swiggy.android.commons.utils.gson.d dVarA2 = in.swiggy.android.tejas.commons.utils.a.a();
                    if (!h0.T(restaurantS4) && restaurantS4.pocketHeroMenuPopup == null) {
                        z = false;
                    }
                    Map mapC2 = h0.C(restaurantS3, androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(z), dVarA2)), menuItem6, c0Var.S3(), c0Var.M.d());
                    String str10 = menuItem6.mId;
                    str10.getClass();
                    HashMap map2 = (HashMap) c0Var.q2.b;
                    String strValueOf2 = String.valueOf(map2 != null ? (Integer) map2.get(menuItem6.mId) : null);
                    String str11 = c0Var.c2;
                    if (str11 == null) {
                        str11 = "";
                    }
                    String str12 = c0Var.L.getData().getRestaurant().mId;
                    c0Var.A4(str10, strValueOf2, c0Var.b4(str11, str12 != null ? str12 : ""), mapC2);
                }
                return Unit.f87273a;
            case 28:
                return in.swiggy.android.commons.utils.contextservice.c.h(c0Var.M.f43522a.a(), c0Var.f43692j.outOfStockImageId, false, c0Var.A1);
            default:
                return Integer.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
    }
}
