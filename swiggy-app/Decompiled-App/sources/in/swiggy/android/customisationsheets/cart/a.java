package in.swiggy.android.customisationsheets.cart;

import androidx.camera.core.impl.utils.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import io.reactivex.processors.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.repositories.cart.interfaces.cart.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f39207a = new HashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient c f39208c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient c f39209d = new c();

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int A(MenuComboItem menuComboItem) {
        return 1;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList B() {
        return new ArrayList();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList C() {
        return new ArrayList();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String E() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void F(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean G() {
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList I() {
        return new ArrayList();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean J(MenuItem menuItem) {
        menuItem.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
        if (linkedHashMap != null) {
            return !linkedHashMap.isEmpty();
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final f1 K() {
        return new f1();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void L(double d2) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final Address M() {
        return new Address();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean N() {
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final MenuItemInCart O(MenuItem menuItem) {
        Collection collectionValues;
        menuItem.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
        if (linkedHashMap == null || (collectionValues = linkedHashMap.values()) == null) {
            return null;
        }
        return (MenuItemInCart) CollectionsKt.V(collectionValues);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double P() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void Q(MenuItem menuItem) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void R(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int S() {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final FlowContext T() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean U(String str) {
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void V(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean W() {
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double X() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int Y(MenuItem menuItem) {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void Z() {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int a() {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int a0() {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void b(List list) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList b0(MenuItem menuItem) {
        Collection collectionValues;
        menuItem.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
        return (linkedHashMap == null || (collectionValues = linkedHashMap.values()) == null) ? new ArrayList() : new ArrayList(collectionValues);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int c0(MenuItem menuItem) {
        Collection collectionValues;
        menuItem.getClass();
        int iP = 0;
        if (J(menuItem)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
            if (linkedHashMap == null || (collectionValues = linkedHashMap.values()) == null) {
                collectionValues = EmptyList.f87280a;
            }
            for (Object obj : collectionValues) {
                obj.getClass();
                iP += ((MenuItemInCart) obj).p();
            }
        }
        return iP;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int d() {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean d0(MenuItemInCart menuItemInCart) {
        if (menuItemInCart == null) {
            return false;
        }
        MenuItem menuItemM = menuItemInCart.m();
        menuItemM.getClass();
        if (J(menuItemM)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItemM.mId);
            if ((linkedHashMap != null ? (MenuItemInCart) linkedHashMap.get(menuItemInCart.i()) : null) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        MenuItemInCart menuItemInCartT0;
        if (menuItemInCart == null || menuItemInCart.m() == null) {
            return;
        }
        MenuItem menuItemM = menuItemInCart.m();
        if (!menuItemM.y()) {
            r0(menuItemM);
            return;
        }
        if (!d0(menuItemInCart) || (menuItemInCartT0 = t0(menuItemInCart)) == null) {
            return;
        }
        int iP = menuItemInCartT0.p() - 1;
        if (iP > 0) {
            menuItemInCartT0.x(iP);
            this.f39209d.onNext(menuItemInCartT0);
        } else if (iP == 0) {
            w0(menuItemInCart);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void e(MenuItem menuItem) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void e0(MenuItemInCart menuItemInCart, int i2) {
        MenuItem menuItemM = menuItemInCart != null ? menuItemInCart.m() : null;
        if (menuItemM != null) {
            if (menuItemM.y()) {
                z0(menuItemM, i2, menuItemInCart.d(), menuItemInCart.r(), menuItemInCart.n(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, true);
            } else if (J(menuItemM)) {
                y0(menuItemM, i2);
            } else {
                y0(menuItemM, i2);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String f() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String f0() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void g(String str) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String g0() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void h(m0 m0Var) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String h0() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ComboItemInCart i(MenuComboItem menuComboItem) {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double i0() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        MenuItem menuItemM = menuItemInCart.m();
        if (menuItemM != null) {
            if (menuItemM.y()) {
                z0(menuItemM, 1, menuItemInCart.d(), menuItemInCart.r(), menuItemInCart.n(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false);
            } else if (J(menuItemM)) {
                y0(menuItemM, c0(menuItemM) + 1);
            } else {
                y0(menuItemM, 1);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean isEmpty() {
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String j() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final v0 j0() {
        return new v0();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int k(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        return 1;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String k0() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double l() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void l0(Boolean bool) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double m() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int m0(MenuItemInCart menuItemInCart) {
        if (!d0(menuItemInCart)) {
            return 0;
        }
        if (menuItemInCart == null) {
            menuItemInCart = new MenuItemInCart();
        }
        MenuItemInCart menuItemInCartT0 = t0(menuItemInCart);
        if (menuItemInCartT0 != null) {
            return menuItemInCartT0.p();
        }
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String n() {
        return "";
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void n0(FlowContext flowContext) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final m0 o() {
        return m0.d(new Restaurant());
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final Map o0() {
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int p(MenuItemInCart menuItemInCart) {
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int p0(MenuItem menuItem) {
        menuItem.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
        if (linkedHashMap != null) {
            return linkedHashMap.size();
        }
        return 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void q(int i2) {
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final long r() {
        return 0L;
    }

    public final void r0(MenuItem menuItem) {
        menuItem.getClass();
        if (J(menuItem)) {
            MenuItemInCart menuItemInCartS0 = s0(menuItem);
            int iP = (menuItemInCartS0 != null ? menuItemInCartS0.p() : 0) - 1;
            if (iP >= 0) {
                y0(menuItem, iP);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String s() {
        return "";
    }

    public final MenuItemInCart s0(MenuItem menuItem) {
        LinkedHashMap linkedHashMap;
        menuItem.getClass();
        if (!J(menuItem) || (linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId)) == null) {
            return null;
        }
        return (MenuItemInCart) linkedHashMap.get(menuItem.b());
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void t(Address address) {
        address.getClass();
    }

    public final MenuItemInCart t0(MenuItemInCart menuItemInCart) {
        LinkedHashMap linkedHashMap;
        if (!d0(menuItemInCart) || (linkedHashMap = (LinkedHashMap) u0().get(menuItemInCart.m().mId)) == null) {
            return null;
        }
        return (MenuItemInCart) linkedHashMap.get(menuItemInCart.i());
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean u() {
        return false;
    }

    public final LinkedHashMap u0() {
        HashMap map = this.f39207a;
        if (map.get(0) == null) {
            map.put(0, new LinkedHashMap());
        }
        Object obj = map.get(0);
        obj.getClass();
        return (LinkedHashMap) obj;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final MenuItemInCart v(MenuItem menuItem) {
        LinkedHashMap linkedHashMap;
        MenuItemInCart menuItemInCart = null;
        if (menuItem == null) {
            return null;
        }
        if (J(menuItem) && (linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId)) != null && !linkedHashMap.isEmpty()) {
            for (Object obj : linkedHashMap.values()) {
                obj.getClass();
                menuItemInCart = (MenuItemInCart) obj;
            }
        }
        return menuItemInCart;
    }

    public final boolean v0(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        String id = menuComboItem.getId();
        LinkedHashMap linkedHashMap = this.b;
        if (!linkedHashMap.containsKey(id)) {
            return false;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) linkedHashMap.get(menuComboItem.getId());
        return !(linkedHashMap2 == null || linkedHashMap2.isEmpty());
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double w() {
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final void w0(MenuItemInCart menuItemInCart) {
        LinkedHashMap linkedHashMap;
        MenuItem menuItemM = menuItemInCart.m();
        if (d0(menuItemInCart) && (linkedHashMap = (LinkedHashMap) u0().get(menuItemM.mId)) != null && !linkedHashMap.isEmpty()) {
            linkedHashMap.remove(menuItemInCart.i());
            if (linkedHashMap.isEmpty()) {
                u0().remove(menuItemM.mId);
            }
        }
        this.f39209d.onNext(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void x(f1 f1Var) {
    }

    public final void x0(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        Map mapZ;
        HashMap mapD;
        Double d2;
        menuComboItem.getClass();
        LinkedHashMap linkedHashMap = this.b;
        if (i2 <= 0) {
            if (v0(menuComboItem)) {
                linkedHashMap.remove(menuComboItem.getId());
                linkedHashMap.clear();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = menuComboItem.getItems().iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                ComboItemInCart comboItemInCart2 = new ComboItemInCart(menuComboItem.getId(), menuComboItem, arrayList);
                if (v0(menuComboItem)) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) linkedHashMap.get(comboItemInCart2.getComboId());
                    ComboItemInCart comboItemInCart3 = linkedHashMap2 != null ? (ComboItemInCart) linkedHashMap2.get(comboItemInCart2.a()) : null;
                    if (comboItemInCart3 == null) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put(comboItemInCart2.a(), comboItemInCart2);
                        linkedHashMap.put(comboItemInCart2.getComboId(), linkedHashMap3);
                    } else {
                        comboItemInCart2 = comboItemInCart3;
                    }
                } else {
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    linkedHashMap4.put(comboItemInCart2.a(), comboItemInCart2);
                    linkedHashMap.put(comboItemInCart2.getComboId(), linkedHashMap4);
                }
                comboItemInCart2.k(i2);
                return;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) next;
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(listingMenuItem.getMenuItem());
            if (comboItemInCart == null || i3 >= comboItemInCart.getComboItems().size()) {
                HashMap mapY = p.y(listingMenuItem.getMenuItem());
                mapZ = p.z(listingMenuItem.getMenuItem());
                mapD = mapY;
            } else {
                mapD = ((MenuItemInCart) comboItemInCart.getComboItems().get(i3)).d();
                mapZ = ((MenuItemInCart) comboItemInCart.getComboItems().get(i3)).r();
                MenuItem menuItemM = ((MenuItemInCart) comboItemInCart.getComboItems().get(i3)).m();
                if (menuItemM != null && (d2 = menuItemM.variantsV2PriceInRupees) != null) {
                    menuItemInCart.m().variantsV2PriceInRupees = Double.valueOf(d2.doubleValue());
                }
            }
            menuItemInCart.D(mapD);
            menuItemInCart.E(mapZ);
            menuItemInCart.x(1);
            arrayList.add(menuItemInCart);
            i3 = i4;
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final List y() {
        return EmptyList.f87280a;
    }

    public final void y0(MenuItem menuItem, int i2) {
        MenuItemInCart menuItemInCart;
        boolean z;
        MenuItemInCart menuItemInCartS0;
        menuItem.getClass();
        c cVar = this.f39209d;
        if (i2 <= 0) {
            if (!J(menuItem) || (menuItemInCartS0 = s0(menuItem)) == null) {
                return;
            }
            u0().remove(menuItem.mId);
            cVar.onNext(menuItemInCartS0);
            return;
        }
        if (J(menuItem)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
            menuItemInCart = linkedHashMap != null ? (MenuItemInCart) linkedHashMap.get(menuItem.mId) : null;
            if (menuItemInCart == null) {
                menuItemInCart = new MenuItemInCart();
                menuItemInCart.v(menuItem);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(menuItem.b(), menuItemInCart);
                u0().put(menuItem.mId, linkedHashMap2);
            }
            z = false;
        } else {
            menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(menuItem.b(), menuItemInCart);
            u0().put(menuItem.mId, linkedHashMap3);
            z = true;
        }
        menuItemInCart.x(i2);
        if (!z) {
            cVar.onNext(menuItemInCart);
            return;
        }
        if (u0().size() == 1) {
            this.f39208c.onNext(menuItemInCart);
        }
        cVar.onNext(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void z(String str) {
    }

    public final void z0(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2, boolean z) {
        String name;
        MenuItemInCart menuItemInCart;
        menuItem.getClass();
        if (i2 <= 0) {
            MenuItemInCart menuItemInCart2 = new MenuItemInCart();
            menuItemInCart2.v(menuItem);
            menuItemInCart2.y(map);
            menuItemInCart2.z(map2);
            menuItemInCart2.w(str);
            w0(menuItemInCart2);
            return;
        }
        boolean z2 = false;
        if (a.class.isAnonymousClass()) {
            name = a.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = a.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.e(name, "Updating " + i2 + " items in cartData for:" + menuItem);
        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(map, menuItem.mId, map2);
        strA.getClass();
        if (J(menuItem)) {
            Object obj = u0().get(menuItem.mId);
            obj.getClass();
            menuItemInCart = (MenuItemInCart) ((LinkedHashMap) obj).get(strA);
            if (menuItemInCart != null) {
                z2 = true;
            }
        } else {
            menuItemInCart = null;
        }
        if (!z2) {
            menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.x(i2);
            menuItemInCart.D(map);
            menuItemInCart.E(map2);
            menuItemInCart.w(str);
            if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                menuItemInCart.u(d2);
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) u0().get(menuItem.mId);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put(strA, menuItemInCart);
            u0().put(menuItem.mId, linkedHashMap);
        } else if (z) {
            if (menuItemInCart != null) {
                menuItemInCart.x(i2);
            }
        } else if (menuItemInCart != null) {
            menuItemInCart.x(menuItemInCart.p() + i2);
        }
        if (menuItemInCart != null) {
            if (u0().size() == 1) {
                this.f39208c.onNext(menuItemInCart);
            }
            this.f39209d.onNext(menuItemInCart);
        }
    }
}
