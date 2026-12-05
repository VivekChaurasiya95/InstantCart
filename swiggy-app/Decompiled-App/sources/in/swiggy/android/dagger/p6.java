package in.swiggy.android.dagger;

import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.dish.compose.kit.DishFirstCartMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f40141a;
    public final /* synthetic */ ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cartkit.interfaces.a f40142c;

    public /* synthetic */ p6(in.swiggy.android.cartkit.interfaces.a aVar, ICartServiceProvider iCartServiceProvider, Set set) {
        this.f40141a = set;
        this.b = iCartServiceProvider;
        this.f40142c = aVar;
    }

    public final void a(final in.swiggy.android.widget.dish.compose.kit.r rVar) {
        MenuItem menuItemM;
        rVar.getClass();
        if (in.swiggy.android.menupage.fragment.g.D(this.f40141a)) {
            return;
        }
        DishFirstCartMutation dishFirstCartMutation = rVar.b;
        Function0 function0 = rVar.f70945g;
        Function0 function1 = rVar.f70944f;
        String str = rVar.f70941c;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = rVar.f70940a;
        int i2 = s6.f40288a[dishFirstCartMutation.ordinal()];
        final in.swiggy.android.cartkit.interfaces.a aVar2 = this.f40142c;
        boolean z = true;
        if (i2 != 1) {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            Restaurant restaurant = aVar.getMenuItem().getRestaurant();
            function1.invoke();
            List comboItems = aVar.getComboItems();
            if (comboItems == null || comboItems.isEmpty()) {
                aVar2.e(aVar.getMenuItem().getMenuItem(), restaurant, str);
            } else {
                MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
                aVar2.g(menuComboEntity != null ? menuComboEntity.getData() : null, restaurant, str);
            }
            function0.invoke();
            return;
        }
        final MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        final Restaurant restaurant2 = aVar.getMenuItem().getRestaurant();
        String str2 = restaurant2.mId;
        str2.getClass();
        final in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(this.b, str2).getCart();
        ArrayList arrayListB = cart.B();
        if (!arrayListB.isEmpty()) {
            Iterator it = arrayListB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                MenuItemInCart menuItemInCart = (MenuItemInCart) it.next();
                if (menuItemInCart != null && (menuItemM = menuItemInCart.m()) != null && menuItemM.B()) {
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!cart.isEmpty() && z && !menuItem.B()) {
            aVar2.v(Boolean.valueOf(cart.U(restaurant2.mId)), menuItem, restaurant2);
            return;
        }
        function1.invoke();
        List comboItems2 = aVar.getComboItems();
        if (comboItems2 == null || comboItems2.isEmpty()) {
            final int iC0 = cart.c0(menuItem);
            final int iS = cart.S();
            aVar2.A(menuItem, restaurant2, str, new in.swiggy.android.commons.utils.e0() { // from class: in.swiggy.android.dagger.q6
                @Override // in.swiggy.android.commons.utils.e0
                public final void run() {
                    List<String> list;
                    int iC1 = cart.c0(menuItem);
                    in.swiggy.android.widget.dish.compose.kit.r rVar2 = rVar;
                    rVar2.f70945g.invoke();
                    if (iC1 > iC0) {
                        if (rVar2.f70942d && (list = restaurant2.requestContexts) != null) {
                            if (list.isEmpty()) {
                                list = null;
                            }
                            if (list != null) {
                                aVar2.b(list);
                            }
                        }
                        rVar2.f70946h.invoke(Integer.valueOf(iS));
                    }
                }
            });
        } else {
            MenuComboEntity menuComboEntity2 = aVar.getMenuComboEntity();
            aVar2.d(menuComboEntity2 != null ? menuComboEntity2.getData() : null, restaurant2, str);
            function0.invoke();
        }
    }
}
