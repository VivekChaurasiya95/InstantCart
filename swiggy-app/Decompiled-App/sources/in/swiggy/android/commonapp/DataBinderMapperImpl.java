package in.swiggy.android.commonapp;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.a0;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.commonapp.databinding.a3;
import in.swiggy.android.commonapp.databinding.a4;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonapp.databinding.a6;
import in.swiggy.android.commonapp.databinding.a7;
import in.swiggy.android.commonapp.databinding.b0;
import in.swiggy.android.commonapp.databinding.b1;
import in.swiggy.android.commonapp.databinding.b3;
import in.swiggy.android.commonapp.databinding.b4;
import in.swiggy.android.commonapp.databinding.b6;
import in.swiggy.android.commonapp.databinding.c0;
import in.swiggy.android.commonapp.databinding.c1;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.c3;
import in.swiggy.android.commonapp.databinding.c4;
import in.swiggy.android.commonapp.databinding.c5;
import in.swiggy.android.commonapp.databinding.c7;
import in.swiggy.android.commonapp.databinding.d0;
import in.swiggy.android.commonapp.databinding.d1;
import in.swiggy.android.commonapp.databinding.d5;
import in.swiggy.android.commonapp.databinding.d6;
import in.swiggy.android.commonapp.databinding.d7;
import in.swiggy.android.commonapp.databinding.e0;
import in.swiggy.android.commonapp.databinding.e1;
import in.swiggy.android.commonapp.databinding.e2;
import in.swiggy.android.commonapp.databinding.e3;
import in.swiggy.android.commonapp.databinding.e4;
import in.swiggy.android.commonapp.databinding.e5;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.commonapp.databinding.f0;
import in.swiggy.android.commonapp.databinding.f1;
import in.swiggy.android.commonapp.databinding.f2;
import in.swiggy.android.commonapp.databinding.f4;
import in.swiggy.android.commonapp.databinding.f6;
import in.swiggy.android.commonapp.databinding.f7;
import in.swiggy.android.commonapp.databinding.g0;
import in.swiggy.android.commonapp.databinding.g1;
import in.swiggy.android.commonapp.databinding.g2;
import in.swiggy.android.commonapp.databinding.g3;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commonapp.databinding.g5;
import in.swiggy.android.commonapp.databinding.g6;
import in.swiggy.android.commonapp.databinding.g7;
import in.swiggy.android.commonapp.databinding.h0;
import in.swiggy.android.commonapp.databinding.h1;
import in.swiggy.android.commonapp.databinding.h2;
import in.swiggy.android.commonapp.databinding.h3;
import in.swiggy.android.commonapp.databinding.h4;
import in.swiggy.android.commonapp.databinding.h5;
import in.swiggy.android.commonapp.databinding.h6;
import in.swiggy.android.commonapp.databinding.h7;
import in.swiggy.android.commonapp.databinding.i0;
import in.swiggy.android.commonapp.databinding.i1;
import in.swiggy.android.commonapp.databinding.i2;
import in.swiggy.android.commonapp.databinding.i3;
import in.swiggy.android.commonapp.databinding.i4;
import in.swiggy.android.commonapp.databinding.i6;
import in.swiggy.android.commonapp.databinding.i7;
import in.swiggy.android.commonapp.databinding.j1;
import in.swiggy.android.commonapp.databinding.j2;
import in.swiggy.android.commonapp.databinding.j4;
import in.swiggy.android.commonapp.databinding.j5;
import in.swiggy.android.commonapp.databinding.j6;
import in.swiggy.android.commonapp.databinding.j7;
import in.swiggy.android.commonapp.databinding.k0;
import in.swiggy.android.commonapp.databinding.k1;
import in.swiggy.android.commonapp.databinding.k2;
import in.swiggy.android.commonapp.databinding.k3;
import in.swiggy.android.commonapp.databinding.k4;
import in.swiggy.android.commonapp.databinding.k6;
import in.swiggy.android.commonapp.databinding.k7;
import in.swiggy.android.commonapp.databinding.l0;
import in.swiggy.android.commonapp.databinding.l1;
import in.swiggy.android.commonapp.databinding.l3;
import in.swiggy.android.commonapp.databinding.l4;
import in.swiggy.android.commonapp.databinding.l5;
import in.swiggy.android.commonapp.databinding.l6;
import in.swiggy.android.commonapp.databinding.l7;
import in.swiggy.android.commonapp.databinding.m0;
import in.swiggy.android.commonapp.databinding.m1;
import in.swiggy.android.commonapp.databinding.m2;
import in.swiggy.android.commonapp.databinding.m4;
import in.swiggy.android.commonapp.databinding.m5;
import in.swiggy.android.commonapp.databinding.m6;
import in.swiggy.android.commonapp.databinding.m7;
import in.swiggy.android.commonapp.databinding.n0;
import in.swiggy.android.commonapp.databinding.n1;
import in.swiggy.android.commonapp.databinding.n2;
import in.swiggy.android.commonapp.databinding.n3;
import in.swiggy.android.commonapp.databinding.n4;
import in.swiggy.android.commonapp.databinding.n6;
import in.swiggy.android.commonapp.databinding.n7;
import in.swiggy.android.commonapp.databinding.o0;
import in.swiggy.android.commonapp.databinding.o1;
import in.swiggy.android.commonapp.databinding.o2;
import in.swiggy.android.commonapp.databinding.o3;
import in.swiggy.android.commonapp.databinding.o4;
import in.swiggy.android.commonapp.databinding.o5;
import in.swiggy.android.commonapp.databinding.o6;
import in.swiggy.android.commonapp.databinding.p1;
import in.swiggy.android.commonapp.databinding.p4;
import in.swiggy.android.commonapp.databinding.p6;
import in.swiggy.android.commonapp.databinding.p7;
import in.swiggy.android.commonapp.databinding.q;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.q1;
import in.swiggy.android.commonapp.databinding.q2;
import in.swiggy.android.commonapp.databinding.q3;
import in.swiggy.android.commonapp.databinding.q4;
import in.swiggy.android.commonapp.databinding.q5;
import in.swiggy.android.commonapp.databinding.q6;
import in.swiggy.android.commonapp.databinding.q7;
import in.swiggy.android.commonapp.databinding.r;
import in.swiggy.android.commonapp.databinding.r0;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commonapp.databinding.r2;
import in.swiggy.android.commonapp.databinding.r3;
import in.swiggy.android.commonapp.databinding.r4;
import in.swiggy.android.commonapp.databinding.r5;
import in.swiggy.android.commonapp.databinding.r6;
import in.swiggy.android.commonapp.databinding.r7;
import in.swiggy.android.commonapp.databinding.s;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonapp.databinding.s2;
import in.swiggy.android.commonapp.databinding.s3;
import in.swiggy.android.commonapp.databinding.s4;
import in.swiggy.android.commonapp.databinding.s5;
import in.swiggy.android.commonapp.databinding.s6;
import in.swiggy.android.commonapp.databinding.s7;
import in.swiggy.android.commonapp.databinding.t;
import in.swiggy.android.commonapp.databinding.t0;
import in.swiggy.android.commonapp.databinding.t2;
import in.swiggy.android.commonapp.databinding.t3;
import in.swiggy.android.commonapp.databinding.t4;
import in.swiggy.android.commonapp.databinding.t5;
import in.swiggy.android.commonapp.databinding.t6;
import in.swiggy.android.commonapp.databinding.u;
import in.swiggy.android.commonapp.databinding.u2;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.commonapp.databinding.u4;
import in.swiggy.android.commonapp.databinding.u5;
import in.swiggy.android.commonapp.databinding.u6;
import in.swiggy.android.commonapp.databinding.v;
import in.swiggy.android.commonapp.databinding.v0;
import in.swiggy.android.commonapp.databinding.v1;
import in.swiggy.android.commonapp.databinding.v2;
import in.swiggy.android.commonapp.databinding.v3;
import in.swiggy.android.commonapp.databinding.v4;
import in.swiggy.android.commonapp.databinding.v5;
import in.swiggy.android.commonapp.databinding.v6;
import in.swiggy.android.commonapp.databinding.w0;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commonapp.databinding.w2;
import in.swiggy.android.commonapp.databinding.w3;
import in.swiggy.android.commonapp.databinding.w5;
import in.swiggy.android.commonapp.databinding.w6;
import in.swiggy.android.commonapp.databinding.x0;
import in.swiggy.android.commonapp.databinding.x1;
import in.swiggy.android.commonapp.databinding.x2;
import in.swiggy.android.commonapp.databinding.x3;
import in.swiggy.android.commonapp.databinding.x4;
import in.swiggy.android.commonapp.databinding.x5;
import in.swiggy.android.commonapp.databinding.x6;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.commonapp.databinding.y0;
import in.swiggy.android.commonapp.databinding.y1;
import in.swiggy.android.commonapp.databinding.y2;
import in.swiggy.android.commonapp.databinding.y3;
import in.swiggy.android.commonapp.databinding.y4;
import in.swiggy.android.commonapp.databinding.y6;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commonapp.databinding.z1;
import in.swiggy.android.commonapp.databinding.z2;
import in.swiggy.android.commonapp.databinding.z3;
import in.swiggy.android.commonapp.databinding.z4;
import in.swiggy.android.commonapp.databinding.z5;
import in.swiggy.android.commonapp.databinding.z6;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f31297a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(241);
        f31297a = sparseIntArray;
        sparseIntArray.put(i.active_chat_half_card, 1);
        sparseIntArray.put(i.activity_collection, 2);
        sparseIntArray.put(i.activity_deeplink, 3);
        sparseIntArray.put(i.activity_filters_v3, 4);
        sparseIntArray.put(i.activity_home, 5);
        sparseIntArray.put(i.activity_multichat_conversations, 6);
        sparseIntArray.put(i.activity_scratch_cards, 7);
        sparseIntArray.put(i.activity_search, 8);
        sparseIntArray.put(i.activity_settings, 9);
        sparseIntArray.put(i.activity_settings_update, 10);
        sparseIntArray.put(i.add_new_address_button_layout, 11);
        sparseIntArray.put(i.address_list_item, 12);
        sparseIntArray.put(i.address_search_bar_layout, 13);
        sparseIntArray.put(i.bad_food_order_crouton, 14);
        sparseIntArray.put(i.bad_food_order_crouton_wrapper, 15);
        sparseIntArray.put(i.bottom_bar_popup, 16);
        sparseIntArray.put(i.bottom_bar_shimmer_layout, 17);
        sparseIntArray.put(i.bubble_chat_layout, 18);
        sparseIntArray.put(i.cart_background_animation_layout, 19);
        sparseIntArray.put(i.cart_view_container, 20);
        sparseIntArray.put(i.category_shimmer_instamart, 21);
        sparseIntArray.put(i.category_tab_view, 22);
        sparseIntArray.put(i.collection_activity_toolbar_shimmer_layout, 23);
        sparseIntArray.put(i.collection_lottie_loader_layout, 24);
        sparseIntArray.put(i.collection_masthead, 25);
        sparseIntArray.put(i.collection_masthead_with_image, 26);
        sparseIntArray.put(i.collection_masthead_with_image_and_text, 27);
        sparseIntArray.put(i.collection_secondary_3xm_shimmer_instamart, 28);
        sparseIntArray.put(i.collection_secondary_shimmer_instamart, 29);
        sparseIntArray.put(i.collection_shimmer_dineout_new, 30);
        sparseIntArray.put(i.collection_shimmer_instamart, 31);
        sparseIntArray.put(i.collection_text_loader_layout, 32);
        sparseIntArray.put(i.common_shimmer_dineout, 33);
        sparseIntArray.put(i.controller_root_lottie_stub, 34);
        sparseIntArray.put(i.crouton_update_view_stub_layout_v2, 35);
        sparseIntArray.put(i.dbb_layout, 36);
        sparseIntArray.put(i.dbb_popup_text, 37);
        sparseIntArray.put(i.delivery_rating_layout, 38);
        sparseIntArray.put(i.dineout_scenes_dropdown_filter_shimmer, 39);
        sparseIntArray.put(i.directions_to_reach_bottom_dialog_fragment, 40);
        sparseIntArray.put(i.discovery_collection_container, 41);
        sparseIntArray.put(i.discovery_container_with_appbar, 42);
        sparseIntArray.put(i.discovery_container_with_appbar_v2, 43);
        sparseIntArray.put(i.discovery_container_with_pathway, 44);
        sparseIntArray.put(i.discovery_container_with_pathway_v2, 45);
        sparseIntArray.put(i.discovery_contextual_trigger_view, 46);
        sparseIntArray.put(i.discovery_facet_bar, 47);
        sparseIntArray.put(i.discovery_fixed_rect_facet_bar, 48);
        sparseIntArray.put(i.discovery_fragment, 49);
        sparseIntArray.put(i.discovery_fragment_parent, 50);
        sparseIntArray.put(i.discovery_fragment_with_themedrop, 51);
        sparseIntArray.put(i.discovery_full_screen_overlay, 52);
        sparseIntArray.put(i.discovery_listing_container, 53);
        sparseIntArray.put(i.discovery_search_bar_layout, 54);
        sparseIntArray.put(i.discovery_sort_facets_view, 55);
        sparseIntArray.put(i.discovery_split_page_collection_layout, 56);
        sparseIntArray.put(i.discovery_theme_drop_lottie_view, 57);
        sparseIntArray.put(i.discovery_thin_strip_lottie_view, 58);
        sparseIntArray.put(i.do_payment_success_crouton, 59);
        sparseIntArray.put(i.do_payment_success_crouton_wrapper, 60);
        sparseIntArray.put(i.empty_search_address_layout, 61);
        sparseIntArray.put(i.explore_page_shimmer_layout, 62);
        sparseIntArray.put(i.faq_widget_layout, 63);
        sparseIntArray.put(i.filter_suggestions_container, 64);
        sparseIntArray.put(i.floating_remove_bubble_view, 65);
        sparseIntArray.put(i.floating_remove_bubble_view_v2, 66);
        sparseIntArray.put(i.food_rating_crouton_layout, 67);
        sparseIntArray.put(i.food_rating_crouton_wrapper, 68);
        sparseIntArray.put(i.footer_cta_layout, 69);
        sparseIntArray.put(i.fragment_address_v2, 70);
        sparseIntArray.put(i.fragment_collection, 71);
        sparseIntArray.put(i.fragment_discovery_wrapper, 72);
        sparseIntArray.put(i.fragment_dynamic_widget, 73);
        sparseIntArray.put(i.fragment_floating_video, 74);
        sparseIntArray.put(i.fragment_gps_off_two_step, 75);
        sparseIntArray.put(i.fragment_location_half_card, 76);
        sparseIntArray.put(i.fragment_multi_chat_v2, 77);
        sparseIntArray.put(i.fragment_pager_collection, 78);
        sparseIntArray.put(i.fragment_search, 79);
        sparseIntArray.put(i.fyi_crouton, 80);
        sparseIntArray.put(i.fyi_crouton_layout, 81);
        sparseIntArray.put(i.generic_section_header_layout, 82);
        sparseIntArray.put(i.generic_webview_layout, 83);
        sparseIntArray.put(i.gifting_cart_crouton_layout, 84);
        sparseIntArray.put(i.global_pmm_header_compose_stub, 85);
        sparseIntArray.put(i.grid_booking_hud_crouton_item, 86);
        sparseIntArray.put(i.group_order_crouton, 87);
        sparseIntArray.put(i.group_order_crouton_wrapper, 88);
        sparseIntArray.put(i.header_home_discovery, 89);
        sparseIntArray.put(i.header_location_selection_home_discovery, 90);
        sparseIntArray.put(i.home_banner_loading_shimmer_item, 91);
        sparseIntArray.put(i.home_crouton_stack, 92);
        sparseIntArray.put(i.home_crouton_stack_dark, 93);
        sparseIntArray.put(i.home_crouton_stack_light, 94);
        sparseIntArray.put(i.home_error_dineout_layout, 95);
        sparseIntArray.put(i.home_full_screen_lottie, 96);
        sparseIntArray.put(i.home_header_swiggy_one_entry_point, 97);
        sparseIntArray.put(i.home_loading_shimmer_layout, 98);
        sparseIntArray.put(i.home_restaurant_loading_shimmer_item, 99);
        sparseIntArray.put(i.home_shimmer_discovery, 100);
        sparseIntArray.put(i.home_track_and_feedback_crouton_layout_v2, 101);
        sparseIntArray.put(i.im_item_address_selector, 102);
        sparseIntArray.put(i.ipl_swipe_slider_stub, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        sparseIntArray.put(i.item_address_selector_v2, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        sparseIntArray.put(i.item_address_selector_with_back, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        sparseIntArray.put(i.item_cbcc_card_medium, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(i.item_cbcc_card_small, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(i.item_collection_pager_tabs, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        sparseIntArray.put(i.item_collection_pager_tabs_v2, 109);
        sparseIntArray.put(i.item_dbb_popup_generic_ui, 110);
        sparseIntArray.put(i.item_dbb_popup_image, 111);
        sparseIntArray.put(i.item_dbb_popup_image_bg, 112);
        sparseIntArray.put(i.item_dbb_popup_lottie, 113);
        sparseIntArray.put(i.item_dbb_popup_lottie_bg, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        sparseIntArray.put(i.item_dbb_popup_offer_bundles, 115);
        sparseIntArray.put(i.item_discovery_fragment_appbar_layout, 116);
        sparseIntArray.put(i.item_discovery_fragment_header_layout, 117);
        sparseIntArray.put(i.item_divider_desired_top_bottom_margin_layout, 118);
        sparseIntArray.put(i.item_empty_space, 119);
        sparseIntArray.put(i.item_enter_location_manually, 120);
        sparseIntArray.put(i.item_faq, 121);
        sparseIntArray.put(i.item_filter_content_v2, ModuleDescriptor.MODULE_VERSION);
        sparseIntArray.put(i.item_filter_search_no_result, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        sparseIntArray.put(i.item_filter_tab_layout, 124);
        sparseIntArray.put(i.item_filter_tab_layout_v2, 125);
        sparseIntArray.put(i.item_half_card_tab_layout, 126);
        sparseIntArray.put(i.item_location_address, 127);
        sparseIntArray.put(i.item_location_heading, 128);
        sparseIntArray.put(i.item_location_off, 129);
        sparseIntArray.put(i.item_location_select_and_proceed, 130);
        sparseIntArray.put(i.item_pass_store_shimmer, 131);
        sparseIntArray.put(i.item_potential_saving_swiggy_one_ppp, 132);
        sparseIntArray.put(i.item_row_chat_contents, 133);
        sparseIntArray.put(i.item_row_help_conversation_active, 134);
        sparseIntArray.put(i.item_search_bar_discovery, 135);
        sparseIntArray.put(i.item_search_query_food, 136);
        sparseIntArray.put(i.item_search_query_food_veg_mode_enhancements, 137);
        sparseIntArray.put(i.item_search_query_im, 138);
        sparseIntArray.put(i.item_search_query_ux4, 139);
        sparseIntArray.put(i.item_search_result_flash, 140);
        sparseIntArray.put(i.item_super_plan_validity, 141);
        sparseIntArray.put(i.item_super_savings, 142);
        sparseIntArray.put(i.item_swiggy_toolbar, 143);
        sparseIntArray.put(i.item_toolbar_shimmer, 144);
        sparseIntArray.put(i.item_toolbar_with_title_and_image_support, 145);
        sparseIntArray.put(i.item_vertical_plans_layout, 146);
        sparseIntArray.put(i.layout_address_dialog, 147);
        sparseIntArray.put(i.layout_address_tag, 148);
        sparseIntArray.put(i.layout_delete_voice_recording_confirmation, 149);
        sparseIntArray.put(i.layout_discount_ribbon, 150);
        sparseIntArray.put(i.layout_dynamic_bottom_bar_async_item, 151);
        sparseIntArray.put(i.layout_dynamic_widget_image, 152);
        sparseIntArray.put(i.layout_dynamic_widget_lottie, 153);
        sparseIntArray.put(i.layout_dynamic_widget_video, 154);
        sparseIntArray.put(i.layout_error_hidden_restaurant, 155);
        sparseIntArray.put(i.layout_expiration_alert, 156);
        sparseIntArray.put(i.layout_freebie_im, 157);
        sparseIntArray.put(i.layout_ftue, 158);
        sparseIntArray.put(i.layout_home_page_revamp_static_items, 159);
        sparseIntArray.put(i.layout_instamart_view_cart, 160);
        sparseIntArray.put(i.layout_search_bar_item, 161);
        sparseIntArray.put(i.layout_timer_section, 162);
        sparseIntArray.put(i.layout_voice_directions_to_reach, 163);
        sparseIntArray.put(i.layout_voice_directions_to_reach_error_view, 164);
        sparseIntArray.put(i.lotte_full_screen_loader_view, 165);
        sparseIntArray.put(i.map_search_layout, 166);
        sparseIntArray.put(i.non_scrollable_sticky_header, 167);
        sparseIntArray.put(i.offer_bundles_recycler_view_item, 168);
        sparseIntArray.put(i.ofo_entry_point_btm_dg_fragment, 169);
        sparseIntArray.put(i.onboarding_botd, 170);
        sparseIntArray.put(i.onboarding_hf, 171);
        sparseIntArray.put(i.order_for_others_info_card_layout, 172);
        sparseIntArray.put(i.payment_crouton, 173);
        sparseIntArray.put(i.payment_crouton_wrapper, 174);
        sparseIntArray.put(i.payment_success_crouton, 175);
        sparseIntArray.put(i.periodic_url_home_web_view, 176);
        sparseIntArray.put(i.popup_bottom_bar, 177);
        sparseIntArray.put(i.pre_search_query_item, 178);
        sparseIntArray.put(i.pre_search_query_item_v2, 179);
        sparseIntArray.put(i.pre_search_query_staggered_item_squircle_v2, 180);
        sparseIntArray.put(i.pre_search_query_staggered_item_v2, 181);
        sparseIntArray.put(i.pre_search_query_widget_v2, 182);
        sparseIntArray.put(i.pre_search_query_widget_v2_toing, 183);
        sparseIntArray.put(i.pre_search_recently_searched_staggered_view, 184);
        sparseIntArray.put(i.predicting_query_layout_v2, 185);
        sparseIntArray.put(i.quicks_offerzone_shimmer_layout, 186);
        sparseIntArray.put(i.quicks_shimmer_layout, 187);
        sparseIntArray.put(i.rating_disposition_item, 188);
        sparseIntArray.put(i.rating_half_card_layout, 189);
        sparseIntArray.put(i.rating_header, 190);
        sparseIntArray.put(i.rating_item_layout, 191);
        sparseIntArray.put(i.rating_sample_error_layout, 192);
        sparseIntArray.put(i.rating_sample_half_card_layout, 193);
        sparseIntArray.put(i.rating_screen_layout, 194);
        sparseIntArray.put(i.rating_separator, 195);
        sparseIntArray.put(i.rating_shimmer_layout, 196);
        sparseIntArray.put(i.recent_searches_widget_v2, 197);
        sparseIntArray.put(i.refund_crouton, 198);
        sparseIntArray.put(i.refund_crouton_wrapper, 199);
        sparseIntArray.put(i.restaurant_search_collection_header_v2, 200);
        sparseIntArray.put(i.rx_container_with_element, MlKitException.CODE_SCANNER_CANCELLED);
        sparseIntArray.put(i.save_recipient_details_btm_dg_fragment, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED);
        sparseIntArray.put(i.search_full_screen_anim, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE);
        sparseIntArray.put(i.security_error_layout, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        sparseIntArray.put(i.share_address_info_card_additional_info, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        sparseIntArray.put(i.shimmer_save_recipient_details_btm_dg_fragment, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR);
        sparseIntArray.put(i.snowfall_collection, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        sparseIntArray.put(i.snowfall_container, 208);
        sparseIntArray.put(i.split_card_error_layout, 209);
        sparseIntArray.put(i.split_card_horizontal_tab, 210);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout, 211);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout_compact, 212);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout_compact_no_filters, 213);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout_ep_rb, 214);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout_ep_ymal, 215);
        sparseIntArray.put(i.split_card_item_collection_shimmer_layout_in_recycler_view, 216);
        sparseIntArray.put(i.split_card_layout, 217);
        sparseIntArray.put(i.split_card_layout_ep, 218);
        sparseIntArray.put(i.split_card_nagivation_horizontal_item, 219);
        sparseIntArray.put(i.split_card_nagivation_item, 220);
        sparseIntArray.put(i.split_card_nagivation_item_v2, 221);
        sparseIntArray.put(i.split_card_navigation_trapezium_tab_item, 222);
        sparseIntArray.put(i.split_card_shimmer_layout, 223);
        sparseIntArray.put(i.split_card_shimmer_layout_ep, 224);
        sparseIntArray.put(i.split_card_shimmer_layout_no_filters, 225);
        sparseIntArray.put(i.stacked_widget, 226);
        sparseIntArray.put(i.stacked_widget_dineout_custom_tabs, 227);
        sparseIntArray.put(i.stacked_widget_tabs, 228);
        sparseIntArray.put(i.stacked_widget_tabs_v2, 229);
        sparseIntArray.put(i.stacked_widget_tabs_variants, 230);
        sparseIntArray.put(i.stacked_widget_themed_image_tabs, 231);
        sparseIntArray.put(i.submit_feedback_toast, 232);
        sparseIntArray.put(i.surge_widget, 233);
        sparseIntArray.put(i.swiggy_one_plan_selection_v2_sticky_layout, 234);
        sparseIntArray.put(i.swipe_slider_stub, 235);
        sparseIntArray.put(i.toing_referee_layout, 236);
        sparseIntArray.put(i.transitioning_search_bar_layout, 237);
        sparseIntArray.put(i.v2_activity_address_layout, 238);
        sparseIntArray.put(i.view_deeplink_loader_lottie, 239);
        sparseIntArray.put(i.widget_radial_filters_container, 240);
        sparseIntArray.put(i.wish_list_bookmark_box, 241);
    }

    public static z e(androidx.databinding.g gVar, View view, int i2, Object obj) {
        switch (i2) {
            case 1:
                if ("layout/active_chat_half_card_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.a(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for active_chat_half_card is invalid. Received: "));
                return null;
            case 2:
                if ("layout/activity_collection_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.b(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_collection is invalid. Received: "));
                return null;
            case 3:
                if ("layout/activity_deeplink_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.c(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_deeplink is invalid. Received: "));
                return null;
            case 4:
                if ("layout/activity_filters_v3_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.e(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_filters_v3 is invalid. Received: "));
                return null;
            case 5:
                if ("layout/activity_home_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.f(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_home is invalid. Received: "));
                return null;
            case 6:
                if ("layout/activity_multichat_conversations_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.g(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_multichat_conversations is invalid. Received: "));
                return null;
            case 7:
                if ("layout/activity_scratch_cards_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.h(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_scratch_cards is invalid. Received: "));
                return null;
            case 8:
                if ("layout/activity_search_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.i(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_search is invalid. Received: "));
                return null;
            case 9:
                if ("layout/activity_settings_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.j(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_settings is invalid. Received: "));
                return null;
            case 10:
                if ("layout/activity_settings_update_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.g(gVar, view, 1);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for activity_settings_update is invalid. Received: "));
                return null;
            case 11:
                if ("layout/add_new_address_button_layout_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.l(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for add_new_address_button_layout is invalid. Received: "));
                return null;
            case 12:
                if ("layout/address_list_item_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.m(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for address_list_item is invalid. Received: "));
                return null;
            case 13:
                if ("layout/address_search_bar_layout_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.n(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for address_search_bar_layout is invalid. Received: "));
                return null;
            case 14:
                if ("layout/bad_food_order_crouton_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 3);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for bad_food_order_crouton is invalid. Received: "));
                return null;
            case 15:
                if ("layout/bad_food_order_crouton_wrapper_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.o(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for bad_food_order_crouton_wrapper is invalid. Received: "));
                return null;
            case 16:
                if ("layout/bottom_bar_popup_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.p(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for bottom_bar_popup is invalid. Received: "));
                return null;
            case 17:
                if ("layout/bottom_bar_shimmer_layout_0".equals(obj)) {
                    return new q(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for bottom_bar_shimmer_layout is invalid. Received: "));
                return null;
            case 18:
                if ("layout/bubble_chat_layout_0".equals(obj)) {
                    return new r(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for bubble_chat_layout is invalid. Received: "));
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if ("layout/cart_background_animation_layout_0".equals(obj)) {
                    return new s(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for cart_background_animation_layout is invalid. Received: "));
                return null;
            case 20:
                if ("layout/cart_view_container_0".equals(obj)) {
                    return new t(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for cart_view_container is invalid. Received: "));
                return null;
            case 21:
                if ("layout/category_shimmer_instamart_0".equals(obj)) {
                    return new u(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for category_shimmer_instamart is invalid. Received: "));
                return null;
            case 22:
                if ("layout/category_tab_view_0".equals(obj)) {
                    return new v(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for category_tab_view is invalid. Received: "));
                return null;
            case 23:
                if ("layout/collection_activity_toolbar_shimmer_layout_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.w(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_activity_toolbar_shimmer_layout is invalid. Received: "));
                return null;
            case 24:
                if ("layout/collection_lottie_loader_layout_0".equals(obj)) {
                    return new y(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_lottie_loader_layout is invalid. Received: "));
                return null;
            case 25:
                if ("layout/collection_masthead_0".equals(obj)) {
                    return new in.swiggy.android.commonapp.databinding.z(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_masthead is invalid. Received: "));
                return null;
            case 26:
                if ("layout/collection_masthead_with_image_0".equals(obj)) {
                    return new b0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_masthead_with_image is invalid. Received: "));
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if ("layout/collection_masthead_with_image_and_text_0".equals(obj)) {
                    return new a0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_masthead_with_image_and_text is invalid. Received: "));
                return null;
            case 28:
                if ("layout/collection_secondary_3xm_shimmer_instamart_0".equals(obj)) {
                    return new c0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_secondary_3xm_shimmer_instamart is invalid. Received: "));
                return null;
            case 29:
                if ("layout/collection_secondary_shimmer_instamart_0".equals(obj)) {
                    return new d0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_secondary_shimmer_instamart is invalid. Received: "));
                return null;
            case 30:
                if ("layout/collection_shimmer_dineout_new_0".equals(obj)) {
                    return new e0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_shimmer_dineout_new is invalid. Received: "));
                return null;
            case 31:
                if ("layout/collection_shimmer_instamart_0".equals(obj)) {
                    return new f0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_shimmer_instamart is invalid. Received: "));
                return null;
            case 32:
                if ("layout/collection_text_loader_layout_0".equals(obj)) {
                    return new g0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for collection_text_loader_layout is invalid. Received: "));
                return null;
            case 33:
                if ("layout/common_shimmer_dineout_0".equals(obj)) {
                    return new h0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for common_shimmer_dineout is invalid. Received: "));
                return null;
            case 34:
                if ("layout/controller_root_lottie_stub_0".equals(obj)) {
                    return new i0(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for controller_root_lottie_stub is invalid. Received: "));
                return null;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if ("layout/crouton_update_view_stub_layout_v2_0".equals(obj)) {
                    return new k0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for crouton_update_view_stub_layout_v2 is invalid. Received: "));
                return null;
            case 36:
                if ("layout/dbb_layout_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 1);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for dbb_layout is invalid. Received: "));
                return null;
            case 37:
                if ("layout/dbb_popup_text_0".equals(obj)) {
                    return new l0(gVar, new View[]{view});
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for dbb_popup_text is invalid. Received: "));
                return null;
            case 38:
                if ("layout/delivery_rating_layout_0".equals(obj)) {
                    return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 1);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for delivery_rating_layout is invalid. Received: "));
                return null;
            case 39:
                if ("layout/dineout_scenes_dropdown_filter_shimmer_0".equals(obj)) {
                    return new m0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for dineout_scenes_dropdown_filter_shimmer is invalid. Received: "));
                return null;
            case 40:
                if ("layout/directions_to_reach_bottom_dialog_fragment_0".equals(obj)) {
                    return new n0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for directions_to_reach_bottom_dialog_fragment is invalid. Received: "));
                return null;
            case RequestError.NO_DEV_KEY /* 41 */:
                if ("layout/discovery_collection_container_0".equals(obj)) {
                    return new o0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_collection_container is invalid. Received: "));
                return null;
            case 42:
                if ("layout/discovery_container_with_appbar_0".equals(obj)) {
                    return new q0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_container_with_appbar is invalid. Received: "));
                return null;
            case 43:
                if ("layout/discovery_container_with_appbar_v2_0".equals(obj)) {
                    return new r0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_container_with_appbar_v2 is invalid. Received: "));
                return null;
            case 44:
                if ("layout/discovery_container_with_pathway_0".equals(obj)) {
                    return new t0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_container_with_pathway is invalid. Received: "));
                return null;
            case 45:
                if ("layout/discovery_container_with_pathway_v2_0".equals(obj)) {
                    return new v0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_container_with_pathway_v2 is invalid. Received: "));
                return null;
            case 46:
                if ("layout/discovery_contextual_trigger_view_0".equals(obj)) {
                    return new w0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_contextual_trigger_view is invalid. Received: "));
                return null;
            case 47:
                if ("layout/discovery_facet_bar_0".equals(obj)) {
                    return new x0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_facet_bar is invalid. Received: "));
                return null;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                if ("layout/discovery_fixed_rect_facet_bar_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 4);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_fixed_rect_facet_bar is invalid. Received: "));
                return null;
            case 49:
                if ("layout/discovery_fragment_0".equals(obj)) {
                    return new y0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_fragment is invalid. Received: "));
                return null;
            case 50:
                if ("layout/discovery_fragment_parent_0".equals(obj)) {
                    return new z0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_fragment_parent is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static z f(androidx.databinding.g gVar, View view, int i2, Object obj) {
        switch (i2) {
            case 51:
                if ("layout/discovery_fragment_with_themedrop_0".equals(obj)) {
                    return new a1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_fragment_with_themedrop is invalid. Received: "));
                return null;
            case 52:
                if ("layout/discovery_full_screen_overlay_0".equals(obj)) {
                    return new b1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_full_screen_overlay is invalid. Received: "));
                return null;
            case 53:
                if ("layout/discovery_listing_container_0".equals(obj)) {
                    return new c1(gVar, new View[]{view});
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_listing_container is invalid. Received: "));
                return null;
            case 54:
                if ("layout/discovery_search_bar_layout_0".equals(obj)) {
                    return new d1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_search_bar_layout is invalid. Received: "));
                return null;
            case 55:
                if ("layout/discovery_sort_facets_view_0".equals(obj)) {
                    return new e1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_sort_facets_view is invalid. Received: "));
                return null;
            case 56:
                if ("layout/discovery_split_page_collection_layout_0".equals(obj)) {
                    return new f1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_split_page_collection_layout is invalid. Received: "));
                return null;
            case 57:
                if ("layout/discovery_theme_drop_lottie_view_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 2);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_theme_drop_lottie_view is invalid. Received: "));
                return null;
            case 58:
                if ("layout/discovery_thin_strip_lottie_view_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 5);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for discovery_thin_strip_lottie_view is invalid. Received: "));
                return null;
            case 59:
                if ("layout/do_payment_success_crouton_0".equals(obj)) {
                    return new g1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for do_payment_success_crouton is invalid. Received: "));
                return null;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                if ("layout/do_payment_success_crouton_wrapper_0".equals(obj)) {
                    return new h1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for do_payment_success_crouton_wrapper is invalid. Received: "));
                return null;
            case 61:
                if ("layout/empty_search_address_layout_0".equals(obj)) {
                    return new i1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for empty_search_address_layout is invalid. Received: "));
                return null;
            case 62:
                if ("layout/explore_page_shimmer_layout_0".equals(obj)) {
                    return new j1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for explore_page_shimmer_layout is invalid. Received: "));
                return null;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                if ("layout/faq_widget_layout_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 6);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for faq_widget_layout is invalid. Received: "));
                return null;
            case 64:
                if ("layout/filter_suggestions_container_0".equals(obj)) {
                    return new k1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for filter_suggestions_container is invalid. Received: "));
                return null;
            case 65:
                if ("layout/floating_remove_bubble_view_0".equals(obj)) {
                    return new l1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for floating_remove_bubble_view is invalid. Received: "));
                return null;
            case 66:
                if ("layout/floating_remove_bubble_view_v2_0".equals(obj)) {
                    return new m1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for floating_remove_bubble_view_v2 is invalid. Received: "));
                return null;
            case 67:
                if ("layout/food_rating_crouton_layout_0".equals(obj)) {
                    return new n1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for food_rating_crouton_layout is invalid. Received: "));
                return null;
            case 68:
                if ("layout/food_rating_crouton_wrapper_0".equals(obj)) {
                    return new o1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for food_rating_crouton_wrapper is invalid. Received: "));
                return null;
            case 69:
                if ("layout/footer_cta_layout_0".equals(obj)) {
                    return new p1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for footer_cta_layout is invalid. Received: "));
                return null;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                if ("layout/fragment_address_v2_0".equals(obj)) {
                    return new q1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_address_v2 is invalid. Received: "));
                return null;
            case 71:
                if ("layout/fragment_collection_0".equals(obj)) {
                    return new r1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_collection is invalid. Received: "));
                return null;
            case 72:
                if ("layout/fragment_discovery_wrapper_0".equals(obj)) {
                    return new s1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_discovery_wrapper is invalid. Received: "));
                return null;
            case 73:
                if ("layout/fragment_dynamic_widget_0".equals(obj)) {
                    return new v1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_dynamic_widget is invalid. Received: "));
                return null;
            case 74:
                if ("layout/fragment_floating_video_0".equals(obj)) {
                    return new w1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_floating_video is invalid. Received: "));
                return null;
            case 75:
                if ("layout/fragment_gps_off_two_step_0".equals(obj)) {
                    return new x1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_gps_off_two_step is invalid. Received: "));
                return null;
            case 76:
                if ("layout/fragment_location_half_card_0".equals(obj)) {
                    return new y1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_location_half_card is invalid. Received: "));
                return null;
            case 77:
                if ("layout/fragment_multi_chat_v2_0".equals(obj)) {
                    return new z1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_multi_chat_v2 is invalid. Received: "));
                return null;
            case 78:
                if ("layout/fragment_pager_collection_0".equals(obj)) {
                    return new a2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_pager_collection is invalid. Received: "));
                return null;
            case 79:
                if ("layout/fragment_search_0".equals(obj)) {
                    return new c2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fragment_search is invalid. Received: "));
                return null;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                if ("layout/fyi_crouton_0".equals(obj)) {
                    return new e2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fyi_crouton is invalid. Received: "));
                return null;
            case 81:
                if ("layout/fyi_crouton_layout_0".equals(obj)) {
                    return new f2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for fyi_crouton_layout is invalid. Received: "));
                return null;
            case 82:
                if ("layout/generic_section_header_layout_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 3);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for generic_section_header_layout is invalid. Received: "));
                return null;
            case 83:
                if ("layout/generic_webview_layout_0".equals(obj)) {
                    return new g2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for generic_webview_layout is invalid. Received: "));
                return null;
            case 84:
                if ("layout/gifting_cart_crouton_layout_0".equals(obj)) {
                    return new h2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for gifting_cart_crouton_layout is invalid. Received: "));
                return null;
            case 85:
                if ("layout/global_pmm_header_compose_stub_0".equals(obj)) {
                    return new i2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for global_pmm_header_compose_stub is invalid. Received: "));
                return null;
            case 86:
                if ("layout/grid_booking_hud_crouton_item_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 4);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for grid_booking_hud_crouton_item is invalid. Received: "));
                return null;
            case 87:
                if ("layout/group_order_crouton_0".equals(obj)) {
                    return new j2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for group_order_crouton is invalid. Received: "));
                return null;
            case 88:
                if ("layout/group_order_crouton_wrapper_0".equals(obj)) {
                    return new k2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for group_order_crouton_wrapper is invalid. Received: "));
                return null;
            case 89:
                if ("layout/header_home_discovery_0".equals(obj)) {
                    return new m2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for header_home_discovery is invalid. Received: "));
                return null;
            case 90:
                if ("layout/header_location_selection_home_discovery_0".equals(obj)) {
                    return new n2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for header_location_selection_home_discovery is invalid. Received: "));
                return null;
            case 91:
                if ("layout/home_banner_loading_shimmer_item_0".equals(obj)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 5);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_banner_loading_shimmer_item is invalid. Received: "));
                return null;
            case 92:
                if ("layout/home_crouton_stack_0".equals(obj)) {
                    return new o2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_crouton_stack is invalid. Received: "));
                return null;
            case 93:
                if ("layout/home_crouton_stack_dark_0".equals(obj)) {
                    return new q2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_crouton_stack_dark is invalid. Received: "));
                return null;
            case 94:
                if ("layout/home_crouton_stack_light_0".equals(obj)) {
                    return new r2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_crouton_stack_light is invalid. Received: "));
                return null;
            case 95:
                if ("layout/home_error_dineout_layout_0".equals(obj)) {
                    return new s2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_error_dineout_layout is invalid. Received: "));
                return null;
            case 96:
                if ("layout/home_full_screen_lottie_0".equals(obj)) {
                    return new t2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_full_screen_lottie is invalid. Received: "));
                return null;
            case 97:
                if ("layout/home_header_swiggy_one_entry_point_0".equals(obj)) {
                    return new u2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_header_swiggy_one_entry_point is invalid. Received: "));
                return null;
            case 98:
                if ("layout/home_loading_shimmer_layout_0".equals(obj)) {
                    return new v2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_loading_shimmer_layout is invalid. Received: "));
                return null;
            case 99:
                if ("layout/home_restaurant_loading_shimmer_item_0".equals(obj)) {
                    return new w2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_restaurant_loading_shimmer_item is invalid. Received: "));
                return null;
            case 100:
                if ("layout/home_shimmer_discovery_0".equals(obj)) {
                    return new x2(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(obj, "The tag for home_shimmer_discovery is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(96);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.accounts.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.addresskit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.bottombar.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.contextualtriggerkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.couponlessoffers.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dash.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dish.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.logincommon.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menu.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.networkutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.notificationkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.orderdetails.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.overlays.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.partialcart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pnrscan.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.print.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.ratingpage_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchlanding.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchpagecommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_revamped.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.systemcheck.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.track.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.rxcards.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.stackedDiscovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.primaryfilters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetviewmodels.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.giftstore_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f31297a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    return e(gVar, view, i3, tag);
                }
                if (i4 == 1) {
                    return f(gVar, view, i3, tag);
                }
                if (i4 == 2) {
                    switch (i3) {
                        case 101:
                            if ("layout/home_track_and_feedback_crouton_layout_v2_0".equals(tag)) {
                                return new y2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for home_track_and_feedback_crouton_layout_v2 is invalid. Received: "));
                            return null;
                        case 102:
                            if ("layout/im_item_address_selector_0".equals(tag)) {
                                return new z2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for im_item_address_selector is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                            if ("layout/ipl_swipe_slider_stub_0".equals(tag)) {
                                return new a3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for ipl_swipe_slider_stub is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                            if ("layout/item_address_selector_v2_0".equals(tag)) {
                                return new b3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_address_selector_v2 is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                            if ("layout/item_address_selector_with_back_0".equals(tag)) {
                                return new c3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_address_selector_with_back is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                            if ("layout/item_cbcc_card_medium_0".equals(tag)) {
                                return new e3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_cbcc_card_medium is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                            if ("layout/item_cbcc_card_small_0".equals(tag)) {
                                return new g3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_cbcc_card_small is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                            if ("layout/item_collection_pager_tabs_0".equals(tag)) {
                                return new h3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_collection_pager_tabs is invalid. Received: "));
                            return null;
                        case 109:
                            if ("layout/item_collection_pager_tabs_v2_0".equals(tag)) {
                                return new i3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_collection_pager_tabs_v2 is invalid. Received: "));
                            return null;
                        case 110:
                            if ("layout/item_dbb_popup_generic_ui_0".equals(tag)) {
                                return new k3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_generic_ui is invalid. Received: "));
                            return null;
                        case 111:
                            if ("layout/item_dbb_popup_image_0".equals(tag)) {
                                return new n3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_image is invalid. Received: "));
                            return null;
                        case 112:
                            if ("layout/item_dbb_popup_image_bg_0".equals(tag)) {
                                return new l3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_image_bg is invalid. Received: "));
                            return null;
                        case 113:
                            if ("layout/item_dbb_popup_lottie_0".equals(tag)) {
                                return new q3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_lottie is invalid. Received: "));
                            return null;
                        case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                            if ("layout/item_dbb_popup_lottie_bg_0".equals(tag)) {
                                return new o3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_lottie_bg is invalid. Received: "));
                            return null;
                        case 115:
                            if ("layout/item_dbb_popup_offer_bundles_0".equals(tag)) {
                                return new r3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dbb_popup_offer_bundles is invalid. Received: "));
                            return null;
                        case 116:
                            if ("layout/item_discovery_fragment_appbar_layout_0".equals(tag)) {
                                return new s3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_discovery_fragment_appbar_layout is invalid. Received: "));
                            return null;
                        case 117:
                            if ("layout/item_discovery_fragment_header_layout_0".equals(tag)) {
                                return new t3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_discovery_fragment_header_layout is invalid. Received: "));
                            return null;
                        case 118:
                            if ("layout/item_divider_desired_top_bottom_margin_layout_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_divider_desired_top_bottom_margin_layout is invalid. Received: "));
                            return null;
                        case 119:
                            if ("layout/item_empty_space_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 7);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_empty_space is invalid. Received: "));
                            return null;
                        case 120:
                            if ("layout/item_enter_location_manually_0".equals(tag)) {
                                return new u3(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_enter_location_manually is invalid. Received: "));
                            return null;
                        case 121:
                            if ("layout/item_faq_0".equals(tag)) {
                                return new v3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_faq is invalid. Received: "));
                            return null;
                        case ModuleDescriptor.MODULE_VERSION /* 122 */:
                            if ("layout/item_filter_content_v2_0".equals(tag)) {
                                return new w3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_content_v2 is invalid. Received: "));
                            return null;
                        case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                            if ("layout/item_filter_search_no_result_0".equals(tag)) {
                                return new u3(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_search_no_result is invalid. Received: "));
                            return null;
                        case 124:
                            if ("layout/item_filter_tab_layout_0".equals(tag)) {
                                return new x3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_tab_layout is invalid. Received: "));
                            return null;
                        case 125:
                            if ("layout/item_filter_tab_layout_v2_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_tab_layout_v2 is invalid. Received: "));
                            return null;
                        case 126:
                            if ("layout/item_half_card_tab_layout_0".equals(tag)) {
                                return new y3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_half_card_tab_layout is invalid. Received: "));
                            return null;
                        case 127:
                            if ("layout/item_location_address_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_location_address is invalid. Received: "));
                            return null;
                        case 128:
                            if ("layout/item_location_heading_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 7);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_location_heading is invalid. Received: "));
                            return null;
                        case 129:
                            if ("layout/item_location_off_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_location_off is invalid. Received: "));
                            return null;
                        case 130:
                            if ("layout/item_location_select_and_proceed_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_location_select_and_proceed is invalid. Received: "));
                            return null;
                        case 131:
                            if ("layout/item_pass_store_shimmer_0".equals(tag)) {
                                return new z3(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_pass_store_shimmer is invalid. Received: "));
                            return null;
                        case 132:
                            if ("layout/item_potential_saving_swiggy_one_ppp_0".equals(tag)) {
                                return new a4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_potential_saving_swiggy_one_ppp is invalid. Received: "));
                            return null;
                        case 133:
                            if ("layout/item_row_chat_contents_0".equals(tag)) {
                                return new b4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_row_chat_contents is invalid. Received: "));
                            return null;
                        case 134:
                            if ("layout/item_row_help_conversation_active_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_row_help_conversation_active is invalid. Received: "));
                            return null;
                        case 135:
                            if ("layout/item_search_bar_discovery_0".equals(tag)) {
                                return new c4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_bar_discovery is invalid. Received: "));
                            return null;
                        case 136:
                            if ("layout/item_search_query_food_0".equals(tag)) {
                                return new e4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_query_food is invalid. Received: "));
                            return null;
                        case 137:
                            if ("layout/item_search_query_food_veg_mode_enhancements_0".equals(tag)) {
                                return new f4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_query_food_veg_mode_enhancements is invalid. Received: "));
                            return null;
                        case 138:
                            if ("layout/item_search_query_im_0".equals(tag)) {
                                return new g4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_query_im is invalid. Received: "));
                            return null;
                        case 139:
                            if ("layout/item_search_query_ux4_0".equals(tag)) {
                                return new h4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_query_ux4 is invalid. Received: "));
                            return null;
                        case 140:
                            if ("layout/item_search_result_flash_0".equals(tag)) {
                                return new i4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_result_flash is invalid. Received: "));
                            return null;
                        case 141:
                            if ("layout/item_super_plan_validity_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_super_plan_validity is invalid. Received: "));
                            return null;
                        case 142:
                            if ("layout/item_super_savings_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_super_savings is invalid. Received: "));
                            return null;
                        case 143:
                            if ("layout/item_swiggy_toolbar_0".equals(tag)) {
                                return new j4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_swiggy_toolbar is invalid. Received: "));
                            return null;
                        case 144:
                            if ("layout/item_toolbar_shimmer_0".equals(tag)) {
                                return new k4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_toolbar_shimmer is invalid. Received: "));
                            return null;
                        case 145:
                            if ("layout/item_toolbar_with_title_and_image_support_0".equals(tag)) {
                                return new l4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_toolbar_with_title_and_image_support is invalid. Received: "));
                            return null;
                        case 146:
                            if ("layout/item_vertical_plans_layout_0".equals(tag)) {
                                return new m4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_vertical_plans_layout is invalid. Received: "));
                            return null;
                        case 147:
                            if ("layout/layout_address_dialog_0".equals(tag)) {
                                return new n4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_address_dialog is invalid. Received: "));
                            return null;
                        case 148:
                            if ("layout/layout_address_tag_0".equals(tag)) {
                                return new o4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_address_tag is invalid. Received: "));
                            return null;
                        case 149:
                            if ("layout/layout_delete_voice_recording_confirmation_0".equals(tag)) {
                                return new p4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_delete_voice_recording_confirmation is invalid. Received: "));
                            return null;
                        case 150:
                            if ("layout/layout_discount_ribbon_0".equals(tag)) {
                                return new q4(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_discount_ribbon is invalid. Received: "));
                            return null;
                        default:
                            return null;
                    }
                }
                if (i4 == 3) {
                    switch (i3) {
                        case 151:
                            if ("layout/layout_dynamic_bottom_bar_async_item_0".equals(tag)) {
                                return new r4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dynamic_bottom_bar_async_item is invalid. Received: "));
                            return null;
                        case 152:
                            if ("layout/layout_dynamic_widget_image_0".equals(tag)) {
                                return new s4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dynamic_widget_image is invalid. Received: "));
                            return null;
                        case 153:
                            if ("layout/layout_dynamic_widget_lottie_0".equals(tag)) {
                                return new t4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dynamic_widget_lottie is invalid. Received: "));
                            return null;
                        case 154:
                            if ("layout/layout_dynamic_widget_video_0".equals(tag)) {
                                return new u4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dynamic_widget_video is invalid. Received: "));
                            return null;
                        case 155:
                            if ("layout/layout_error_hidden_restaurant_0".equals(tag)) {
                                return new v4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_error_hidden_restaurant is invalid. Received: "));
                            return null;
                        case 156:
                            if ("layout/layout_expiration_alert_0".equals(tag)) {
                                return new x4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_expiration_alert is invalid. Received: "));
                            return null;
                        case 157:
                            if ("layout/layout_freebie_im_0".equals(tag)) {
                                return new y4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_freebie_im is invalid. Received: "));
                            return null;
                        case 158:
                            if ("layout/layout_ftue_0".equals(tag)) {
                                return new z4(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_ftue is invalid. Received: "));
                            return null;
                        case 159:
                            if ("layout/layout_home_page_revamp_static_items_0".equals(tag)) {
                                return new a5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_home_page_revamp_static_items is invalid. Received: "));
                            return null;
                        case 160:
                            if ("layout/layout_instamart_view_cart_0".equals(tag)) {
                                return new c5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_instamart_view_cart is invalid. Received: "));
                            return null;
                        case 161:
                            if ("layout/layout_search_bar_item_0".equals(tag)) {
                                return new d5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_search_bar_item is invalid. Received: "));
                            return null;
                        case 162:
                            if ("layout/layout_timer_section_0".equals(tag)) {
                                return new e5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timer_section is invalid. Received: "));
                            return null;
                        case 163:
                            if ("layout/layout_voice_directions_to_reach_0".equals(tag)) {
                                return new g5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_voice_directions_to_reach is invalid. Received: "));
                            return null;
                        case 164:
                            if ("layout/layout_voice_directions_to_reach_error_view_0".equals(tag)) {
                                return new h5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_voice_directions_to_reach_error_view is invalid. Received: "));
                            return null;
                        case 165:
                            if ("layout/lotte_full_screen_loader_view_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for lotte_full_screen_loader_view is invalid. Received: "));
                            return null;
                        case 166:
                            if ("layout/map_search_layout_0".equals(tag)) {
                                return new j5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for map_search_layout is invalid. Received: "));
                            return null;
                        case 167:
                            if ("layout/non_scrollable_sticky_header_0".equals(tag)) {
                                return new l5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for non_scrollable_sticky_header is invalid. Received: "));
                            return null;
                        case 168:
                            if ("layout/offer_bundles_recycler_view_item_0".equals(tag)) {
                                return new u3(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for offer_bundles_recycler_view_item is invalid. Received: "));
                            return null;
                        case 169:
                            if ("layout/ofo_entry_point_btm_dg_fragment_0".equals(tag)) {
                                return new m5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for ofo_entry_point_btm_dg_fragment is invalid. Received: "));
                            return null;
                        case 170:
                            if ("layout/onboarding_botd_0".equals(tag)) {
                                return new o5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for onboarding_botd is invalid. Received: "));
                            return null;
                        case 171:
                            if ("layout/onboarding_hf_0".equals(tag)) {
                                return new q5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for onboarding_hf is invalid. Received: "));
                            return null;
                        case 172:
                            if ("layout/order_for_others_info_card_layout_0".equals(tag)) {
                                return new r5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for order_for_others_info_card_layout is invalid. Received: "));
                            return null;
                        case 173:
                            if ("layout/payment_crouton_0".equals(tag)) {
                                return new s5(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for payment_crouton is invalid. Received: "));
                            return null;
                        case 174:
                            if ("layout/payment_crouton_wrapper_0".equals(tag)) {
                                return new t5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for payment_crouton_wrapper is invalid. Received: "));
                            return null;
                        case 175:
                            if ("layout/payment_success_crouton_0".equals(tag)) {
                                return new u5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for payment_success_crouton is invalid. Received: "));
                            return null;
                        case 176:
                            if ("layout/periodic_url_home_web_view_0".equals(tag)) {
                                return new v5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for periodic_url_home_web_view is invalid. Received: "));
                            return null;
                        case 177:
                            if ("layout/popup_bottom_bar_0".equals(tag)) {
                                return new w5(gVar, new View[]{view});
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for popup_bottom_bar is invalid. Received: "));
                            return null;
                        case 178:
                            if ("layout/pre_search_query_item_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 5);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_item is invalid. Received: "));
                            return null;
                        case 179:
                            if ("layout/pre_search_query_item_v2_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_item_v2 is invalid. Received: "));
                            return null;
                        case 180:
                            if ("layout/pre_search_query_staggered_item_squircle_v2_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_staggered_item_squircle_v2 is invalid. Received: "));
                            return null;
                        case 181:
                            if ("layout/pre_search_query_staggered_item_v2_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 7);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_staggered_item_v2 is invalid. Received: "));
                            return null;
                        case 182:
                            if ("layout/pre_search_query_widget_v2_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_widget_v2 is invalid. Received: "));
                            return null;
                        case 183:
                            if ("layout/pre_search_query_widget_v2_toing_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_query_widget_v2_toing is invalid. Received: "));
                            return null;
                        case 184:
                            if ("layout/pre_search_recently_searched_staggered_view_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pre_search_recently_searched_staggered_view is invalid. Received: "));
                            return null;
                        case 185:
                            if ("layout/predicting_query_layout_v2_0".equals(tag)) {
                                return new x5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for predicting_query_layout_v2 is invalid. Received: "));
                            return null;
                        case 186:
                            if ("layout/quicks_offerzone_shimmer_layout_0".equals(tag)) {
                                return new z5(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for quicks_offerzone_shimmer_layout is invalid. Received: "));
                            return null;
                        case 187:
                            if ("layout/quicks_shimmer_layout_0".equals(tag)) {
                                return new a6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for quicks_shimmer_layout is invalid. Received: "));
                            return null;
                        case 188:
                            if ("layout/rating_disposition_item_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_disposition_item is invalid. Received: "));
                            return null;
                        case 189:
                            if ("layout/rating_half_card_layout_0".equals(tag)) {
                                return new b6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_half_card_layout is invalid. Received: "));
                            return null;
                        case 190:
                            if ("layout/rating_header_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_header is invalid. Received: "));
                            return null;
                        case 191:
                            if ("layout/rating_item_layout_0".equals(tag)) {
                                return new d6(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_item_layout is invalid. Received: "));
                            return null;
                        case 192:
                            if ("layout/rating_sample_error_layout_0".equals(tag)) {
                                return new f6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_sample_error_layout is invalid. Received: "));
                            return null;
                        case 193:
                            if ("layout/rating_sample_half_card_layout_0".equals(tag)) {
                                return new g6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_sample_half_card_layout is invalid. Received: "));
                            return null;
                        case 194:
                            if ("layout/rating_screen_layout_0".equals(tag)) {
                                return new h6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_screen_layout is invalid. Received: "));
                            return null;
                        case 195:
                            if ("layout/rating_separator_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_separator is invalid. Received: "));
                            return null;
                        case 196:
                            if ("layout/rating_shimmer_layout_0".equals(tag)) {
                                return new i6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rating_shimmer_layout is invalid. Received: "));
                            return null;
                        case 197:
                            if ("layout/recent_searches_widget_v2_0".equals(tag)) {
                                return new j6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for recent_searches_widget_v2 is invalid. Received: "));
                            return null;
                        case 198:
                            if ("layout/refund_crouton_0".equals(tag)) {
                                return new s5(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for refund_crouton is invalid. Received: "));
                            return null;
                        case 199:
                            if ("layout/refund_crouton_wrapper_0".equals(tag)) {
                                return new k6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for refund_crouton_wrapper is invalid. Received: "));
                            return null;
                        case 200:
                            if ("layout/restaurant_search_collection_header_v2_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for restaurant_search_collection_header_v2 is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 4) {
                    switch (i3) {
                        case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                            if ("layout/rx_container_with_element_0".equals(tag)) {
                                return new l6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rx_container_with_element is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                            if ("layout/save_recipient_details_btm_dg_fragment_0".equals(tag)) {
                                return new m6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for save_recipient_details_btm_dg_fragment is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
                            if ("layout/search_full_screen_anim_0".equals(tag)) {
                                return new n6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for search_full_screen_anim is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                            if ("layout/security_error_layout_0".equals(tag)) {
                                return new o6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for security_error_layout is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                            if ("layout/share_address_info_card_additional_info_0".equals(tag)) {
                                return new p6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for share_address_info_card_additional_info is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
                            if ("layout/shimmer_save_recipient_details_btm_dg_fragment_0".equals(tag)) {
                                return new q6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_save_recipient_details_btm_dg_fragment is invalid. Received: "));
                            return null;
                        case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                            if ("layout/snowfall_collection_0".equals(tag)) {
                                return new r6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for snowfall_collection is invalid. Received: "));
                            return null;
                        case 208:
                            if ("layout/snowfall_container_0".equals(tag)) {
                                return new s6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for snowfall_container is invalid. Received: "));
                            return null;
                        case 209:
                            if ("layout/split_card_error_layout_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_error_layout is invalid. Received: "));
                            return null;
                        case 210:
                            if ("layout/split_card_horizontal_tab_0".equals(tag)) {
                                return new t6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_horizontal_tab is invalid. Received: "));
                            return null;
                        case 211:
                            if ("layout/split_card_item_collection_shimmer_layout_0".equals(tag)) {
                                return new u6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout is invalid. Received: "));
                            return null;
                        case 212:
                            if ("layout/split_card_item_collection_shimmer_layout_compact_0".equals(tag)) {
                                return new v6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout_compact is invalid. Received: "));
                            return null;
                        case 213:
                            if ("layout/split_card_item_collection_shimmer_layout_compact_no_filters_0".equals(tag)) {
                                return new w6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout_compact_no_filters is invalid. Received: "));
                            return null;
                        case 214:
                            if ("layout/split_card_item_collection_shimmer_layout_ep_rb_0".equals(tag)) {
                                return new x6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout_ep_rb is invalid. Received: "));
                            return null;
                        case 215:
                            if ("layout/split_card_item_collection_shimmer_layout_ep_ymal_0".equals(tag)) {
                                return new y6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout_ep_ymal is invalid. Received: "));
                            return null;
                        case 216:
                            if ("layout/split_card_item_collection_shimmer_layout_in_recycler_view_0".equals(tag)) {
                                return new z6(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_item_collection_shimmer_layout_in_recycler_view is invalid. Received: "));
                            return null;
                        case 217:
                            if ("layout/split_card_layout_0".equals(tag)) {
                                return new a7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_layout is invalid. Received: "));
                            return null;
                        case 218:
                            if ("layout/split_card_layout_ep_0".equals(tag)) {
                                return new c7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_layout_ep is invalid. Received: "));
                            return null;
                        case 219:
                            if ("layout/split_card_nagivation_horizontal_item_0".equals(tag)) {
                                return new d7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_nagivation_horizontal_item is invalid. Received: "));
                            return null;
                        case 220:
                            if ("layout/split_card_nagivation_item_0".equals(tag)) {
                                return new e7(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_nagivation_item is invalid. Received: "));
                            return null;
                        case 221:
                            if ("layout/split_card_nagivation_item_v2_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 5);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_nagivation_item_v2 is invalid. Received: "));
                            return null;
                        case 222:
                            if ("layout/split_card_navigation_trapezium_tab_item_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_navigation_trapezium_tab_item is invalid. Received: "));
                            return null;
                        case 223:
                            if ("layout/split_card_shimmer_layout_0".equals(tag)) {
                                return new f7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_shimmer_layout is invalid. Received: "));
                            return null;
                        case 224:
                            if ("layout/split_card_shimmer_layout_ep_0".equals(tag)) {
                                return new g7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_shimmer_layout_ep is invalid. Received: "));
                            return null;
                        case 225:
                            if ("layout/split_card_shimmer_layout_no_filters_0".equals(tag)) {
                                return new h7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for split_card_shimmer_layout_no_filters is invalid. Received: "));
                            return null;
                        case 226:
                            if ("layout/stacked_widget_0".equals(tag)) {
                                return new i7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget is invalid. Received: "));
                            return null;
                        case 227:
                            if ("layout/stacked_widget_dineout_custom_tabs_0".equals(tag)) {
                                return new j7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_dineout_custom_tabs is invalid. Received: "));
                            return null;
                        case 228:
                            if ("layout/stacked_widget_tabs_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_tabs is invalid. Received: "));
                            return null;
                        case 229:
                            if ("layout/stacked_widget_tabs_v2_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_tabs_v2 is invalid. Received: "));
                            return null;
                        case 230:
                            if ("layout/stacked_widget_tabs_variants_0".equals(tag)) {
                                return new k7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_tabs_variants is invalid. Received: "));
                            return null;
                        case 231:
                            if ("layout/stacked_widget_themed_image_tabs_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 13);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_themed_image_tabs is invalid. Received: "));
                            return null;
                        case 232:
                            if ("layout/submit_feedback_toast_0".equals(tag)) {
                                return new l7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for submit_feedback_toast is invalid. Received: "));
                            return null;
                        case 233:
                            if ("layout/surge_widget_0".equals(tag)) {
                                return new u3(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for surge_widget is invalid. Received: "));
                            return null;
                        case 234:
                            if ("layout/swiggy_one_plan_selection_v2_sticky_layout_0".equals(tag)) {
                                return new m7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for swiggy_one_plan_selection_v2_sticky_layout is invalid. Received: "));
                            return null;
                        case 235:
                            if ("layout/swipe_slider_stub_0".equals(tag)) {
                                return new n7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for swipe_slider_stub is invalid. Received: "));
                            return null;
                        case 236:
                            if ("layout/toing_referee_layout_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for toing_referee_layout is invalid. Received: "));
                            return null;
                        case 237:
                            if ("layout/transitioning_search_bar_layout_0".equals(tag)) {
                                return new p7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for transitioning_search_bar_layout is invalid. Received: "));
                            return null;
                        case 238:
                            if ("layout/v2_activity_address_layout_0".equals(tag)) {
                                return new q7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for v2_activity_address_layout is invalid. Received: "));
                            return null;
                        case 239:
                            if ("layout/view_deeplink_loader_lottie_0".equals(tag)) {
                                return new r7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for view_deeplink_loader_lottie is invalid. Received: "));
                            return null;
                        case 240:
                            if ("layout/widget_radial_filters_container_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 14);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for widget_radial_filters_container is invalid. Received: "));
                            return null;
                        case 241:
                            if ("layout/wish_list_bookmark_box_0".equals(tag)) {
                                return new s7(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for wish_list_bookmark_box is invalid. Received: "));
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
        if (viewArr.length != 0 && (i3 = f31297a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 37) {
                    if ("layout/dbb_popup_text_0".equals(tag)) {
                        return new l0(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dbb_popup_text is invalid. Received: "));
                    return null;
                }
                if (i3 == 53) {
                    if ("layout/discovery_listing_container_0".equals(tag)) {
                        return new c1(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for discovery_listing_container is invalid. Received: "));
                    return null;
                }
                if (i3 == 150) {
                    if ("layout/layout_discount_ribbon_0".equals(tag)) {
                        return new q4(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_discount_ribbon is invalid. Received: "));
                    return null;
                }
                if (i3 == 177) {
                    if ("layout/popup_bottom_bar_0".equals(tag)) {
                        return new w5(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for popup_bottom_bar is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) c.f31313a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
