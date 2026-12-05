package in.swiggy.android.imPdp;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.imPdp.databinding.q;
import in.swiggy.android.imPdp.databinding.r;
import in.swiggy.android.imPdp.databinding.s;
import in.swiggy.android.imPdp.databinding.t;
import in.swiggy.android.imPdp.databinding.u;
import in.swiggy.android.imPdp.databinding.v;
import in.swiggy.android.imPdp.databinding.x;
import in.swiggy.android.imPdp.databinding.y;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f52729a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(29);
        f52729a = sparseIntArray;
        sparseIntArray.put(n.fragment_gift_card_customization_hybrid, 1);
        sparseIntArray.put(n.im_pdp_activity, 2);
        sparseIntArray.put(n.im_pdp_content_header_v2, 3);
        sparseIntArray.put(n.im_pdp_footer_item, 4);
        sparseIntArray.put(n.im_pdp_fragment, 5);
        sparseIntArray.put(n.im_pdp_image_header_container, 6);
        sparseIntArray.put(n.im_pdp_insta_anchor, 7);
        sparseIntArray.put(n.im_pdp_item_bottom_crouton, 8);
        sparseIntArray.put(n.im_pdp_item_bottom_crouton_v2, 9);
        sparseIntArray.put(n.im_pdp_item_layout, 10);
        sparseIntArray.put(n.im_pdp_item_layout_v2, 11);
        sparseIntArray.put(n.im_pdp_item_layout_v2_single_rv, 12);
        sparseIntArray.put(n.im_pdp_item_price_container_v2, 13);
        sparseIntArray.put(n.im_pdp_switch_callout_strip, 14);
        sparseIntArray.put(n.im_pdp_toolbar_layout, 15);
        sparseIntArray.put(n.item_product_highlight_tab, 16);
        sparseIntArray.put(n.layout_badge_item, 17);
        sparseIntArray.put(n.layout_gourmet, 18);
        sparseIntArray.put(n.layout_handpicked_card, 19);
        sparseIntArray.put(n.layout_im_pdp_health_tag_item, 20);
        sparseIntArray.put(n.layout_im_pdp_nutrients_container, 21);
        sparseIntArray.put(n.layout_im_pdp_nutrients_list_item, 22);
        sparseIntArray.put(n.layout_inst_upgrade, 23);
        sparseIntArray.put(n.layout_nutrients_item, 24);
        sparseIntArray.put(n.layout_pdp_action_header, 25);
        sparseIntArray.put(n.layout_product_highlight_description, 26);
        sparseIntArray.put(n.layout_source_card, 27);
        sparseIntArray.put(n.shimmer_gift_card_customization, 28);
        sparseIntArray.put(n.shimmer_quick_overlay, 29);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(45);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commposition.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.couponlessoffers.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_grid_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f52729a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/fragment_gift_card_customization_hybrid_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_gift_card_customization_hybrid is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/im_pdp_activity_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_activity is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/im_pdp_content_header_v2_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_content_header_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/im_pdp_footer_item_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_footer_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/im_pdp_fragment_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_fragment is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/im_pdp_image_header_container_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_image_header_container is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/im_pdp_insta_anchor_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_insta_anchor is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/im_pdp_item_bottom_crouton_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_bottom_crouton is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/im_pdp_item_bottom_crouton_v2_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_bottom_crouton_v2 is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/im_pdp_item_layout_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/im_pdp_item_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_layout_v2 is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/im_pdp_item_layout_v2_single_rv_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_layout_v2_single_rv is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/im_pdp_item_price_container_v2_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_item_price_container_v2 is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/im_pdp_switch_callout_strip_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_switch_callout_strip is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/im_pdp_toolbar_layout_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_pdp_toolbar_layout is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/item_product_highlight_tab_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_product_highlight_tab is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/layout_badge_item_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_badge_item is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/layout_gourmet_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_gourmet is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/layout_handpicked_card_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_handpicked_card is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/layout_im_pdp_health_tag_item_0".equals(tag)) {
                            return new u3(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_pdp_health_tag_item is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/layout_im_pdp_nutrients_container_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_pdp_nutrients_container is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/layout_im_pdp_nutrients_list_item_0".equals(tag)) {
                            return new u3(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_im_pdp_nutrients_list_item is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/layout_inst_upgrade_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_inst_upgrade is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/layout_nutrients_item_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_nutrients_item is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/layout_pdp_action_header_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_pdp_action_header is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/layout_product_highlight_description_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_product_highlight_description is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/layout_source_card_0".equals(tag)) {
                            return new in.swiggy.android.imPdp.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_source_card is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/shimmer_gift_card_customization_0".equals(tag)) {
                            return new x(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_gift_card_customization is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/shimmer_quick_overlay_0".equals(tag)) {
                            return new y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_quick_overlay is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f52729a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f52734a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
