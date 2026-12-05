package in.swiggy.android.widget_item_dinersone_restaurant;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79294a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(15);
        f79294a = sparseIntArray;
        sparseIntArray.put(x.dineout_restaurant_item_dls_with_background_v2, 1);
        sparseIntArray.put(x.dineout_restaurant_listing_item_v2, 2);
        sparseIntArray.put(x.dls_ck_dineout_restaurant_list_item_v2, 3);
        sparseIntArray.put(x.dls_ck_featured_dineout_rx_list_item, 4);
        sparseIntArray.put(x.grid_bot_restaurant_card_item, 5);
        sparseIntArray.put(x.grid_dineout_featured_restaurant_item, 6);
        sparseIntArray.put(x.item_generic_dinersone_rx_large_v2, 7);
        sparseIntArray.put(x.item_generic_dinersone_rx_mini, 8);
        sparseIntArray.put(x.item_generic_dinersone_rx_nearby_with_paybill_cta, 9);
        sparseIntArray.put(x.item_nearby_rx_card_multiple, 10);
        sparseIntArray.put(x.item_nearby_rx_card_single, 11);
        sparseIntArray.put(x.item_ribbon_tag, 12);
        sparseIntArray.put(x.list_item_nearby_rx_card_multiple, 13);
        sparseIntArray.put(x.list_item_nearby_rx_card_single, 14);
        sparseIntArray.put(x.list_item_nearby_rx_card_view_all, 15);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(17);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79294a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/dineout_restaurant_item_dls_with_background_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dineout_restaurant_item_dls_with_background_v2 is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/dineout_restaurant_listing_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dineout_restaurant_listing_item_v2 is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/dls_ck_dineout_restaurant_list_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dls_ck_dineout_restaurant_list_item_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dls_ck_featured_dineout_rx_list_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dls_ck_featured_dineout_rx_list_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/grid_bot_restaurant_card_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_bot_restaurant_card_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/grid_dineout_featured_restaurant_item_0".equals(tag)) {
                            return new l0(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dineout_featured_restaurant_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_generic_dinersone_rx_large_v2_0".equals(tag)) {
                            return new l0(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_generic_dinersone_rx_large_v2 is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/item_generic_dinersone_rx_mini_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_generic_dinersone_rx_mini is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/item_generic_dinersone_rx_nearby_with_paybill_cta_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_generic_dinersone_rx_nearby_with_paybill_cta is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/item_nearby_rx_card_multiple_0".equals(tag)) {
                            return new l0(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_nearby_rx_card_multiple is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/item_nearby_rx_card_single_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_nearby_rx_card_single is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_ribbon_tag_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_ribbon_tag is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/list_item_nearby_rx_card_multiple_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for list_item_nearby_rx_card_multiple is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/list_item_nearby_rx_card_single_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for list_item_nearby_rx_card_single is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/list_item_nearby_rx_card_view_all_0".equals(tag)) {
                            return new in.swiggy.android.widget_item_dinersone_restaurant.databinding.k(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for list_item_nearby_rx_card_view_all is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79294a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) g.f79304a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
