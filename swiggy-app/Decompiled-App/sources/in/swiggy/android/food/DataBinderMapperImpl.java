package in.swiggy.android.food;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.food.databinding.h;
import in.swiggy.android.food.databinding.i;
import in.swiggy.android.food.databinding.j;
import in.swiggy.android.food.databinding.k;
import in.swiggy.android.food.databinding.l;
import in.swiggy.android.food.databinding.m;
import in.swiggy.android.food.databinding.n;
import in.swiggy.android.food.databinding.o;
import in.swiggy.android.food.databinding.p;
import in.swiggy.android.food.databinding.q;
import in.swiggy.android.food.databinding.r;
import in.swiggy.android.food.databinding.s;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f50769a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(19);
        f50769a = sparseIntArray;
        sparseIntArray.put(e.food_container_layout_v2, 1);
        sparseIntArray.put(e.food_container_layout_v3, 2);
        sparseIntArray.put(e.food_contextual_trigger, 3);
        sparseIntArray.put(e.food_filter_suggestions_container, 4);
        sparseIntArray.put(e.food_filter_suggestions_overlay, 5);
        sparseIntArray.put(e.food_layout_search_bar_item, 6);
        sparseIntArray.put(e.food_search_bar_layout, 7);
        sparseIntArray.put(e.food_shimmer_layout, 8);
        sparseIntArray.put(e.food_shimmer_layout_v2, 9);
        sparseIntArray.put(e.food_text_loader_layout, 10);
        sparseIntArray.put(e.fragment_food_discovery, 11);
        sparseIntArray.put(e.fragment_food_listing_container, 12);
        sparseIntArray.put(e.fragment_pc_filter_bottom_sheet, 13);
        sparseIntArray.put(e.gourmet_error_layout, 14);
        sparseIntArray.put(e.gourmet_pathway_unavailable, 15);
        sparseIntArray.put(e.item_address_selector, 16);
        sparseIntArray.put(e.layout_food_sticky_container_item, 17);
        sparseIntArray.put(e.pathway_unavailable, 18);
        sparseIntArray.put(e.v3_error_layout_food, 19);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(53);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.contextualtriggerkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dish.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchpagecommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_revamped.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.primaryfilters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f50769a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/food_container_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_container_layout_v2 is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/food_container_layout_v3_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_container_layout_v3 is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/food_contextual_trigger_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_contextual_trigger is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/food_filter_suggestions_container_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_filter_suggestions_container is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/food_filter_suggestions_overlay_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_filter_suggestions_overlay is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/food_layout_search_bar_item_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_layout_search_bar_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/food_search_bar_layout_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_search_bar_layout is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/food_shimmer_layout_0".equals(tag)) {
                            return new h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_shimmer_layout is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/food_shimmer_layout_v2_0".equals(tag)) {
                            return new i(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_shimmer_layout_v2 is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/food_text_loader_layout_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for food_text_loader_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/fragment_food_discovery_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_food_discovery is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/fragment_food_listing_container_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_food_listing_container is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/fragment_pc_filter_bottom_sheet_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_pc_filter_bottom_sheet is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/gourmet_error_layout_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for gourmet_error_layout is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/gourmet_pathway_unavailable_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for gourmet_pathway_unavailable is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/item_address_selector_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_address_selector is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/layout_food_sticky_container_item_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_food_sticky_container_item is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/pathway_unavailable_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for pathway_unavailable is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/v3_error_layout_food_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for v3_error_layout_food is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f50769a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f50770a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
