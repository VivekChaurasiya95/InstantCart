package in.swiggy.android.widget.restaurant.commons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.widget.restaurant.commons.databinding.n;
import in.swiggy.android.widget.restaurant.commons.databinding.o;
import in.swiggy.android.widget.restaurant.commons.databinding.p;
import in.swiggy.android.widget.restaurant.commons.databinding.q;
import in.swiggy.android.widget.restaurant.commons.databinding.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f77188a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(18);
        f77188a = sparseIntArray;
        sparseIntArray.put(f.layout_cashback_and_freedel_offers, 1);
        sparseIntArray.put(f.layout_dish_markers, 2);
        sparseIntArray.put(f.layout_dish_search_v4_offers_optimised, 3);
        sparseIntArray.put(f.layout_dish_search_v4_offers_optimised_toing, 4);
        sparseIntArray.put(f.layout_dish_search_v4_offers_optimised_v1, 5);
        sparseIntArray.put(f.layout_dish_search_v4_swiggy_one, 6);
        sparseIntArray.put(f.layout_dish_search_v4_swiggy_one_optimised, 7);
        sparseIntArray.put(f.layout_dish_search_v4_swiggy_one_optimised_v1, 8);
        sparseIntArray.put(f.layout_dish_v4_info_restaurant_view, 9);
        sparseIntArray.put(f.layout_dish_v4_info_restaurant_view_optimised, 10);
        sparseIntArray.put(f.layout_dish_v4_info_restaurant_view_optimised_toing, 11);
        sparseIntArray.put(f.layout_dish_v4_info_restaurant_view_optimised_v1, 12);
        sparseIntArray.put(f.layout_offers_view_compact, 13);
        sparseIntArray.put(f.layout_rig_view_restaurant_compact, 14);
        sparseIntArray.put(f.layout_view_items_chevron, 15);
        sparseIntArray.put(f.restaurant_thumbnail_view, 16);
        sparseIntArray.put(f.search_repeat_restaurant_rating, 17);
        sparseIntArray.put(f.search_restaurant_rating_v4, 18);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f77188a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/layout_cashback_and_freedel_offers_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_cashback_and_freedel_offers is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/layout_dish_markers_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_markers is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/layout_dish_search_v4_offers_optimised_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_offers_optimised is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/layout_dish_search_v4_offers_optimised_toing_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_offers_optimised_toing is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_dish_search_v4_offers_optimised_v1_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_offers_optimised_v1 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/layout_dish_search_v4_swiggy_one_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_swiggy_one is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_dish_search_v4_swiggy_one_optimised_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_swiggy_one_optimised is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_dish_search_v4_swiggy_one_optimised_v1_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_search_v4_swiggy_one_optimised_v1 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/layout_dish_v4_info_restaurant_view_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_info_restaurant_view is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/layout_dish_v4_info_restaurant_view_optimised_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_info_restaurant_view_optimised is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/layout_dish_v4_info_restaurant_view_optimised_toing_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_info_restaurant_view_optimised_toing is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/layout_dish_v4_info_restaurant_view_optimised_v1_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_info_restaurant_view_optimised_v1 is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/layout_offers_view_compact_0".equals(tag)) {
                            return new in.swiggy.android.widget.restaurant.commons.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_offers_view_compact is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/layout_rig_view_restaurant_compact_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_rig_view_restaurant_compact is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/layout_view_items_chevron_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_view_items_chevron is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/restaurant_thumbnail_view_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for restaurant_thumbnail_view is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/search_repeat_restaurant_rating_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_repeat_restaurant_rating is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/search_restaurant_rating_v4_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_rating_v4 is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f77188a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f77189a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
