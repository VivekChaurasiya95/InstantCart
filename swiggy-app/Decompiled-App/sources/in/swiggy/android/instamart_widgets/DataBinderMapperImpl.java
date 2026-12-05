package in.swiggy.android.instamart_widgets;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.clusterwidget.databinding.j;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.commonapp.databinding.i0;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.instamart_widgets.databinding.k;
import in.swiggy.android.instamart_widgets.databinding.l;
import in.swiggy.android.instamart_widgets.databinding.m;
import in.swiggy.android.instamart_widgets.databinding.n;
import in.swiggy.android.instamart_widgets.databinding.o;
import in.swiggy.android.instamart_widgets.databinding.p;
import in.swiggy.android.instamart_widgets.databinding.q;
import in.swiggy.android.instamart_widgets.databinding.r;
import in.swiggy.android.instamart_widgets.databinding.s;
import in.swiggy.android.instamart_widgets.databinding.t;
import in.swiggy.android.instamart_widgets.databinding.u;
import in.swiggy.android.instamart_widgets.databinding.v;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f54479a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(41);
        f54479a = sparseIntArray;
        sparseIntArray.put(f.action_card_layout, 1);
        sparseIntArray.put(f.color_variant_item, 2);
        sparseIntArray.put(f.color_variant_layout, 3);
        sparseIntArray.put(f.description_image, 4);
        sparseIntArray.put(f.description_section_divider, 5);
        sparseIntArray.put(f.description_text, 6);
        sparseIntArray.put(f.external_info_layout, 7);
        sparseIntArray.put(f.grid_inline_product_collection_section, 8);
        sparseIntArray.put(f.grid_inline_product_collection_section_dw, 9);
        sparseIntArray.put(f.im_offer_pannel_item_v2, 10);
        sparseIntArray.put(f.im_pdp_offer_card_layout, 11);
        sparseIntArray.put(f.im_pdp_price_header_layout, 12);
        sparseIntArray.put(f.image_variant_item, 13);
        sparseIntArray.put(f.image_variant_layout, 14);
        sparseIntArray.put(f.include_featured_products_rail, 15);
        sparseIntArray.put(f.info_layout, 16);
        sparseIntArray.put(f.info_widget_layout, 17);
        sparseIntArray.put(f.inline_banner_header_strip, 18);
        sparseIntArray.put(f.inline_banner_layout, 19);
        sparseIntArray.put(f.inline_banner_section_header, 20);
        sparseIntArray.put(f.inline_banner_sponsored_header, 21);
        sparseIntArray.put(f.item_featured_products_highlight, 22);
        sparseIntArray.put(f.item_instaup_feature, 23);
        sparseIntArray.put(f.item_user_pass_widget, 24);
        sparseIntArray.put(f.layout_cross_sell_item, 25);
        sparseIntArray.put(f.layout_im_feedback, 26);
        sparseIntArray.put(f.layout_im_pdp_offer_panels, 27);
        sparseIntArray.put(f.layout_native_grid_shimmer, 28);
        sparseIntArray.put(f.layout_offer_panel_item, 29);
        sparseIntArray.put(f.layout_product_details_cta, 30);
        sparseIntArray.put(f.multivariant_layout, 31);
        sparseIntArray.put(f.oos_layout, 32);
        sparseIntArray.put(f.quantity_variant_item, 33);
        sparseIntArray.put(f.quantity_variant_layout, 34);
        sparseIntArray.put(f.search_no_filter_items, 35);
        sparseIntArray.put(f.size_variant_item, 36);
        sparseIntArray.put(f.size_variant_layout, 37);
        sparseIntArray.put(f.srp_shimmer_layout_ai, 38);
        sparseIntArray.put(f.table_layout, 39);
        sparseIntArray.put(f.table_row_item, 40);
        sparseIntArray.put(f.widget_header, 41);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(31);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f54479a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/action_card_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for action_card_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/color_variant_item_0".equals(tag)) {
                            return new j(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for color_variant_item is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/color_variant_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for color_variant_layout is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/description_image_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for description_image is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/description_section_divider_0".equals(tag)) {
                            return new i0(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for description_section_divider is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/description_text_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for description_text is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/external_info_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for external_info_layout is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/grid_inline_product_collection_section_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_inline_product_collection_section is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/grid_inline_product_collection_section_dw_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_inline_product_collection_section_dw is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/im_offer_pannel_item_v2_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_offer_pannel_item_v2 is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/im_pdp_offer_card_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_offer_card_layout is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/im_pdp_price_header_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_price_header_layout is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/image_variant_item_0".equals(tag)) {
                            return new y(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for image_variant_item is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/image_variant_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for image_variant_layout is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/include_featured_products_rail_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for include_featured_products_rail is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/info_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.j(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for info_layout is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/info_widget_layout_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for info_widget_layout is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/inline_banner_header_strip_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for inline_banner_header_strip is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/inline_banner_layout_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for inline_banner_layout is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/inline_banner_section_header_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 25);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for inline_banner_section_header is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/inline_banner_sponsored_header_0".equals(tag)) {
                            return new j(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for inline_banner_sponsored_header is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/item_featured_products_highlight_0".equals(tag)) {
                            return new u3(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_featured_products_highlight is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/item_instaup_feature_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_instaup_feature is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/item_user_pass_widget_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_user_pass_widget is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/layout_cross_sell_item_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_cross_sell_item is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/layout_im_feedback_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_feedback is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/layout_im_pdp_offer_panels_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_pdp_offer_panels is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/layout_native_grid_shimmer_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_native_grid_shimmer is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/layout_offer_panel_item_0".equals(tag)) {
                            return new u3(gVar, view, 25);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_offer_panel_item is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/layout_product_details_cta_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_product_details_cta is invalid. Received: "));
                        return null;
                    case 31:
                        if ("layout/multivariant_layout_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for multivariant_layout is invalid. Received: "));
                        return null;
                    case 32:
                        if ("layout/oos_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for oos_layout is invalid. Received: "));
                        return null;
                    case 33:
                        if ("layout/quantity_variant_item_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for quantity_variant_item is invalid. Received: "));
                        return null;
                    case 34:
                        if ("layout/quantity_variant_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for quantity_variant_layout is invalid. Received: "));
                        return null;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        if ("layout/search_no_filter_items_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_no_filter_items is invalid. Received: "));
                        return null;
                    case 36:
                        if ("layout/size_variant_item_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for size_variant_item is invalid. Received: "));
                        return null;
                    case 37:
                        if ("layout/size_variant_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for size_variant_layout is invalid. Received: "));
                        return null;
                    case 38:
                        if ("layout/srp_shimmer_layout_ai_0".equals(tag)) {
                            return new u3(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for srp_shimmer_layout_ai is invalid. Received: "));
                        return null;
                    case 39:
                        if ("layout/table_layout_0".equals(tag)) {
                            return new e7(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for table_layout is invalid. Received: "));
                        return null;
                    case 40:
                        if ("layout/table_row_item_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for table_row_item is invalid. Received: "));
                        return null;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        if ("layout/widget_header_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for widget_header is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f54479a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f54480a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
