package in.swiggy.dls.do_component_kit;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.dls.do_component_kit.databinding.a0;
import in.swiggy.dls.do_component_kit.databinding.a1;
import in.swiggy.dls.do_component_kit.databinding.b0;
import in.swiggy.dls.do_component_kit.databinding.c0;
import in.swiggy.dls.do_component_kit.databinding.c1;
import in.swiggy.dls.do_component_kit.databinding.d0;
import in.swiggy.dls.do_component_kit.databinding.d1;
import in.swiggy.dls.do_component_kit.databinding.e0;
import in.swiggy.dls.do_component_kit.databinding.e1;
import in.swiggy.dls.do_component_kit.databinding.f0;
import in.swiggy.dls.do_component_kit.databinding.f1;
import in.swiggy.dls.do_component_kit.databinding.g0;
import in.swiggy.dls.do_component_kit.databinding.g1;
import in.swiggy.dls.do_component_kit.databinding.h0;
import in.swiggy.dls.do_component_kit.databinding.h1;
import in.swiggy.dls.do_component_kit.databinding.i0;
import in.swiggy.dls.do_component_kit.databinding.j0;
import in.swiggy.dls.do_component_kit.databinding.j1;
import in.swiggy.dls.do_component_kit.databinding.k0;
import in.swiggy.dls.do_component_kit.databinding.l;
import in.swiggy.dls.do_component_kit.databinding.l0;
import in.swiggy.dls.do_component_kit.databinding.l1;
import in.swiggy.dls.do_component_kit.databinding.m;
import in.swiggy.dls.do_component_kit.databinding.m1;
import in.swiggy.dls.do_component_kit.databinding.n;
import in.swiggy.dls.do_component_kit.databinding.n1;
import in.swiggy.dls.do_component_kit.databinding.o;
import in.swiggy.dls.do_component_kit.databinding.o1;
import in.swiggy.dls.do_component_kit.databinding.p;
import in.swiggy.dls.do_component_kit.databinding.p0;
import in.swiggy.dls.do_component_kit.databinding.p1;
import in.swiggy.dls.do_component_kit.databinding.q0;
import in.swiggy.dls.do_component_kit.databinding.q1;
import in.swiggy.dls.do_component_kit.databinding.r;
import in.swiggy.dls.do_component_kit.databinding.r0;
import in.swiggy.dls.do_component_kit.databinding.r1;
import in.swiggy.dls.do_component_kit.databinding.s;
import in.swiggy.dls.do_component_kit.databinding.t0;
import in.swiggy.dls.do_component_kit.databinding.u;
import in.swiggy.dls.do_component_kit.databinding.u0;
import in.swiggy.dls.do_component_kit.databinding.v;
import in.swiggy.dls.do_component_kit.databinding.w0;
import in.swiggy.dls.do_component_kit.databinding.x;
import in.swiggy.dls.do_component_kit.databinding.x0;
import in.swiggy.dls.do_component_kit.databinding.y;
import in.swiggy.dls.do_component_kit.databinding.y0;
import in.swiggy.dls.do_component_kit.databinding.z0;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f82327a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(59);
        f82327a = sparseIntArray;
        sparseIntArray.put(g.deal_offer_list_item, 1);
        sparseIntArray.put(g.dls_ck_balance_summary_step_tooltip, 2);
        sparseIntArray.put(g.dls_ck_bottom_tooltip, 3);
        sparseIntArray.put(g.dls_ck_buy_deal_date_and_slot_widget, 4);
        sparseIntArray.put(g.dls_ck_buy_deal_slot_tab_layout_view, 5);
        sparseIntArray.put(g.dls_ck_buy_deal_tnc_widget, 6);
        sparseIntArray.put(g.dls_ck_buydeal_guest_count_widget, 7);
        sparseIntArray.put(g.dls_ck_date_drop_down_list_item, 8);
        sparseIntArray.put(g.dls_ck_deal_offer_desc_item, 9);
        sparseIntArray.put(g.dls_ck_deal_offer_list_item, 10);
        sparseIntArray.put(g.dls_ck_deal_offer_widget, 11);
        sparseIntArray.put(g.dls_ck_detail_half_card, 12);
        sparseIntArray.put(g.dls_ck_digital_menu_switch_next_category, 13);
        sparseIntArray.put(g.dls_ck_dine_cash_in_offer_widget_v3, 14);
        sparseIntArray.put(g.dls_ck_dine_cash_voucher_card, 15);
        sparseIntArray.put(g.dls_ck_dineout_restaurant_coupon_offer_bar, 16);
        sparseIntArray.put(g.dls_ck_dineout_restaurant_offer_bar, 17);
        sparseIntArray.put(g.dls_ck_dineout_restaurant_payment_offer_bar, 18);
        sparseIntArray.put(g.dls_ck_dineout_restaurant_vendor_offer_bar, 19);
        sparseIntArray.put(g.dls_ck_dineout_rx_highlight_widget, 20);
        sparseIntArray.put(g.dls_ck_dineout_rx_highlight_widget_v2, 21);
        sparseIntArray.put(g.dls_ck_dm_table_pin, 22);
        sparseIntArray.put(g.dls_ck_dm_top_toolbar, 23);
        sparseIntArray.put(g.dls_ck_edp_book_now_widget, 24);
        sparseIntArray.put(g.dls_ck_guest_and_date_drop_down_header, 25);
        sparseIntArray.put(g.dls_ck_guest_drop_down_list_item, 26);
        sparseIntArray.put(g.dls_ck_inventory_slot_group_shimmer_v2, 27);
        sparseIntArray.put(g.dls_ck_item_buydeal_date, 28);
        sparseIntArray.put(g.dls_ck_item_buydeal_date_holder, 29);
        sparseIntArray.put(g.dls_ck_item_buydeal_guest_counter_item, 30);
        sparseIntArray.put(g.dls_ck_item_buydeal_slots, 31);
        sparseIntArray.put(g.dls_ck_item_buydeal_slots_holder, 32);
        sparseIntArray.put(g.dls_ck_item_dineout_rx_features, 33);
        sparseIntArray.put(g.dls_ck_item_month_pill, 34);
        sparseIntArray.put(g.dls_ck_item_v2_dineout_rx_features, 35);
        sparseIntArray.put(g.dls_ck_layout_digital_menu_offer_item_v3, 36);
        sparseIntArray.put(g.dls_ck_layout_digital_menu_offer_panvel_v3, 37);
        sparseIntArray.put(g.dls_ck_layout_digital_menu_title_offer_item_v3, 38);
        sparseIntArray.put(g.dls_ck_layout_offer_item_v2, 39);
        sparseIntArray.put(g.dls_ck_layout_offer_item_v3, 40);
        sparseIntArray.put(g.dls_ck_layout_offer_panel_v2, 41);
        sparseIntArray.put(g.dls_ck_layout_offer_panel_v3, 42);
        sparseIntArray.put(g.dls_ck_layout_offer_title_images_item, 43);
        sparseIntArray.put(g.dls_ck_layout_page_section_navigator, 44);
        sparseIntArray.put(g.dls_ck_layout_page_section_navigator_v2, 45);
        sparseIntArray.put(g.dls_ck_layout_tabbed_offer_page_v2, 46);
        sparseIntArray.put(g.dls_ck_layout_tabbed_offer_page_v3, 47);
        sparseIntArray.put(g.dls_ck_menu_masthead, 48);
        sparseIntArray.put(g.dls_ck_popup, 49);
        sparseIntArray.put(g.dls_ck_popup_menu_container, 50);
        sparseIntArray.put(g.dls_ck_proceed_widget, 51);
        sparseIntArray.put(g.dls_ck_rdp_ai_review_summary, 52);
        sparseIntArray.put(g.dls_ck_review_image_item, 53);
        sparseIntArray.put(g.dls_ck_side_navigation_menu_bar_widget, 54);
        sparseIntArray.put(g.dls_ck_slots_error_layout, 55);
        sparseIntArray.put(g.dls_ck_text_info_widget, 56);
        sparseIntArray.put(g.dls_ck_ticket_purchase_tnc_widget, 57);
        sparseIntArray.put(g.dls_ck_voucher_card, 58);
        sparseIntArray.put(g.do_ck_custom_toast, 59);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f82327a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    switch (i3) {
                        case 1:
                            if ("layout/deal_offer_list_item_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.a(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for deal_offer_list_item is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/dls_ck_balance_summary_step_tooltip_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.c(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_balance_summary_step_tooltip is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/dls_ck_bottom_tooltip_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.e(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_bottom_tooltip is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/dls_ck_buy_deal_date_and_slot_widget_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.f(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buy_deal_date_and_slot_widget is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/dls_ck_buy_deal_slot_tab_layout_view_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.g(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buy_deal_slot_tab_layout_view is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/dls_ck_buy_deal_tnc_widget_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.h(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buy_deal_tnc_widget is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/dls_ck_buydeal_guest_count_widget_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.i(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buydeal_guest_count_widget is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/dls_ck_date_drop_down_list_item_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.j(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_date_drop_down_list_item is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/dls_ck_deal_offer_desc_item_0".equals(tag)) {
                                return new l(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_offer_desc_item is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/dls_ck_deal_offer_list_item_0".equals(tag)) {
                                return new m(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_offer_list_item is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/dls_ck_deal_offer_widget_0".equals(tag)) {
                                return new n(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_offer_widget is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/dls_ck_detail_half_card_0".equals(tag)) {
                                return new o(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_detail_half_card is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/dls_ck_digital_menu_switch_next_category_0".equals(tag)) {
                                return new p(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_digital_menu_switch_next_category is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/dls_ck_dine_cash_in_offer_widget_v3_0".equals(tag)) {
                                return new r(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dine_cash_in_offer_widget_v3 is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/dls_ck_dine_cash_voucher_card_0".equals(tag)) {
                                return new s(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dine_cash_voucher_card is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/dls_ck_dineout_restaurant_coupon_offer_bar_0".equals(tag)) {
                                return new u(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_coupon_offer_bar is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/dls_ck_dineout_restaurant_offer_bar_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.g(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_offer_bar is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/dls_ck_dineout_restaurant_payment_offer_bar_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.g(gVar, view, 29);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_payment_offer_bar is invalid. Received: "));
                            return null;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            if ("layout/dls_ck_dineout_restaurant_vendor_offer_bar_0".equals(tag)) {
                                return new v(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_vendor_offer_bar is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/dls_ck_dineout_rx_highlight_widget_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.w(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_rx_highlight_widget is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/dls_ck_dineout_rx_highlight_widget_v2_0".equals(tag)) {
                                return new x(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_rx_highlight_widget_v2 is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/dls_ck_dm_table_pin_0".equals(tag)) {
                                return new y(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dm_table_pin is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/dls_ck_dm_top_toolbar_0".equals(tag)) {
                                return new in.swiggy.dls.do_component_kit.databinding.z(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dm_top_toolbar is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/dls_ck_edp_book_now_widget_0".equals(tag)) {
                                return new a0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_edp_book_now_widget is invalid. Received: "));
                            return null;
                        case 25:
                            if ("layout/dls_ck_guest_and_date_drop_down_header_0".equals(tag)) {
                                return new b0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_guest_and_date_drop_down_header is invalid. Received: "));
                            return null;
                        case 26:
                            if ("layout/dls_ck_guest_drop_down_list_item_0".equals(tag)) {
                                return new c0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_guest_drop_down_list_item is invalid. Received: "));
                            return null;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            if ("layout/dls_ck_inventory_slot_group_shimmer_v2_0".equals(tag)) {
                                return new d0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_inventory_slot_group_shimmer_v2 is invalid. Received: "));
                            return null;
                        case 28:
                            if ("layout/dls_ck_item_buydeal_date_0".equals(tag)) {
                                return new e0(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_date is invalid. Received: "));
                            return null;
                        case 29:
                            if ("layout/dls_ck_item_buydeal_date_holder_0".equals(tag)) {
                                return new f0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_date_holder is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/dls_ck_item_buydeal_guest_counter_item_0".equals(tag)) {
                                return new g0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_guest_counter_item is invalid. Received: "));
                            return null;
                        case 31:
                            if ("layout/dls_ck_item_buydeal_slots_0".equals(tag)) {
                                return new h0(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_slots is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/dls_ck_item_buydeal_slots_holder_0".equals(tag)) {
                                return new i0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_slots_holder is invalid. Received: "));
                            return null;
                        case 33:
                            if ("layout/dls_ck_item_dineout_rx_features_0".equals(tag)) {
                                return new j0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_dineout_rx_features is invalid. Received: "));
                            return null;
                        case 34:
                            if ("layout/dls_ck_item_month_pill_0".equals(tag)) {
                                return new k0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_month_pill is invalid. Received: "));
                            return null;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            if ("layout/dls_ck_item_v2_dineout_rx_features_0".equals(tag)) {
                                return new l0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_v2_dineout_rx_features is invalid. Received: "));
                            return null;
                        case 36:
                            if ("layout/dls_ck_layout_digital_menu_offer_item_v3_0".equals(tag)) {
                                return new p0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_digital_menu_offer_item_v3 is invalid. Received: "));
                            return null;
                        case 37:
                            if ("layout/dls_ck_layout_digital_menu_offer_panvel_v3_0".equals(tag)) {
                                return new q0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_digital_menu_offer_panvel_v3 is invalid. Received: "));
                            return null;
                        case 38:
                            if ("layout/dls_ck_layout_digital_menu_title_offer_item_v3_0".equals(tag)) {
                                return new r0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_digital_menu_title_offer_item_v3 is invalid. Received: "));
                            return null;
                        case 39:
                            if ("layout/dls_ck_layout_offer_item_v2_0".equals(tag)) {
                                return new t0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_offer_item_v2 is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/dls_ck_layout_offer_item_v3_0".equals(tag)) {
                                return new u0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_offer_item_v3 is invalid. Received: "));
                            return null;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            if ("layout/dls_ck_layout_offer_panel_v2_0".equals(tag)) {
                                return new w0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_offer_panel_v2 is invalid. Received: "));
                            return null;
                        case 42:
                            if ("layout/dls_ck_layout_offer_panel_v3_0".equals(tag)) {
                                return new x0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_offer_panel_v3 is invalid. Received: "));
                            return null;
                        case 43:
                            if ("layout/dls_ck_layout_offer_title_images_item_0".equals(tag)) {
                                return new y0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_offer_title_images_item is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/dls_ck_layout_page_section_navigator_0".equals(tag)) {
                                return new z0(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_page_section_navigator is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/dls_ck_layout_page_section_navigator_v2_0".equals(tag)) {
                                return new a1(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_page_section_navigator_v2 is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/dls_ck_layout_tabbed_offer_page_v2_0".equals(tag)) {
                                return new c1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_tabbed_offer_page_v2 is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/dls_ck_layout_tabbed_offer_page_v3_0".equals(tag)) {
                                return new d1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_tabbed_offer_page_v3 is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            if ("layout/dls_ck_menu_masthead_0".equals(tag)) {
                                return new e1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_menu_masthead is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/dls_ck_popup_0".equals(tag)) {
                                return new f1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_popup is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/dls_ck_popup_menu_container_0".equals(tag)) {
                                return new g1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_popup_menu_container is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 1) {
                    switch (i3) {
                        case 51:
                            if ("layout/dls_ck_proceed_widget_0".equals(tag)) {
                                return new h1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_proceed_widget is invalid. Received: "));
                            return null;
                        case 52:
                            if ("layout/dls_ck_rdp_ai_review_summary_0".equals(tag)) {
                                return new j1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_rdp_ai_review_summary is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/dls_ck_review_image_item_0".equals(tag)) {
                                return new l1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_review_image_item is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/dls_ck_side_navigation_menu_bar_widget_0".equals(tag)) {
                                return new m1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_side_navigation_menu_bar_widget is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/dls_ck_slots_error_layout_0".equals(tag)) {
                                return new n1(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_slots_error_layout is invalid. Received: "));
                            return null;
                        case 56:
                            if ("layout/dls_ck_text_info_widget_0".equals(tag)) {
                                return new o1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_text_info_widget is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/dls_ck_ticket_purchase_tnc_widget_0".equals(tag)) {
                                return new p1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_ticket_purchase_tnc_widget is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/dls_ck_voucher_card_0".equals(tag)) {
                                return new q1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_voucher_card is invalid. Received: "));
                            return null;
                        case 59:
                            if ("layout/do_ck_custom_toast_0".equals(tag)) {
                                return new r1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for do_ck_custom_toast is invalid. Received: "));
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
        int i3;
        if (viewArr.length != 0 && (i3 = f82327a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 4) {
                    if ("layout/dls_ck_buy_deal_date_and_slot_widget_0".equals(tag)) {
                        return new in.swiggy.dls.do_component_kit.databinding.f(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buy_deal_date_and_slot_widget is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/dls_ck_buy_deal_slot_tab_layout_view_0".equals(tag)) {
                        return new in.swiggy.dls.do_component_kit.databinding.g(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buy_deal_slot_tab_layout_view is invalid. Received: "));
                    return null;
                }
                if (i3 == 7) {
                    if ("layout/dls_ck_buydeal_guest_count_widget_0".equals(tag)) {
                        return new in.swiggy.dls.do_component_kit.databinding.i(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_buydeal_guest_count_widget is invalid. Received: "));
                    return null;
                }
                if (i3 == 14) {
                    if ("layout/dls_ck_dine_cash_in_offer_widget_v3_0".equals(tag)) {
                        return new r(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dine_cash_in_offer_widget_v3 is invalid. Received: "));
                    return null;
                }
                if (i3 == 28) {
                    if ("layout/dls_ck_item_buydeal_date_0".equals(tag)) {
                        return new e0(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_date is invalid. Received: "));
                    return null;
                }
                if (i3 == 31) {
                    if ("layout/dls_ck_item_buydeal_slots_0".equals(tag)) {
                        return new h0(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_buydeal_slots is invalid. Received: "));
                    return null;
                }
                if (i3 == 55) {
                    if ("layout/dls_ck_slots_error_layout_0".equals(tag)) {
                        return new n1(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_slots_error_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 10) {
                    if ("layout/dls_ck_deal_offer_list_item_0".equals(tag)) {
                        return new m(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_offer_list_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 11) {
                    if ("layout/dls_ck_deal_offer_widget_0".equals(tag)) {
                        return new n(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_offer_widget is invalid. Received: "));
                    return null;
                }
                if (i3 == 16) {
                    if ("layout/dls_ck_dineout_restaurant_coupon_offer_bar_0".equals(tag)) {
                        return new u(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_coupon_offer_bar is invalid. Received: "));
                    return null;
                }
                if (i3 == 17) {
                    if ("layout/dls_ck_dineout_restaurant_offer_bar_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_offer_bar is invalid. Received: "));
                    return null;
                }
                if (i3 == 44) {
                    if ("layout/dls_ck_layout_page_section_navigator_0".equals(tag)) {
                        return new z0(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_page_section_navigator is invalid. Received: "));
                    return null;
                }
                if (i3 == 45) {
                    if ("layout/dls_ck_layout_page_section_navigator_v2_0".equals(tag)) {
                        return new a1(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_layout_page_section_navigator_v2 is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f82328a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
