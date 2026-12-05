package in.swiggy.android.foodcartcommons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.foodcartcommons.databinding.h;
import in.swiggy.android.foodcartcommons.databinding.i;
import in.swiggy.android.foodcartcommons.databinding.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f51282a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(10);
        f51282a = sparseIntArray;
        sparseIntArray.put(d.food_cart_crouton_wrapper, 1);
        sparseIntArray.put(d.food_cart_view_layout, 2);
        sparseIntArray.put(d.item_cart_crouton_checkout_view_toing, 3);
        sparseIntArray.put(d.item_cart_crouton_delete_view, 4);
        sparseIntArray.put(d.landing_view_cart_layout_toing, 5);
        sparseIntArray.put(d.layout_mro_expanded_crouton, 6);
        sparseIntArray.put(d.layout_mro_expanded_crouton_dark, 7);
        sparseIntArray.put(d.layout_multi_cart_crouton_view, 8);
        sparseIntArray.put(d.menu_offer_nudge_view, 9);
        sparseIntArray.put(d.search_view_cart_layout, 10);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dish.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f51282a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/food_cart_crouton_wrapper_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_cart_crouton_wrapper is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/food_cart_view_layout_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_cart_view_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_cart_crouton_checkout_view_toing_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_cart_crouton_checkout_view_toing is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_cart_crouton_delete_view_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_cart_crouton_delete_view is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/landing_view_cart_layout_toing_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for landing_view_cart_layout_toing is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/layout_mro_expanded_crouton_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_mro_expanded_crouton is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_mro_expanded_crouton_dark_0".equals(tag)) {
                            return new in.swiggy.android.foodcartcommons.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_mro_expanded_crouton_dark is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_multi_cart_crouton_view_0".equals(tag)) {
                            return new h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_multi_cart_crouton_view is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/menu_offer_nudge_view_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_offer_nudge_view is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/search_view_cart_layout_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_view_cart_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f51282a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f51283a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
