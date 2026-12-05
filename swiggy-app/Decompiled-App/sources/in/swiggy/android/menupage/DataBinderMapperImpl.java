package in.swiggy.android.menupage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.dash.databinding.g1;
import in.swiggy.android.databinding.v1;
import in.swiggy.android.menupage.databinding.a0;
import in.swiggy.android.menupage.databinding.a1;
import in.swiggy.android.menupage.databinding.b0;
import in.swiggy.android.menupage.databinding.b1;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.menupage.databinding.c1;
import in.swiggy.android.menupage.databinding.e0;
import in.swiggy.android.menupage.databinding.f0;
import in.swiggy.android.menupage.databinding.g0;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.databinding.i0;
import in.swiggy.android.menupage.databinding.j0;
import in.swiggy.android.menupage.databinding.k0;
import in.swiggy.android.menupage.databinding.l0;
import in.swiggy.android.menupage.databinding.m0;
import in.swiggy.android.menupage.databinding.n;
import in.swiggy.android.menupage.databinding.o;
import in.swiggy.android.menupage.databinding.o0;
import in.swiggy.android.menupage.databinding.p0;
import in.swiggy.android.menupage.databinding.q0;
import in.swiggy.android.menupage.databinding.r;
import in.swiggy.android.menupage.databinding.r0;
import in.swiggy.android.menupage.databinding.s0;
import in.swiggy.android.menupage.databinding.t;
import in.swiggy.android.menupage.databinding.u;
import in.swiggy.android.menupage.databinding.u0;
import in.swiggy.android.menupage.databinding.v;
import in.swiggy.android.menupage.databinding.w0;
import in.swiggy.android.menupage.databinding.x;
import in.swiggy.android.menupage.databinding.x0;
import in.swiggy.android.menupage.databinding.y;
import in.swiggy.android.menupage.databinding.z0;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f56185a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(58);
        f56185a = sparseIntArray;
        sparseIntArray.put(j.activity_menu_v2, 1);
        sparseIntArray.put(j.bottom_sheet_menu_badge_info, 2);
        sparseIntArray.put(j.bottom_sheet_menu_v4_coupon_card, 3);
        sparseIntArray.put(j.bottom_sheet_progressive_profiling_menu, 4);
        sparseIntArray.put(j.cart_fab_v4_toing_wrapper, 5);
        sparseIntArray.put(j.dummy_dark_restaurant_layout, 6);
        sparseIntArray.put(j.dummy_restaurant_layout, 7);
        sparseIntArray.put(j.fragment_bottom_sheet_exclusivity_comms, 8);
        sparseIntArray.put(j.fragment_menu_faster_outlet_nudge, 9);
        sparseIntArray.put(j.fragment_menu_outlet_selector, 10);
        sparseIntArray.put(j.grid_card_recycler_v4, 11);
        sparseIntArray.put(j.grid_card_widget_v4, 12);
        sparseIntArray.put(j.habit_milestone_info, 13);
        sparseIntArray.put(j.item_coupon_benefit_points_v4, 14);
        sparseIntArray.put(j.item_coupon_tnc_points_v4, 15);
        sparseIntArray.put(j.item_coupon_tnc_title_v4, 16);
        sparseIntArray.put(j.item_menu_badge_info, 17);
        sparseIntArray.put(j.item_search_bar_v4, 18);
        sparseIntArray.put(j.layout_cart_crouton_v4, 19);
        sparseIntArray.put(j.layout_cart_crouton_v4_toing, 20);
        sparseIntArray.put(j.layout_item_collection_header_v4, 21);
        sparseIntArray.put(j.layout_menu_descriptive_shimmer_v2, 22);
        sparseIntArray.put(j.layout_multi_cart_crouton, 23);
        sparseIntArray.put(j.layout_toing_menu_search_bar, 24);
        sparseIntArray.put(j.menu_back_to_top, 25);
        sparseIntArray.put(j.menu_cart_fab_v4, 26);
        sparseIntArray.put(j.menu_empty_filter_layout, 27);
        sparseIntArray.put(j.menu_error_state_v4, 28);
        sparseIntArray.put(j.menu_error_state_v4_toing, 29);
        sparseIntArray.put(j.menu_fab_item_layout, 30);
        sparseIntArray.put(j.menu_fab_item_layout_v4, 31);
        sparseIntArray.put(j.menu_filter_badge_layout_v5, 32);
        sparseIntArray.put(j.menu_filter_drop_down_chip, 33);
        sparseIntArray.put(j.menu_filter_toggle_drop_down_chip, 34);
        sparseIntArray.put(j.menu_fragment_v4, 35);
        sparseIntArray.put(j.menu_freebie_widget_layout, 36);
        sparseIntArray.put(j.menu_full_shimmer_layout_v4, 37);
        sparseIntArray.put(j.menu_full_shimmer_layout_v5, 38);
        sparseIntArray.put(j.menu_horizontal_carousal_layout_v4, 39);
        sparseIntArray.put(j.menu_offers_grid_card_recycler_v4, 40);
        sparseIntArray.put(j.menu_offers_grid_card_widget_v4, 41);
        sparseIntArray.put(j.menu_search_layout_v4, 42);
        sparseIntArray.put(j.menu_search_shimmer_layout, 43);
        sparseIntArray.put(j.menu_sticky_category_layout, 44);
        sparseIntArray.put(j.menu_tap_section_title_layout, 45);
        sparseIntArray.put(j.menu_tapped_section_layout, 46);
        sparseIntArray.put(j.menu_text_loader_layout, 47);
        sparseIntArray.put(j.menu_v4_cart_fab_crouton, 48);
        sparseIntArray.put(j.menu_v4_cart_reject_crouton, 49);
        sparseIntArray.put(j.menu_v4_filters_layout, 50);
        sparseIntArray.put(j.menu_v4_toolbar_layout, 51);
        sparseIntArray.put(j.offer_bottom_space_layout, 52);
        sparseIntArray.put(j.offers_swiggy_one_info, 53);
        sparseIntArray.put(j.outlet_selector_actionable_title_layout, 54);
        sparseIntArray.put(j.outlet_selector_listing_item_layout, 55);
        sparseIntArray.put(j.outlet_selector_more_outlet_layout, 56);
        sparseIntArray.put(j.outlet_selector_title_layout, 57);
        sparseIntArray.put(j.shimmer_menu_coupon_card, 58);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(60);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.addresskit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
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
        arrayList.add(new in.swiggy.android.foodcart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menu.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.orderdetails.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactories.DataBinderMapperImpl());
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
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f56185a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    switch (i3) {
                        case 1:
                            if ("layout/activity_menu_v2_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.a(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for activity_menu_v2 is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/bottom_sheet_menu_badge_info_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.b(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for bottom_sheet_menu_badge_info is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/bottom_sheet_menu_v4_coupon_card_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.c(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for bottom_sheet_menu_v4_coupon_card is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/bottom_sheet_progressive_profiling_menu_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.m(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for bottom_sheet_progressive_profiling_menu is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/cart_fab_v4_toing_wrapper_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for cart_fab_v4_toing_wrapper is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/dummy_dark_restaurant_layout_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.e(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dummy_dark_restaurant_layout is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/dummy_restaurant_layout_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.f(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dummy_restaurant_layout is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/fragment_bottom_sheet_exclusivity_comms_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.g(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_bottom_sheet_exclusivity_comms is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/fragment_menu_faster_outlet_nudge_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.i(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_menu_faster_outlet_nudge is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/fragment_menu_outlet_selector_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.j(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_menu_outlet_selector is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/grid_card_recycler_v4_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.k(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_recycler_v4 is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/grid_card_widget_v4_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.l(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget_v4 is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/habit_milestone_info_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.m(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for habit_milestone_info is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/item_coupon_benefit_points_v4_0".equals(tag)) {
                                return new n(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_coupon_benefit_points_v4 is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/item_coupon_tnc_points_v4_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_coupon_tnc_points_v4 is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/item_coupon_tnc_title_v4_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_coupon_tnc_title_v4 is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/item_menu_badge_info_0".equals(tag)) {
                                return new u3(gVar, view, 28);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_menu_badge_info is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/item_search_bar_v4_0".equals(tag)) {
                                return new o(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_bar_v4 is invalid. Received: "));
                            return null;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            if ("layout/layout_cart_crouton_v4_0".equals(tag)) {
                                return new r(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_cart_crouton_v4 is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/layout_cart_crouton_v4_toing_0".equals(tag)) {
                                return new t(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_cart_crouton_v4_toing is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/layout_item_collection_header_v4_0".equals(tag)) {
                                return new v1(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_item_collection_header_v4 is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/layout_menu_descriptive_shimmer_v2_0".equals(tag)) {
                                return new u(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_menu_descriptive_shimmer_v2 is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/layout_multi_cart_crouton_0".equals(tag)) {
                                return new v(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_multi_cart_crouton is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/layout_toing_menu_search_bar_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.w(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_toing_menu_search_bar is invalid. Received: "));
                            return null;
                        case 25:
                            if ("layout/menu_back_to_top_0".equals(tag)) {
                                return new x(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_back_to_top is invalid. Received: "));
                            return null;
                        case 26:
                            if ("layout/menu_cart_fab_v4_0".equals(tag)) {
                                return new y(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_cart_fab_v4 is invalid. Received: "));
                            return null;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            if ("layout/menu_empty_filter_layout_0".equals(tag)) {
                                return new in.swiggy.android.menupage.databinding.z(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_empty_filter_layout is invalid. Received: "));
                            return null;
                        case 28:
                            if ("layout/menu_error_state_v4_0".equals(tag)) {
                                return new a0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_error_state_v4 is invalid. Received: "));
                            return null;
                        case 29:
                            if ("layout/menu_error_state_v4_toing_0".equals(tag)) {
                                return new b0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_error_state_v4_toing is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/menu_fab_item_layout_0".equals(tag)) {
                                return new c0(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_fab_item_layout is invalid. Received: "));
                            return null;
                        case 31:
                            if ("layout/menu_fab_item_layout_v4_0".equals(tag)) {
                                return new c0(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_fab_item_layout_v4 is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/menu_filter_badge_layout_v5_0".equals(tag)) {
                                return new e0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_filter_badge_layout_v5 is invalid. Received: "));
                            return null;
                        case 33:
                            if ("layout/menu_filter_drop_down_chip_0".equals(tag)) {
                                return new f0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_filter_drop_down_chip is invalid. Received: "));
                            return null;
                        case 34:
                            if ("layout/menu_filter_toggle_drop_down_chip_0".equals(tag)) {
                                return new g0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_filter_toggle_drop_down_chip is invalid. Received: "));
                            return null;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            if ("layout/menu_fragment_v4_0".equals(tag)) {
                                return new h0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_fragment_v4 is invalid. Received: "));
                            return null;
                        case 36:
                            if ("layout/menu_freebie_widget_layout_0".equals(tag)) {
                                return new i0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_freebie_widget_layout is invalid. Received: "));
                            return null;
                        case 37:
                            if ("layout/menu_full_shimmer_layout_v4_0".equals(tag)) {
                                return new j0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_full_shimmer_layout_v4 is invalid. Received: "));
                            return null;
                        case 38:
                            if ("layout/menu_full_shimmer_layout_v5_0".equals(tag)) {
                                return new k0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_full_shimmer_layout_v5 is invalid. Received: "));
                            return null;
                        case 39:
                            if ("layout/menu_horizontal_carousal_layout_v4_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 5);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_horizontal_carousal_layout_v4 is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/menu_offers_grid_card_recycler_v4_0".equals(tag)) {
                                return new l0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_offers_grid_card_recycler_v4 is invalid. Received: "));
                            return null;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            if ("layout/menu_offers_grid_card_widget_v4_0".equals(tag)) {
                                return new m0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_offers_grid_card_widget_v4 is invalid. Received: "));
                            return null;
                        case 42:
                            if ("layout/menu_search_layout_v4_0".equals(tag)) {
                                return new o0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_search_layout_v4 is invalid. Received: "));
                            return null;
                        case 43:
                            if ("layout/menu_search_shimmer_layout_0".equals(tag)) {
                                return new p0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_search_shimmer_layout is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/menu_sticky_category_layout_0".equals(tag)) {
                                return new q0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_sticky_category_layout is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/menu_tap_section_title_layout_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_tap_section_title_layout is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/menu_tapped_section_layout_0".equals(tag)) {
                                return new r0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_tapped_section_layout is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/menu_text_loader_layout_0".equals(tag)) {
                                return new s0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_text_loader_layout is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            if ("layout/menu_v4_cart_fab_crouton_0".equals(tag)) {
                                return new u0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_v4_cart_fab_crouton is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/menu_v4_cart_reject_crouton_0".equals(tag)) {
                                return new w0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_v4_cart_reject_crouton is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/menu_v4_filters_layout_0".equals(tag)) {
                                return new x0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_v4_filters_layout is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 1) {
                    switch (i3) {
                        case 51:
                            if ("layout/menu_v4_toolbar_layout_0".equals(tag)) {
                                return new z0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_v4_toolbar_layout is invalid. Received: "));
                            return null;
                        case 52:
                            if ("layout/offer_bottom_space_layout_0".equals(tag)) {
                                return new g1(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for offer_bottom_space_layout is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/offers_swiggy_one_info_0".equals(tag)) {
                                return new a1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for offers_swiggy_one_info is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/outlet_selector_actionable_title_layout_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 7);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for outlet_selector_actionable_title_layout is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/outlet_selector_listing_item_layout_0".equals(tag)) {
                                return new b1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for outlet_selector_listing_item_layout is invalid. Received: "));
                            return null;
                        case 56:
                            if ("layout/outlet_selector_more_outlet_layout_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for outlet_selector_more_outlet_layout is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/outlet_selector_title_layout_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for outlet_selector_title_layout is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/shimmer_menu_coupon_card_0".equals(tag)) {
                                return new c1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_menu_coupon_card is invalid. Received: "));
                            return null;
                    }
                }
            } else {
                kotlinx.io.a.s("view must have a tag");
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f56185a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f56186a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
