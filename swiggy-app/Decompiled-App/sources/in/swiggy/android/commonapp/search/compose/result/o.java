package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements in.swiggy.android.listingkit.handlers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f31598a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f31599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f31600d;

    public o(p pVar, kotlinx.coroutines.d0 d0Var, Function0 function0, Map map) {
        this.f31598a = pVar;
        this.b = d0Var;
        this.f31599c = function0;
        this.f31600d = map;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0202  */
    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        n nVar;
        String str;
        boolean z;
        listingCardEntity.getClass();
        p pVar = this.f31598a;
        kotlinx.coroutines.d0 d0Var = this.b;
        synchronized (pVar.n) {
            nVar = (n) pVar.o.get(d0Var);
        }
        if (nVar != null && p.a(this.f31598a, this.b, nVar, this.f31599c)) {
            if (listingCardEntity instanceof RestaurantEntity) {
                p pVar2 = this.f31598a;
                kotlinx.coroutines.d0 d0Var2 = this.b;
                kotlinx.coroutines.n.w(d0Var2, null, null, new SearchResultEntityActionHandler$persistRecentQuery$1(pVar2, d0Var2, nVar, this.f31599c, (RestaurantEntity) listingCardEntity, null), 3);
                return;
            }
            if (listingCardEntity instanceof MenuItemV2Entity) {
                boolean zBooleanValue = ((Boolean) this.f31598a.p.getF87262a()).booleanValue();
                p pVar3 = this.f31598a;
                kotlinx.coroutines.d0 d0Var3 = this.b;
                boolean z2 = false;
                if (zBooleanValue) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    Map map = this.f31600d;
                    Function0 function0 = this.f31599c;
                    ICartServiceProvider iCartServiceProvider = pVar3.f31667a;
                    String str2 = menuItemV2Entity.getData().getRestaurant().mId;
                    str2.getClass();
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str2).getCart();
                    int iS = cart.S();
                    String strG0 = cart.g0();
                    strG0.getClass();
                    str = StringsKt.T(strG0) ? null : strG0;
                    if (str == null && (str = menuItemV2Entity.getData().getRestaurant().mId) == null) {
                        str = "";
                    }
                    pVar3.d();
                    Integer num = (Integer) pVar3.f31677l.get(str);
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (iIntValue > iS) {
                        iIntValue = 0;
                    }
                    if (StringsKt.T(pVar3.f31676k) && iIntValue > 0) {
                        pVar3.f31676k = str;
                    }
                    if (!pVar3.f31676k.equals(str)) {
                        pVar3.f31676k = "";
                        iIntValue = 0;
                    }
                    boolean z3 = !pVar3.f31676k.equals(str) || iIntValue == 0;
                    boolean z4 = iIntValue < iS;
                    g gVar = pVar3.f31675j;
                    if (gVar.f31554a != SearchEntryPoint.AIP_SEARCH && !gVar.b && z3 && z4) {
                        IFeatureFlags iFeatureFlags = pVar3.f31668c;
                        in.swiggy.android.repositories.interfaces.b bVar = pVar3.f31669d;
                        iFeatureFlags.getClass();
                        bVar.getClass();
                        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_skip_dish_add", "dish_page").equals("dish_page");
                        if (zO && !zEquals && !nVar.f31595c) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        nVar.f31595c = true;
                        pVar3.c(d0Var3, nVar, menuItemV2Entity, map, function0);
                    }
                    pVar3.e(menuItemV2Entity, z2);
                    pVar3.f31676k = str;
                    if (StringsKt.T(str)) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = pVar3.f31677l;
                    if (iS == 0) {
                        linkedHashMap.remove(str);
                        return;
                    } else {
                        linkedHashMap.put(str, Integer.valueOf(iS));
                        return;
                    }
                }
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) listingCardEntity;
                Map map2 = this.f31600d;
                Function0 function1 = this.f31599c;
                ICartServiceProvider iCartServiceProvider2 = pVar3.f31667a;
                String str3 = menuItemV2Entity2.getData().getRestaurant().mId;
                str3.getClass();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider2, str3).getCart();
                int iS2 = cart2.S();
                String strG1 = cart2.g0();
                strG1.getClass();
                str = StringsKt.T(strG1) ? null : strG1;
                if (str == null && (str = menuItemV2Entity2.getData().getRestaurant().mId) == null) {
                    str = "";
                }
                pVar3.d();
                Integer num2 = (Integer) pVar3.f31677l.get(str);
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                if (iIntValue2 > iS2) {
                    iIntValue2 = 0;
                }
                if (StringsKt.T(pVar3.f31676k) && iIntValue2 > 0) {
                    pVar3.f31676k = str;
                }
                if ((iS2 == 1 && iIntValue2 - iS2 == 0) || !pVar3.f31676k.equals(str)) {
                    pVar3.f31676k = "";
                    iIntValue2 = 0;
                }
                boolean zEquals2 = pVar3.f31676k.equals(str);
                boolean z5 = iIntValue2 < iS2;
                g gVar2 = pVar3.f31675j;
                if (gVar2.f31554a == SearchEntryPoint.AIP_SEARCH || gVar2.b || zEquals2 || !z5) {
                    z = false;
                } else {
                    IFeatureFlags iFeatureFlags2 = pVar3.f31668c;
                    in.swiggy.android.repositories.interfaces.b bVar2 = pVar3.f31669d;
                    iFeatureFlags2.getClass();
                    bVar2.getClass();
                    boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                    boolean zEquals3 = ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("search_skip_dish_add", "dish_page").equals("dish_page");
                    if (!zO2 || zEquals3 || nVar.f31595c) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    nVar.f31595c = true;
                    pVar3.c(d0Var3, nVar, menuItemV2Entity2, map2, function1);
                }
                pVar3.e(menuItemV2Entity2, z || nVar.f31595c);
                pVar3.f31676k = str;
                if (StringsKt.T(str)) {
                    return;
                }
                LinkedHashMap linkedHashMap2 = pVar3.f31677l;
                if (iS2 == 0) {
                    linkedHashMap2.remove(str);
                } else {
                    linkedHashMap2.put(str, Integer.valueOf(iS2));
                }
            }
        }
    }
}
