package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.o;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.q;
import in.swiggy.dls.componentkit.menuitem.r;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i implements in.swiggy.android.mvvm.base.a, o, in.swiggy.swiggy.mxn_kit.interfaces.b {
    public final IFeatureFlags A;
    public final SharedPreferences B;
    public final in.swiggy.android.repositories.interfaces.a C;
    public final in.swiggy.dls.componentkit.menuitem.usecase.b D;
    public final in.swiggy.android.apputils.usecase.d E;
    public final Lazy F;
    public in.swiggy.android.repositories.cart.interfaces.cart.a G;
    public LambdaSubscriber H;
    public c0 I;
    public c0 J;
    public final ObservableField K;
    public final boolean L;
    public final boolean M;
    public final String N;
    public final boolean O;
    public final ObservableBoolean P;
    public LambdaSubscriber Q;
    public final boolean R;
    public final String S;
    public final String T;
    public final String U;
    public final Lazy V;
    public boolean W;
    public boolean X;
    public final Lazy Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f78019a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f78023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f78025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CTA f78027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f78028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f78029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78030m;
    public final String n;
    public final boolean o;
    public final HashMap p;
    public final String q;
    public final Lazy r;
    public final in.swiggy.android.apputils.c0 s;
    public final in.swiggy.android.analytics.interfaces.a t;
    public final in.swiggy.android.mvvm.services.k u;
    public final in.swiggy.android.commons.utils.contextservice.c v;
    public final ICartService w;
    public final in.swiggy.android.commonsui.utils.dls.j x;
    public final in.swiggy.android.commonsui.utils.dls.i y;
    public final in.swiggy.android.repositories.interfaces.b z;

    /* JADX WARN: Code duplicated, block: B:7:0x00c5  */
    public i(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, int i2, String str, CTA cta, int i3, in.swiggy.android.listingkit.handlers.a aVar4, in.swiggy.android.analytics.attribution.b bVar, String str2, boolean z, HashMap map, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, String str3) {
        boolean z2;
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        str.getClass();
        aVar5.getClass();
        str3.getClass();
        this.f78019a = listingMenuItem;
        this.b = restaurant;
        this.f78020c = analyticsData;
        this.f78021d = aVar;
        this.f78022e = aVar2;
        this.f78023f = aVar3;
        this.f78024g = kVar;
        this.f78025h = i2;
        this.f78026i = str;
        this.f78027j = cta;
        this.f78028k = i3;
        this.f78029l = aVar4;
        this.f78030m = bVar;
        this.n = str2;
        this.o = z;
        this.p = map;
        this.q = str3;
        this.r = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(14));
        this.s = aVar5.r;
        this.t = aVar5.f72930e;
        this.u = aVar5.f72927a;
        this.v = aVar5.b;
        ICartServiceProvider iCartServiceProvider = aVar5.f72937l;
        String str4 = restaurant.mId;
        str4.getClass();
        this.w = iCartServiceProvider.getCartService(new CartServiceProviderContext(str4, null, 2, null));
        this.x = aVar5.f72928c;
        this.y = aVar5.f72929d;
        this.z = aVar5.f72934i;
        this.A = aVar5.f72938m;
        this.B = aVar5.f72935j;
        this.C = aVar5.K;
        this.D = aVar5.J;
        this.E = aVar5.p;
        this.F = LazyKt.lazy(new g(this, 2));
        this.K = new ObservableField(0);
        boolean z3 = true;
        if (listingMenuItem.getMenuItem().y()) {
            String strM = listingMenuItem.getMenuItem().m();
            strM.getClass();
            if (StringsKt.T(strM)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.L = z2;
        boolean zQ = restaurant.q();
        this.M = zQ;
        String strM2 = !listingMenuItem.getMenuItem().mIsInStock ? listingMenuItem.getMenuItem().m() : null;
        this.N = strM2;
        if (!zQ || (strM2 != null && strM2.length() != 0)) {
            z3 = false;
        }
        this.O = z3;
        this.P = new ObservableBoolean(false);
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        this.R = h0.c0(listingMenuItem.getMenuItem(), restaurant);
        String lockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        this.S = lockedMessage == null ? "" : lockedMessage;
        String unlockedMessage = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        this.T = unlockedMessage != null ? unlockedMessage : "";
        this.U = listingMenuItem.getMenuItem().j();
        this.V = LazyKt.lazy(new g(this, 3));
        this.Y = LazyKt.lazy(new g(this, 4));
    }

    @Override // in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_31dp;
        in.swiggy.android.mvvm.services.k kVar = this.u;
        int iN = kVar.n(i2);
        boolean z = this.o;
        Lazy lazy = this.Y;
        int iIntValue = z ? ((Number) lazy.getF87262a()).intValue() : ((Number) lazy.getF87262a()).intValue() - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp);
        return this.R ? iIntValue + iN : iIntValue;
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a d() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.G;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final String f(String str, String str2, String str3) {
        String context;
        str.getClass();
        AnalyticsData analyticsData = this.f78020c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String str4 = this.n;
        if (str4 != null) {
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.put("collid", str4);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                context = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        String str5 = this.b.mId;
        str5.getClass();
        String strB = in.swiggy.android.searchutils.c.b(context, "rest_id", str5);
        ListingMenuItem listingMenuItem = this.f78019a;
        String str6 = listingMenuItem.getMenuItem().mId;
        str6.getClass();
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strB, "item_id", str6), "shown_price", String.valueOf(listingMenuItem.getMenuItem().e())), "actual_price", String.valueOf(listingMenuItem.getMenuItem().n())), "verticalTiles", str);
        if (str2 != null) {
            strD = in.swiggy.android.searchutils.c.d(strD, "horizontalPosition", str2);
        }
        return str3 != null ? in.swiggy.android.searchutils.c.d(strD, "horizontalTiles", str3) : strD;
    }

    public final DietaryClassification g() {
        return Intrinsics.e(this.f78019a.getMenuItem().r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG;
    }

    public final void h() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarD = d();
        ListingMenuItem listingMenuItem = this.f78019a;
        int iC0 = aVarD.c0(listingMenuItem.getMenuItem());
        ObservableField observableField = this.K;
        Integer num = (Integer) observableField.b;
        int iIntValue = num != null ? num.intValue() : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
        in.swiggy.android.mvvm.services.k kVar = this.u;
        if (iIntValue < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.getString(d0.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.d(d0.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (iIntValue > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.getString(d0.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(h.class, kVar.d(d0.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        observableField.f(Integer.valueOf(d().c0(listingMenuItem.getMenuItem())));
    }

    public in.swiggy.android.menucommons.generator.b i() {
        return (in.swiggy.android.menucommons.generator.b) this.r.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        Spanned spannedP;
        String strH;
        String str;
        Drawable drawableF;
        ICartService iCartService = this.w;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        this.G = cart;
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.Q);
        io.reactivex.disposables.b bVarL = iCartService.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(12, new f(this, 0)), new in.swiggy.android.widget.rdg.compose.factory.b(13, new f(this, 3)));
        this.Q = (LambdaSubscriber) bVarL;
        this.f78021d.b(bVarL);
        boolean z = this.X;
        Restaurant restaurant = this.b;
        IFeatureFlags iFeatureFlags = this.A;
        ObservableBoolean observableBoolean = this.P;
        if (z) {
            observableBoolean.f(h0.u(restaurant, iCartService, iFeatureFlags));
        } else {
            ListingMenuItem listingMenuItem = this.f78019a;
            MenuItem menuItem = listingMenuItem.getMenuItem();
            menuItem.getClass();
            in.swiggy.android.mvvm.services.k kVar = this.u;
            kVar.getClass();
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
            in.swiggy.dls.componentkit.srp.d dVarA = null;
            RatingInfoSize ratingInfoSize = (4080 & 32) != 0 ? RatingInfoSize.Normal : null;
            if ((4080 & 64) != 0 && 3.0f <= fR) {
                int i2 = (fR > 4.0f ? 1 : (fR == 4.0f ? 0 : -1));
            }
            TextStyleV2 textStyleV2 = (4080 & 256) != 0 ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : null;
            TextColor textColor = (4080 & 512) != 0 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : null;
            ratingInfoSize.getClass();
            textStyleV2.getClass();
            textColor.getClass();
            in.swiggy.android.widget.rxcards.viewmodels.rig.h aVar = this.O ? new in.swiggy.dls.componentkit.menuitem.a(new g(this, 1), new g(this, 0), new HorizontalRestaurantDishItemViewModel$setDataModel$actionBtn$1(0, this, i.class, "launchCart", "launchCart()V", 0), this.L ? kVar.getString(in.swiggy.android.commonsui.ui.n.customization_available) : "", (ThemeType) null, (AddItemButtonV2Variant) null, 112) : new in.swiggy.dls.componentkit.menuitem.b(this.N);
            if (listingMenuItem.getMenuItem().u()) {
                spannedP = listingMenuItem.getMenuItem().o();
                strH = listingMenuItem.getMenuItem().h();
            } else {
                spannedP = listingMenuItem.getMenuItem().p();
                strH = "";
            }
            Spanned spanned = spannedP;
            observableBoolean.f(h0.u(restaurant, iCartService, iFeatureFlags));
            String str5 = listingMenuItem.getMenuItem().mImagePath;
            String str6 = (str5 == null || str5.length() == 0) ? null : listingMenuItem.getMenuItem().mImagePath;
            MenuItem menuItem2 = listingMenuItem.getMenuItem();
            RibbonData ribbonData = menuItem2.ribbonData;
            if (ribbonData == null || (str = ribbonData.mText) == null) {
                str = "";
            }
            r rVar = (menuItem2.isBestSeller.booleanValue() || (str.length() > 0 && "Bestseller".equalsIgnoreCase(str))) ? new r(kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller)) : null;
            int i3 = menuItem2.itemLevelDiscount;
            if (i3 == 1 || i3 == 3) {
                if (i3 != 1) {
                    drawableF = i3 != 3 ? kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1);
                } else {
                    drawableF = kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
                }
                rVar = new r(drawableF);
            }
            r rVar2 = rVar;
            String str7 = listingMenuItem.getMenuItem().mName;
            str7.getClass();
            q qVar = new q(str7, spanned, g(), null, null, null, null, null, null, null, in.swiggy.android.accounts.utils.b.F(listingMenuItem.getMenuItem().offerCategory), listingMenuItem.getMenuItem().offerHeader, listingMenuItem.getMenuItem().offerSubHeader, null, 0, 102392);
            String str8 = str6 == null ? "" : str6;
            in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
            Integer num = (Integer) this.K.b;
            in.swiggy.android.dls.a aVar2 = new in.swiggy.android.dls.a("", "");
            List<DishImageBadge> list = listingMenuItem.getMenuItem().imageBadges;
            list.getClass();
            in.swiggy.dls.componentkit.menuitem.n nVarV = androidx.camera.core.impl.utils.executor.i.v(list);
            in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVarJ = j();
            String str9 = listingMenuItem.getMenuItem().outOfStockImageId;
            HashMap mapE = p0.e(new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.s.b())));
            if (this.R) {
                boolean zU = h0.u(restaurant, iCartService, iFeatureFlags);
                String str10 = this.U;
                str10.getClass();
                dVarA = h0.A(str10, this.S, this.T, zU, ((in.swiggy.android.repositories.saveablecontexts.f) this.C).Q().booleanValue(), false);
            }
            c0 c0Var = new c0(qVar, str8, dVar, rVar2, null, num, aVar, aVar2, new g(this, 5), strH, null, false, null, dVarJ, null, nVarV, null, mapE, null, null, Boolean.FALSE, str9, null, 0, null, null, null, new f(this, 4), null, null, 0, dVarA, null, null, null, null, null, null, null, 0, 2140846592, 16375);
            this.J = c0Var;
            this.I = c0Var;
            this.X = true;
        }
        h();
        p();
    }

    public final in.swiggy.dls.componentkit.menuitem.dishtagitem.d j() {
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        if (!this.o) {
            return null;
        }
        List<MenuSpecialItemCategoryTags> list = this.f78019a.getMenuItem().newSpecialCategoryTags;
        list.getClass();
        List<MenuSpecialItemCategoryTags> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list2) {
            String text = menuSpecialItemCategoryTags.getText();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
            LabelFont font = menuSpecialItemCategoryTags.getFont();
            if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
        }
        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
    }

    public final boolean k() {
        String str = this.b.adTrackingID;
        return (!com.airbnb.lottie.compose.a.C(this.A, "fmp_rdg_collection_ads", false) || str == null || StringsKt.T(str)) ? false : true;
    }

    public final void m() {
        in.swiggy.android.listingkit.interfaces.k.v(this.f78024g, "web_cart", null, p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility")), 2);
    }

    public void n() {
        in.swiggy.android.analytics.attribution.b bVar = this.f78030m;
        if (bVar != null) {
            this.t.k(bVar);
        }
    }

    public void o(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap;
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        ListingMenuItem listingMenuItem = this.f78019a;
        String strK = listingMenuItem.getMenuItem().k();
        String strF = f(str2, str3, str4);
        boolean zK = k();
        Restaurant restaurant = this.b;
        if (zK) {
            String str5 = restaurant.adTrackingID;
            str5.getClass();
            strF.getClass();
            try {
                JSONObject jSONObject = new JSONObject(strF);
                jSONObject.put("adTrackingId", str5);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                strF = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        String str6 = strF;
        String strM = defpackage.w.m(restaurant.mId, "~", listingMenuItem.getMenuItem().mId);
        strK.getClass();
        String strValueOf = String.valueOf(this.P.b);
        strValueOf.getClass();
        HashMap map = this.p;
        if (map == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
            linkedHashMap2.put("extra_offer_price", strK);
            linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
            linkedHashMap = linkedHashMap2;
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.t.i("affordable-meals", str, strM, str2, str6, linkedHashMap);
        cVarI.getClass();
        this.t.d(cVarI);
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.H);
    }

    public void p() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.H);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) this.w.subscribeMenuItemChanged(this.f78019a.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(10, new f(this, 1)), new in.swiggy.android.widget.rdg.compose.factory.b(11, new f(this, 2)));
        this.H = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78021d);
    }
}
