package in.swiggy.android.dodineoutwidgets;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.dash.databinding.g1;
import in.swiggy.android.databinding.f2;
import in.swiggy.android.dodineoutwidgets.databinding.b0;
import in.swiggy.android.dodineoutwidgets.databinding.i;
import in.swiggy.android.dodineoutwidgets.databinding.j;
import in.swiggy.android.dodineoutwidgets.databinding.k;
import in.swiggy.android.dodineoutwidgets.databinding.l;
import in.swiggy.android.dodineoutwidgets.databinding.m;
import in.swiggy.android.dodineoutwidgets.databinding.n;
import in.swiggy.android.dodineoutwidgets.databinding.o;
import in.swiggy.android.dodineoutwidgets.databinding.p;
import in.swiggy.android.dodineoutwidgets.databinding.r;
import in.swiggy.android.dodineoutwidgets.databinding.s;
import in.swiggy.android.dodineoutwidgets.databinding.t;
import in.swiggy.android.dodineoutwidgets.databinding.u;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f46525a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(30);
        f46525a = sparseIntArray;
        sparseIntArray.put(e.dineout_ai_review_summary_layout, 1);
        sparseIntArray.put(e.dineout_balance_summary_widget, 2);
        sparseIntArray.put(e.dineout_content_banner, 3);
        sparseIntArray.put(e.dineout_error_layout, 4);
        sparseIntArray.put(e.dineout_offer_details_bottom_sheet, 5);
        sparseIntArray.put(e.dineout_offers_deal_and_offer_item, 6);
        sparseIntArray.put(e.dineout_page_section_navigator_item, 7);
        sparseIntArray.put(e.dineout_page_section_navigator_item_hidden, 8);
        sparseIntArray.put(e.dineout_page_section_navigator_item_v2, 9);
        sparseIntArray.put(e.dineout_rdp_footer, 10);
        sparseIntArray.put(e.dineout_rdp_footer_v2, 11);
        sparseIntArray.put(e.dineout_restaurant_big_tile, 12);
        sparseIntArray.put(e.dineout_restaurant_collection, 13);
        sparseIntArray.put(e.dineout_restaurant_collection_card_item, 14);
        sparseIntArray.put(e.dineout_restaurant_collection_header, 15);
        sparseIntArray.put(e.dineout_restaurant_explore_more_card, 16);
        sparseIntArray.put(e.dineout_restaurant_horizontal_tile, 17);
        sparseIntArray.put(e.dineout_restaurant_luxe_tile, 18);
        sparseIntArray.put(e.dineout_restaurant_small_flat_tile, 19);
        sparseIntArray.put(e.dineout_restaurant_small_tile, 20);
        sparseIntArray.put(e.dineout_restaurant_small_tile_with_paybill_cta, 21);
        sparseIntArray.put(e.dineout_tabs_listing_item, 22);
        sparseIntArray.put(e.do_deal_strip, 23);
        sparseIntArray.put(e.item_dineout_booking_slot, 24);
        sparseIntArray.put(e.nudge_call_out_widget, 25);
        sparseIntArray.put(e.rx_feature_v2, 26);
        sparseIntArray.put(e.rx_features, 27);
        sparseIntArray.put(e.rx_location, 28);
        sparseIntArray.put(e.ticket_purchase_widget_item, 29);
        sparseIntArray.put(e.view_dineout_booking_slots, 30);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f46525a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/dineout_ai_review_summary_layout_0".equals(tag)) {
                            return new f2(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_ai_review_summary_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/dineout_balance_summary_widget_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_balance_summary_widget is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/dineout_content_banner_0".equals(tag)) {
                            return new y(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_content_banner is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dineout_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.c(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_error_layout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dineout_offer_details_bottom_sheet_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_offer_details_bottom_sheet is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/dineout_offers_deal_and_offer_item_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_offers_deal_and_offer_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/dineout_page_section_navigator_item_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_page_section_navigator_item is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/dineout_page_section_navigator_item_hidden_0".equals(tag)) {
                            return new g1(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_page_section_navigator_item_hidden is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/dineout_page_section_navigator_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_page_section_navigator_item_v2 is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/dineout_rdp_footer_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_rdp_footer is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/dineout_rdp_footer_v2_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_rdp_footer_v2 is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/dineout_restaurant_big_tile_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_big_tile is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/dineout_restaurant_collection_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_collection is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/dineout_restaurant_collection_card_item_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_collection_card_item is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/dineout_restaurant_collection_header_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_collection_header is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/dineout_restaurant_explore_more_card_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_explore_more_card is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/dineout_restaurant_horizontal_tile_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_horizontal_tile is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/dineout_restaurant_luxe_tile_0".equals(tag)) {
                            return new r(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_luxe_tile is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/dineout_restaurant_small_flat_tile_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_small_flat_tile is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/dineout_restaurant_small_tile_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_small_tile is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/dineout_restaurant_small_tile_with_paybill_cta_0".equals(tag)) {
                            return new u(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_restaurant_small_tile_with_paybill_cta is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/dineout_tabs_listing_item_0".equals(tag)) {
                            return new f2(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_tabs_listing_item is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/do_deal_strip_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.w(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for do_deal_strip is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/item_dineout_booking_slot_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.y(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_dineout_booking_slot is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/nudge_call_out_widget_0".equals(tag)) {
                            return new in.swiggy.android.dodineoutwidgets.databinding.z(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for nudge_call_out_widget is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/rx_feature_v2_0".equals(tag)) {
                            return new f2(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rx_feature_v2 is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/rx_features_0".equals(tag)) {
                            return new f2(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rx_features is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/rx_location_0".equals(tag)) {
                            return new f2(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for rx_location is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/ticket_purchase_widget_item_0".equals(tag)) {
                            return new f2(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for ticket_purchase_widget_item is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/view_dineout_booking_slots_0".equals(tag)) {
                            return new b0(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_dineout_booking_slots is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = f46525a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 4) {
                    if ("layout/dineout_error_layout_0".equals(tag)) {
                        return new in.swiggy.android.dodineoutwidgets.databinding.c(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_error_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 30) {
                    if ("layout/view_dineout_booking_slots_0".equals(tag)) {
                        return new b0(gVar, viewArr);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_dineout_booking_slots is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f46526a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
