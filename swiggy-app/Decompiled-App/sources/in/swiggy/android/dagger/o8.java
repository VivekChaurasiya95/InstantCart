package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class o8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r6 f40083a;
    public final /* synthetic */ ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IFeatureFlags f40084c;

    public o8(r6 r6Var, ICartServiceProvider iCartServiceProvider, IFeatureFlags iFeatureFlags) {
        this.f40083a = r6Var;
        this.b = iCartServiceProvider;
        this.f40084c = iFeatureFlags;
    }

    public final ArrayList a() {
        MenuItem menuItemM;
        String str;
        List<MroCartEntry> allActiveCartEntries = this.b.getAllActiveCartEntries();
        ArrayList<MenuItemInCart> arrayList = new ArrayList();
        Iterator<T> it = allActiveCartEntries.iterator();
        while (it.hasNext()) {
            kotlin.collections.f0.u(((MroCartEntry) it.next()).getCart().B(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (MenuItemInCart menuItemInCart : arrayList) {
            String str2 = null;
            if (menuItemInCart != null && (menuItemM = menuItemInCart.m()) != null && (str = menuItemM.mId) != null && !StringsKt.T(str)) {
                str2 = str;
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
        }
        return arrayList2;
    }

    public final int b(MenuItem menuItem, Restaurant restaurant) {
        menuItem.getClass();
        restaurant.getClass();
        return this.f40083a.a(restaurant.mId).L(menuItem);
    }
}
