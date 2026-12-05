package in.swiggy.android.dish;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.dash.databinding.g1;
import in.swiggy.android.databinding.f2;
import in.swiggy.android.dish.databinding.a0;
import in.swiggy.android.dish.databinding.b0;
import in.swiggy.android.dish.databinding.c0;
import in.swiggy.android.dish.databinding.c1;
import in.swiggy.android.dish.databinding.d0;
import in.swiggy.android.dish.databinding.d1;
import in.swiggy.android.dish.databinding.e0;
import in.swiggy.android.dish.databinding.e1;
import in.swiggy.android.dish.databinding.f0;
import in.swiggy.android.dish.databinding.f1;
import in.swiggy.android.dish.databinding.g0;
import in.swiggy.android.dish.databinding.h0;
import in.swiggy.android.dish.databinding.i0;
import in.swiggy.android.dish.databinding.j0;
import in.swiggy.android.dish.databinding.k;
import in.swiggy.android.dish.databinding.l;
import in.swiggy.android.dish.databinding.l0;
import in.swiggy.android.dish.databinding.m;
import in.swiggy.android.dish.databinding.m0;
import in.swiggy.android.dish.databinding.n;
import in.swiggy.android.dish.databinding.n0;
import in.swiggy.android.dish.databinding.o;
import in.swiggy.android.dish.databinding.o0;
import in.swiggy.android.dish.databinding.p0;
import in.swiggy.android.dish.databinding.q;
import in.swiggy.android.dish.databinding.q0;
import in.swiggy.android.dish.databinding.r;
import in.swiggy.android.dish.databinding.r0;
import in.swiggy.android.dish.databinding.s;
import in.swiggy.android.dish.databinding.s0;
import in.swiggy.android.dish.databinding.t;
import in.swiggy.android.dish.databinding.t0;
import in.swiggy.android.dish.databinding.u;
import in.swiggy.android.dish.databinding.u0;
import in.swiggy.android.dish.databinding.v;
import in.swiggy.android.dish.databinding.v0;
import in.swiggy.android.dish.databinding.x;
import in.swiggy.android.dish.databinding.x0;
import in.swiggy.android.dish.databinding.y;
import in.swiggy.android.dish.databinding.y0;
import in.swiggy.android.dish.databinding.z0;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f43333a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(68);
        f43333a = sparseIntArray;
        sparseIntArray.put(h.actual_price_colored_toing, 1);
        sparseIntArray.put(h.actual_price_colored_toing_combo, 2);
        sparseIntArray.put(h.combo_crouton_layout, 3);
        sparseIntArray.put(h.combo_customisation_bottom_sheet_layout, 4);
        sparseIntArray.put(h.combo_customisation_item_layout, 5);
        sparseIntArray.put(h.combo_group_layout, 6);
        sparseIntArray.put(h.combo_item_big_card_layout, 7);
        sparseIntArray.put(h.combo_item_image_layout, 8);
        sparseIntArray.put(h.combo_item_layout, 9);
        sparseIntArray.put(h.combo_item_root_layout, 10);
        sparseIntArray.put(h.combo_pdp_fragment_layout, 11);
        sparseIntArray.put(h.combo_pdp_item_layout, 12);
        sparseIntArray.put(h.dish_grid_add_button_toing, 13);
        sparseIntArray.put(h.dls_ck_value_saver_callout_db, 14);
        sparseIntArray.put(h.item_dish_grid_layout, 15);
        sparseIntArray.put(h.item_dish_grid_ratings_layout, 16);
        sparseIntArray.put(h.item_dish_v4_info, 17);
        sparseIntArray.put(h.item_dish_v4_info_dish_only, 18);
        sparseIntArray.put(h.item_dish_v4_info_with_rx, 19);
        sparseIntArray.put(h.item_do_dish_favorite_v1_info, 20);
        sparseIntArray.put(h.item_v4_padding_customization, 21);
        sparseIntArray.put(h.layout_add_item_button, 22);
        sparseIntArray.put(h.layout_add_item_button_toing, 23);
        sparseIntArray.put(h.layout_allergen_info, 24);
        sparseIntArray.put(h.layout_dish_info_layout, 25);
        sparseIntArray.put(h.layout_dish_rating_layout, 26);
        sparseIntArray.put(h.layout_dish_tab_item, 27);
        sparseIntArray.put(h.layout_dish_tab_small_card_item, 28);
        sparseIntArray.put(h.layout_dish_v4_for_pdp, 29);
        sparseIntArray.put(h.layout_dish_v4_guiltfree, 30);
        sparseIntArray.put(h.layout_dish_v4_header_layout, 31);
        sparseIntArray.put(h.layout_dish_v4_info_restaurant_view_rig, 32);
        sparseIntArray.put(h.layout_dish_v4_name_layout, 33);
        sparseIntArray.put(h.layout_dish_v4_with_image, 34);
        sparseIntArray.put(h.layout_gourmet_enlarged_dish_item, 35);
        sparseIntArray.put(h.layout_horizontal_view_info_restaurant, 36);
        sparseIntArray.put(h.layout_horizontal_view_info_restaurant_v2, 37);
        sparseIntArray.put(h.layout_pdp_footer_wrapper, 38);
        sparseIntArray.put(h.layout_pdp_restaurant_row, 39);
        sparseIntArray.put(h.layout_repeat_view_restaurant_compact, 40);
        sparseIntArray.put(h.layout_unavailable_item, 41);
        sparseIntArray.put(h.layout_unavailable_item_toing, 42);
        sparseIntArray.put(h.menu_cross_sell_layout, 43);
        sparseIntArray.put(h.menu_item_details_v4, 44);
        sparseIntArray.put(h.menu_merchandised_carousal_item_v4, 45);
        sparseIntArray.put(h.menu_pre_search_image_viewgroup_a, 46);
        sparseIntArray.put(h.menu_pre_search_image_viewgroup_b, 47);
        sparseIntArray.put(h.menu_pre_search_image_viewgroup_c, 48);
        sparseIntArray.put(h.menu_pre_search_item, 49);
        sparseIntArray.put(h.menu_reorder_footer_layout, 50);
        sparseIntArray.put(h.menu_reorder_revamped_widget_v4, 51);
        sparseIntArray.put(h.menu_reorder_widget_v4, 52);
        sparseIntArray.put(h.menu_vertical_item_layout, 53);
        sparseIntArray.put(h.search_restaurant_rating, 54);
        sparseIntArray.put(h.single_step_customisation_half_fragment, 55);
        sparseIntArray.put(h.v4_addon_group_item, 56);
        sparseIntArray.put(h.v4_addon_group_title_layout, 57);
        sparseIntArray.put(h.v4_addon_item, 58);
        sparseIntArray.put(h.v4_customisation_half_fragment, 59);
        sparseIntArray.put(h.v4_last_variant_item, 60);
        sparseIntArray.put(h.v4_more_customization_item, 61);
        sparseIntArray.put(h.v4_progressive_customization_fragment, 62);
        sparseIntArray.put(h.v4_repeat_customization_layout, 63);
        sparseIntArray.put(h.v4_repeat_customization_right_pane_layout, 64);
        sparseIntArray.put(h.v4_variant_group_item, 65);
        sparseIntArray.put(h.v4_variant_item, 66);
        sparseIntArray.put(h.view_aip_super_button, 67);
        sparseIntArray.put(h.view_combo_group_final_price, 68);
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
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetitem.dishfirst.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f43333a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    switch (i3) {
                        case 1:
                            if ("layout/actual_price_colored_toing_0".equals(tag)) {
                                return new f2(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for actual_price_colored_toing is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/actual_price_colored_toing_combo_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 23);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for actual_price_colored_toing_combo is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/combo_crouton_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.a(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_crouton_layout is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/combo_customisation_bottom_sheet_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.b(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_customisation_bottom_sheet_layout is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/combo_customisation_item_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.c(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_customisation_item_layout is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/combo_group_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.d(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_group_layout is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/combo_item_big_card_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.f(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_item_big_card_layout is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/combo_item_image_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.g(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_item_image_layout is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/combo_item_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.h(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_item_layout is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/combo_item_root_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.i(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_item_root_layout is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/combo_pdp_fragment_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.j(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_pdp_fragment_layout is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/combo_pdp_item_layout_0".equals(tag)) {
                                return new k(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for combo_pdp_item_layout is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/dish_grid_add_button_toing_0".equals(tag)) {
                                return new f2(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dish_grid_add_button_toing is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/dls_ck_value_saver_callout_db_0".equals(tag)) {
                                return new l(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_value_saver_callout_db is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/item_dish_grid_layout_0".equals(tag)) {
                                return new m(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dish_grid_layout is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/item_dish_grid_ratings_layout_0".equals(tag)) {
                                return new n(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dish_grid_ratings_layout is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/item_dish_v4_info_0".equals(tag)) {
                                return new o(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dish_v4_info is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/item_dish_v4_info_dish_only_0".equals(tag)) {
                                return new q(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dish_v4_info_dish_only is invalid. Received: "));
                            return null;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            if ("layout/item_dish_v4_info_with_rx_0".equals(tag)) {
                                return new r(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dish_v4_info_with_rx is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/item_do_dish_favorite_v1_info_0".equals(tag)) {
                                return new s(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_do_dish_favorite_v1_info is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/item_v4_padding_customization_0".equals(tag)) {
                                return new g1(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_v4_padding_customization is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/layout_add_item_button_0".equals(tag)) {
                                return new t(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_add_item_button is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/layout_add_item_button_toing_0".equals(tag)) {
                                return new u(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_add_item_button_toing is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/layout_allergen_info_0".equals(tag)) {
                                return new f2(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_allergen_info is invalid. Received: "));
                            return null;
                        case 25:
                            if ("layout/layout_dish_info_layout_0".equals(tag)) {
                                return new v(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_info_layout is invalid. Received: "));
                            return null;
                        case 26:
                            if ("layout/layout_dish_rating_layout_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.w(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_rating_layout is invalid. Received: "));
                            return null;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            if ("layout/layout_dish_tab_item_0".equals(tag)) {
                                return new x(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_tab_item is invalid. Received: "));
                            return null;
                        case 28:
                            if ("layout/layout_dish_tab_small_card_item_0".equals(tag)) {
                                return new y(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_tab_small_card_item is invalid. Received: "));
                            return null;
                        case 29:
                            if ("layout/layout_dish_v4_for_pdp_0".equals(tag)) {
                                return new in.swiggy.android.dish.databinding.z(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_for_pdp is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/layout_dish_v4_guiltfree_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 24);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_guiltfree is invalid. Received: "));
                            return null;
                        case 31:
                            if ("layout/layout_dish_v4_header_layout_0".equals(tag)) {
                                return new a0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_header_layout is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/layout_dish_v4_info_restaurant_view_rig_0".equals(tag)) {
                                return new b0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_info_restaurant_view_rig is invalid. Received: "));
                            return null;
                        case 33:
                            if ("layout/layout_dish_v4_name_layout_0".equals(tag)) {
                                return new c0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_name_layout is invalid. Received: "));
                            return null;
                        case 34:
                            if ("layout/layout_dish_v4_with_image_0".equals(tag)) {
                                return new d0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dish_v4_with_image is invalid. Received: "));
                            return null;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            if ("layout/layout_gourmet_enlarged_dish_item_0".equals(tag)) {
                                return new e0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_gourmet_enlarged_dish_item is invalid. Received: "));
                            return null;
                        case 36:
                            if ("layout/layout_horizontal_view_info_restaurant_0".equals(tag)) {
                                return new f0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_horizontal_view_info_restaurant is invalid. Received: "));
                            return null;
                        case 37:
                            if ("layout/layout_horizontal_view_info_restaurant_v2_0".equals(tag)) {
                                return new g0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_horizontal_view_info_restaurant_v2 is invalid. Received: "));
                            return null;
                        case 38:
                            if ("layout/layout_pdp_footer_wrapper_0".equals(tag)) {
                                return new f2(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_pdp_footer_wrapper is invalid. Received: "));
                            return null;
                        case 39:
                            if ("layout/layout_pdp_restaurant_row_0".equals(tag)) {
                                return new h0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_pdp_restaurant_row is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/layout_repeat_view_restaurant_compact_0".equals(tag)) {
                                return new i0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_repeat_view_restaurant_compact is invalid. Received: "));
                            return null;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            if ("layout/layout_unavailable_item_0".equals(tag)) {
                                return new j0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_unavailable_item is invalid. Received: "));
                            return null;
                        case 42:
                            if ("layout/layout_unavailable_item_toing_0".equals(tag)) {
                                return new f2(gVar, view, 5);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_unavailable_item_toing is invalid. Received: "));
                            return null;
                        case 43:
                            if ("layout/menu_cross_sell_layout_0".equals(tag)) {
                                return new l0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_cross_sell_layout is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/menu_item_details_v4_0".equals(tag)) {
                                return new m0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_item_details_v4 is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/menu_merchandised_carousal_item_v4_0".equals(tag)) {
                                return new n0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_merchandised_carousal_item_v4 is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/menu_pre_search_image_viewgroup_a_0".equals(tag)) {
                                return new o0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_pre_search_image_viewgroup_a is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/menu_pre_search_image_viewgroup_b_0".equals(tag)) {
                                return new p0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_pre_search_image_viewgroup_b is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            if ("layout/menu_pre_search_image_viewgroup_c_0".equals(tag)) {
                                return new q0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_pre_search_image_viewgroup_c is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/menu_pre_search_item_0".equals(tag)) {
                                return new r0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_pre_search_item is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/menu_reorder_footer_layout_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 25);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_reorder_footer_layout is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 1) {
                    switch (i3) {
                        case 51:
                            if ("layout/menu_reorder_revamped_widget_v4_0".equals(tag)) {
                                return new f2(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_reorder_revamped_widget_v4 is invalid. Received: "));
                            return null;
                        case 52:
                            if ("layout/menu_reorder_widget_v4_0".equals(tag)) {
                                return new f2(gVar, view, 7);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_reorder_widget_v4 is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/menu_vertical_item_layout_0".equals(tag)) {
                                return new u3(gVar, view, 16);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for menu_vertical_item_layout is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/search_restaurant_rating_0".equals(tag)) {
                                return new s0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for search_restaurant_rating is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/single_step_customisation_half_fragment_0".equals(tag)) {
                                return new t0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for single_step_customisation_half_fragment is invalid. Received: "));
                            return null;
                        case 56:
                            if ("layout/v4_addon_group_item_0".equals(tag)) {
                                return new u0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_addon_group_item is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/v4_addon_group_title_layout_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 26);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_addon_group_title_layout is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/v4_addon_item_0".equals(tag)) {
                                return new v0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_addon_item is invalid. Received: "));
                            return null;
                        case 59:
                            if ("layout/v4_customisation_half_fragment_0".equals(tag)) {
                                return new x0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_customisation_half_fragment is invalid. Received: "));
                            return null;
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            if ("layout/v4_last_variant_item_0".equals(tag)) {
                                return new y0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_last_variant_item is invalid. Received: "));
                            return null;
                        case 61:
                            if ("layout/v4_more_customization_item_0".equals(tag)) {
                                return new f2(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_more_customization_item is invalid. Received: "));
                            return null;
                        case 62:
                            if ("layout/v4_progressive_customization_fragment_0".equals(tag)) {
                                return new z0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_progressive_customization_fragment is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                            if ("layout/v4_repeat_customization_layout_0".equals(tag)) {
                                return new c1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_repeat_customization_layout is invalid. Received: "));
                            return null;
                        case 64:
                            if ("layout/v4_repeat_customization_right_pane_layout_0".equals(tag)) {
                                return new d1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_repeat_customization_right_pane_layout is invalid. Received: "));
                            return null;
                        case 65:
                            if ("layout/v4_variant_group_item_0".equals(tag)) {
                                return new e1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_variant_group_item is invalid. Received: "));
                            return null;
                        case 66:
                            if ("layout/v4_variant_item_0".equals(tag)) {
                                return new f1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v4_variant_item is invalid. Received: "));
                            return null;
                        case 67:
                            if ("layout/view_aip_super_button_0".equals(tag)) {
                                return new f2(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for view_aip_super_button is invalid. Received: "));
                            return null;
                        case 68:
                            if ("layout/view_combo_group_final_price_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 27);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for view_combo_group_final_price is invalid. Received: "));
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
        if (viewArr.length != 0 && f43333a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f43334a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
