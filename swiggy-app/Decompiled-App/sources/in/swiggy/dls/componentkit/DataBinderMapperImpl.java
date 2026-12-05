package in.swiggy.dls.componentkit;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.dls.componentkit.databinding.b1;
import in.swiggy.dls.componentkit.databinding.f0;
import in.swiggy.dls.componentkit.databinding.f1;
import in.swiggy.dls.componentkit.databinding.f2;
import in.swiggy.dls.componentkit.databinding.g0;
import in.swiggy.dls.componentkit.databinding.h1;
import in.swiggy.dls.componentkit.databinding.j1;
import in.swiggy.dls.componentkit.databinding.m1;
import in.swiggy.dls.componentkit.databinding.o1;
import in.swiggy.dls.componentkit.databinding.o2;
import in.swiggy.dls.componentkit.databinding.p;
import in.swiggy.dls.componentkit.databinding.q;
import in.swiggy.dls.componentkit.databinding.r1;
import in.swiggy.dls.componentkit.databinding.r2;
import in.swiggy.dls.componentkit.databinding.t;
import in.swiggy.dls.componentkit.databinding.t1;
import in.swiggy.dls.componentkit.databinding.v;
import in.swiggy.dls.componentkit.databinding.v1;
import in.swiggy.dls.componentkit.databinding.w1;
import in.swiggy.dls.componentkit.databinding.w2;
import in.swiggy.dls.componentkit.databinding.x1;
import in.swiggy.dls.componentkit.databinding.y0;
import in.swiggy.dls.componentkit.databinding.z1;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79913a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(28);
        f79913a = sparseIntArray;
        sparseIntArray.put(i.dls_ck_actual_price_text_toing_db, 1);
        sparseIntArray.put(i.dls_ck_deal_rush_offer_item, 2);
        sparseIntArray.put(i.dls_ck_dineout_rdp_detail_image_item, 3);
        sparseIntArray.put(i.dls_ck_dineout_restaurant_image_item, 4);
        sparseIntArray.put(i.dls_ck_express_lottie, 5);
        sparseIntArray.put(i.dls_ck_extra_action_item, 6);
        sparseIntArray.put(i.dls_ck_free_delivery, 7);
        sparseIntArray.put(i.dls_ck_free_delivery_toing, 8);
        sparseIntArray.put(i.dls_ck_item_pay_modal_offer, 9);
        sparseIntArray.put(i.dls_ck_item_pay_modal_offer_info, 10);
        sparseIntArray.put(i.dls_ck_left_tooltip, 11);
        sparseIntArray.put(i.dls_ck_more_outlets, 12);
        sparseIntArray.put(i.dls_ck_nba_dish_item, 13);
        sparseIntArray.put(i.dls_ck_nba_otp_item_view, 14);
        sparseIntArray.put(i.dls_ck_now_on_one, 15);
        sparseIntArray.put(i.dls_ck_one_label, 16);
        sparseIntArray.put(i.dls_ck_one_lite, 17);
        sparseIntArray.put(i.dls_ck_overflow_item, 18);
        sparseIntArray.put(i.dls_ck_pay_modal_offer_widget, 19);
        sparseIntArray.put(i.dls_ck_pay_modal_tooltip, 20);
        sparseIntArray.put(i.dls_ck_rating_items_images, 21);
        sparseIntArray.put(i.dls_ck_rating_items_row, 22);
        sparseIntArray.put(i.dls_ck_reminder_widget_v2, 23);
        sparseIntArray.put(i.dls_ck_scan_qr_widget, 24);
        sparseIntArray.put(i.dls_ck_swiggy_black_layout, 25);
        sparseIntArray.put(i.dls_ck_toing_price_crash_offer_item, 26);
        sparseIntArray.put(i.dls_ck_top_tooltip, 27);
        sparseIntArray.put(i.item_offer_detail, 28);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79913a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/dls_ck_actual_price_text_toing_db_0".equals(tag)) {
                            return new in.swiggy.dls.componentkit.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_actual_price_text_toing_db is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/dls_ck_deal_rush_offer_item_0".equals(tag)) {
                            return new in.swiggy.dls.componentkit.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_deal_rush_offer_item is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/dls_ck_dineout_rdp_detail_image_item_0".equals(tag)) {
                            return new in.swiggy.dls.componentkit.databinding.l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_rdp_detail_image_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dls_ck_dineout_restaurant_image_item_0".equals(tag)) {
                            return new in.swiggy.dls.componentkit.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_dineout_restaurant_image_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dls_ck_express_lottie_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_express_lottie is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/dls_ck_extra_action_item_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_extra_action_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/dls_ck_free_delivery_0".equals(tag)) {
                            return new t(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_free_delivery is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/dls_ck_free_delivery_toing_0".equals(tag)) {
                            return new v(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_free_delivery_toing is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/dls_ck_item_pay_modal_offer_0".equals(tag)) {
                            return new f0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_pay_modal_offer is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/dls_ck_item_pay_modal_offer_info_0".equals(tag)) {
                            return new g0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_item_pay_modal_offer_info is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/dls_ck_left_tooltip_0".equals(tag)) {
                            return new y0(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_left_tooltip is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/dls_ck_more_outlets_0".equals(tag)) {
                            return new b1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_more_outlets is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/dls_ck_nba_dish_item_0".equals(tag)) {
                            return new f1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_nba_dish_item is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/dls_ck_nba_otp_item_view_0".equals(tag)) {
                            return new h1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_nba_otp_item_view is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/dls_ck_now_on_one_0".equals(tag)) {
                            return new j1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_now_on_one is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/dls_ck_one_label_0".equals(tag)) {
                            return new m1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_one_label is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/dls_ck_one_lite_0".equals(tag)) {
                            return new o1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_one_lite is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/dls_ck_overflow_item_0".equals(tag)) {
                            return new r1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_overflow_item is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/dls_ck_pay_modal_offer_widget_0".equals(tag)) {
                            return new t1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_pay_modal_offer_widget is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/dls_ck_pay_modal_tooltip_0".equals(tag)) {
                            return new v1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_pay_modal_tooltip is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/dls_ck_rating_items_images_0".equals(tag)) {
                            return new w1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_rating_items_images is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/dls_ck_rating_items_row_0".equals(tag)) {
                            return new x1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_rating_items_row is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/dls_ck_reminder_widget_v2_0".equals(tag)) {
                            return new z1(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_reminder_widget_v2 is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/dls_ck_scan_qr_widget_0".equals(tag)) {
                            return new f2(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_scan_qr_widget is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/dls_ck_swiggy_black_layout_0".equals(tag)) {
                            return new o2(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_swiggy_black_layout is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/dls_ck_toing_price_crash_offer_item_0".equals(tag)) {
                            return new c0(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_toing_price_crash_offer_item is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/dls_ck_top_tooltip_0".equals(tag)) {
                            return new r2(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_top_tooltip is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/item_offer_detail_0".equals(tag)) {
                            return new w2(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_offer_detail is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79913a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79914a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
