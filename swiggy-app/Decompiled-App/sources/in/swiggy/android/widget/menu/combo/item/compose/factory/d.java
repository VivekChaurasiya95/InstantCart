package in.swiggy.android.widget.menu.combo.item.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.q;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageSize;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.dish.compose.kit.MenuComboCartMutation;
import in.swiggy.android.widget.dish.compose.kit.l0;
import in.swiggy.android.widget.dish.compose.kit.m0;
import in.swiggy.android.widget.menu.combo.item.compose.kit.h;
import in.swiggy.android.widget.menu.combo.item.compose.kit.j;
import in.swiggy.android.widget.menu.combo.item.compose.kit.l;
import in.swiggy.android.widget.menu.combo.item.compose.kit.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f74944a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f74945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f74946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ICartService f74947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f74949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f74950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f74951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f74952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f74953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.menu.combo.item.compose.kit.c f74954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MenuComboItem f74955m;
    public final Restaurant n;
    public final boolean o;
    public in.swiggy.dls.componentkit.srp.d p;
    public final q0 q;
    public final e0 r;

    public d(MenuComboEntity menuComboEntity, AnalyticsData analyticsData, int i2, k kVar, Function1 function1, ICartService iCartService, in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, io.reactivex.internal.disposables.a aVar4, Set set, in.swiggy.android.widget.menu.combo.item.compose.kit.c cVar2) {
        kVar.getClass();
        function1.getClass();
        iCartService.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        aVar3.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        set.getClass();
        this.f74944a = analyticsData;
        this.b = i2;
        this.f74945c = kVar;
        this.f74946d = function1;
        this.f74947e = iCartService;
        this.f74948f = aVar;
        this.f74949g = iFeatureFlags;
        this.f74950h = aVar2;
        this.f74951i = cVar;
        this.f74952j = sharedPreferences;
        this.f74953k = set;
        this.f74954l = cVar2;
        MenuComboItem data = menuComboEntity.getData();
        this.f74955m = data;
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(data.getItems());
        Restaurant restaurant = listingMenuItem != null ? listingMenuItem.getRestaurant() : null;
        this.n = restaurant;
        this.o = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar3).a());
        q0 q0VarA = i.a(g());
        this.q = q0VarA;
        this.r = i.d(q0VarA);
        if (restaurant != null) {
            this.p = h0.z(restaurant, data, iCartService, aVar2, iFeatureFlags);
        }
        q0VarA.l(null, g());
        int i3 = 1;
        aVar4.b(iCartService.subscribeComboItemChanged(data.getId()).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new b(this, 0), 22), new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.meals.compose.factory.f(i3), 23)));
        if (this.p == null) {
            return;
        }
        aVar4.b(iCartService.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new b(this, i3), 24), new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.meals.compose.factory.f(2), 25)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.r;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String str;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.menu.combo.item.compose.kit.i.f75008a);
        MenuComboItem menuComboItem = this.f74955m;
        Set set = this.f74953k;
        Function1 function1 = this.f74946d;
        Restaurant restaurant = this.n;
        if (zEquals) {
            if (in.swiggy.android.menupage.fragment.g.D(set) || restaurant == null) {
                return;
            }
            ICartService iCartService = this.f74947e;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            String str2 = (cart != null ? cart.k(menuComboItem) : 0) == 0 ? "-add" : "-increment";
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
            function1.invoke(new l0(new m0(menuComboItem, restaurant, (cart2 != null ? cart2.k(menuComboItem) : 0) == 0 ? MenuComboCartMutation.ADD : MenuComboCartMutation.INCREMENT)));
            h(str2);
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.combo.item.compose.kit.f.f75005a)) {
            if (in.swiggy.android.menupage.fragment.g.D(set) || restaurant == null) {
                return;
            }
            function1.invoke(new l0(new m0(menuComboItem, restaurant, MenuComboCartMutation.DECREMENT)));
            h("-decrement");
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.menu.combo.item.compose.kit.g.f75006a);
        AnalyticsData analyticsData = this.f74944a;
        if (!zEquals2) {
            if (bVar.equals(j.f75009a)) {
                function1.invoke(new in.swiggy.android.widget.dish.compose.kit.q0(menuComboItem, analyticsData));
                return;
            } else {
                if (bVar.equals(h.f75007a)) {
                    function1.invoke(new in.swiggy.android.widget.dish.compose.kit.q0(menuComboItem, analyticsData));
                    return;
                }
                return;
            }
        }
        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        String strValueOf = String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) this.f74951i).H());
        in.swiggy.android.analytics.interfaces.a aVar = this.f74948f;
        aVar.d(aVar.t("dish-accessibility", "click-a11y-go-to-cart", strValueOf, 9999));
        String screenName = analyticsData.getScreenName();
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        if (screenName == null) {
            screenName = "menu";
        }
        String str3 = screenName;
        if (restaurant == null || (str = restaurant.mId) == null) {
            str = "";
        }
        String str4 = str;
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f74948f;
        aVar2.d(aVar2.f(9999, str3, "click-cart-button", str4, "item_list"));
        function1.invoke(new in.swiggy.android.widget.dish.compose.kit.p0(mapE));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:106:0x0200  */
    /* JADX WARN: Code duplicated, block: B:109:0x020c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0221  */
    /* JADX WARN: Code duplicated, block: B:97:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ad  */
    public final l g() {
        Triple triple;
        c cVar;
        MenuComboItem menuComboItem;
        String outOfStockMessage;
        String str;
        in.swiggy.dls.componentkit.srp.d dVar;
        m mVar;
        int i2;
        String strD;
        MenuItem menuItem;
        ImageSize imageSize;
        MenuItem menuItem2;
        ImageSize imageSize2;
        MenuComboItem menuComboItem2 = this.f74955m;
        boolean zIsCustomisable = menuComboItem2.isCustomisable();
        String imageUrl = menuComboItem2.getImageUrl(0);
        String imageUrl2 = menuComboItem2.getImageUrl(1);
        String imageUrl3 = menuComboItem2.getImageUrl(2);
        if (StringsKt.T(imageUrl3)) {
            String str2 = (StringsKt.T(imageUrl) || StringsKt.T(imageUrl2)) ? null : imageUrl;
            if (StringsKt.T(imageUrl2)) {
                imageUrl2 = null;
            }
            if (imageUrl2 != null) {
                imageUrl = imageUrl2;
            } else if (StringsKt.T(imageUrl)) {
                imageUrl = null;
            }
            triple = new Triple(str2, null, imageUrl);
        } else {
            String str3 = !StringsKt.T(imageUrl) ? imageUrl : null;
            if (str3 == null) {
                str3 = !StringsKt.T(imageUrl2) ? imageUrl2 : null;
            }
            if (StringsKt.T(imageUrl) || StringsKt.T(imageUrl2)) {
                imageUrl2 = null;
            }
            triple = new Triple(str3, imageUrl2, imageUrl3);
        }
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboItem2.getItems());
        float width = (listingMenuItem == null || (menuItem2 = listingMenuItem.getMenuItem()) == null || (imageSize2 = menuItem2.dishImageSize) == null) ? 0.0f : imageSize2.getWidth();
        ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboItem2.getItems());
        float height = (listingMenuItem2 == null || (menuItem = listingMenuItem2.getMenuItem()) == null || (imageSize = menuItem.dishImageSize) == null) ? 0.0f : imageSize.getHeight();
        k kVar = this.f74945c;
        if (width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && height > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            cVar = new c(0, 0, 0, 0, Float.valueOf(width), Float.valueOf(height), 79);
        } else if (menuComboItem2.hasBigCard()) {
            cVar = new c(0, 0, 0, 0, Float.valueOf(1.0f), Float.valueOf(0.6666667f), 15);
        } else {
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
            int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
            int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
            cVar = new c(iN, iN2, iN3, iN3, null, null, 112);
        }
        IFeatureFlags iFeatureFlags = this.f74949g;
        String string = (!zIsCustomisable || com.facebook.appevents.j.O(iFeatureFlags.getValue("menu_customizable_label_remove"), false)) ? null : kVar.getString(n.customization_available);
        String id = menuComboItem2.getId();
        String name = menuComboItem2.getName();
        boolean zIsVeg = menuComboItem2.isVeg();
        String comboPrice = menuComboItem2.getComboPrice();
        String comboPriceWithStrikethrough = menuComboItem2.getComboPriceWithStrikethrough();
        if (!com.payu.otpparser.d.d0(iFeatureFlags)) {
            comboPriceWithStrikethrough = null;
        }
        String strikePrice = menuComboItem2.getStrikePrice();
        if (StringsKt.T(strikePrice)) {
            strikePrice = null;
        }
        String savingText = menuComboItem2.getSavingText();
        if (StringsKt.T(savingText)) {
            savingText = null;
        }
        String string2 = this.f74952j.getString("item_details_message", "More Details");
        String str4 = string2 != null ? string2 : "More Details";
        String str5 = (String) triple.f87271a;
        String str6 = (String) triple.b;
        String str7 = (String) triple.f87272c;
        boolean zHasBigCard = menuComboItem2.hasBigCard();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f74947e.getCart();
        int iK = cart != null ? cart.k(menuComboItem2) : 0;
        boolean zIsInStock = menuComboItem2.isInStock();
        boolean zIsServiceable = menuComboItem2.isServiceable();
        Restaurant restaurant = this.n;
        if (restaurant != null) {
            menuComboItem = menuComboItem2;
            boolean z = restaurant.q();
            outOfStockMessage = menuComboItem.getOutOfStockMessage();
            if (StringsKt.T(outOfStockMessage)) {
                str = null;
            } else {
                str = outOfStockMessage;
            }
            dVar = this.p;
            if (dVar != null) {
                mVar = new m(dVar.f82105h, dVar.f82102e, dVar.f82103f, dVar.f82104g, dVar.f82099a, kVar.t(dVar.b, q.Theme_Swiggy_Storefront_Light), kVar.a(dVar.f82100c), kVar.a(dVar.f82101d), ((in.swiggy.android.repositories.saveablecontexts.f) this.f74950h).Q().booleanValue());
            } else {
                mVar = null;
            }
            if (menuComboItem.isVeg()) {
                i2 = in.swiggy.android.dish.j.item_is_veg;
            } else {
                i2 = in.swiggy.android.dish.j.item_is_not_veg;
            }
            String string3 = kVar.getString(i2);
            if (menuComboItem.hasStrikePrice()) {
                strD = kVar.d(in.swiggy.android.dish.j.menu_original_discount_price_description, menuComboItem.getStrikePrice(), menuComboItem.getComboPrice());
            } else {
                strD = kVar.d(in.swiggy.android.dish.j.menu_price_content_description, menuComboItem.getComboPrice());
            }
            return new l(id, new in.swiggy.android.widget.menu.combo.item.compose.kit.k(name, zIsVeg, comboPrice, comboPriceWithStrikethrough, strikePrice, savingText, str4, str5, str6, str7, cVar.f74938a, cVar.b, cVar.f74939c, cVar.f74940d, cVar.f74941e, cVar.f74942f, cVar.f74943g, zHasBigCard, this.o, zIsCustomisable, string, iK, zIsInStock, zIsServiceable, z, str, mVar, this.f74954l, string3, strD));
        }
        menuComboItem = menuComboItem2;
        outOfStockMessage = menuComboItem.getOutOfStockMessage();
        if (StringsKt.T(outOfStockMessage)) {
            str = outOfStockMessage;
        } else {
            str = null;
        }
        dVar = this.p;
        if (dVar != null) {
            mVar = new m(dVar.f82105h, dVar.f82102e, dVar.f82103f, dVar.f82104g, dVar.f82099a, kVar.t(dVar.b, q.Theme_Swiggy_Storefront_Light), kVar.a(dVar.f82100c), kVar.a(dVar.f82101d), ((in.swiggy.android.repositories.saveablecontexts.f) this.f74950h).Q().booleanValue());
        } else {
            mVar = null;
        }
        if (menuComboItem.isVeg()) {
            i2 = in.swiggy.android.dish.j.item_is_veg;
        } else {
            i2 = in.swiggy.android.dish.j.item_is_not_veg;
        }
        String string4 = kVar.getString(i2);
        if (menuComboItem.hasStrikePrice()) {
            strD = kVar.d(in.swiggy.android.dish.j.menu_original_discount_price_description, menuComboItem.getStrikePrice(), menuComboItem.getComboPrice());
        } else {
            strD = kVar.d(in.swiggy.android.dish.j.menu_price_content_description, menuComboItem.getComboPrice());
        }
        return new l(id, new in.swiggy.android.widget.menu.combo.item.compose.kit.k(name, zIsVeg, comboPrice, comboPriceWithStrikethrough, strikePrice, savingText, str4, str5, str6, str7, cVar.f74938a, cVar.b, cVar.f74939c, cVar.f74940d, cVar.f74941e, cVar.f74942f, cVar.f74943g, zHasBigCard, this.o, zIsCustomisable, string, iK, zIsInStock, zIsServiceable, z, str, mVar, this.f74954l, string4, strD));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public final void h(String str) {
        ?? arrayList;
        AnalyticsData analyticsData = this.f74944a;
        String screenName = analyticsData.getScreenName();
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        if (screenName == null) {
            screenName = "menu";
        }
        String str2 = screenName;
        ICartService iCartService = this.f74947e;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart != null) {
            arrayList = new ArrayList();
            Iterator it = cart.B().iterator();
            while (it.hasNext()) {
                arrayList.add(((MenuItemInCart) it.next()).m().mId);
            }
            for (ComboItemInCart comboItemInCart : cart.I()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = comboItemInCart.getComboItems().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((MenuItemInCart) it2.next()).m().mId);
                }
                arrayList.add(kotlin.jvm.internal.m.t().c(arrayList2));
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        String value = analyticsData.getValue();
        String str3 = value == null ? "" : value;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : this.b;
        String context = analyticsData.getContext();
        if (context == null) {
            context = "{}";
        }
        String strN = androidx.camera.core.impl.utils.executor.i.n(context, arrayList);
        String clickObjectName = analyticsData.getClickObjectName();
        String strConcat = (clickObjectName != null ? clickObjectName : "").concat(str);
        Restaurant restaurant = this.n;
        LinkedHashMap linkedHashMapD = restaurant != null ? h0.D(restaurant, new LinkedHashMap(), this.f74955m, iCartService, this.f74949g) : null;
        in.swiggy.android.analytics.interfaces.a aVar = this.f74948f;
        this.f74948f.d(linkedHashMapD != null ? aVar.s(str2, strConcat, str3, iIntValue, strN, linkedHashMapD) : aVar.f(iIntValue, str2, strConcat, str3, strN));
    }
}
