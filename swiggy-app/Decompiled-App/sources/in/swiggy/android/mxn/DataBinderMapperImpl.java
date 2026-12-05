package in.swiggy.android.mxn;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dash.databinding.j1;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.mxn.databinding.a0;
import in.swiggy.android.mxn.databinding.a1;
import in.swiggy.android.mxn.databinding.a2;
import in.swiggy.android.mxn.databinding.b0;
import in.swiggy.android.mxn.databinding.b1;
import in.swiggy.android.mxn.databinding.b2;
import in.swiggy.android.mxn.databinding.c2;
import in.swiggy.android.mxn.databinding.d0;
import in.swiggy.android.mxn.databinding.d1;
import in.swiggy.android.mxn.databinding.e0;
import in.swiggy.android.mxn.databinding.e1;
import in.swiggy.android.mxn.databinding.e2;
import in.swiggy.android.mxn.databinding.f0;
import in.swiggy.android.mxn.databinding.f1;
import in.swiggy.android.mxn.databinding.f2;
import in.swiggy.android.mxn.databinding.g0;
import in.swiggy.android.mxn.databinding.g1;
import in.swiggy.android.mxn.databinding.h0;
import in.swiggy.android.mxn.databinding.h1;
import in.swiggy.android.mxn.databinding.h2;
import in.swiggy.android.mxn.databinding.i0;
import in.swiggy.android.mxn.databinding.i1;
import in.swiggy.android.mxn.databinding.i2;
import in.swiggy.android.mxn.databinding.j0;
import in.swiggy.android.mxn.databinding.j2;
import in.swiggy.android.mxn.databinding.k0;
import in.swiggy.android.mxn.databinding.k1;
import in.swiggy.android.mxn.databinding.k2;
import in.swiggy.android.mxn.databinding.l0;
import in.swiggy.android.mxn.databinding.l1;
import in.swiggy.android.mxn.databinding.l2;
import in.swiggy.android.mxn.databinding.m2;
import in.swiggy.android.mxn.databinding.n0;
import in.swiggy.android.mxn.databinding.n1;
import in.swiggy.android.mxn.databinding.n2;
import in.swiggy.android.mxn.databinding.o0;
import in.swiggy.android.mxn.databinding.o1;
import in.swiggy.android.mxn.databinding.o2;
import in.swiggy.android.mxn.databinding.p0;
import in.swiggy.android.mxn.databinding.p2;
import in.swiggy.android.mxn.databinding.q;
import in.swiggy.android.mxn.databinding.q0;
import in.swiggy.android.mxn.databinding.q2;
import in.swiggy.android.mxn.databinding.r;
import in.swiggy.android.mxn.databinding.r0;
import in.swiggy.android.mxn.databinding.r1;
import in.swiggy.android.mxn.databinding.r2;
import in.swiggy.android.mxn.databinding.s;
import in.swiggy.android.mxn.databinding.s0;
import in.swiggy.android.mxn.databinding.s1;
import in.swiggy.android.mxn.databinding.s2;
import in.swiggy.android.mxn.databinding.t;
import in.swiggy.android.mxn.databinding.t1;
import in.swiggy.android.mxn.databinding.t2;
import in.swiggy.android.mxn.databinding.u;
import in.swiggy.android.mxn.databinding.u0;
import in.swiggy.android.mxn.databinding.u1;
import in.swiggy.android.mxn.databinding.u2;
import in.swiggy.android.mxn.databinding.v;
import in.swiggy.android.mxn.databinding.v0;
import in.swiggy.android.mxn.databinding.v1;
import in.swiggy.android.mxn.databinding.v2;
import in.swiggy.android.mxn.databinding.w0;
import in.swiggy.android.mxn.databinding.w1;
import in.swiggy.android.mxn.databinding.x0;
import in.swiggy.android.mxn.databinding.x1;
import in.swiggy.android.mxn.databinding.y0;
import in.swiggy.android.mxn.databinding.y1;
import in.swiggy.android.mxn.databinding.z0;
import in.swiggy.android.mxn.databinding.z1;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f58249a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(126);
        f58249a = sparseIntArray;
        sparseIntArray.put(l.animated_featured_do_rx_item, 1);
        sparseIntArray.put(l.animated_featured_widget, 2);
        sparseIntArray.put(l.bytes_widget_card, 3);
        sparseIntArray.put(l.collection_video_card, 4);
        sparseIntArray.put(l.dineout_restaurant_detail_masthead, 5);
        sparseIntArray.put(l.dls_ck_edp_masthead_widget, 6);
        sparseIntArray.put(l.dls_ck_rdp_masthead_widget, 7);
        sparseIntArray.put(l.dynamic_banner, 8);
        sparseIntArray.put(l.dynamic_listing_shimmer, 9);
        sparseIntArray.put(l.edp_info_masthead_layout, 10);
        sparseIntArray.put(l.edp_masthead, 11);
        sparseIntArray.put(l.events_dropdown_filter, 12);
        sparseIntArray.put(l.floaty_view, 13);
        sparseIntArray.put(l.fyi_banner_layout, 14);
        sparseIntArray.put(l.fyi_scrollable_banner_item_layout, 15);
        sparseIntArray.put(l.gourmet_masthead_search, 16);
        sparseIntArray.put(l.gradient_searches_widget_view, 17);
        sparseIntArray.put(l.grid_card_background, 18);
        sparseIntArray.put(l.grid_card_recycler, 19);
        sparseIntArray.put(l.grid_card_recycler_dls, 20);
        sparseIntArray.put(l.grid_card_title_subtitle, 21);
        sparseIntArray.put(l.grid_card_viewpager_dls, 22);
        sparseIntArray.put(l.grid_card_widget, 23);
        sparseIntArray.put(l.grid_card_widget_dls, 24);
        sparseIntArray.put(l.grid_card_widget_dls_pager, 25);
        sparseIntArray.put(l.grid_card_widget_lite_list, 26);
        sparseIntArray.put(l.grid_card_widget_lite_single, 27);
        sparseIntArray.put(l.grid_empty_item, 28);
        sparseIntArray.put(l.grid_footer_item, 29);
        sparseIntArray.put(l.grid_footer_item_v2, 30);
        sparseIntArray.put(l.grid_hamper_card_item, 31);
        sparseIntArray.put(l.grid_image_item, 32);
        sparseIntArray.put(l.grid_image_item_with_sla, 33);
        sparseIntArray.put(l.grid_image_item_with_text, 34);
        sparseIntArray.put(l.grid_marker_bottom_sheet_layout, 35);
        sparseIntArray.put(l.grid_marker_item, 36);
        sparseIntArray.put(l.grid_marker_item_description, 37);
        sparseIntArray.put(l.grid_overlay, 38);
        sparseIntArray.put(l.grid_page_header, 39);
        sparseIntArray.put(l.grid_pathway_item_layout, 40);
        sparseIntArray.put(l.grid_product_card_item, 41);
        sparseIntArray.put(l.grid_remote_lottie_image, 42);
        sparseIntArray.put(l.grid_remote_lottie_item, 43);
        sparseIntArray.put(l.grid_remote_lottie_item_visibility_controlled, 44);
        sparseIntArray.put(l.grid_remote_lottie_view, 45);
        sparseIntArray.put(l.grid_remote_rive_item, 46);
        sparseIntArray.put(l.grid_section_intro_card, 47);
        sparseIntArray.put(l.grid_shopping_list_item, 48);
        sparseIntArray.put(l.grid_shopping_list_unavailable_label, 49);
        sparseIntArray.put(l.grid_store_item, 50);
        sparseIntArray.put(l.grid_store_offer, 51);
        sparseIntArray.put(l.grid_text_box_item, 52);
        sparseIntArray.put(l.grid_widget_video_card, 53);
        sparseIntArray.put(l.im_ck_tooltip_label_with_img_indicators, 54);
        sparseIntArray.put(l.im_collection_placeholder_item, 55);
        sparseIntArray.put(l.im_sw_collection_error, 56);
        sparseIntArray.put(l.instamart_shopping_list_variant_selection_item, 57);
        sparseIntArray.put(l.item_ad_placeholder_wrapper, 58);
        sparseIntArray.put(l.item_cluster_lottie_loader, 59);
        sparseIntArray.put(l.item_collection_quicks, 60);
        sparseIntArray.put(l.item_container_card, 61);
        sparseIntArray.put(l.item_discovery_milestones, 62);
        sparseIntArray.put(l.item_dynamic_fliptext, 63);
        sparseIntArray.put(l.item_hb_milestone, 64);
        sparseIntArray.put(l.item_hb_milestone_info, 65);
        sparseIntArray.put(l.item_hb_milestone_stroke, 66);
        sparseIntArray.put(l.item_hb_milestone_warning_info, 67);
        sparseIntArray.put(l.item_media_card_details, 68);
        sparseIntArray.put(l.item_menu_browsability, 69);
        sparseIntArray.put(l.item_multi_creative_video_card, 70);
        sparseIntArray.put(l.item_native_ad_view, 71);
        sparseIntArray.put(l.item_nearby_rx_card_view_all, 72);
        sparseIntArray.put(l.item_pair_of_small_entity_tile_v2, 73);
        sparseIntArray.put(l.item_retry_widget_chip, 74);
        sparseIntArray.put(l.item_search_suggestion_result_dineout, 75);
        sparseIntArray.put(l.item_search_suggestion_result_new, 76);
        sparseIntArray.put(l.item_stack_widget_tab, 77);
        sparseIntArray.put(l.item_stacked_image_cta, 78);
        sparseIntArray.put(l.item_stacked_widget_dineout_custom_size_image, 79);
        sparseIntArray.put(l.item_stacked_widget_image, 80);
        sparseIntArray.put(l.item_stacked_widget_image_progress_bar, 81);
        sparseIntArray.put(l.item_stacked_widget_image_square, 82);
        sparseIntArray.put(l.item_swiggy_one_nba, 83);
        sparseIntArray.put(l.large_entity_tile_item, 84);
        sparseIntArray.put(l.large_entity_tile_item_with_background, 85);
        sparseIntArray.put(l.large_entity_tile_widget, 86);
        sparseIntArray.put(l.layout_basic_image_card, 87);
        sparseIntArray.put(l.layout_dineout_foreground_image, 88);
        sparseIntArray.put(l.layout_dots_indicator, 89);
        sparseIntArray.put(l.layout_floaty_widget, 90);
        sparseIntArray.put(l.layout_im_pdp_obd_callout, 91);
        sparseIntArray.put(l.layout_item_gourmet_swiggy_one, 92);
        sparseIntArray.put(l.layout_reminderwidget_v2, 93);
        sparseIntArray.put(l.layout_sla_tag, 94);
        sparseIntArray.put(l.layout_text_suggestion_chip, 95);
        sparseIntArray.put(l.layout_timebound_offer_big, 96);
        sparseIntArray.put(l.layout_timebound_offer_small, 97);
        sparseIntArray.put(l.offer_card_v4, 98);
        sparseIntArray.put(l.offer_card_v5, 99);
        sparseIntArray.put(l.oos_item_layout, 100);
        sparseIntArray.put(l.oos_item_view_less_layout, 101);
        sparseIntArray.put(l.oos_item_view_more_layout, 102);
        sparseIntArray.put(l.pathway_grid_layout, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        sparseIntArray.put(l.pathway_im_onboarding, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        sparseIntArray.put(l.pathway_loader_layout, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        sparseIntArray.put(l.rdp_info_masthead_layout, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(l.retry_feedback_widget_view, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(l.rv_events_filter_drop_down, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        sparseIntArray.put(l.search_inline_container_card, 109);
        sparseIntArray.put(l.search_inline_suggestions_surface, 110);
        sparseIntArray.put(l.search_nudge_widget_view, 111);
        sparseIntArray.put(l.shopping_list_item_shimmer, 112);
        sparseIntArray.put(l.small_entity_tile, 113);
        sparseIntArray.put(l.small_entity_tile_v2, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        sparseIntArray.put(l.stacked_widget_container, 115);
        sparseIntArray.put(l.stacked_widget_cta, 116);
        sparseIntArray.put(l.stacked_widget_dineout_inline_cta, 117);
        sparseIntArray.put(l.stacked_widget_dineout_placeholder_item, 118);
        sparseIntArray.put(l.stacked_widget_food_cta, 119);
        sparseIntArray.put(l.stacked_widget_im_collection_placeholder_item, 120);
        sparseIntArray.put(l.stacked_widget_im_cta, 121);
        sparseIntArray.put(l.stacked_widget_im_gradient_cta, ModuleDescriptor.MODULE_VERSION);
        sparseIntArray.put(l.stacked_widget_square_tabs_v2, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        sparseIntArray.put(l.stacked_widget_tab_header, 124);
        sparseIntArray.put(l.story_video_card, 125);
        sparseIntArray.put(l.widget_card_container, 126);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(42);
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
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.rive.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.giftstore_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f58249a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i4 = (i3 - 1) / 50;
                if (i4 == 0) {
                    switch (i3) {
                        case 1:
                            if ("layout/animated_featured_do_rx_item_0".equals(tag)) {
                                return new u3(gVar, view, 29);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for animated_featured_do_rx_item is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/animated_featured_widget_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.a(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for animated_featured_widget is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/bytes_widget_card_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for bytes_widget_card is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/collection_video_card_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.d(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for collection_video_card is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/dineout_restaurant_detail_masthead_0".equals(tag)) {
                                return new c0(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_detail_masthead is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/dls_ck_edp_masthead_widget_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.f(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_edp_masthead_widget is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/dls_ck_rdp_masthead_widget_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.g(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_rdp_masthead_widget is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/dynamic_banner_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_banner is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/dynamic_listing_shimmer_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.h(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_listing_shimmer is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/edp_info_masthead_layout_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.i(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for edp_info_masthead_layout is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/edp_masthead_0".equals(tag)) {
                                return new c0(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for edp_masthead is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/events_dropdown_filter_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.l(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for events_dropdown_filter is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/floaty_view_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.n(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for floaty_view is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/fyi_banner_layout_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.p(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for fyi_banner_layout is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/fyi_scrollable_banner_item_layout_0".equals(tag)) {
                                return new q(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for fyi_scrollable_banner_item_layout is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/gourmet_masthead_search_0".equals(tag)) {
                                return new r(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for gourmet_masthead_search is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/gradient_searches_widget_view_0".equals(tag)) {
                                return new s(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for gradient_searches_widget_view is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/grid_card_background_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_background is invalid. Received: "));
                            return null;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            if ("layout/grid_card_recycler_0".equals(tag)) {
                                return new t(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_recycler is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/grid_card_recycler_dls_0".equals(tag)) {
                                return new u(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_recycler_dls is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/grid_card_title_subtitle_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 2);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_title_subtitle is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/grid_card_viewpager_dls_0".equals(tag)) {
                                return new v(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_viewpager_dls is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/grid_card_widget_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.w(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/grid_card_widget_dls_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.z(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget_dls is invalid. Received: "));
                            return null;
                        case 25:
                            if ("layout/grid_card_widget_dls_pager_0".equals(tag)) {
                                return new a0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget_dls_pager is invalid. Received: "));
                            return null;
                        case 26:
                            if ("layout/grid_card_widget_lite_list_0".equals(tag)) {
                                return new b0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget_lite_list is invalid. Received: "));
                            return null;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            if ("layout/grid_card_widget_lite_single_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.c0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_card_widget_lite_single is invalid. Received: "));
                            return null;
                        case 28:
                            if ("layout/grid_empty_item_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 9);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_empty_item is invalid. Received: "));
                            return null;
                        case 29:
                            if ("layout/grid_footer_item_0".equals(tag)) {
                                return new d0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_footer_item is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/grid_footer_item_v2_0".equals(tag)) {
                                return new e0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_footer_item_v2 is invalid. Received: "));
                            return null;
                        case 31:
                            if ("layout/grid_hamper_card_item_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 10);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_hamper_card_item is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/grid_image_item_0".equals(tag)) {
                                return new f0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_image_item is invalid. Received: "));
                            return null;
                        case 33:
                            if ("layout/grid_image_item_with_sla_0".equals(tag)) {
                                return new g0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_image_item_with_sla is invalid. Received: "));
                            return null;
                        case 34:
                            if ("layout/grid_image_item_with_text_0".equals(tag)) {
                                return new h0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_image_item_with_text is invalid. Received: "));
                            return null;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            if ("layout/grid_marker_bottom_sheet_layout_0".equals(tag)) {
                                return new i0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_marker_bottom_sheet_layout is invalid. Received: "));
                            return null;
                        case 36:
                            if ("layout/grid_marker_item_0".equals(tag)) {
                                return new j0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_marker_item is invalid. Received: "));
                            return null;
                        case 37:
                            if ("layout/grid_marker_item_description_0".equals(tag)) {
                                return new k0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_marker_item_description is invalid. Received: "));
                            return null;
                        case 38:
                            if ("layout/grid_overlay_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.m(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_overlay is invalid. Received: "));
                            return null;
                        case 39:
                            if ("layout/grid_page_header_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 3);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_page_header is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/grid_pathway_item_layout_0".equals(tag)) {
                                return new j1(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_pathway_item_layout is invalid. Received: "));
                            return null;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            if ("layout/grid_product_card_item_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 11);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_product_card_item is invalid. Received: "));
                            return null;
                        case 42:
                            if ("layout/grid_remote_lottie_image_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 12);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_remote_lottie_image is invalid. Received: "));
                            return null;
                        case 43:
                            if ("layout/grid_remote_lottie_item_0".equals(tag)) {
                                return new l0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_remote_lottie_item is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/grid_remote_lottie_item_visibility_controlled_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_remote_lottie_item_visibility_controlled is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/grid_remote_lottie_view_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 13);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_remote_lottie_view is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/grid_remote_rive_item_0".equals(tag)) {
                                return new n0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_remote_rive_item is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/grid_section_intro_card_0".equals(tag)) {
                                return new o0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_section_intro_card is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            if ("layout/grid_shopping_list_item_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 14);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_shopping_list_item is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/grid_shopping_list_unavailable_label_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 15);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_shopping_list_unavailable_label is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/grid_store_item_0".equals(tag)) {
                                return new p0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_store_item is invalid. Received: "));
                            return null;
                        default:
                            return null;
                    }
                }
                if (i4 == 1) {
                    switch (i3) {
                        case 51:
                            if ("layout/grid_store_offer_0".equals(tag)) {
                                return new q0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_store_offer is invalid. Received: "));
                            return null;
                        case 52:
                            if ("layout/grid_text_box_item_0".equals(tag)) {
                                return new r0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_text_box_item is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/grid_widget_video_card_0".equals(tag)) {
                                return new s0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for grid_widget_video_card is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/im_ck_tooltip_label_with_img_indicators_0".equals(tag)) {
                                return new u0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for im_ck_tooltip_label_with_img_indicators is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/im_collection_placeholder_item_0".equals(tag)) {
                                return new v0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for im_collection_placeholder_item is invalid. Received: "));
                            return null;
                        case 56:
                            if ("layout/im_sw_collection_error_0".equals(tag)) {
                                return new w0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for im_sw_collection_error is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/instamart_shopping_list_variant_selection_item_0".equals(tag)) {
                                return new x0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for instamart_shopping_list_variant_selection_item is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/item_ad_placeholder_wrapper_0".equals(tag)) {
                                return new y0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_ad_placeholder_wrapper is invalid. Received: "));
                            return null;
                        case 59:
                            if ("layout/item_cluster_lottie_loader_0".equals(tag)) {
                                return new c0(gVar, view, 4);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_cluster_lottie_loader is invalid. Received: "));
                            return null;
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            if ("layout/item_collection_quicks_0".equals(tag)) {
                                return new z0(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_collection_quicks is invalid. Received: "));
                            return null;
                        case 61:
                            if ("layout/item_container_card_0".equals(tag)) {
                                return new a1(gVar, view, 0);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_container_card is invalid. Received: "));
                            return null;
                        case 62:
                            if ("layout/item_discovery_milestones_0".equals(tag)) {
                                return new b1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_discovery_milestones is invalid. Received: "));
                            return null;
                        case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                            if ("layout/item_dynamic_fliptext_0".equals(tag)) {
                                return new d1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_dynamic_fliptext is invalid. Received: "));
                            return null;
                        case 64:
                            if ("layout/item_hb_milestone_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 5);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_hb_milestone is invalid. Received: "));
                            return null;
                        case 65:
                            if ("layout/item_hb_milestone_info_0".equals(tag)) {
                                return new e1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_hb_milestone_info is invalid. Received: "));
                            return null;
                        case 66:
                            if ("layout/item_hb_milestone_stroke_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 16);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_hb_milestone_stroke is invalid. Received: "));
                            return null;
                        case 67:
                            if ("layout/item_hb_milestone_warning_info_0".equals(tag)) {
                                return new f1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_hb_milestone_warning_info is invalid. Received: "));
                            return null;
                        case 68:
                            if ("layout/item_media_card_details_0".equals(tag)) {
                                return new g1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_media_card_details is invalid. Received: "));
                            return null;
                        case 69:
                            if ("layout/item_menu_browsability_0".equals(tag)) {
                                return new h1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_menu_browsability is invalid. Received: "));
                            return null;
                        case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                            if ("layout/item_multi_creative_video_card_0".equals(tag)) {
                                return new i1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_multi_creative_video_card is invalid. Received: "));
                            return null;
                        case 71:
                            if ("layout/item_native_ad_view_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.j1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_native_ad_view is invalid. Received: "));
                            return null;
                        case 72:
                            if ("layout/item_nearby_rx_card_view_all_0".equals(tag)) {
                                return new k1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_nearby_rx_card_view_all is invalid. Received: "));
                            return null;
                        case 73:
                            if ("layout/item_pair_of_small_entity_tile_v2_0".equals(tag)) {
                                return new l1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_pair_of_small_entity_tile_v2 is invalid. Received: "));
                            return null;
                        case 74:
                            if ("layout/item_retry_widget_chip_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 17);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_retry_widget_chip is invalid. Received: "));
                            return null;
                        case 75:
                            if ("layout/item_search_suggestion_result_dineout_0".equals(tag)) {
                                return new n1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_suggestion_result_dineout is invalid. Received: "));
                            return null;
                        case 76:
                            if ("layout/item_search_suggestion_result_new_0".equals(tag)) {
                                return new o1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_suggestion_result_new is invalid. Received: "));
                            return null;
                        case 77:
                            if ("layout/item_stack_widget_tab_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 13);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stack_widget_tab is invalid. Received: "));
                            return null;
                        case 78:
                            if ("layout/item_stacked_image_cta_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 18);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stacked_image_cta is invalid. Received: "));
                            return null;
                        case 79:
                            if ("layout/item_stacked_widget_dineout_custom_size_image_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 14);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stacked_widget_dineout_custom_size_image is invalid. Received: "));
                            return null;
                        case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                            if ("layout/item_stacked_widget_image_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 15);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stacked_widget_image is invalid. Received: "));
                            return null;
                        case 81:
                            if ("layout/item_stacked_widget_image_progress_bar_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 16);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stacked_widget_image_progress_bar is invalid. Received: "));
                            return null;
                        case 82:
                            if ("layout/item_stacked_widget_image_square_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 17);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_stacked_widget_image_square is invalid. Received: "));
                            return null;
                        case 83:
                            if ("layout/item_swiggy_one_nba_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 18);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for item_swiggy_one_nba is invalid. Received: "));
                            return null;
                        case 84:
                            if ("layout/large_entity_tile_item_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 18);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for large_entity_tile_item is invalid. Received: "));
                            return null;
                        case 85:
                            if ("layout/large_entity_tile_item_with_background_0".equals(tag)) {
                                return new in.swiggy.android.mxn.databinding.b(gVar, view, 6);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for large_entity_tile_item_with_background is invalid. Received: "));
                            return null;
                        case 86:
                            if ("layout/large_entity_tile_widget_0".equals(tag)) {
                                return new r1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for large_entity_tile_widget is invalid. Received: "));
                            return null;
                        case 87:
                            if ("layout/layout_basic_image_card_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 19);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_basic_image_card is invalid. Received: "));
                            return null;
                        case 88:
                            if ("layout/layout_dineout_foreground_image_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 19);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dineout_foreground_image is invalid. Received: "));
                            return null;
                        case 89:
                            if ("layout/layout_dots_indicator_0".equals(tag)) {
                                return new s1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dots_indicator is invalid. Received: "));
                            return null;
                        case 90:
                            if ("layout/layout_floaty_widget_0".equals(tag)) {
                                return new t1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_floaty_widget is invalid. Received: "));
                            return null;
                        case 91:
                            if ("layout/layout_im_pdp_obd_callout_0".equals(tag)) {
                                return new u1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_pdp_obd_callout is invalid. Received: "));
                            return null;
                        case 92:
                            if ("layout/layout_item_gourmet_swiggy_one_0".equals(tag)) {
                                return new v1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_item_gourmet_swiggy_one is invalid. Received: "));
                            return null;
                        case 93:
                            if ("layout/layout_reminderwidget_v2_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_reminderwidget_v2 is invalid. Received: "));
                            return null;
                        case 94:
                            if ("layout/layout_sla_tag_0".equals(tag)) {
                                return new w1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sla_tag is invalid. Received: "));
                            return null;
                        case 95:
                            if ("layout/layout_text_suggestion_chip_0".equals(tag)) {
                                return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 21);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_text_suggestion_chip is invalid. Received: "));
                            return null;
                        case 96:
                            if ("layout/layout_timebound_offer_big_0".equals(tag)) {
                                return new x1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timebound_offer_big is invalid. Received: "));
                            return null;
                        case 97:
                            if ("layout/layout_timebound_offer_small_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 19);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timebound_offer_small is invalid. Received: "));
                            return null;
                        case 98:
                            if ("layout/offer_card_v4_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for offer_card_v4 is invalid. Received: "));
                            return null;
                        case 99:
                            if ("layout/offer_card_v5_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 21);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for offer_card_v5 is invalid. Received: "));
                            return null;
                        case 100:
                            if ("layout/oos_item_layout_0".equals(tag)) {
                                return new y1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for oos_item_layout is invalid. Received: "));
                            return null;
                    }
                }
                if (i4 == 2) {
                    switch (i3) {
                        case 101:
                            if ("layout/oos_item_view_less_layout_0".equals(tag)) {
                                return new z1(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for oos_item_view_less_layout is invalid. Received: "));
                            return null;
                        case 102:
                            if ("layout/oos_item_view_more_layout_0".equals(tag)) {
                                return new a2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for oos_item_view_more_layout is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                            if ("layout/pathway_grid_layout_0".equals(tag)) {
                                return new b2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pathway_grid_layout is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                            if ("layout/pathway_im_onboarding_0".equals(tag)) {
                                return new c2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pathway_im_onboarding is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                            if ("layout/pathway_loader_layout_0".equals(tag)) {
                                return new e2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for pathway_loader_layout is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                            if ("layout/rdp_info_masthead_layout_0".equals(tag)) {
                                return new f2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rdp_info_masthead_layout is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                            if ("layout/retry_feedback_widget_view_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 18);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for retry_feedback_widget_view is invalid. Received: "));
                            return null;
                        case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                            if ("layout/rv_events_filter_drop_down_0".equals(tag)) {
                                return new h2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for rv_events_filter_drop_down is invalid. Received: "));
                            return null;
                        case 109:
                            if ("layout/search_inline_container_card_0".equals(tag)) {
                                return new a1(gVar, view, 1);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for search_inline_container_card is invalid. Received: "));
                            return null;
                        case 110:
                            if ("layout/search_inline_suggestions_surface_0".equals(tag)) {
                                return new i2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for search_inline_suggestions_surface is invalid. Received: "));
                            return null;
                        case 111:
                            if ("layout/search_nudge_widget_view_0".equals(tag)) {
                                return new j2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for search_nudge_widget_view is invalid. Received: "));
                            return null;
                        case 112:
                            if ("layout/shopping_list_item_shimmer_0".equals(tag)) {
                                return new k2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for shopping_list_item_shimmer is invalid. Received: "));
                            return null;
                        case 113:
                            if ("layout/small_entity_tile_0".equals(tag)) {
                                return new l2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for small_entity_tile is invalid. Received: "));
                            return null;
                        case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                            if ("layout/small_entity_tile_v2_0".equals(tag)) {
                                return new m2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for small_entity_tile_v2 is invalid. Received: "));
                            return null;
                        case 115:
                            if ("layout/stacked_widget_container_0".equals(tag)) {
                                return new n2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_container is invalid. Received: "));
                            return null;
                        case 116:
                            if ("layout/stacked_widget_cta_0".equals(tag)) {
                                return new o2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_cta is invalid. Received: "));
                            return null;
                        case 117:
                            if ("layout/stacked_widget_dineout_inline_cta_0".equals(tag)) {
                                return new p2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_dineout_inline_cta is invalid. Received: "));
                            return null;
                        case 118:
                            if ("layout/stacked_widget_dineout_placeholder_item_0".equals(tag)) {
                                return new in.swiggy.android.commonapp.databinding.g(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_dineout_placeholder_item is invalid. Received: "));
                            return null;
                        case 119:
                            if ("layout/stacked_widget_food_cta_0".equals(tag)) {
                                return new q2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_food_cta is invalid. Received: "));
                            return null;
                        case 120:
                            if ("layout/stacked_widget_im_collection_placeholder_item_0".equals(tag)) {
                                return new r2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_im_collection_placeholder_item is invalid. Received: "));
                            return null;
                        case 121:
                            if ("layout/stacked_widget_im_cta_0".equals(tag)) {
                                return new s2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_im_cta is invalid. Received: "));
                            return null;
                        case ModuleDescriptor.MODULE_VERSION /* 122 */:
                            if ("layout/stacked_widget_im_gradient_cta_0".equals(tag)) {
                                return new t2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_im_gradient_cta is invalid. Received: "));
                            return null;
                        case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                            if ("layout/stacked_widget_square_tabs_v2_0".equals(tag)) {
                                return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 20);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_square_tabs_v2 is invalid. Received: "));
                            return null;
                        case 124:
                            if ("layout/stacked_widget_tab_header_0".equals(tag)) {
                                return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 22);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_widget_tab_header is invalid. Received: "));
                            return null;
                        case 125:
                            if ("layout/story_video_card_0".equals(tag)) {
                                return new u2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for story_video_card is invalid. Received: "));
                            return null;
                        case 126:
                            if ("layout/widget_card_container_0".equals(tag)) {
                                return new v2(gVar, view);
                            }
                            com.google.gson.internal.c.t(w.j(tag, "The tag for widget_card_container is invalid. Received: "));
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
        if (viewArr.length != 0 && f58249a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f58256a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
