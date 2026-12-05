package in.swiggy.android.dash;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.dash.databinding.a0;
import in.swiggy.android.dash.databinding.a1;
import in.swiggy.android.dash.databinding.b0;
import in.swiggy.android.dash.databinding.b1;
import in.swiggy.android.dash.databinding.c0;
import in.swiggy.android.dash.databinding.c1;
import in.swiggy.android.dash.databinding.d0;
import in.swiggy.android.dash.databinding.d1;
import in.swiggy.android.dash.databinding.e0;
import in.swiggy.android.dash.databinding.e1;
import in.swiggy.android.dash.databinding.f0;
import in.swiggy.android.dash.databinding.f1;
import in.swiggy.android.dash.databinding.g0;
import in.swiggy.android.dash.databinding.g1;
import in.swiggy.android.dash.databinding.h0;
import in.swiggy.android.dash.databinding.i0;
import in.swiggy.android.dash.databinding.i1;
import in.swiggy.android.dash.databinding.j0;
import in.swiggy.android.dash.databinding.j1;
import in.swiggy.android.dash.databinding.k0;
import in.swiggy.android.dash.databinding.k1;
import in.swiggy.android.dash.databinding.l0;
import in.swiggy.android.dash.databinding.l1;
import in.swiggy.android.dash.databinding.m0;
import in.swiggy.android.dash.databinding.m1;
import in.swiggy.android.dash.databinding.n0;
import in.swiggy.android.dash.databinding.n1;
import in.swiggy.android.dash.databinding.o;
import in.swiggy.android.dash.databinding.o1;
import in.swiggy.android.dash.databinding.p0;
import in.swiggy.android.dash.databinding.p1;
import in.swiggy.android.dash.databinding.q;
import in.swiggy.android.dash.databinding.q0;
import in.swiggy.android.dash.databinding.q1;
import in.swiggy.android.dash.databinding.r;
import in.swiggy.android.dash.databinding.r1;
import in.swiggy.android.dash.databinding.s;
import in.swiggy.android.dash.databinding.s0;
import in.swiggy.android.dash.databinding.s1;
import in.swiggy.android.dash.databinding.t;
import in.swiggy.android.dash.databinding.t0;
import in.swiggy.android.dash.databinding.t1;
import in.swiggy.android.dash.databinding.u;
import in.swiggy.android.dash.databinding.u1;
import in.swiggy.android.dash.databinding.v;
import in.swiggy.android.dash.databinding.v0;
import in.swiggy.android.dash.databinding.w0;
import in.swiggy.android.dash.databinding.x;
import in.swiggy.android.dash.databinding.y;
import in.swiggy.android.dash.databinding.y0;
import in.swiggy.android.dash.databinding.z0;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f40716a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(111);
        f40716a = sparseIntArray;
        sparseIntArray.put(i.activity_dash, 1);
        sparseIntArray.put(i.button_refund_received_layout, 2);
        sparseIntArray.put(i.dialog_single_action, 3);
        sparseIntArray.put(i.dialog_two_action, 4);
        sparseIntArray.put(i.fragment_additional_detail, 5);
        sparseIntArray.put(i.fragment_alternative_selection, 6);
        sparseIntArray.put(i.fragment_alternative_selection_negative, 7);
        sparseIntArray.put(i.fragment_alternative_selection_positive, 8);
        sparseIntArray.put(i.fragment_batching_callout, 9);
        sparseIntArray.put(i.fragment_bullet_text, 10);
        sparseIntArray.put(i.fragment_expanded_image, 11);
        sparseIntArray.put(i.fragment_expanded_map, 12);
        sparseIntArray.put(i.fragment_feedback, 13);
        sparseIntArray.put(i.fragment_item_detail_2, 14);
        sparseIntArray.put(i.fragment_order_details, 15);
        sparseIntArray.put(i.fragment_photos_detail, 16);
        sparseIntArray.put(i.fragment_timeline, 17);
        sparseIntArray.put(i.fragment_tracking, 18);
        sparseIntArray.put(i.item_alternative_selection, 19);
        sparseIntArray.put(i.item_bullet_text, 20);
        sparseIntArray.put(i.item_charges_info_row, 21);
        sparseIntArray.put(i.item_image_info, 22);
        sparseIntArray.put(i.item_image_plain, 23);
        sparseIntArray.put(i.item_item_confirmation_image, 24);
        sparseIntArray.put(i.item_item_detail_row, 25);
        sparseIntArray.put(i.item_item_info, 26);
        sparseIntArray.put(i.item_line_info_row, 27);
        sparseIntArray.put(i.item_otp_info_layout, 28);
        sparseIntArray.put(i.item_source_destination_info, 29);
        sparseIntArray.put(i.item_timeline_cart_confirm, 30);
        sparseIntArray.put(i.item_timeline_general, 31);
        sparseIntArray.put(i.item_timeline_generic, 32);
        sparseIntArray.put(i.item_timeline_image_card, 33);
        sparseIntArray.put(i.item_timeline_image_text_box, 34);
        sparseIntArray.put(i.item_timeline_item_confirm, 35);
        sparseIntArray.put(i.item_timeline_map, 36);
        sparseIntArray.put(i.item_timeline_order_confirm, 37);
        sparseIntArray.put(i.item_timeline_terminal, 38);
        sparseIntArray.put(i.layout_confirm_cart_payment, 39);
        sparseIntArray.put(i.layout_delivery_image_phone, 40);
        sparseIntArray.put(i.layout_icon_and_text, 41);
        sparseIntArray.put(i.layout_timeline_header, 42);
        sparseIntArray.put(i.layout_timeline_header_only_title, 43);
        sparseIntArray.put(i.layout_timeline_top_view, 44);
        sparseIntArray.put(i.layout_track_eta_layout, 45);
        sparseIntArray.put(i.layout_tracking_header, 46);
        sparseIntArray.put(i.refund_custom_dialog_layout, 47);
        sparseIntArray.put(i.refund_delayed_message_bar, 48);
        sparseIntArray.put(i.refund_details, 49);
        sparseIntArray.put(i.refund_not_received_message_layout, 50);
        sparseIntArray.put(i.refund_received_feedback_card, 51);
        sparseIntArray.put(i.refund_received_message_layout, 52);
        sparseIntArray.put(i.refund_status_card, 53);
        sparseIntArray.put(i.refund_status_error_card, 54);
        sparseIntArray.put(i.refund_timeline_state, 55);
        sparseIntArray.put(i.status_completed_layout, 56);
        sparseIntArray.put(i.status_processing_layout, 57);
        sparseIntArray.put(i.ui_component_bill_view_items, 58);
        sparseIntArray.put(i.ui_component_image_collection_view, 59);
        sparseIntArray.put(i.ui_component_image_text_with_map_popover, 60);
        sparseIntArray.put(i.ui_component_image_title_subtitle_overlay, 61);
        sparseIntArray.put(i.ui_component_image_with_map_popover, 62);
        sparseIntArray.put(i.ui_component_item_detail_view, 63);
        sparseIntArray.put(i.ui_component_item_image_collection_view, 64);
        sparseIntArray.put(i.ui_component_map_timeline, 65);
        sparseIntArray.put(i.ui_component_padding_seperator, 66);
        sparseIntArray.put(i.ui_component_payment_view, 67);
        sparseIntArray.put(i.ui_component_text_de_call, 68);
        sparseIntArray.put(i.ui_component_text_gif, 69);
        sparseIntArray.put(i.ui_component_text_label, 70);
        sparseIntArray.put(i.ui_component_text_label_center, 71);
        sparseIntArray.put(i.ui_component_view_options, 72);
        sparseIntArray.put(i.view_classification_header, 73);
        sparseIntArray.put(i.view_custom_items_label, 74);
        sparseIntArray.put(i.view_dash_divider, 75);
        sparseIntArray.put(i.view_dashed_divider, 76);
        sparseIntArray.put(i.view_decorated_card, 77);
        sparseIntArray.put(i.view_decorated_card_bullet, 78);
        sparseIntArray.put(i.view_disposition_item, 79);
        sparseIntArray.put(i.view_extra_large_card, 80);
        sparseIntArray.put(i.view_extra_large_card_bullet_point, 81);
        sparseIntArray.put(i.view_feedback_item, 82);
        sparseIntArray.put(i.view_item_total, 83);
        sparseIntArray.put(i.view_large_card, 84);
        sparseIntArray.put(i.view_media_collection_card, 85);
        sparseIntArray.put(i.view_media_image_card, 86);
        sparseIntArray.put(i.view_media_video_card, 87);
        sparseIntArray.put(i.view_order_detail_additional_detail, 88);
        sparseIntArray.put(i.view_order_detail_attachment, 89);
        sparseIntArray.put(i.view_order_details_cancelled_connector, 90);
        sparseIntArray.put(i.view_order_details_connector, 91);
        sparseIntArray.put(i.view_order_details_endpoint, 92);
        sparseIntArray.put(i.view_order_details_endpoint_loading, 93);
        sparseIntArray.put(i.view_order_details_seaparator, 94);
        sparseIntArray.put(i.view_order_details_section_header, 95);
        sparseIntArray.put(i.view_order_details_section_header_loading, 96);
        sparseIntArray.put(i.view_order_details_summary, 97);
        sparseIntArray.put(i.view_order_details_summary_loading, 98);
        sparseIntArray.put(i.view_order_item, 99);
        sparseIntArray.put(i.view_order_item_loading, 100);
        sparseIntArray.put(i.view_order_status_cancelled, 101);
        sparseIntArray.put(i.view_payment_summary, 102);
        sparseIntArray.put(i.view_payment_summary_loading, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        sparseIntArray.put(i.view_pricing_item, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        sparseIntArray.put(i.view_pricing_item_loading, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        sparseIntArray.put(i.view_pull_up, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(i.view_small_card, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        sparseIntArray.put(i.view_spacer, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        sparseIntArray.put(i.view_track_card_loading, 109);
        sparseIntArray.put(i.view_track_status_loading, 110);
        sparseIntArray.put(i.view_web_loading, 111);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f40716a.get(i2);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            kotlinx.io.a.s("view must have a tag");
            return null;
        }
        int i4 = (i3 - 1) / 50;
        if (i4 == 0) {
            switch (i3) {
                case 1:
                    if ("layout/activity_dash_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for activity_dash is invalid. Received: "));
                    return null;
                case 2:
                    if ("layout/button_refund_received_layout_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for button_refund_received_layout is invalid. Received: "));
                    return null;
                case 3:
                    if ("layout/dialog_single_action_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dialog_single_action is invalid. Received: "));
                    return null;
                case 4:
                    if ("layout/dialog_two_action_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dialog_two_action is invalid. Received: "));
                    return null;
                case 5:
                    if ("layout/fragment_additional_detail_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_additional_detail is invalid. Received: "));
                    return null;
                case 6:
                    if ("layout/fragment_alternative_selection_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.f(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_alternative_selection is invalid. Received: "));
                    return null;
                case 7:
                    if ("layout/fragment_alternative_selection_negative_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.g(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_alternative_selection_negative is invalid. Received: "));
                    return null;
                case 8:
                    if ("layout/fragment_alternative_selection_positive_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.h(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_alternative_selection_positive is invalid. Received: "));
                    return null;
                case 9:
                    if ("layout/fragment_batching_callout_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.i(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_batching_callout is invalid. Received: "));
                    return null;
                case 10:
                    if ("layout/fragment_bullet_text_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.d(gVar, view, 14);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_bullet_text is invalid. Received: "));
                    return null;
                case 11:
                    if ("layout/fragment_expanded_image_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.j(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_expanded_image is invalid. Received: "));
                    return null;
                case 12:
                    if ("layout/fragment_expanded_map_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.l(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_expanded_map is invalid. Received: "));
                    return null;
                case 13:
                    if ("layout/fragment_feedback_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.n(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_feedback is invalid. Received: "));
                    return null;
                case 14:
                    if ("layout/fragment_item_detail_2_0".equals(tag)) {
                        return new o(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_item_detail_2 is invalid. Received: "));
                    return null;
                case 15:
                    if ("layout/fragment_order_details_0".equals(tag)) {
                        return new q(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_order_details is invalid. Received: "));
                    return null;
                case 16:
                    if ("layout/fragment_photos_detail_0".equals(tag)) {
                        return new r(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_photos_detail is invalid. Received: "));
                    return null;
                case 17:
                    if ("layout/fragment_timeline_0".equals(tag)) {
                        return new s(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_timeline is invalid. Received: "));
                    return null;
                case 18:
                    if ("layout/fragment_tracking_0".equals(tag)) {
                        return new t(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_tracking is invalid. Received: "));
                    return null;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    if ("layout/item_alternative_selection_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 6);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_alternative_selection is invalid. Received: "));
                    return null;
                case 20:
                    if ("layout/item_bullet_text_0".equals(tag)) {
                        return new u(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_bullet_text is invalid. Received: "));
                    return null;
                case 21:
                    if ("layout/item_charges_info_row_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 7);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_charges_info_row is invalid. Received: "));
                    return null;
                case 22:
                    if ("layout/item_image_info_0".equals(tag)) {
                        return new v(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_image_info is invalid. Received: "));
                    return null;
                case 23:
                    if ("layout/item_image_plain_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.d(gVar, view, 15);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_image_plain is invalid. Received: "));
                    return null;
                case 24:
                    if ("layout/item_item_confirmation_image_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 4);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_item_confirmation_image is invalid. Received: "));
                    return null;
                case 25:
                    if ("layout/item_item_detail_row_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 8);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_item_detail_row is invalid. Received: "));
                    return null;
                case 26:
                    if ("layout/item_item_info_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.e(gVar, view, 15);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_item_info is invalid. Received: "));
                    return null;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    if ("layout/item_line_info_row_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 5);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_line_info_row is invalid. Received: "));
                    return null;
                case 28:
                    if ("layout/item_otp_info_layout_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.w(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_otp_info_layout is invalid. Received: "));
                    return null;
                case 29:
                    if ("layout/item_source_destination_info_0".equals(tag)) {
                        return new e7(gVar, view, 1);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_source_destination_info is invalid. Received: "));
                    return null;
                case 30:
                    if ("layout/item_timeline_cart_confirm_0".equals(tag)) {
                        return new x(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_cart_confirm is invalid. Received: "));
                    return null;
                case 31:
                    if ("layout/item_timeline_general_0".equals(tag)) {
                        return new y(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_general is invalid. Received: "));
                    return null;
                case 32:
                    if ("layout/item_timeline_generic_0".equals(tag)) {
                        return new in.swiggy.android.dash.databinding.z(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_generic is invalid. Received: "));
                    return null;
                case 33:
                    if ("layout/item_timeline_image_card_0".equals(tag)) {
                        return new a0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_image_card is invalid. Received: "));
                    return null;
                case 34:
                    if ("layout/item_timeline_image_text_box_0".equals(tag)) {
                        return new b0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_image_text_box is invalid. Received: "));
                    return null;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    if ("layout/item_timeline_item_confirm_0".equals(tag)) {
                        return new c0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_item_confirm is invalid. Received: "));
                    return null;
                case 36:
                    if ("layout/item_timeline_map_0".equals(tag)) {
                        return new d0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_map is invalid. Received: "));
                    return null;
                case 37:
                    if ("layout/item_timeline_order_confirm_0".equals(tag)) {
                        return new e0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_order_confirm is invalid. Received: "));
                    return null;
                case 38:
                    if ("layout/item_timeline_terminal_0".equals(tag)) {
                        return new f0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_timeline_terminal is invalid. Received: "));
                    return null;
                case 39:
                    if ("layout/layout_confirm_cart_payment_0".equals(tag)) {
                        return new g0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_confirm_cart_payment is invalid. Received: "));
                    return null;
                case 40:
                    if ("layout/layout_delivery_image_phone_0".equals(tag)) {
                        return new h0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_delivery_image_phone is invalid. Received: "));
                    return null;
                case RequestError.NO_DEV_KEY /* 41 */:
                    if ("layout/layout_icon_and_text_0".equals(tag)) {
                        return new i0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_icon_and_text is invalid. Received: "));
                    return null;
                case 42:
                    if ("layout/layout_timeline_header_0".equals(tag)) {
                        return new j0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timeline_header is invalid. Received: "));
                    return null;
                case 43:
                    if ("layout/layout_timeline_header_only_title_0".equals(tag)) {
                        return new k0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timeline_header_only_title is invalid. Received: "));
                    return null;
                case 44:
                    if ("layout/layout_timeline_top_view_0".equals(tag)) {
                        return new l0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_timeline_top_view is invalid. Received: "));
                    return null;
                case 45:
                    if ("layout/layout_track_eta_layout_0".equals(tag)) {
                        return new m0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_track_eta_layout is invalid. Received: "));
                    return null;
                case 46:
                    if ("layout/layout_tracking_header_0".equals(tag)) {
                        return new n0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_tracking_header is invalid. Received: "));
                    return null;
                case 47:
                    if ("layout/refund_custom_dialog_layout_0".equals(tag)) {
                        return new p0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for refund_custom_dialog_layout is invalid. Received: "));
                    return null;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    if ("layout/refund_delayed_message_bar_0".equals(tag)) {
                        return new q0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for refund_delayed_message_bar is invalid. Received: "));
                    return null;
                case 49:
                    if ("layout/refund_details_0".equals(tag)) {
                        return new s0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for refund_details is invalid. Received: "));
                    return null;
                case 50:
                    if ("layout/refund_not_received_message_layout_0".equals(tag)) {
                        return new t0(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for refund_not_received_message_layout is invalid. Received: "));
                    return null;
                default:
                    return null;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                return null;
            }
            switch (i3) {
                case 101:
                    if ("layout/view_order_status_cancelled_0".equals(tag)) {
                        return new q1(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_status_cancelled is invalid. Received: "));
                    return null;
                case 102:
                    if ("layout/view_payment_summary_0".equals(tag)) {
                        return new r1(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_payment_summary is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    if ("layout/view_payment_summary_loading_0".equals(tag)) {
                        return new s1(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_payment_summary_loading is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    if ("layout/view_pricing_item_0".equals(tag)) {
                        return new u3(gVar, view, 8);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_pricing_item is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    if ("layout/view_pricing_item_loading_0".equals(tag)) {
                        return new t1(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_pricing_item_loading is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    if ("layout/view_pull_up_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 9);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_pull_up is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    if ("layout/view_small_card_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 7);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_small_card is invalid. Received: "));
                    return null;
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    if ("layout/view_spacer_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.e(gVar, view, 22);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_spacer is invalid. Received: "));
                    return null;
                case 109:
                    if ("layout/view_track_card_loading_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 10);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_track_card_loading is invalid. Received: "));
                    return null;
                case 110:
                    if ("layout/view_track_status_loading_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 11);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_track_status_loading is invalid. Received: "));
                    return null;
                case 111:
                    if ("layout/view_web_loading_0".equals(tag)) {
                        return new u1(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_web_loading is invalid. Received: "));
                    return null;
                default:
                    return null;
            }
        }
        switch (i3) {
            case 51:
                if ("layout/refund_received_feedback_card_0".equals(tag)) {
                    return new v0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for refund_received_feedback_card is invalid. Received: "));
                return null;
            case 52:
                if ("layout/refund_received_message_layout_0".equals(tag)) {
                    return new w0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for refund_received_message_layout is invalid. Received: "));
                return null;
            case 53:
                if ("layout/refund_status_card_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 10);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for refund_status_card is invalid. Received: "));
                return null;
            case 54:
                if ("layout/refund_status_error_card_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 11);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for refund_status_error_card is invalid. Received: "));
                return null;
            case 55:
                if ("layout/refund_timeline_state_0".equals(tag)) {
                    return new y0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for refund_timeline_state is invalid. Received: "));
                return null;
            case 56:
                if ("layout/status_completed_layout_0".equals(tag)) {
                    return new z0(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for status_completed_layout is invalid. Received: "));
                return null;
            case 57:
                if ("layout/status_processing_layout_0".equals(tag)) {
                    return new a1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for status_processing_layout is invalid. Received: "));
                return null;
            case 58:
                if ("layout/ui_component_bill_view_items_0".equals(tag)) {
                    return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 5);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_bill_view_items is invalid. Received: "));
                return null;
            case 59:
                if ("layout/ui_component_image_collection_view_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 16);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_image_collection_view is invalid. Received: "));
                return null;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                if ("layout/ui_component_image_text_with_map_popover_0".equals(tag)) {
                    return new b1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_image_text_with_map_popover is invalid. Received: "));
                return null;
            case 61:
                if ("layout/ui_component_image_title_subtitle_overlay_0".equals(tag)) {
                    return new c1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_image_title_subtitle_overlay is invalid. Received: "));
                return null;
            case 62:
                if ("layout/ui_component_image_with_map_popover_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 12);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_image_with_map_popover is invalid. Received: "));
                return null;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                if ("layout/ui_component_item_detail_view_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 17);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_item_detail_view is invalid. Received: "));
                return null;
            case 64:
                if ("layout/ui_component_item_image_collection_view_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 16);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_item_image_collection_view is invalid. Received: "));
                return null;
            case 65:
                if ("layout/ui_component_map_timeline_0".equals(tag)) {
                    return new u3(gVar, view, 4);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_map_timeline is invalid. Received: "));
                return null;
            case 66:
                if ("layout/ui_component_padding_seperator_0".equals(tag)) {
                    return new u3(gVar, view, 5);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_padding_seperator is invalid. Received: "));
                return null;
            case 67:
                if ("layout/ui_component_payment_view_0".equals(tag)) {
                    return new d1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_payment_view is invalid. Received: "));
                return null;
            case 68:
                if ("layout/ui_component_text_de_call_0".equals(tag)) {
                    return new e1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_text_de_call is invalid. Received: "));
                return null;
            case 69:
                if ("layout/ui_component_text_gif_0".equals(tag)) {
                    return new u3(gVar, view, 6);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_text_gif is invalid. Received: "));
                return null;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                if ("layout/ui_component_text_label_0".equals(tag)) {
                    return new f1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_text_label is invalid. Received: "));
                return null;
            case 71:
                if ("layout/ui_component_text_label_center_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 18);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_text_label_center is invalid. Received: "));
                return null;
            case 72:
                if ("layout/ui_component_view_options_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 17);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for ui_component_view_options is invalid. Received: "));
                return null;
            case 73:
                if ("layout/view_classification_header_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 18);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_classification_header is invalid. Received: "));
                return null;
            case 74:
                if ("layout/view_custom_items_label_0".equals(tag)) {
                    return new in.swiggy.android.commonapp.databinding.g(gVar, view, 6);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_custom_items_label is invalid. Received: "));
                return null;
            case 75:
                if ("layout/view_dash_divider_0".equals(tag)) {
                    return new g1(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_dash_divider is invalid. Received: "));
                return null;
            case 76:
                if ("layout/view_dashed_divider_0".equals(tag)) {
                    return new g1(gVar, view, 1);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_dashed_divider is invalid. Received: "));
                return null;
            case 77:
                if ("layout/view_decorated_card_0".equals(tag)) {
                    return new e7(gVar, view, 2);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_decorated_card is invalid. Received: "));
                return null;
            case 78:
                if ("layout/view_decorated_card_bullet_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 19);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_decorated_card_bullet is invalid. Received: "));
                return null;
            case 79:
                if ("layout/view_disposition_item_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 13);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_disposition_item is invalid. Received: "));
                return null;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                if ("layout/view_extra_large_card_0".equals(tag)) {
                    return new e7(gVar, view, 3);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_extra_large_card is invalid. Received: "));
                return null;
            case 81:
                if ("layout/view_extra_large_card_bullet_point_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.d(gVar, view, 19);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_extra_large_card_bullet_point is invalid. Received: "));
                return null;
            case 82:
                if ("layout/view_feedback_item_0".equals(tag)) {
                    return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 6);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_feedback_item is invalid. Received: "));
                return null;
            case 83:
                if ("layout/view_item_total_0".equals(tag)) {
                    return new i1(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_item_total is invalid. Received: "));
                return null;
            case 84:
                if ("layout/view_large_card_0".equals(tag)) {
                    return new j1(gVar, view, 0);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_large_card is invalid. Received: "));
                return null;
            case 85:
                if ("layout/view_media_collection_card_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 14);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_media_collection_card is invalid. Received: "));
                return null;
            case 86:
                if ("layout/view_media_image_card_0".equals(tag)) {
                    return new in.swiggy.android.commonapp.databinding.y(gVar, view, 1);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_media_image_card is invalid. Received: "));
                return null;
            case 87:
                if ("layout/view_media_video_card_0".equals(tag)) {
                    return new in.swiggy.android.commonapp.databinding.y(gVar, view, 2);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_media_video_card is invalid. Received: "));
                return null;
            case 88:
                if ("layout/view_order_detail_additional_detail_0".equals(tag)) {
                    return new u3(gVar, view, 7);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_detail_additional_detail is invalid. Received: "));
                return null;
            case 89:
                if ("layout/view_order_detail_attachment_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 20);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_detail_attachment is invalid. Received: "));
                return null;
            case 90:
                if ("layout/view_order_details_cancelled_connector_0".equals(tag)) {
                    return new k1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_cancelled_connector is invalid. Received: "));
                return null;
            case 91:
                if ("layout/view_order_details_connector_0".equals(tag)) {
                    return new in.swiggy.android.commonapp.databinding.g(gVar, view, 7);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_connector is invalid. Received: "));
                return null;
            case 92:
                if ("layout/view_order_details_endpoint_0".equals(tag)) {
                    return new l1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_endpoint is invalid. Received: "));
                return null;
            case 93:
                if ("layout/view_order_details_endpoint_loading_0".equals(tag)) {
                    return new m1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_endpoint_loading is invalid. Received: "));
                return null;
            case 94:
                if ("layout/view_order_details_seaparator_0".equals(tag)) {
                    return new g1(gVar, view, 2);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_seaparator is invalid. Received: "));
                return null;
            case 95:
                if ("layout/view_order_details_section_header_0".equals(tag)) {
                    return new in.swiggy.android.blpathways.databinding.e(gVar, view, 21);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_section_header is invalid. Received: "));
                return null;
            case 96:
                if ("layout/view_order_details_section_header_loading_0".equals(tag)) {
                    return new in.swiggy.android.commonapp.databinding.g(gVar, view, 8);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_section_header_loading is invalid. Received: "));
                return null;
            case 97:
                if ("layout/view_order_details_summary_0".equals(tag)) {
                    return new n1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_summary is invalid. Received: "));
                return null;
            case 98:
                if ("layout/view_order_details_summary_loading_0".equals(tag)) {
                    return new o1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_details_summary_loading is invalid. Received: "));
                return null;
            case 99:
                if ("layout/view_order_item_0".equals(tag)) {
                    return new com.example.widget_inline_filters.databinding.a(gVar, view, 15);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_item is invalid. Received: "));
                return null;
            case 100:
                if ("layout/view_order_item_loading_0".equals(tag)) {
                    return new p1(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_order_item_loading is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f40716a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) d.f40780a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
