package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f42999a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f43000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f43001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f43002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f43003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f43005h;

    public w0(kotlinx.coroutines.d0 d0Var, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, Function2 function2, Function1 function1, Function0 function0) {
        d0Var.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        this.f42999a = d0Var;
        this.b = iFeatureFlags;
        this.f43000c = bVar;
        this.f43001d = function2;
        this.f43002e = function1;
        this.f43003f = function0;
        this.f43004g = "";
    }

    public static String b(MenuItemV2Entity menuItemV2Entity, String str) {
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String str2 = menuItemV2Entity.getData().getRestaurant().mId;
        return str2 == null ? "" : str2;
    }

    public final ICartService a(MenuItemV2Entity menuItemV2Entity) {
        String str = menuItemV2Entity.getData().getRestaurant().mId;
        if (str == null) {
            str = "";
        }
        return (ICartService) this.f43002e.invoke(str);
    }

    public final void c(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.widgetitem.dishfirst.kit.b bVar) {
        cVar.getClass();
        bVar.getClass();
        if (!(cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.a)) {
            if (cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.b) {
                in.swiggy.android.widgetitem.dishfirst.kit.actions.b bVar2 = (in.swiggy.android.widgetitem.dishfirst.kit.actions.b) cVar;
                Object obj = bVar2.b.requestContexts;
                if (obj == null) {
                    obj = EmptyList.f87280a;
                }
                HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj));
                bVar.m0();
                f(bVar2.f79489a, mapE);
                return;
            }
            return;
        }
        in.swiggy.android.widgetitem.dishfirst.kit.actions.a aVar = (in.swiggy.android.widgetitem.dishfirst.kit.actions.a) cVar;
        MenuItemV2Entity menuItemV2Entity = aVar.f79488a;
        int i2 = aVar.b;
        menuItemV2Entity.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = a(menuItemV2Entity).getCart();
        int iS = cart.S();
        String strG0 = cart.g0();
        strG0.getClass();
        String strB = b(menuItemV2Entity, strG0);
        boolean zEquals = ((!StringsKt.T(this.f43004g) || i2 <= 0) ? this.f43004g : strB).equals(strB);
        if (e(!zEquals, zEquals && i2 == 0 && iS > 0)) {
            bVar.m0();
            this.f43005h = true;
            kotlinx.coroutines.n.w(this.f42999a, null, null, new DishToMenuNavigationUsecase$handleMenuCartItemNavigation$1(menuItemV2Entity, this, null), 3);
        }
        this.f43004g = strB;
    }

    public final void d(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.widgetitem.dishfirst.kit.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (!(cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.a)) {
            if (cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.b) {
                in.swiggy.android.widgetitem.dishfirst.kit.actions.b bVar = (in.swiggy.android.widgetitem.dishfirst.kit.actions.b) cVar;
                Object obj = bVar.b.requestContexts;
                if (obj == null) {
                    obj = EmptyList.f87280a;
                }
                HashMap mapE = kotlin.collections.p0.e(new Pair("restaurant_request_context", obj));
                ((in.swiggy.android.widgetitem.dishfirst.h) aVar).m0();
                f(bVar.f79489a, mapE);
                return;
            }
            return;
        }
        in.swiggy.android.widgetitem.dishfirst.kit.actions.a aVar2 = (in.swiggy.android.widgetitem.dishfirst.kit.actions.a) cVar;
        MenuItemV2Entity menuItemV2Entity = aVar2.f79488a;
        int i2 = aVar2.b;
        menuItemV2Entity.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = a(menuItemV2Entity).getCart();
        int iS = cart.S();
        String strG0 = cart.g0();
        strG0.getClass();
        String strB = b(menuItemV2Entity, strG0);
        boolean zEquals = ((!StringsKt.T(this.f43004g) || i2 <= 0) ? this.f43004g : strB).equals(strB);
        if (e(!zEquals, zEquals && i2 == 0 && iS > 0)) {
            ((in.swiggy.android.widgetitem.dishfirst.h) aVar).m0();
            this.f43005h = true;
            kotlinx.coroutines.n.w(this.f42999a, null, null, new DishToMenuNavigationUsecase$handleMenuCartCompactItemNavigation$1(menuItemV2Entity, this, null), 3);
        }
        this.f43004g = strB;
    }

    public final boolean e(boolean z, boolean z2) {
        if (((Boolean) this.f43003f.invoke()).booleanValue()) {
            if (z) {
                return true;
            }
            if (z2) {
                IFeatureFlags iFeatureFlags = this.b;
                iFeatureFlags.getClass();
                boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) this.f43000c).b("search_skip_dish_add", "dish_page").equals("dish_page");
                if (zO && !zEquals && !this.f43005h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(String str, HashMap map) {
        if (str == null || str.length() == 0) {
            this.f43005h = false;
        } else {
            this.f43001d.invoke(str, map);
            this.f43005h = false;
        }
    }

    public final boolean g(in.swiggy.android.widgetitem.dishfirst.kit.actions.a aVar) {
        aVar.getClass();
        MenuItemV2Entity menuItemV2Entity = aVar.f79488a;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = a(menuItemV2Entity).getCart();
        if (cart != null) {
            int iS = cart.S();
            String strG0 = cart.g0();
            strG0.getClass();
            String strB = b(menuItemV2Entity, strG0);
            int i2 = aVar.b;
            boolean zEquals = ((!StringsKt.T(this.f43004g) || i2 <= 0) ? this.f43004g : strB).equals(strB);
            boolean z = zEquals && i2 == 0 && iS > 0;
            if (((Boolean) this.f43003f.invoke()).booleanValue() && (!zEquals || (z && !this.f43005h))) {
                return true;
            }
        }
        return false;
    }
}
