package in.swiggy.android.repositories.cart.impl;

import android.text.TextUtils;
import com.bumptech.glide.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements in.swiggy.android.repositories.cart.interfaces.cart.a, in.swiggy.android.repositories.cart.interfaces.b {
    public transient in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public transient FlowContext f62764l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient String f62755c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient String f62756d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient String f62757e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient String f62758f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient io.reactivex.processors.c f62759g = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient io.reactivex.processors.c f62760h = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient io.reactivex.processors.c f62761i = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient io.reactivex.processors.c f62762j = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient io.reactivex.processors.c f62763k = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("cartData")
    public in.swiggy.android.repositories.cart.data.a f62754a = new in.swiggy.android.repositories.cart.data.a();

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int A(MenuComboItem menuComboItem) {
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        if (!t0(menuComboItem) || (linkedHashMap = this.f62754a.b.get(menuComboItem.getId())) == null) {
            return 0;
        }
        return linkedHashMap.size();
    }

    public final void A0(ComboItemInCart comboItemInCart) {
        if (u0(comboItemInCart)) {
            LinkedHashMap<String, ComboItemInCart> linkedHashMap = this.f62754a.b.get(comboItemInCart.getComboId());
            linkedHashMap.remove(comboItemInCart.a());
            if (linkedHashMap.size() <= 0) {
                this.f62754a.b.remove(comboItemInCart.getComboId());
            }
            y0(comboItemInCart);
            if (isEmpty() && w0()) {
                E0();
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList B() {
        ArrayList arrayList = new ArrayList();
        Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
        while (it.hasNext()) {
            Iterator<MenuItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        return arrayList;
    }

    public final void B0(MenuItemInCart menuItemInCart) {
        MenuItem menuItemM = menuItemInCart.m();
        if (d0(menuItemInCart)) {
            LinkedHashMap<String, MenuItemInCart> linkedHashMap = this.f62754a.f62738a.get(menuItemM.mId);
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                linkedHashMap.remove(menuItemInCart.i());
                if (linkedHashMap.isEmpty()) {
                    this.f62754a.f62738a.remove(menuItemM.mId);
                }
            }
            F0();
            x0();
            z0(menuItemInCart);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList C() {
        ArrayList arrayList = new ArrayList();
        Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
        while (it.hasNext()) {
            Iterator<MenuItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().m().mId);
            }
        }
        return arrayList;
    }

    public final void C0(MenuItem menuItem) {
        if (J(menuItem)) {
            MenuItemInCart menuItemInCartR0 = r0(menuItem);
            this.f62754a.f62738a.remove(menuItem.mId);
            F0();
            x0();
            z0(menuItemInCartR0);
        }
        if (isEmpty() || w0()) {
            E0();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void D(ComboItemInCart comboItemInCart, int i2) {
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        ComboItemInCart comboItemInCart2;
        if (!u0(comboItemInCart) || (linkedHashMap = this.f62754a.b.get(comboItemInCart.getComboId())) == null || (comboItemInCart2 = linkedHashMap.get(comboItemInCart.a())) == null) {
            return;
        }
        if (i2 <= 0) {
            A0(comboItemInCart2);
        } else {
            if (comboItemInCart2.getQuantity() == i2) {
                return;
            }
            comboItemInCart2.k(i2);
            y0(comboItemInCart2);
        }
    }

    public final void D0(MenuItemInCart menuItemInCart) {
        B0(menuItemInCart);
        if (isEmpty() || w0()) {
            E0();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String E() {
        m0 m0Var = this.f62754a.p;
        return m0Var == null ? "" : m0Var.g();
    }

    public final void E0() {
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap = this.f62754a.f62738a;
        boolean z = false;
        boolean z2 = (linkedHashMap == null || linkedHashMap.isEmpty()) ? false : true;
        LinkedHashMap<String, LinkedHashMap<String, ComboItemInCart>> linkedHashMap2 = this.f62754a.b;
        if (linkedHashMap2 != null && !linkedHashMap2.isEmpty()) {
            z = true;
        }
        if (z2) {
            Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
            while (it.hasNext()) {
                Iterator<MenuItemInCart> it2 = it.next().values().iterator();
                while (it2.hasNext()) {
                    z0(it2.next());
                }
            }
            this.f62754a.f62738a.clear();
        }
        if (z) {
            Iterator<LinkedHashMap<String, ComboItemInCart>> it3 = this.f62754a.b.values().iterator();
            while (it3.hasNext()) {
                for (ComboItemInCart comboItemInCart : it3.next().values()) {
                    F0();
                    this.f62760h.onNext(comboItemInCart);
                    x0();
                }
            }
            this.f62754a.b.clear();
        }
        this.f62754a = new in.swiggy.android.repositories.cart.data.a();
        if (z2) {
            x0();
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void F(String str) {
        this.f62757e = str;
    }

    public final void F0() {
        Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
        float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        double dL = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int iJ = 0;
        float fE2 = 0.0f;
        float fO = 0.0f;
        double dG = 0.0d;
        while (it.hasNext()) {
            for (MenuItemInCart menuItemInCart : it.next().values()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && !menuItemInCart.m().z()) {
                    fE2 = (float) (menuItemInCart.e() + ((double) fE2));
                    fO = (float) (menuItemInCart.o() + ((double) fO));
                    iJ += menuItemInCart.p();
                    dG = menuItemInCart.l() + dG;
                }
            }
        }
        Iterator<LinkedHashMap<String, ComboItemInCart>> it2 = this.f62754a.b.values().iterator();
        while (it2.hasNext()) {
            for (ComboItemInCart comboItemInCart : it2.next().values()) {
                fE2 = (float) (comboItemInCart.h() + ((double) fE2));
                fO = (float) (comboItemInCart.f() + ((double) fO));
                dG += comboItemInCart.g();
                iJ += comboItemInCart.j();
            }
        }
        List<MenuItemInCart> list = this.f62754a.Q;
        if (list != null) {
            for (MenuItemInCart menuItemInCart2 : list) {
                if (menuItemInCart2 != null && menuItemInCart2.m() != null) {
                    fE2 = (float) (menuItemInCart2.e() + ((double) fE2));
                    fO = (float) (menuItemInCart2.o() + ((double) fO));
                    int iP = menuItemInCart2.p() + iJ;
                    double dL2 = menuItemInCart2.l() + dG;
                    fE = (float) (menuItemInCart2.e() + ((double) fE));
                    dL = menuItemInCart2.l() + dL;
                    iJ = iP;
                    dG = dL2;
                }
            }
        }
        this.f62754a.f62740d = s.a0(fE2);
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        aVar.f62741e = iJ;
        aVar.f62743g = s.a0(aVar.f62740d);
        this.f62754a.f62744h = s.a0(fO);
        this.f62754a.n = s.a0(dG);
        this.f62754a.R = s.a0(fE);
        this.f62754a.S = s.a0(dL);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean G() {
        m0 m0Var;
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar == null || (m0Var = aVar.p) == null) {
            return false;
        }
        return m0Var.h();
    }

    public final void G0(MenuItem menuItem, int i2) {
        MenuItemInCart menuItemInCart;
        boolean z;
        if (i2 <= 0) {
            C0(menuItem);
            return;
        }
        w.e("a", "Updating " + i2 + " items in cartData for:" + menuItem);
        if (J(menuItem)) {
            menuItemInCart = this.f62754a.f62738a.get(menuItem.mId).get(menuItem.mId);
            if (menuItemInCart == null) {
                menuItemInCart = new MenuItemInCart();
                menuItemInCart.v(menuItem);
                LinkedHashMap<String, MenuItemInCart> linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put(menuItem.b(), menuItemInCart);
                this.f62754a.f62738a.put(menuItem.mId, linkedHashMap);
            }
            z = false;
        } else {
            menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            LinkedHashMap<String, MenuItemInCart> linkedHashMap2 = new LinkedHashMap<>();
            linkedHashMap2.put(menuItem.b(), menuItemInCart);
            this.f62754a.f62738a.put(menuItem.mId, linkedHashMap2);
            z = true;
        }
        menuItemInCart.x(i2);
        F0();
        x0();
        if (!z) {
            this.f62759g.onNext(menuItemInCart);
            return;
        }
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.f62741e == 1) {
            if (aVar.U == 0) {
                aVar.U = System.currentTimeMillis();
            }
            this.f62761i.onNext(menuItemInCart);
        }
        this.f62759g.onNext(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void H(String str) {
        LinkedHashMap<String, Integer> linkedHashMap;
        Integer num;
        if (d.a0(str) || (linkedHashMap = this.f62754a.f62739c) == null || (num = linkedHashMap.get(str)) == null) {
            return;
        }
        int iIntValue = num.intValue() - 1;
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (iIntValue <= 0) {
            aVar.f62739c.remove(str);
        } else {
            aVar.f62739c.put(str, Integer.valueOf(iIntValue));
        }
    }

    public final void H0(MenuItem menuItem, int i2, HashMap map, HashMap map2) {
        MenuItemInCart menuItemInCart;
        if (menuItem.z()) {
            return;
        }
        if (i2 <= 0) {
            MenuItemInCart menuItemInCart2 = new MenuItemInCart();
            menuItemInCart2.v(menuItem);
            menuItemInCart2.y(map);
            menuItemInCart2.z(map2);
            menuItemInCart2.w("");
            D0(menuItemInCart2);
            return;
        }
        w.e("a", "Updating " + i2 + " items in cartData for:" + menuItem);
        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(map, menuItem.mId, map2);
        boolean z = false;
        if (J(menuItem)) {
            menuItemInCart = this.f62754a.f62738a.get(menuItem.mId).get(strA);
            if (menuItemInCart != null) {
                z = true;
            }
        } else {
            menuItemInCart = null;
        }
        if (z) {
            menuItemInCart.x(i2);
        } else {
            menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.y(map);
            menuItemInCart.z(map2);
            menuItemInCart.w("");
            menuItemInCart.C(i2);
            LinkedHashMap<String, MenuItemInCart> linkedHashMap = this.f62754a.f62738a.get(menuItem.mId);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(strA, menuItemInCart);
            this.f62754a.f62738a.put(menuItem.mId, linkedHashMap);
        }
        F0();
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.f62741e == 1) {
            if (aVar.U == 0) {
                aVar.U = System.currentTimeMillis();
            }
            this.f62761i.onNext(menuItemInCart);
        }
        this.f62759g.onNext(menuItemInCart);
        x0();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList I() {
        ArrayList arrayList = new ArrayList();
        Iterator<LinkedHashMap<String, ComboItemInCart>> it = this.f62754a.b.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean J(MenuItem menuItem) {
        LinkedHashMap<String, MenuItemInCart> linkedHashMap;
        return (!this.f62754a.f62738a.containsKey(menuItem.mId) || (linkedHashMap = this.f62754a.f62738a.get(menuItem.mId)) == null || linkedHashMap.isEmpty()) ? false : true;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final f1 K() {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.y == null) {
            aVar.y = new f1();
        }
        return this.f62754a.y;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void L(double d2) {
        this.f62754a.z = d2;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final Address M() {
        Address address;
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        return (aVar == null || (address = aVar.o) == null) ? aVar.o : address.v1();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean N() {
        m0 m0Var = this.f62754a.p;
        if (m0Var == null) {
            return false;
        }
        return m0Var.isPocketHeroRestaurant;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final MenuItemInCart O(MenuItem menuItem) {
        if (J(menuItem) && this.f62754a.f62738a.get(menuItem.mId).values().size() == 1) {
            return this.f62754a.f62738a.get(menuItem.mId).values().iterator().next();
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double P() {
        return s.a0(this.f62754a.R);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void Q(MenuItem menuItem) {
        if (this.f62754a.f62738a.containsKey(menuItem.mId)) {
            for (MenuItemInCart menuItemInCart : this.f62754a.f62738a.get(menuItem.mId).values()) {
                if (menuItemInCart != null && menuItemInCart.m() != null) {
                    menuItemInCart.m().nudgeType = menuItem.nudgeType;
                }
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void R(String str) {
        this.f62758f = str;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int S() {
        return this.f62754a.f62741e;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final FlowContext T() {
        return this.f62764l;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean U(String str) {
        return (TextUtils.isEmpty(g0()) || str.equals(g0()) || a() <= 0) ? false : true;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void V(String str) {
        this.f62754a.A = str;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean W() {
        Boolean bool = this.f62754a.E;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double X() {
        return this.f62754a.z;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int Y(MenuItem menuItem) {
        int iP = 0;
        if (J(menuItem)) {
            for (MenuItemInCart menuItemInCart : this.f62754a.f62738a.get(menuItem.mId).values()) {
                if (menuItemInCart != null && !menuItemInCart.t()) {
                    iP = menuItemInCart.p() + iP;
                }
            }
        }
        return iP;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void Z() {
        this.f62754a.t = 0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int a() {
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap = this.f62754a.f62738a;
        int quantity = 0;
        if (linkedHashMap != null) {
            Iterator<LinkedHashMap<String, MenuItemInCart>> it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                quantity += it.next().size();
            }
        }
        LinkedHashMap<String, LinkedHashMap<String, ComboItemInCart>> linkedHashMap2 = this.f62754a.b;
        if (linkedHashMap2 != null) {
            Iterator<LinkedHashMap<String, ComboItemInCart>> it2 = linkedHashMap2.values().iterator();
            while (it2.hasNext()) {
                for (ComboItemInCart comboItemInCart : it2.next().values()) {
                    quantity += comboItemInCart.getQuantity() * comboItemInCart.getComboItems().size();
                }
            }
        }
        return quantity;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int a0() {
        return d();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void b(List list) {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.K == null) {
            aVar.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
        }
        this.f62754a.K.i(list);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ArrayList b0(MenuItem menuItem) {
        ArrayList arrayList = new ArrayList();
        if (J(menuItem)) {
            for (MenuItemInCart menuItemInCart : this.f62754a.f62738a.get(menuItem.mId).values()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && !menuItemInCart.m().z()) {
                    arrayList.add(menuItemInCart);
                }
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void c(String str) {
        if (d.a0(str)) {
            return;
        }
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.f62739c == null) {
            aVar.f62739c = new LinkedHashMap<>();
        }
        Integer num = this.f62754a.f62739c.get(str);
        this.f62754a.f62739c.put(str, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int c0(MenuItem menuItem) {
        int iP = 0;
        if (J(menuItem)) {
            for (MenuItemInCart menuItemInCart : this.f62754a.f62738a.get(menuItem.mId).values()) {
                if (menuItemInCart != null) {
                    iP = menuItemInCart.p() + iP;
                }
            }
        }
        return iP;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int d() {
        Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it = this.f62754a.f62738a.entrySet().iterator();
        int iP = 0;
        while (it.hasNext()) {
            for (MenuItemInCart menuItemInCart : it.next().getValue().values()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && !menuItemInCart.m().z()) {
                    iP += menuItemInCart.p();
                }
            }
        }
        Iterator<Map.Entry<String, LinkedHashMap<String, ComboItemInCart>>> it2 = this.f62754a.b.entrySet().iterator();
        while (it2.hasNext()) {
            for (ComboItemInCart comboItemInCart : it2.next().getValue().values()) {
                if (comboItemInCart != null) {
                    iP += comboItemInCart.j();
                }
            }
        }
        List<MenuItemInCart> list = this.f62754a.Q;
        if (list != null) {
            for (MenuItemInCart menuItemInCart2 : list) {
                if (menuItemInCart2 != null && menuItemInCart2.m() != null) {
                    iP = menuItemInCart2.p() + iP;
                }
            }
        }
        return iP;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean d0(MenuItemInCart menuItemInCart) {
        MenuItem menuItemM = menuItemInCart.m();
        return J(menuItemM) && this.f62754a.f62738a.get(menuItemM.mId).get(menuItemInCart.i()) != null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decreaseQuantityForComboItem(MenuComboItem menuComboItem) {
        ComboItemInCart comboItemInCartI = i(menuComboItem);
        if (comboItemInCartI != null) {
            updateCartWithMenuComboItem(null, menuComboItem, comboItemInCartI.getQuantity() - 1);
            y0(comboItemInCartI);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void decrementQuantityForMenuItem(MenuItem menuItem) {
        MenuItemInCart menuItemInCartR0;
        int iP;
        if (!J(menuItem) || (menuItemInCartR0 = r0(menuItem)) == null || (iP = menuItemInCartR0.p() - 1) < 0) {
            return;
        }
        G0(menuItem, iP);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void decrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        MenuItemInCart menuItemInCartS0;
        if (menuItemInCart == null || menuItemInCart.m() == null) {
            return;
        }
        MenuItem menuItemM = menuItemInCart.m();
        if (!menuItemM.y()) {
            decrementQuantityForMenuItem(menuItemM);
            return;
        }
        if (!d0(menuItemInCart) || (menuItemInCartS0 = s0(menuItemInCart)) == null) {
            return;
        }
        int iP = menuItemInCartS0.p() - 1;
        if (iP <= 0) {
            if (iP == 0) {
                D0(menuItemInCart);
            }
        } else {
            menuItemInCartS0.x(iP);
            F0();
            x0();
            this.f62759g.onNext(menuItemInCart);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void e(MenuItem menuItem) {
        if (this.f62754a.f62738a.containsKey(menuItem.mId)) {
            Iterator<MenuItemInCart> it = this.f62754a.f62738a.get(menuItem.mId).values().iterator();
            while (it.hasNext()) {
                it.next().v(menuItem);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void e0(MenuItemInCart menuItemInCart, int i2) {
        MenuItem menuItemM = menuItemInCart.m();
        if (menuItemM != null) {
            if (menuItemM.y()) {
                updateCompoundMenuItem(menuItemM, i2, menuItemInCart.d(), menuItemInCart.r(), menuItemInCart.n(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            } else if (!J(menuItemM) || r0(menuItemM) == null) {
                G0(menuItemM, i2);
            } else {
                G0(menuItemM, i2);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String f() {
        m0 m0Var = this.f62754a.p;
        return m0Var == null ? "" : m0Var.b();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String f0() {
        m0 m0Var = this.f62754a.p;
        return m0Var == null ? "" : m0Var.f();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void g(String str) {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.K == null) {
            aVar.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
        }
        this.f62754a.K.h(str);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String g0() {
        m0 m0Var = this.f62754a.p;
        return m0Var == null ? "" : m0Var.c();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final List getComboItemsInCartForComboItem(MenuComboItem menuComboItem) {
        ArrayList arrayList = new ArrayList();
        if (t0(menuComboItem)) {
            for (ComboItemInCart comboItemInCart : this.f62754a.b.get(menuComboItem.getId()).values()) {
                if (comboItemInCart != null) {
                    arrayList.add(comboItemInCart);
                }
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void h(m0 m0Var) {
        if (m0Var == null) {
            this.f62754a.p = null;
            return;
        }
        if (a() != 0) {
            long j2 = m0Var.occasionDate;
            if (j2 <= 0 || j2 == this.f62754a.p.occasionDate) {
                m0 m0Var2 = this.f62754a.p;
                if (m0Var2 == null || !d.e0(m0Var2.c()) || this.f62754a.p.c().equalsIgnoreCase(m0Var.c())) {
                    w.e("a", "Skip this restaurant data setting as same data is being set");
                    return;
                }
                return;
            }
        }
        this.f62754a.p = m0Var;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String h0() {
        return this.f62757e;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final ComboItemInCart i(MenuComboItem menuComboItem) {
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        ComboItemInCart next = null;
        if (t0(menuComboItem) && (linkedHashMap = this.f62754a.b.get(menuComboItem.getId())) != null && !linkedHashMap.isEmpty()) {
            Iterator<ComboItemInCart> it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                next = it.next();
            }
        }
        return next;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double i0() {
        F0();
        return this.f62754a.n;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void increaseQuantityForComboItem(MenuComboItem menuComboItem) {
        ComboItemInCart comboItemInCartI = i(menuComboItem);
        updateCartWithMenuComboItem(null, menuComboItem, comboItemInCartI != null ? 1 + comboItemInCartI.getQuantity() : 1);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void incrementQuantityForMenuItem(MenuItem menuItem) {
        if (!J(menuItem) || r0(menuItem) == null) {
            G0(menuItem, 1);
        } else {
            G0(menuItem, r0(menuItem).p() + 1);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void incrementQuantityForMenuItemFromCart(MenuItemInCart menuItemInCart) {
        MenuItem menuItemM = menuItemInCart.m();
        if (menuItemM != null) {
            if (menuItemM.y()) {
                updateCompoundMenuItem(menuItemM, 1, menuItemInCart.d(), menuItemInCart.r(), menuItemInCart.n(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            } else {
                incrementQuantityForMenuItem(menuItemM);
            }
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean isEmpty() {
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap = this.f62754a.f62738a;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            return false;
        }
        LinkedHashMap<String, LinkedHashMap<String, ComboItemInCart>> linkedHashMap2 = this.f62754a.b;
        return linkedHashMap2 == null || linkedHashMap2.isEmpty();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String j() {
        return this.f62754a.H;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int k(MenuComboItem menuComboItem) {
        int quantity = 0;
        if (t0(menuComboItem)) {
            for (ComboItemInCart comboItemInCart : this.f62754a.b.get(menuComboItem.getId()).values()) {
                if (comboItemInCart != null) {
                    quantity = comboItemInCart.getQuantity() + quantity;
                }
            }
        }
        return quantity;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String k0() {
        return TextUtils.isEmpty(this.f62756d) ? this.f62755c : this.f62756d.concat(this.f62755c);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double l() {
        return this.f62754a.f62743g;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void l0(Boolean bool) {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar != null) {
            aVar.G = bool;
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double m() {
        return this.f62754a.S;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int m0(MenuItemInCart menuItemInCart) {
        MenuItemInCart menuItemInCartS0;
        int iP = 0;
        int iP2 = (!d0(menuItemInCart) || (menuItemInCartS0 = s0(menuItemInCart)) == null) ? 0 : menuItemInCartS0.p();
        if (!v0(menuItemInCart)) {
            return iP2;
        }
        Iterator<LinkedHashMap<String, ComboItemInCart>> it = this.f62754a.b.values().iterator();
        while (it.hasNext()) {
            Iterator<ComboItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                for (MenuItemInCart menuItemInCart2 : it2.next().getComboItems()) {
                    if (menuItemInCart2.i().equals(menuItemInCart.i())) {
                        iP = menuItemInCart2.p() + iP;
                    }
                }
            }
        }
        return iP2 + iP;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String n() {
        return this.f62754a.A;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void n0(FlowContext flowContext) {
        this.f62764l = flowContext;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final m0 o() {
        return this.f62754a.p;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final Map o0() {
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.f62754a.K;
        if (cVar == null) {
            return null;
        }
        return cVar.getAdditionalContext();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int p(MenuItemInCart menuItemInCart) {
        if (menuItemInCart == null || menuItemInCart.t()) {
            return 0;
        }
        return m0(menuItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final int p0(MenuItem menuItem) {
        LinkedHashMap<String, MenuItemInCart> linkedHashMap;
        if (!J(menuItem) || (linkedHashMap = this.f62754a.f62738a.get(menuItem.mId)) == null) {
            return 0;
        }
        return linkedHashMap.size();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void q(int i2) {
        this.f62754a.t = i2;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void q0(MenuItemInCart menuItemInCart, int i2) {
        MenuItemInCart menuItemInCartS0;
        if (menuItemInCart.m() == null || !d0(menuItemInCart) || (menuItemInCartS0 = s0(menuItemInCart)) == null) {
            return;
        }
        if (i2 <= 0) {
            D0(menuItemInCart);
        } else {
            if (menuItemInCartS0.p() == i2) {
                return;
            }
            menuItemInCartS0.x(i2);
            F0();
            x0();
            this.f62759g.onNext(menuItemInCartS0);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final long r() {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar != null) {
            return aVar.U;
        }
        return 0L;
    }

    public final MenuItemInCart r0(MenuItem menuItem) {
        if (J(menuItem)) {
            return this.f62754a.f62738a.get(menuItem.mId).get(menuItem.b());
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final String s() {
        return this.f62758f;
    }

    public final MenuItemInCart s0(MenuItemInCart menuItemInCart) {
        if (d0(menuItemInCart)) {
            return this.f62754a.f62738a.get(menuItemInCart.m().mId).get(menuItemInCart.i());
        }
        return null;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void t(Address address) {
        this.f62754a.o = address;
    }

    public final boolean t0(MenuComboItem menuComboItem) {
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        return (!this.f62754a.b.containsKey(menuComboItem.getId()) || (linkedHashMap = this.f62754a.b.get(menuComboItem.getId())) == null || linkedHashMap.isEmpty()) ? false : true;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final boolean u() {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar != null) {
            return aVar.G.booleanValue();
        }
        return false;
    }

    public final boolean u0(ComboItemInCart comboItemInCart) {
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        return this.f62754a.b.containsKey(comboItemInCart.getComboId()) && (linkedHashMap = this.f62754a.b.get(comboItemInCart.getComboId())) != null && linkedHashMap.containsKey(comboItemInCart.a());
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        ComboItemInCart comboItemInCartI;
        ArrayList arrayList = new ArrayList();
        for (ListingMenuItem listingMenuItem : menuComboItem.getItems()) {
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(listingMenuItem.getMenuItem());
            menuItemInCart.x(i2);
            arrayList.add(menuItemInCart);
        }
        if (i2 <= 0) {
            ComboItemInCart comboItemInCart2 = new ComboItemInCart(menuComboItem.getId(), i2, menuComboItem, arrayList);
            if (t0(menuComboItem)) {
                this.f62754a.b.remove(menuComboItem.getId());
            }
            if (isEmpty() || w0()) {
                E0();
            }
            y0(comboItemInCart2);
            return;
        }
        LinkedHashMap<String, ComboItemInCart> linkedHashMap = this.f62754a.b.get(menuComboItem.getId());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (t0(menuComboItem)) {
            comboItemInCartI = i(menuComboItem);
            if (comboItemInCartI == null) {
                comboItemInCartI = new ComboItemInCart(menuComboItem.getId(), i2, menuComboItem, arrayList);
                linkedHashMap.put(comboItemInCartI.a(), comboItemInCartI);
                this.f62754a.b.put(menuComboItem.getId(), linkedHashMap);
            }
        } else {
            comboItemInCartI = new ComboItemInCart(menuComboItem.getId(), i2, menuComboItem, arrayList);
            linkedHashMap.put(comboItemInCartI.a(), comboItemInCartI);
            this.f62754a.b.put(menuComboItem.getId(), linkedHashMap);
        }
        comboItemInCartI.k(i2);
        F0();
        y0(comboItemInCartI);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateComboItemInCart(ComboItemInCart comboItemInCart, int i2) {
        Variation next;
        if (i2 <= 0) {
            A0(comboItemInCart);
            y0(comboItemInCart);
            return;
        }
        for (MenuItemInCart menuItemInCart : comboItemInCart.getComboItems()) {
            if (menuItemInCart.r() == null || menuItemInCart.r().isEmpty()) {
                MenuItem menuItemM = menuItemInCart.m();
                List<VariantGroup> listB = menuItemM.x() ? menuItemM.q().b() : menuItemM.w() ? menuItemM.mVariants.mVariantGroups : null;
                if (listB != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (VariantGroup variantGroup : listB) {
                        List<Variation> list = variantGroup.mVariations;
                        if (list != null) {
                            Iterator<Variation> it = list.iterator();
                            Variation variation = null;
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (next.mIsEnabled && next.mIsInStock) {
                                    if (next.getIsPreSelected()) {
                                        break;
                                    } else if (variation == null && next.mIsDefault) {
                                        variation = next;
                                    }
                                }
                            }
                            if (next != null || variation != null) {
                                String str = variantGroup.mId;
                                if (next != null) {
                                    variation = next;
                                }
                                linkedHashMap.put(str, variation);
                            }
                        }
                    }
                    menuItemInCart.z(linkedHashMap);
                }
            }
        }
        LinkedHashMap<String, ComboItemInCart> linkedHashMap2 = this.f62754a.b.get(comboItemInCart.getComboId());
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        if (!u0(comboItemInCart)) {
            linkedHashMap2.put(comboItemInCart.a(), comboItemInCart);
            this.f62754a.b.put(comboItemInCart.getComboId(), linkedHashMap2);
        } else if (u0(comboItemInCart)) {
            comboItemInCart = this.f62754a.b.get(comboItemInCart.getComboId()).get(comboItemInCart.a());
            i2 += comboItemInCart.getQuantity();
        }
        comboItemInCart.k(i2);
        y0(comboItemInCart);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.b
    public final void updateCompoundMenuItem(MenuItem menuItem, int i2, HashMap map, Map map2, String str, double d2) {
        MenuItemInCart menuItemInCart;
        if (i2 <= 0) {
            MenuItemInCart menuItemInCart2 = new MenuItemInCart();
            menuItemInCart2.v(menuItem);
            menuItemInCart2.y(map);
            menuItemInCart2.z(map2);
            menuItemInCart2.w(str);
            B0(menuItemInCart2);
            return;
        }
        w.e("a", "Updating " + i2 + " items in cartData for:" + menuItem);
        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(map, menuItem.mId, map2);
        boolean z = false;
        if (J(menuItem)) {
            menuItemInCart = this.f62754a.f62738a.get(menuItem.mId).get(strA);
            if (menuItemInCart != null) {
                z = true;
            }
        } else {
            menuItemInCart = null;
        }
        if (z) {
            menuItemInCart.x(menuItemInCart.p() + i2);
        } else {
            menuItemInCart = new MenuItemInCart();
            menuItemInCart.v(menuItem);
            menuItemInCart.x(i2);
            menuItemInCart.D(map);
            menuItemInCart.E(map2);
            menuItemInCart.w(str);
            if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                menuItemInCart.u(d2);
            }
            LinkedHashMap<String, MenuItemInCart> linkedHashMap = this.f62754a.f62738a.get(menuItem.mId);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(strA, menuItemInCart);
            this.f62754a.f62738a.put(menuItem.mId, linkedHashMap);
        }
        F0();
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.f62741e == 1) {
            if (aVar.U == 0) {
                aVar.U = System.currentTimeMillis();
            }
            this.f62761i.onNext(menuItemInCart);
        }
        this.f62759g.onNext(menuItemInCart);
        x0();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final MenuItemInCart v(MenuItem menuItem) {
        LinkedHashMap<String, MenuItemInCart> linkedHashMap;
        MenuItemInCart next = null;
        if (J(menuItem) && (linkedHashMap = this.f62754a.f62738a.get(menuItem.mId)) != null && !linkedHashMap.isEmpty()) {
            Iterator<MenuItemInCart> it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                next = it.next();
            }
        }
        return next;
    }

    public final boolean v0(MenuItemInCart menuItemInCart) {
        Iterator<LinkedHashMap<String, ComboItemInCart>> it = this.f62754a.b.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Iterator<ComboItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                for (MenuItemInCart menuItemInCart2 : it2.next().getComboItems()) {
                    if (menuItemInCart2.i().equals(menuItemInCart.i())) {
                        menuItemInCart.comboId = menuItemInCart2.comboId;
                        menuItemInCart.comboHash = menuItemInCart2.comboHash;
                        menuItemInCart.comboInfoContainer.addAll(menuItemInCart2.comboInfoContainer);
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final double w() {
        F0();
        return this.f62754a.f62744h;
    }

    public final boolean w0() {
        boolean z = !isEmpty() && this.f62754a.f62738a.size() > 0;
        Iterator<LinkedHashMap<String, MenuItemInCart>> it = this.f62754a.f62738a.values().iterator();
        while (it.hasNext()) {
            Iterator<MenuItemInCart> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                if (!it2.next().m().z()) {
                    z = false;
                }
            }
        }
        return z;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void x(f1 f1Var) {
        this.f62754a.y = f1Var;
    }

    public final void x0() {
        this.f62762j.onNext(Integer.valueOf(d()));
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final List y() {
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = this.f62754a.K;
        if (cVar == null) {
            return null;
        }
        return cVar.getRequestContexts();
    }

    public final void y0(ComboItemInCart comboItemInCart) {
        F0();
        this.f62760h.onNext(comboItemInCart);
        x0();
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.cart.a
    public final void z(String str) {
        in.swiggy.android.repositories.cart.data.a aVar = this.f62754a;
        if (aVar.K == null) {
            aVar.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
        }
        this.f62754a.K.g(str);
    }

    public final void z0(MenuItemInCart menuItemInCart) {
        this.f62759g.onNext(menuItemInCart);
    }
}
