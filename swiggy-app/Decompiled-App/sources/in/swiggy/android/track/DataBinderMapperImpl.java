package in.swiggy.android.track;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.track.databinding.a0;
import in.swiggy.android.track.databinding.b0;
import in.swiggy.android.track.databinding.d0;
import in.swiggy.android.track.databinding.e0;
import in.swiggy.android.track.databinding.f0;
import in.swiggy.android.track.databinding.g0;
import in.swiggy.android.track.databinding.h0;
import in.swiggy.android.track.databinding.i0;
import in.swiggy.android.track.databinding.j0;
import in.swiggy.android.track.databinding.k0;
import in.swiggy.android.track.databinding.l0;
import in.swiggy.android.track.databinding.n0;
import in.swiggy.android.track.databinding.r;
import in.swiggy.android.track.databinding.s;
import in.swiggy.android.track.databinding.t;
import in.swiggy.android.track.databinding.u;
import in.swiggy.android.track.databinding.v;
import in.swiggy.android.track.databinding.x;
import in.swiggy.android.track.databinding.y;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f66157a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(50);
        f66157a = sparseIntArray;
        sparseIntArray.put(k.activity_track_order, 1);
        sparseIntArray.put(k.callout_widget_header_layout, 2);
        sparseIntArray.put(k.callout_widget_item_layout, 3);
        sparseIntArray.put(k.dummy_item_placeholder, 4);
        sparseIntArray.put(k.fragment_address_change_confirm_dialog, 5);
        sparseIntArray.put(k.fragment_address_change_decline_bottom_sheet, 6);
        sparseIntArray.put(k.fragment_edit_receiver_details, 7);
        sparseIntArray.put(k.fragment_relay_info_half_card, 8);
        sparseIntArray.put(k.fragment_track_order_v4, 9);
        sparseIntArray.put(k.fragment_track_quick_action_half_card, 10);
        sparseIntArray.put(k.instamart_track_cart_crouton, 11);
        sparseIntArray.put(k.item_ads_marker_fab, 12);
        sparseIntArray.put(k.item_images_layout, 13);
        sparseIntArray.put(k.item_track_ad_placeholder_wrapper, 14);
        sparseIntArray.put(k.item_track_dw_ads_layout, 15);
        sparseIntArray.put(k.item_track_empty_space_layout, 16);
        sparseIntArray.put(k.item_track_image_ads_layout, 17);
        sparseIntArray.put(k.item_track_lottie_ads_layout, 18);
        sparseIntArray.put(k.item_track_video_ads_layout, 19);
        sparseIntArray.put(k.map_overlay_item, 20);
        sparseIntArray.put(k.map_overlay_layout, 21);
        sparseIntArray.put(k.order_item, 22);
        sparseIntArray.put(k.order_item_header, 23);
        sparseIntArray.put(k.order_item_summary, 24);
        sparseIntArray.put(k.order_item_summary_half_card, 25);
        sparseIntArray.put(k.pharma_callout_widget_layout, 26);
        sparseIntArray.put(k.rating_half_card, 27);
        sparseIntArray.put(k.track_actionable_info_item_layout, 28);
        sparseIntArray.put(k.track_actionable_info_item_v2_layout, 29);
        sparseIntArray.put(k.track_actionable_info_panel_layout, 30);
        sparseIntArray.put(k.track_critical_comms_widget_layout, 31);
        sparseIntArray.put(k.track_faq_v2_item_layout, 32);
        sparseIntArray.put(k.track_faq_v2_widget_layout, 33);
        sparseIntArray.put(k.track_fyi_scrollable_widget, 34);
        sparseIntArray.put(k.track_immersive_ads_container, 35);
        sparseIntArray.put(k.track_nba_widget_layout, 36);
        sparseIntArray.put(k.track_obd_item_layout, 37);
        sparseIntArray.put(k.track_obd_listing_layout, 38);
        sparseIntArray.put(k.track_order_items_callout_widget, 39);
        sparseIntArray.put(k.track_savings_widget, 40);
        sparseIntArray.put(k.track_status_widget_layout, 41);
        sparseIntArray.put(k.track_tab_tooltip, 42);
        sparseIntArray.put(k.track_v4_bottom_sticky_widget, 43);
        sparseIntArray.put(k.track_v4_error_layout, 44);
        sparseIntArray.put(k.track_v4_map_placeholder_image, 45);
        sparseIntArray.put(k.track_v4_toolbar, 46);
        sparseIntArray.put(k.track_v4_toolbar_tab_container, 47);
        sparseIntArray.put(k.track_video_ads_clipped_content, 48);
        sparseIntArray.put(k.track_video_ads_direct_content, 49);
        sparseIntArray.put(k.view_critical_comms_widget, 50);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(37);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.overlays.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f66157a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_track_order_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_track_order is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/callout_widget_header_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for callout_widget_header_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/callout_widget_item_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.m(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for callout_widget_item_layout is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dummy_item_placeholder_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dummy_item_placeholder is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/fragment_address_change_confirm_dialog_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_address_change_confirm_dialog is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/fragment_address_change_decline_bottom_sheet_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_address_change_decline_bottom_sheet is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/fragment_edit_receiver_details_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_edit_receiver_details is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/fragment_relay_info_half_card_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_relay_info_half_card is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/fragment_track_order_v4_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_track_order_v4 is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/fragment_track_quick_action_half_card_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_track_quick_action_half_card is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/instamart_track_cart_crouton_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for instamart_track_cart_crouton is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_ads_marker_fab_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_ads_marker_fab is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/item_images_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_images_layout is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/item_track_ad_placeholder_wrapper_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_ad_placeholder_wrapper is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/item_track_dw_ads_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.m(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_dw_ads_layout is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/item_track_empty_space_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_empty_space_layout is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/item_track_image_ads_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_image_ads_layout is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/item_track_lottie_ads_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_lottie_ads_layout is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/item_track_video_ads_layout_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_track_video_ads_layout is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/map_overlay_item_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for map_overlay_item is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/map_overlay_layout_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for map_overlay_layout is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/order_item_0".equals(tag)) {
                            return new c0(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for order_item is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/order_item_header_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for order_item_header is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/order_item_summary_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for order_item_summary is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/order_item_summary_half_card_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for order_item_summary_half_card is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/pharma_callout_widget_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for pharma_callout_widget_layout is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/rating_half_card_0".equals(tag)) {
                            return new x(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rating_half_card is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/track_actionable_info_item_layout_0".equals(tag)) {
                            return new y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_actionable_info_item_layout is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/track_actionable_info_item_v2_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.z(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_actionable_info_item_v2_layout is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/track_actionable_info_panel_layout_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_actionable_info_panel_layout is invalid. Received: "));
                        return null;
                    case 31:
                        if ("layout/track_critical_comms_widget_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_critical_comms_widget_layout is invalid. Received: "));
                        return null;
                    case 32:
                        if ("layout/track_faq_v2_item_layout_0".equals(tag)) {
                            return new a0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_faq_v2_item_layout is invalid. Received: "));
                        return null;
                    case 33:
                        if ("layout/track_faq_v2_widget_layout_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_faq_v2_widget_layout is invalid. Received: "));
                        return null;
                    case 34:
                        if ("layout/track_fyi_scrollable_widget_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_fyi_scrollable_widget is invalid. Received: "));
                        return null;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        if ("layout/track_immersive_ads_container_0".equals(tag)) {
                            return new b0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_immersive_ads_container is invalid. Received: "));
                        return null;
                    case 36:
                        if ("layout/track_nba_widget_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_nba_widget_layout is invalid. Received: "));
                        return null;
                    case 37:
                        if ("layout/track_obd_item_layout_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.i(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_obd_item_layout is invalid. Received: "));
                        return null;
                    case 38:
                        if ("layout/track_obd_listing_layout_0".equals(tag)) {
                            return new in.swiggy.android.track.databinding.c0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_obd_listing_layout is invalid. Received: "));
                        return null;
                    case 39:
                        if ("layout/track_order_items_callout_widget_0".equals(tag)) {
                            return new c0(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_order_items_callout_widget is invalid. Received: "));
                        return null;
                    case 40:
                        if ("layout/track_savings_widget_0".equals(tag)) {
                            return new d0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_savings_widget is invalid. Received: "));
                        return null;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        if ("layout/track_status_widget_layout_0".equals(tag)) {
                            return new e0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_status_widget_layout is invalid. Received: "));
                        return null;
                    case 42:
                        if ("layout/track_tab_tooltip_0".equals(tag)) {
                            return new f0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_tab_tooltip is invalid. Received: "));
                        return null;
                    case 43:
                        if ("layout/track_v4_bottom_sticky_widget_0".equals(tag)) {
                            return new g0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_v4_bottom_sticky_widget is invalid. Received: "));
                        return null;
                    case 44:
                        if ("layout/track_v4_error_layout_0".equals(tag)) {
                            return new h0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_v4_error_layout is invalid. Received: "));
                        return null;
                    case 45:
                        if ("layout/track_v4_map_placeholder_image_0".equals(tag)) {
                            return new i0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_v4_map_placeholder_image is invalid. Received: "));
                        return null;
                    case 46:
                        if ("layout/track_v4_toolbar_0".equals(tag)) {
                            return new j0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_v4_toolbar is invalid. Received: "));
                        return null;
                    case 47:
                        if ("layout/track_v4_toolbar_tab_container_0".equals(tag)) {
                            return new k0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_v4_toolbar_tab_container is invalid. Received: "));
                        return null;
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        if ("layout/track_video_ads_clipped_content_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_video_ads_clipped_content is invalid. Received: "));
                        return null;
                    case 49:
                        if ("layout/track_video_ads_direct_content_0".equals(tag)) {
                            return new l0(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for track_video_ads_direct_content is invalid. Received: "));
                        return null;
                    case 50:
                        if ("layout/view_critical_comms_widget_0".equals(tag)) {
                            return new n0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_critical_comms_widget is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f66157a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f66158a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
