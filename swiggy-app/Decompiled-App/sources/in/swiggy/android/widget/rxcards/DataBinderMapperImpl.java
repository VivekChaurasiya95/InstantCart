package in.swiggy.android.widget.rxcards;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.clusterwidget.databinding.j;
import in.swiggy.android.commonapp.databinding.i0;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.food.databinding.i;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.track.databinding.l0;
import in.swiggy.android.widget.rxcards.databinding.h;
import in.swiggy.android.widget.rxcards.databinding.k;
import in.swiggy.android.widget.rxcards.databinding.l;
import in.swiggy.android.widget.rxcards.databinding.m;
import in.swiggy.android.widget.rxcards.databinding.n;
import in.swiggy.android.widget.rxcards.databinding.o;
import in.swiggy.android.widget.rxcards.databinding.p;
import in.swiggy.android.widget.rxcards.databinding.q;
import in.swiggy.android.widget.rxcards.databinding.r;
import in.swiggy.android.widget.rxcards.databinding.s;
import in.swiggy.android.widget.rxcards.databinding.u;
import in.swiggy.android.widget.rxcards.databinding.v;
import in.swiggy.android.widget.rxcards.databinding.x;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f77929a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(44);
        f77929a = sparseIntArray;
        sparseIntArray.put(f.ads_tag_item, 1);
        sparseIntArray.put(f.explore_full_menu_layout, 2);
        sparseIntArray.put(f.explore_full_menu_layout_v2, 3);
        sparseIntArray.put(f.grid_item_brand_banner, 4);
        sparseIntArray.put(f.grid_item_dls_favourite_rest_v4, 5);
        sparseIntArray.put(f.grid_item_favourite_rest_v4, 6);
        sparseIntArray.put(f.grid_item_favourite_restaurant, 7);
        sparseIntArray.put(f.grid_item_favourite_restaurant_v2, 8);
        sparseIntArray.put(f.grid_item_popular_brands, 9);
        sparseIntArray.put(f.grid_item_stacked_favourite, 10);
        sparseIntArray.put(f.grid_item_swiggyone_popular_brand, 11);
        sparseIntArray.put(f.grid_popular_brands_with_sla_info, 12);
        sparseIntArray.put(f.grid_restaurant_layout_v2, 13);
        sparseIntArray.put(f.item_compact_item, 14);
        sparseIntArray.put(f.item_compact_item_v2, 15);
        sparseIntArray.put(f.item_horizontal_dish_revamped_item_toing, 16);
        sparseIntArray.put(f.item_horizontal_dish_revamped_item_toing_v2, 17);
        sparseIntArray.put(f.item_horizontal_menu_compact_layout, 18);
        sparseIntArray.put(f.item_horizontal_menu_layout, 19);
        sparseIntArray.put(f.item_horizontal_menu_layout_v2, 20);
        sparseIntArray.put(f.item_horizontal_restaurant_dish_layout, 21);
        sparseIntArray.put(f.item_rdg_layout, 22);
        sparseIntArray.put(f.item_rdg_layout_toing, 23);
        sparseIntArray.put(f.item_rdg_layout_toing_v2, 24);
        sparseIntArray.put(f.item_restaurant_card, 25);
        sparseIntArray.put(f.item_rig_layout, 26);
        sparseIntArray.put(f.item_rig_layout_toing, 27);
        sparseIntArray.put(f.item_rig_layout_toing_v2, 28);
        sparseIntArray.put(f.item_rig_layout_v3, 29);
        sparseIntArray.put(f.item_rig_layout_v4, 30);
        sparseIntArray.put(f.menu_item_title_layout, 31);
        sparseIntArray.put(f.offer_header_horizontal_layout, 32);
        sparseIntArray.put(f.offer_header_layout, 33);
        sparseIntArray.put(f.offer_header_new_layout, 34);
        sparseIntArray.put(f.one_benefits_bottom_layout, 35);
        sparseIntArray.put(f.one_benefits_top_layout, 36);
        sparseIntArray.put(f.rdg_horizontal_item_toing, 37);
        sparseIntArray.put(f.rdg_horizontal_item_toing_v2, 38);
        sparseIntArray.put(f.restaurant_collection_item_dls, 39);
        sparseIntArray.put(f.search_restaurant_item_dls, 40);
        sparseIntArray.put(f.search_restaurant_item_dls_with_background, 41);
        sparseIntArray.put(f.search_restaurant_item_dls_wt_theme, 42);
        sparseIntArray.put(f.search_restaurant_item_v2, 43);
        sparseIntArray.put(f.search_restuarant_item_for_search_page, 44);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetitem.dishfirst.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f77929a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/ads_tag_item_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for ads_tag_item is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/explore_full_menu_layout_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for explore_full_menu_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/explore_full_menu_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for explore_full_menu_layout_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/grid_item_brand_banner_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_brand_banner is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/grid_item_dls_favourite_rest_v4_0".equals(tag)) {
                            return new j(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_dls_favourite_rest_v4 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/grid_item_favourite_rest_v4_0".equals(tag)) {
                            return new y(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_favourite_rest_v4 is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/grid_item_favourite_restaurant_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_favourite_restaurant is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/grid_item_favourite_restaurant_v2_0".equals(tag)) {
                            return new l0(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_favourite_restaurant_v2 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/grid_item_popular_brands_0".equals(tag)) {
                            return new c0(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_popular_brands is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/grid_item_stacked_favourite_0".equals(tag)) {
                            return new i(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_stacked_favourite is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/grid_item_swiggyone_popular_brand_0".equals(tag)) {
                            return new j(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_swiggyone_popular_brand is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/grid_popular_brands_with_sla_info_0".equals(tag)) {
                            return new c0(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_popular_brands_with_sla_info is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/grid_restaurant_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_restaurant_layout_v2 is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/item_compact_item_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_compact_item is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/item_compact_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_compact_item_v2 is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/item_horizontal_dish_revamped_item_toing_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_dish_revamped_item_toing is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/item_horizontal_dish_revamped_item_toing_v2_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_dish_revamped_item_toing_v2 is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/item_horizontal_menu_compact_layout_0".equals(tag)) {
                            return new i0(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_menu_compact_layout is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/item_horizontal_menu_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_menu_layout is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/item_horizontal_menu_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_menu_layout_v2 is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/item_horizontal_restaurant_dish_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_horizontal_restaurant_dish_layout is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/item_rdg_layout_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rdg_layout is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/item_rdg_layout_toing_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rdg_layout_toing is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/item_rdg_layout_toing_v2_0".equals(tag)) {
                            return new h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rdg_layout_toing_v2 is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/item_restaurant_card_0".equals(tag)) {
                            return new l0(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_restaurant_card is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/item_rig_layout_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rig_layout is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/item_rig_layout_toing_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rig_layout_toing is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/item_rig_layout_toing_v2_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rig_layout_toing_v2 is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/item_rig_layout_v3_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rig_layout_v3 is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/item_rig_layout_v4_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_rig_layout_v4 is invalid. Received: "));
                        return null;
                    case 31:
                        if ("layout/menu_item_title_layout_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_item_title_layout is invalid. Received: "));
                        return null;
                    case 32:
                        if ("layout/offer_header_horizontal_layout_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for offer_header_horizontal_layout is invalid. Received: "));
                        return null;
                    case 33:
                        if ("layout/offer_header_layout_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for offer_header_layout is invalid. Received: "));
                        return null;
                    case 34:
                        if ("layout/offer_header_new_layout_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for offer_header_new_layout is invalid. Received: "));
                        return null;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        if ("layout/one_benefits_bottom_layout_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for one_benefits_bottom_layout is invalid. Received: "));
                        return null;
                    case 36:
                        if ("layout/one_benefits_top_layout_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for one_benefits_top_layout is invalid. Received: "));
                        return null;
                    case 37:
                        if ("layout/rdg_horizontal_item_toing_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rdg_horizontal_item_toing is invalid. Received: "));
                        return null;
                    case 38:
                        if ("layout/rdg_horizontal_item_toing_v2_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rdg_horizontal_item_toing_v2 is invalid. Received: "));
                        return null;
                    case 39:
                        if ("layout/restaurant_collection_item_dls_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for restaurant_collection_item_dls is invalid. Received: "));
                        return null;
                    case 40:
                        if ("layout/search_restaurant_item_dls_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_item_dls is invalid. Received: "));
                        return null;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        if ("layout/search_restaurant_item_dls_with_background_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_item_dls_with_background is invalid. Received: "));
                        return null;
                    case 42:
                        if ("layout/search_restaurant_item_dls_wt_theme_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_item_dls_wt_theme is invalid. Received: "));
                        return null;
                    case 43:
                        if ("layout/search_restaurant_item_v2_0".equals(tag)) {
                            return new x(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_item_v2 is invalid. Received: "));
                        return null;
                    case 44:
                        if ("layout/search_restuarant_item_for_search_page_0".equals(tag)) {
                            return new in.swiggy.android.widget.rxcards.databinding.y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_restuarant_item_for_search_page is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f77929a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f77930a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
