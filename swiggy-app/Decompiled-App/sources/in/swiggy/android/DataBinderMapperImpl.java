package in.swiggy.android;

import android.util.SparseIntArray;
import android.view.View;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.databinding.a0;
import in.swiggy.android.databinding.a1;
import in.swiggy.android.databinding.a2;
import in.swiggy.android.databinding.b0;
import in.swiggy.android.databinding.b1;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.databinding.c0;
import in.swiggy.android.databinding.c2;
import in.swiggy.android.databinding.d0;
import in.swiggy.android.databinding.d1;
import in.swiggy.android.databinding.d2;
import in.swiggy.android.databinding.e0;
import in.swiggy.android.databinding.e1;
import in.swiggy.android.databinding.e2;
import in.swiggy.android.databinding.f0;
import in.swiggy.android.databinding.f2;
import in.swiggy.android.databinding.g1;
import in.swiggy.android.databinding.g2;
import in.swiggy.android.databinding.h0;
import in.swiggy.android.databinding.h2;
import in.swiggy.android.databinding.i0;
import in.swiggy.android.databinding.i1;
import in.swiggy.android.databinding.j0;
import in.swiggy.android.databinding.j1;
import in.swiggy.android.databinding.j2;
import in.swiggy.android.databinding.k0;
import in.swiggy.android.databinding.k1;
import in.swiggy.android.databinding.k2;
import in.swiggy.android.databinding.l0;
import in.swiggy.android.databinding.l1;
import in.swiggy.android.databinding.m0;
import in.swiggy.android.databinding.m1;
import in.swiggy.android.databinding.m2;
import in.swiggy.android.databinding.n0;
import in.swiggy.android.databinding.n1;
import in.swiggy.android.databinding.o0;
import in.swiggy.android.databinding.o1;
import in.swiggy.android.databinding.p0;
import in.swiggy.android.databinding.p1;
import in.swiggy.android.databinding.q0;
import in.swiggy.android.databinding.q1;
import in.swiggy.android.databinding.r1;
import in.swiggy.android.databinding.s0;
import in.swiggy.android.databinding.s1;
import in.swiggy.android.databinding.t0;
import in.swiggy.android.databinding.t1;
import in.swiggy.android.databinding.u0;
import in.swiggy.android.databinding.u1;
import in.swiggy.android.databinding.v0;
import in.swiggy.android.databinding.v1;
import in.swiggy.android.databinding.w0;
import in.swiggy.android.databinding.w1;
import in.swiggy.android.databinding.x0;
import in.swiggy.android.databinding.x1;
import in.swiggy.android.databinding.y0;
import in.swiggy.android.databinding.y1;
import in.swiggy.android.databinding.z0;
import in.swiggy.android.databinding.z1;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f29240a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(117);
        f29240a = sparseIntArray;
        sparseIntArray.put(t.account_nps_view, 1);
        sparseIntArray.put(t.activity_dineout_scenes, 2);
        sparseIntArray.put(t.activity_file_storage, 3);
        sparseIntArray.put(t.activity_full_screen_video, 4);
        sparseIntArray.put(t.activity_instamart_product_description, 5);
        sparseIntArray.put(t.activity_irctc, 6);
        sparseIntArray.put(t.activity_landing_collection, 7);
        sparseIntArray.put(t.activity_quick_overlay, 8);
        sparseIntArray.put(t.activity_reorder_on_search, 9);
        sparseIntArray.put(t.activity_user_phone_number_consent, 10);
        sparseIntArray.put(t.address_delete_dialog, 11);
        sparseIntArray.put(t.ai_suggestions_widget, 12);
        sparseIntArray.put(t.button_otp_request_mode_dls, 13);
        sparseIntArray.put(t.button_otp_retry_v2, 14);
        sparseIntArray.put(t.coupon_code_card_shimmer, 15);
        sparseIntArray.put(t.crouton_ftue_discovery_card, 16);
        sparseIntArray.put(t.dialog_login_loader, 17);
        sparseIntArray.put(t.dineout_dummy_restaurant_layout, 18);
        sparseIntArray.put(t.dineout_empty_state, 19);
        sparseIntArray.put(t.dineout_scenes_shimmer, 20);
        sparseIntArray.put(t.discovery_listing_container_v2, 21);
        sparseIntArray.put(t.dls_ck_floating_button, 22);
        sparseIntArray.put(t.dls_ck_layout_do_favorite_digital_menu_pager, 23);
        sparseIntArray.put(t.do_favorite_digital_menu_item, 24);
        sparseIntArray.put(t.dormant_nudge_fragment, 25);
        sparseIntArray.put(t.events_drop_down_filter_rx, 26);
        sparseIntArray.put(t.events_home_page_shimmer, 27);
        sparseIntArray.put(t.explicit_ftue_popup, 28);
        sparseIntArray.put(t.flip_text_view, 29);
        sparseIntArray.put(t.fragment_action_button_dialog, 30);
        sparseIntArray.put(t.fragment_address_action_half_card, 31);
        sparseIntArray.put(t.fragment_bottomsheet, 32);
        sparseIntArray.put(t.fragment_dineout_half_card, 33);
        sparseIntArray.put(t.fragment_dineout_scenes, 34);
        sparseIntArray.put(t.fragment_full_screen_video, 35);
        sparseIntArray.put(t.fragment_home_discovery, 36);
        sparseIntArray.put(t.fragment_irctc, 37);
        sparseIntArray.put(t.fragment_landing_collection, 38);
        sparseIntArray.put(t.fragment_listing_container, 39);
        sparseIntArray.put(t.fragment_lite_mode, 40);
        sparseIntArray.put(t.fragment_offer_alert, 41);
        sparseIntArray.put(t.fragment_outlet_timing_dialog, 42);
        sparseIntArray.put(t.fragment_scenes_onboarding_dialog, 43);
        sparseIntArray.put(t.fragment_splash_generic, 44);
        sparseIntArray.put(t.ftue_row_item, 45);
        sparseIntArray.put(t.home_container_layout, 46);
        sparseIntArray.put(t.home_shimmer_dineout, 47);
        sparseIntArray.put(t.im_address_selector_item_layout, 48);
        sparseIntArray.put(t.instamart_native_pdp_topbar, 49);
        sparseIntArray.put(t.irctc_layout_search_bar_item, 50);
        sparseIntArray.put(t.irctc_search_sticky_header_layout, 51);
        sparseIntArray.put(t.item_address_selector_v3, 52);
        sparseIntArray.put(t.item_ai_suggestion, 53);
        sparseIntArray.put(t.item_clear_filter, 54);
        sparseIntArray.put(t.item_dish_horizontal_layout, 55);
        sparseIntArray.put(t.item_empty_section_illustration_container, 56);
        sparseIntArray.put(t.item_file, 57);
        sparseIntArray.put(t.item_folder, 58);
        sparseIntArray.put(t.item_home_theme_drop_lottie_view, 59);
        sparseIntArray.put(t.item_horizontal_dish_compact_layout, 60);
        sparseIntArray.put(t.item_im_product_image, 61);
        sparseIntArray.put(t.item_instamart_header, 62);
        sparseIntArray.put(t.item_irctc_food_retry_error, 63);
        sparseIntArray.put(t.item_irctc_food_serviceability_error, 64);
        sparseIntArray.put(t.item_irctc_food_shimmer, 65);
        sparseIntArray.put(t.item_irctc_meta, 66);
        sparseIntArray.put(t.item_irctc_station, 67);
        sparseIntArray.put(t.item_irctc_v2_meta, 68);
        sparseIntArray.put(t.item_outlet_timing, 69);
        sparseIntArray.put(t.item_outlet_timing_time_item, 70);
        sparseIntArray.put(t.item_outlet_timing_v2, 71);
        sparseIntArray.put(t.item_overlay_facet, 72);
        sparseIntArray.put(t.item_phone_number, 73);
        sparseIntArray.put(t.item_remove_filter_v3, 74);
        sparseIntArray.put(t.item_reorder_card_layout, 75);
        sparseIntArray.put(t.item_search_bar, 76);
        sparseIntArray.put(t.item_search_facet, 77);
        sparseIntArray.put(t.item_search_halfcard_facet, 78);
        sparseIntArray.put(t.item_search_results_header, 79);
        sparseIntArray.put(t.item_search_sort, 80);
        sparseIntArray.put(t.item_search_suggestion_nudge, 81);
        sparseIntArray.put(t.item_search_suggestion_result_instamart, 82);
        sparseIntArray.put(t.item_searchbar_on_reorder, 83);
        sparseIntArray.put(t.item_show_all_suggestion, 84);
        sparseIntArray.put(t.item_super_benefit_tracker, 85);
        sparseIntArray.put(t.item_venues_half_card, 86);
        sparseIntArray.put(t.lat_lng_correction_activity, 87);
        sparseIntArray.put(t.layout_devider_item, 88);
        sparseIntArray.put(t.layout_dineout_scenes_toolbar, 89);
        sparseIntArray.put(t.layout_dineout_search_error, 90);
        sparseIntArray.put(t.layout_im_product_description, 91);
        sparseIntArray.put(t.layout_irctc_header, 92);
        sparseIntArray.put(t.layout_item_collection_header, 93);
        sparseIntArray.put(t.layout_login_signup_progress, 94);
        sparseIntArray.put(t.layout_sla_pill, 95);
        sparseIntArray.put(t.menu_item_details_v2, 96);
        sparseIntArray.put(t.menu_sticky_header, 97);
        sparseIntArray.put(t.no_results_state, 98);
        sparseIntArray.put(t.onboarding_button, 99);
        sparseIntArray.put(t.periodic_url_home_web_view, 100);
        sparseIntArray.put(t.pre_search_query_widget, 101);
        sparseIntArray.put(t.quick_overlay_layout, 102);
        sparseIntArray.put(t.quick_overlay_main, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        sparseIntArray.put(t.restaurant_search_collection_header, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        sparseIntArray.put(t.restaurant_swiggy_one, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        sparseIntArray.put(t.scenes_onboarding_shimmer, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(t.search_collection_header_v3, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(t.search_facets_bar, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        sparseIntArray.put(t.search_recents_recyclerview, 109);
        sparseIntArray.put(t.smart_nudge_fragment, 110);
        sparseIntArray.put(t.sort_facets_view, 111);
        sparseIntArray.put(t.theme_drop_popup, 112);
        sparseIntArray.put(t.toing_error_layout_search, 113);
        sparseIntArray.put(t.v2_progressive_variant_item, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        sparseIntArray.put(t.v3_error_layout_user_consent, 115);
        sparseIntArray.put(t.widget_pb_entrypoint, 116);
        sparseIntArray.put(t.widget_pb_feedback, 117);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(143);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.example.widget_inline_filters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.accounts.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.addresskit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.bottombar.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp.DataBinderMapperImpl());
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
        arrayList.add(new in.swiggy.android.dobookinglist.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docamerapaybill.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dochatbot.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docombinedinventory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doeventdetail.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dogallery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dorestaurantdetail.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dosceneshome.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dovoucher.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.food.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imOverlay.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imPdp.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imshoppinglist.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.logincommon.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menu.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menupage.DataBinderMapperImpl());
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
        arrayList.add(new in.swiggy.android.ratingpage.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.ratingpage_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.reels.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.referral.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.restaurantlistingpage.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.rive.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchlanding.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchpagecommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_old.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_revamped.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.suggesterpage.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.systemcheck.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.track.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.clustercard.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.grid.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.grid.restaurant.cards.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.griddishfirst.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.label.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.list.expandablecta.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.list.label.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.list.unserviceable.restaurant.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.rxcards.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.stackedDiscovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_grid_dinersone_restaurant.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_grid_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_booking_card.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_floating_progress_button.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_large_dinersone_restaurant.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_textbanner.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_ticket_info.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetlist.menufooter.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.primaryfilters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetviewmodels.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.dodigitalmenu.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.giftstore_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f29240a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    switch (i3) {
                        case 1:
                            if ("layout/account_nps_view_0".equals(tag)) {
                                return new in.swiggy.android.databinding.a(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for account_nps_view is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/activity_dineout_scenes_0".equals(tag)) {
                                return new in.swiggy.android.databinding.b(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_dineout_scenes is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/activity_file_storage_0".equals(tag)) {
                                return new in.swiggy.android.databinding.d(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_file_storage is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/activity_full_screen_video_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.g(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_full_screen_video is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/activity_instamart_product_description_0".equals(tag)) {
                                return new in.swiggy.android.databinding.e(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_instamart_product_description is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/activity_irctc_0".equals(tag)) {
                                return new in.swiggy.android.databinding.f(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_irctc is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/activity_landing_collection_0".equals(tag)) {
                                return new in.swiggy.android.databinding.g(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_landing_collection is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/activity_quick_overlay_0".equals(tag)) {
                                return new in.swiggy.android.databinding.h(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_quick_overlay is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/activity_reorder_on_search_0".equals(tag)) {
                                return new in.swiggy.android.databinding.i(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_reorder_on_search is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/activity_user_phone_number_consent_0".equals(tag)) {
                                return new in.swiggy.android.databinding.j(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_user_phone_number_consent is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/address_delete_dialog_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 16);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for address_delete_dialog is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/ai_suggestions_widget_0".equals(tag)) {
                                return new in.swiggy.android.databinding.k(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for ai_suggestions_widget is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/button_otp_request_mode_dls_0".equals(tag)) {
                                return new in.swiggy.android.databinding.l(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for button_otp_request_mode_dls is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/button_otp_retry_v2_0".equals(tag)) {
                                return new in.swiggy.android.databinding.m(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for button_otp_retry_v2 is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/coupon_code_card_shimmer_0".equals(tag)) {
                                return new in.swiggy.android.databinding.n(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for coupon_code_card_shimmer is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/crouton_ftue_discovery_card_0".equals(tag)) {
                                return new in.swiggy.android.databinding.p(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for crouton_ftue_discovery_card is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/dialog_login_loader_0".equals(tag)) {
                                return new in.swiggy.android.databinding.q(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dialog_login_loader is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/dineout_dummy_restaurant_layout_0".equals(tag)) {
                                return new in.swiggy.android.databinding.r(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dineout_dummy_restaurant_layout is invalid. Received: "));
                            return null;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            if ("layout/dineout_empty_state_0".equals(tag)) {
                                return new in.swiggy.android.databinding.s(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dineout_empty_state is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/dineout_scenes_shimmer_0".equals(tag)) {
                                return new in.swiggy.android.databinding.t(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dineout_scenes_shimmer is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/discovery_listing_container_v2_0".equals(tag)) {
                                return new u3(gVar, new View[]{view}, 9);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for discovery_listing_container_v2 is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/dls_ck_floating_button_0".equals(tag)) {
                                return new in.swiggy.android.databinding.v(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dls_ck_floating_button is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/dls_ck_layout_do_favorite_digital_menu_pager_0".equals(tag)) {
                                return new in.swiggy.android.databinding.w(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dls_ck_layout_do_favorite_digital_menu_pager is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/do_favorite_digital_menu_item_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 23);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for do_favorite_digital_menu_item is invalid. Received: "));
                            return null;
                        case 25:
                            if ("layout/dormant_nudge_fragment_0".equals(tag)) {
                                return new in.swiggy.android.databinding.x(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for dormant_nudge_fragment is invalid. Received: "));
                            return null;
                        case 26:
                            if ("layout/events_drop_down_filter_rx_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 24);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for events_drop_down_filter_rx is invalid. Received: "));
                            return null;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            if ("layout/events_home_page_shimmer_0".equals(tag)) {
                                return new in.swiggy.android.databinding.y(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for events_home_page_shimmer is invalid. Received: "));
                            return null;
                        case 28:
                            if ("layout/explicit_ftue_popup_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 8);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for explicit_ftue_popup is invalid. Received: "));
                            return null;
                        case 29:
                            if ("layout/flip_text_view_0".equals(tag)) {
                                return new a0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for flip_text_view is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/fragment_action_button_dialog_0".equals(tag)) {
                                return new b0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_action_button_dialog is invalid. Received: "));
                            return null;
                        case 31:
                            if ("layout/fragment_address_action_half_card_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.m(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_address_action_half_card is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/fragment_bottomsheet_0".equals(tag)) {
                                return new c0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_bottomsheet is invalid. Received: "));
                            return null;
                        case 33:
                            if ("layout/fragment_dineout_half_card_0".equals(tag)) {
                                return new d0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_dineout_half_card is invalid. Received: "));
                            return null;
                        case 34:
                            if ("layout/fragment_dineout_scenes_0".equals(tag)) {
                                return new e0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_dineout_scenes is invalid. Received: "));
                            return null;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            if ("layout/fragment_full_screen_video_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 25);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_full_screen_video is invalid. Received: "));
                            return null;
                        case 36:
                            if ("layout/fragment_home_discovery_0".equals(tag)) {
                                return new f0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_home_discovery is invalid. Received: "));
                            return null;
                        case 37:
                            if ("layout/fragment_irctc_0".equals(tag)) {
                                return new h0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_irctc is invalid. Received: "));
                            return null;
                        case 38:
                            if ("layout/fragment_landing_collection_0".equals(tag)) {
                                return new i0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_landing_collection is invalid. Received: "));
                            return null;
                        case 39:
                            if ("layout/fragment_listing_container_0".equals(tag)) {
                                return new j0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_listing_container is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/fragment_lite_mode_0".equals(tag)) {
                                return new k0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_lite_mode is invalid. Received: "));
                            return null;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            if ("layout/fragment_offer_alert_0".equals(tag)) {
                                return new l0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_offer_alert is invalid. Received: "));
                            return null;
                        case 42:
                            if ("layout/fragment_outlet_timing_dialog_0".equals(tag)) {
                                return new m0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_outlet_timing_dialog is invalid. Received: "));
                            return null;
                        case 43:
                            if ("layout/fragment_scenes_onboarding_dialog_0".equals(tag)) {
                                return new n0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_scenes_onboarding_dialog is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/fragment_splash_generic_0".equals(tag)) {
                                return new o0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_splash_generic is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/ftue_row_item_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for ftue_row_item is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/home_container_layout_0".equals(tag)) {
                                return new p0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for home_container_layout is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/home_shimmer_dineout_0".equals(tag)) {
                                return new q0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for home_shimmer_dineout is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            if ("layout/im_address_selector_item_layout_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 26);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for im_address_selector_item_layout is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/instamart_native_pdp_topbar_0".equals(tag)) {
                                return new s0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for instamart_native_pdp_topbar is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/irctc_layout_search_bar_item_0".equals(tag)) {
                                return new t0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for irctc_layout_search_bar_item is invalid. Received: "));
                            return null;
                        default:
                            return null;
                    }
                }
                if (i4 == 1) {
                    switch (i3) {
                        case 51:
                            if ("layout/irctc_search_sticky_header_layout_0".equals(tag)) {
                                return new u0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for irctc_search_sticky_header_layout is invalid. Received: "));
                            return null;
                        case 52:
                            if ("layout/item_address_selector_v3_0".equals(tag)) {
                                return new v0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_address_selector_v3 is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/item_ai_suggestion_0".equals(tag)) {
                                return new u3(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_ai_suggestion is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/item_clear_filter_0".equals(tag)) {
                                return new w0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_clear_filter is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/item_dish_horizontal_layout_0".equals(tag)) {
                                return new x0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_dish_horizontal_layout is invalid. Received: "));
                            return null;
                        case 56:
                            if ("layout/item_empty_section_illustration_container_0".equals(tag)) {
                                return new y0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_empty_section_illustration_container is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/item_file_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 21);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_file is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/item_folder_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_folder is invalid. Received: "));
                            return null;
                        case 59:
                            if ("layout/item_home_theme_drop_lottie_view_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 27);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_home_theme_drop_lottie_view is invalid. Received: "));
                            return null;
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            if ("layout/item_horizontal_dish_compact_layout_0".equals(tag)) {
                                return new z0(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_horizontal_dish_compact_layout is invalid. Received: "));
                            return null;
                        case 61:
                            if ("layout/item_im_product_image_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 28);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_im_product_image is invalid. Received: "));
                            return null;
                        case 62:
                            if ("layout/item_instamart_header_0".equals(tag)) {
                                return new a1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_instamart_header is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                            if ("layout/item_irctc_food_retry_error_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_food_retry_error is invalid. Received: "));
                            return null;
                        case 64:
                            if ("layout/item_irctc_food_serviceability_error_0".equals(tag)) {
                                return new u3(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_food_serviceability_error is invalid. Received: "));
                            return null;
                        case 65:
                            if ("layout/item_irctc_food_shimmer_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.g(gVar, view, 13);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_food_shimmer is invalid. Received: "));
                            return null;
                        case 66:
                            if ("layout/item_irctc_meta_0".equals(tag)) {
                                return new b1(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_meta is invalid. Received: "));
                            return null;
                        case 67:
                            if ("layout/item_irctc_station_0".equals(tag)) {
                                return new e7(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_station is invalid. Received: "));
                            return null;
                        case 68:
                            if ("layout/item_irctc_v2_meta_0".equals(tag)) {
                                return new b1(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_irctc_v2_meta is invalid. Received: "));
                            return null;
                        case 69:
                            if ("layout/item_outlet_timing_0".equals(tag)) {
                                return new d1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_outlet_timing is invalid. Received: "));
                            return null;
                        case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                            if ("layout/item_outlet_timing_time_item_0".equals(tag)) {
                                return new e1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_outlet_timing_time_item is invalid. Received: "));
                            return null;
                        case 71:
                            if ("layout/item_outlet_timing_v2_0".equals(tag)) {
                                return new g1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_outlet_timing_v2 is invalid. Received: "));
                            return null;
                        case 72:
                            if ("layout/item_overlay_facet_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 17);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_overlay_facet is invalid. Received: "));
                            return null;
                        case 73:
                            if ("layout/item_phone_number_0".equals(tag)) {
                                return new i1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_phone_number is invalid. Received: "));
                            return null;
                        case 74:
                            if ("layout/item_remove_filter_v3_0".equals(tag)) {
                                return new j1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_remove_filter_v3 is invalid. Received: "));
                            return null;
                        case 75:
                            if ("layout/item_reorder_card_layout_0".equals(tag)) {
                                return new k1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_reorder_card_layout is invalid. Received: "));
                            return null;
                        case 76:
                            if ("layout/item_search_bar_0".equals(tag)) {
                                return new l1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_bar is invalid. Received: "));
                            return null;
                        case 77:
                            if ("layout/item_search_facet_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 18);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_facet is invalid. Received: "));
                            return null;
                        case 78:
                            if ("layout/item_search_halfcard_facet_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_halfcard_facet is invalid. Received: "));
                            return null;
                        case 79:
                            if ("layout/item_search_results_header_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.i0(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_results_header is invalid. Received: "));
                            return null;
                        case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                            if ("layout/item_search_sort_0".equals(tag)) {
                                return new u3(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_sort is invalid. Received: "));
                            return null;
                        case 81:
                            if ("layout/item_search_suggestion_nudge_0".equals(tag)) {
                                return new m1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_nudge is invalid. Received: "));
                            return null;
                        case 82:
                            if ("layout/item_search_suggestion_result_instamart_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_result_instamart is invalid. Received: "));
                            return null;
                        case 83:
                            if ("layout/item_searchbar_on_reorder_0".equals(tag)) {
                                return new n1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_searchbar_on_reorder is invalid. Received: "));
                            return null;
                        case 84:
                            if ("layout/item_show_all_suggestion_0".equals(tag)) {
                                return new o1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_show_all_suggestion is invalid. Received: "));
                            return null;
                        case 85:
                            if ("layout/item_super_benefit_tracker_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.d(gVar, view, 22);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_super_benefit_tracker is invalid. Received: "));
                            return null;
                        case 86:
                            if ("layout/item_venues_half_card_0".equals(tag)) {
                                return new p1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_venues_half_card is invalid. Received: "));
                            return null;
                        case 87:
                            if ("layout/lat_lng_correction_activity_0".equals(tag)) {
                                return new q1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for lat_lng_correction_activity is invalid. Received: "));
                            return null;
                        case 88:
                            if ("layout/layout_devider_item_0".equals(tag)) {
                                return new in.swiggy.android.dash.databinding.g1(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_devider_item is invalid. Received: "));
                            return null;
                        case 89:
                            if ("layout/layout_dineout_scenes_toolbar_0".equals(tag)) {
                                return new r1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_dineout_scenes_toolbar is invalid. Received: "));
                            return null;
                        case 90:
                            if ("layout/layout_dineout_search_error_0".equals(tag)) {
                                return new s1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_dineout_search_error is invalid. Received: "));
                            return null;
                        case 91:
                            if ("layout/layout_im_product_description_0".equals(tag)) {
                                return new t1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_im_product_description is invalid. Received: "));
                            return null;
                        case 92:
                            if ("layout/layout_irctc_header_0".equals(tag)) {
                                return new u1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_irctc_header is invalid. Received: "));
                            return null;
                        case 93:
                            if ("layout/layout_item_collection_header_0".equals(tag)) {
                                return new v1(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_item_collection_header is invalid. Received: "));
                            return null;
                        case 94:
                            if ("layout/layout_login_signup_progress_0".equals(tag)) {
                                return new w1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_login_signup_progress is invalid. Received: "));
                            return null;
                        case 95:
                            if ("layout/layout_sla_pill_0".equals(tag)) {
                                return new u3(gVar, new View[]{view}, 13);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_sla_pill is invalid. Received: "));
                            return null;
                        case 96:
                            if ("layout/menu_item_details_v2_0".equals(tag)) {
                                return new x1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for menu_item_details_v2 is invalid. Received: "));
                            return null;
                        case 97:
                            if ("layout/menu_sticky_header_0".equals(tag)) {
                                return new y1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for menu_sticky_header is invalid. Received: "));
                            return null;
                        case 98:
                            if ("layout/no_results_state_0".equals(tag)) {
                                return new u3(gVar, view, 14);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for no_results_state is invalid. Received: "));
                            return null;
                        case 99:
                            if ("layout/onboarding_button_0".equals(tag)) {
                                return new z1(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for onboarding_button is invalid. Received: "));
                            return null;
                        case 100:
                            if ("layout/periodic_url_home_web_view_0".equals(tag)) {
                                return new in.swiggy.android.blpathways.databinding.e(gVar, view, 29);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for periodic_url_home_web_view is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 2) {
                    switch (i3) {
                        case 101:
                            if ("layout/pre_search_query_widget_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 19);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for pre_search_query_widget is invalid. Received: "));
                            return null;
                        case 102:
                            if ("layout/quick_overlay_layout_0".equals(tag)) {
                                return new a2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for quick_overlay_layout is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                            if ("layout/quick_overlay_main_0".equals(tag)) {
                                return new b2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for quick_overlay_main is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                            if ("layout/restaurant_search_collection_header_0".equals(tag)) {
                                return new c2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for restaurant_search_collection_header is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                            if ("layout/restaurant_swiggy_one_0".equals(tag)) {
                                return new com.example.widget_inline_filters.databinding.a(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for restaurant_swiggy_one is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                            if ("layout/scenes_onboarding_shimmer_0".equals(tag)) {
                                return new d2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for scenes_onboarding_shimmer is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                            if ("layout/search_collection_header_v3_0".equals(tag)) {
                                return new e2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_collection_header_v3 is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                            if ("layout/search_facets_bar_0".equals(tag)) {
                                return new u3(gVar, view, 15);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_facets_bar is invalid. Received: "));
                            return null;
                        case 109:
                            if ("layout/search_recents_recyclerview_0".equals(tag)) {
                                return new f2(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_recents_recyclerview is invalid. Received: "));
                            return null;
                        case 110:
                            if ("layout/smart_nudge_fragment_0".equals(tag)) {
                                return new g2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for smart_nudge_fragment is invalid. Received: "));
                            return null;
                        case 111:
                            if ("layout/sort_facets_view_0".equals(tag)) {
                                return new h2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for sort_facets_view is invalid. Received: "));
                            return null;
                        case 112:
                            if ("layout/theme_drop_popup_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 13);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for theme_drop_popup is invalid. Received: "));
                            return null;
                        case 113:
                            if ("layout/toing_error_layout_search_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 14);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for toing_error_layout_search is invalid. Received: "));
                            return null;
                        case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                            if ("layout/v2_progressive_variant_item_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 15);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for v2_progressive_variant_item is invalid. Received: "));
                            return null;
                        case 115:
                            if ("layout/v3_error_layout_user_consent_0".equals(tag)) {
                                return new j2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for v3_error_layout_user_consent is invalid. Received: "));
                            return null;
                        case 116:
                            if ("layout/widget_pb_entrypoint_0".equals(tag)) {
                                return new k2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for widget_pb_entrypoint is invalid. Received: "));
                            return null;
                        case 117:
                            if ("layout/widget_pb_feedback_0".equals(tag)) {
                                return new m2(gVar, view);
                            }
                            com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for widget_pb_feedback is invalid. Received: "));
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
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = f29240a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 21) {
                    if ("layout/discovery_listing_container_v2_0".equals(tag)) {
                        return new u3(gVar, viewArr, 9);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for discovery_listing_container_v2 is invalid. Received: "));
                    return null;
                }
                if (i3 == 95) {
                    if ("layout/layout_sla_pill_0".equals(tag)) {
                        return new u3(gVar, viewArr, 13);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_sla_pill is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) l.f55358a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
