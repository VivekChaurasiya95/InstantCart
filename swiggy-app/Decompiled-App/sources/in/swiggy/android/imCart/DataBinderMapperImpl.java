package in.swiggy.android.imCart;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.commonapp.databinding.d6;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.dash.databinding.i1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f51932a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        f51932a = sparseIntArray;
        sparseIntArray.put(n0.instamart_cart_generic_toast_layout, 1);
        sparseIntArray.put(n0.instamart_cart_halfcard_layout, 2);
        sparseIntArray.put(n0.instamart_cart_halfcard_pharma_description, 3);
        sparseIntArray.put(n0.instamart_cart_offer_toast_layout, 4);
        sparseIntArray.put(n0.instamart_variant_prebook_info_item, 5);
        sparseIntArray.put(n0.instamart_variant_selection_item, 6);
        sparseIntArray.put(n0.instamart_variant_selection_item_v2, 7);
        sparseIntArray.put(n0.instamart_variant_selection_layout, 8);
        sparseIntArray.put(n0.layout_flash_sale_redemption_limit_exceeded_card, 9);
        sparseIntArray.put(n0.location_change_dialog_layout, 10);
        sparseIntArray.put(n0.remove_all_button, 11);
        sparseIntArray.put(n0.unordered_list_item, 12);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f51932a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/instamart_cart_generic_toast_layout_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_cart_generic_toast_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/instamart_cart_halfcard_layout_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_cart_halfcard_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/instamart_cart_halfcard_pharma_description_0".equals(tag)) {
                            return new u3(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_cart_halfcard_pharma_description is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/instamart_cart_offer_toast_layout_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_cart_offer_toast_layout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/instamart_variant_prebook_info_item_0".equals(tag)) {
                            return new u3(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_variant_prebook_info_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/instamart_variant_selection_item_0".equals(tag)) {
                            return new d6(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_variant_selection_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/instamart_variant_selection_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_variant_selection_item_v2 is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/instamart_variant_selection_layout_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_variant_selection_layout is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/layout_flash_sale_redemption_limit_exceeded_card_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_flash_sale_redemption_limit_exceeded_card is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/location_change_dialog_layout_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for location_change_dialog_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/remove_all_button_0".equals(tag)) {
                            return new in.swiggy.android.imCart.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for remove_all_button is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/unordered_list_item_0".equals(tag)) {
                            return new i1(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for unordered_list_item is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f51932a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) r.f52445a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
