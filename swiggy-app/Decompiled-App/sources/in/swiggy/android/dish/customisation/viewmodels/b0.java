package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends in.swiggy.android.commonsui.ui.base.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuItem f43400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a0 f43401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ICartService f43402h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f43406l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f43404j = new ObservableBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f43405k = new ObservableBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f43403i = new ArrayList();

    public b0(MenuItem menuItem, ICartService iCartService, a0 a0Var, in.swiggy.android.analytics.interfaces.a aVar) {
        this.f43400f = menuItem;
        this.f43401g = a0Var;
        this.f43402h = iCartService;
        this.f43406l = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final String V3() {
        int size;
        String strV = "";
        int i2 = 0;
        while (true) {
            if (!this.f43405k.b) {
                size = this.f43403i.size() < 2 ? this.f43403i.size() : 2;
            }
            if (i2 >= size) {
                break;
            }
            strV = androidx.camera.camera2.internal.l.v(androidx.camera.camera2.internal.l.y(strV), (String) this.f43403i.get(i2), ", ");
            i2++;
        }
        int iLastIndexOf = strV.lastIndexOf(", ");
        return iLastIndexOf != -1 ? strV.substring(0, iLastIndexOf) : strV;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        MenuItem menuItem = this.f43400f;
        if (menuItem != null) {
            if (this.f43404j.b) {
                this.f43403i = menuItem.c();
                return;
            }
            MenuItemInCart menuItemInCartV = this.f43402h.getCart().v(menuItem);
            if (menuItemInCartV != null) {
                HashMap<String, List<Addon>> map = menuItemInCartV.mAddons;
                Map<String, Variation> map2 = menuItemInCartV.mVariants;
                if (map2 != null) {
                    Iterator<Variation> it = map2.values().iterator();
                    while (it.hasNext()) {
                        this.f43403i.add(it.next().mName);
                    }
                }
                if (map != null) {
                    Iterator<List<Addon>> it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        Iterator<Addon> it3 = it2.next().iterator();
                        while (it3.hasNext()) {
                            this.f43403i.add(it3.next().mName);
                        }
                    }
                }
            }
        }
    }
}
