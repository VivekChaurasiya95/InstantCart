package in.swiggy.android.menu;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.m;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.instamart_widgets.databinding.j;
import in.swiggy.android.menu.databinding.a0;
import in.swiggy.android.menu.databinding.b0;
import in.swiggy.android.menu.databinding.c0;
import in.swiggy.android.menu.databinding.d0;
import in.swiggy.android.menu.databinding.e0;
import in.swiggy.android.menu.databinding.f0;
import in.swiggy.android.menu.databinding.g0;
import in.swiggy.android.menu.databinding.h0;
import in.swiggy.android.menu.databinding.i0;
import in.swiggy.android.menu.databinding.j0;
import in.swiggy.android.menu.databinding.k;
import in.swiggy.android.menu.databinding.k0;
import in.swiggy.android.menu.databinding.l;
import in.swiggy.android.menu.databinding.l0;
import in.swiggy.android.menu.databinding.m0;
import in.swiggy.android.menu.databinding.n;
import in.swiggy.android.menu.databinding.o;
import in.swiggy.android.menu.databinding.p;
import in.swiggy.android.menu.databinding.q;
import in.swiggy.android.menu.databinding.r;
import in.swiggy.android.menu.databinding.s;
import in.swiggy.android.menu.databinding.t;
import in.swiggy.android.menu.databinding.u;
import in.swiggy.android.menu.databinding.v;
import in.swiggy.android.menu.databinding.x;
import in.swiggy.android.menu.databinding.y;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f55641a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(48);
        f55641a = sparseIntArray;
        sparseIntArray.put(f.create_group_order_with_more_layout, 1);
        sparseIntArray.put(f.group_order_menu_layout, 2);
        sparseIntArray.put(f.item_category_footer_v4, 3);
        sparseIntArray.put(f.layout_social_marker, 4);
        sparseIntArray.put(f.menu_badge_layout, 5);
        sparseIntArray.put(f.menu_brand_pages_layout, 6);
        sparseIntArray.put(f.menu_category_header_v4, 7);
        sparseIntArray.put(f.menu_category_tab_section_item_layout, 8);
        sparseIntArray.put(f.menu_combo_header_layout, 9);
        sparseIntArray.put(f.menu_fragment_closing_timer_layout, 10);
        sparseIntArray.put(f.menu_group_cart_crouton, 11);
        sparseIntArray.put(f.menu_header_banner, 12);
        sparseIntArray.put(f.menu_header_brand_page_collapsed_title, 13);
        sparseIntArray.put(f.menu_header_brand_pages_ftue, 14);
        sparseIntArray.put(f.menu_header_brand_pages_ftue_v5, 15);
        sparseIntArray.put(f.menu_header_card_default_layout, 16);
        sparseIntArray.put(f.menu_header_card_ntr_rtr_variant1, 17);
        sparseIntArray.put(f.menu_header_card_ntr_rtr_variant2, 18);
        sparseIntArray.put(f.menu_header_card_ntr_rtr_variant3, 19);
        sparseIntArray.put(f.menu_header_chin, 20);
        sparseIntArray.put(f.menu_header_chin_toing, 21);
        sparseIntArray.put(f.menu_header_closing_time_layout, 22);
        sparseIntArray.put(f.menu_header_food_delivery_info_layout, 23);
        sparseIntArray.put(f.menu_header_layout_v4, 24);
        sparseIntArray.put(f.menu_header_layout_v5, 25);
        sparseIntArray.put(f.menu_header_lottie_animation_layout, 26);
        sparseIntArray.put(f.menu_header_offers, 27);
        sparseIntArray.put(f.menu_header_orderability_info_layout, 28);
        sparseIntArray.put(f.menu_header_outlet_area_layout, 29);
        sparseIntArray.put(f.menu_header_pocket_hero_layout, 30);
        sparseIntArray.put(f.menu_header_rain_animation_layout, 31);
        sparseIntArray.put(f.menu_header_ratings_cuisine_info_layout_non_reviews, 32);
        sparseIntArray.put(f.menu_header_ratings_cuisine_info_layout_reviews, 33);
        sparseIntArray.put(f.menu_header_restaurant_info_layout, 34);
        sparseIntArray.put(f.menu_header_rx_info, 35);
        sparseIntArray.put(f.menu_header_rx_top_section, 36);
        sparseIntArray.put(f.menu_header_toolbar_layout_v4, 37);
        sparseIntArray.put(f.menu_header_train_delivery_info_layout, 38);
        sparseIntArray.put(f.menu_nearest_outlet_banner, 39);
        sparseIntArray.put(f.menu_nearest_smart_nudge_banner, 40);
        sparseIntArray.put(f.menu_orderability_comm, 41);
        sparseIntArray.put(f.menu_rating_info_tooltip, 42);
        sparseIntArray.put(f.menu_share_button_layout, 43);
        sparseIntArray.put(f.menu_subcategory_header_layout_v4, 44);
        sparseIntArray.put(f.menu_top_category_layout, 45);
        sparseIntArray.put(f.restaurant_swiggy_one_v4, 46);
        sparseIntArray.put(f.reviews_summary, 47);
        sparseIntArray.put(f.toing_orderability_comm, 48);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(30);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f55641a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/create_group_order_with_more_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for create_group_order_with_more_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/group_order_menu_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for group_order_menu_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_category_footer_v4_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_category_footer_v4 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/layout_social_marker_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_social_marker is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/menu_badge_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_badge_layout is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/menu_brand_pages_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_brand_pages_layout is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/menu_category_header_v4_0".equals(tag)) {
                            return new j(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_category_header_v4 is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/menu_category_tab_section_item_layout_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_category_tab_section_item_layout is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/menu_combo_header_layout_0".equals(tag)) {
                            return new m(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_combo_header_layout is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/menu_fragment_closing_timer_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_fragment_closing_timer_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/menu_group_cart_crouton_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_group_cart_crouton is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/menu_header_banner_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_banner is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/menu_header_brand_page_collapsed_title_0".equals(tag)) {
                            return new u3(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_brand_page_collapsed_title is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/menu_header_brand_pages_ftue_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_brand_pages_ftue is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/menu_header_brand_pages_ftue_v5_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_brand_pages_ftue_v5 is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/menu_header_card_default_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_card_default_layout is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/menu_header_card_ntr_rtr_variant1_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_card_ntr_rtr_variant1 is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/menu_header_card_ntr_rtr_variant2_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_card_ntr_rtr_variant2 is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/menu_header_card_ntr_rtr_variant3_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_card_ntr_rtr_variant3 is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/menu_header_chin_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_chin is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/menu_header_chin_toing_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_chin_toing is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/menu_header_closing_time_layout_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_closing_time_layout is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/menu_header_food_delivery_info_layout_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_food_delivery_info_layout is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/menu_header_layout_v4_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_layout_v4 is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/menu_header_layout_v5_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_layout_v5 is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/menu_header_lottie_animation_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_lottie_animation_layout is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/menu_header_offers_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_offers is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/menu_header_orderability_info_layout_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_orderability_info_layout is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/menu_header_outlet_area_layout_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_outlet_area_layout is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/menu_header_pocket_hero_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_pocket_hero_layout is invalid. Received: "));
                        return null;
                    case 31:
                        if ("layout/menu_header_rain_animation_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_rain_animation_layout is invalid. Received: "));
                        return null;
                    case 32:
                        if ("layout/menu_header_ratings_cuisine_info_layout_non_reviews_0".equals(tag)) {
                            return new x(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_ratings_cuisine_info_layout_non_reviews is invalid. Received: "));
                        return null;
                    case 33:
                        if ("layout/menu_header_ratings_cuisine_info_layout_reviews_0".equals(tag)) {
                            return new y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_ratings_cuisine_info_layout_reviews is invalid. Received: "));
                        return null;
                    case 34:
                        if ("layout/menu_header_restaurant_info_layout_0".equals(tag)) {
                            return new in.swiggy.android.menu.databinding.z(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_restaurant_info_layout is invalid. Received: "));
                        return null;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        if ("layout/menu_header_rx_info_0".equals(tag)) {
                            return new a0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_rx_info is invalid. Received: "));
                        return null;
                    case 36:
                        if ("layout/menu_header_rx_top_section_0".equals(tag)) {
                            return new b0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_rx_top_section is invalid. Received: "));
                        return null;
                    case 37:
                        if ("layout/menu_header_toolbar_layout_v4_0".equals(tag)) {
                            return new c0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_toolbar_layout_v4 is invalid. Received: "));
                        return null;
                    case 38:
                        if ("layout/menu_header_train_delivery_info_layout_0".equals(tag)) {
                            return new d0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_train_delivery_info_layout is invalid. Received: "));
                        return null;
                    case 39:
                        if ("layout/menu_nearest_outlet_banner_0".equals(tag)) {
                            return new e0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_nearest_outlet_banner is invalid. Received: "));
                        return null;
                    case 40:
                        if ("layout/menu_nearest_smart_nudge_banner_0".equals(tag)) {
                            return new f0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_nearest_smart_nudge_banner is invalid. Received: "));
                        return null;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        if ("layout/menu_orderability_comm_0".equals(tag)) {
                            return new g0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_orderability_comm is invalid. Received: "));
                        return null;
                    case 42:
                        if ("layout/menu_rating_info_tooltip_0".equals(tag)) {
                            return new h0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_rating_info_tooltip is invalid. Received: "));
                        return null;
                    case 43:
                        if ("layout/menu_share_button_layout_0".equals(tag)) {
                            return new i0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_share_button_layout is invalid. Received: "));
                        return null;
                    case 44:
                        if ("layout/menu_subcategory_header_layout_v4_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_subcategory_header_layout_v4 is invalid. Received: "));
                        return null;
                    case 45:
                        if ("layout/menu_top_category_layout_0".equals(tag)) {
                            return new j0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_top_category_layout is invalid. Received: "));
                        return null;
                    case 46:
                        if ("layout/restaurant_swiggy_one_v4_0".equals(tag)) {
                            return new k0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for restaurant_swiggy_one_v4 is invalid. Received: "));
                        return null;
                    case 47:
                        if ("layout/reviews_summary_0".equals(tag)) {
                            return new l0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for reviews_summary is invalid. Received: "));
                        return null;
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        if ("layout/toing_orderability_comm_0".equals(tag)) {
                            return new m0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for toing_orderability_comm is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f55641a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f55642a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
