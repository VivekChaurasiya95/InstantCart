package in.swiggy.android.widget_instamart_item;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.d6;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79021a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(35);
        f79021a = sparseIntArray;
        sparseIntArray.put(f.grid_bxgy_freebie, 1);
        sparseIntArray.put(f.grid_category_collection, 2);
        sparseIntArray.put(f.grid_festive_ygti, 3);
        sparseIntArray.put(f.grid_festive_ygti_v2, 4);
        sparseIntArray.put(f.grid_festive_ygti_v2_price_first, 5);
        sparseIntArray.put(f.grid_full_width_horizontal_item, 6);
        sparseIntArray.put(f.grid_item_collection_placeholder, 7);
        sparseIntArray.put(f.grid_item_pass, 8);
        sparseIntArray.put(f.grid_item_pass_price_first, 9);
        sparseIntArray.put(f.grid_item_value_perception_widget, 10);
        sparseIntArray.put(f.grid_open_full_item_v3, 11);
        sparseIntArray.put(f.grid_open_item_horizontal, 12);
        sparseIntArray.put(f.grid_open_item_v3, 13);
        sparseIntArray.put(f.grid_open_item_v3_cross_sell, 14);
        sparseIntArray.put(f.grid_open_item_v4, 15);
        sparseIntArray.put(f.grid_open_item_v4_lite, 16);
        sparseIntArray.put(f.grid_open_item_v4_price_first, 17);
        sparseIntArray.put(f.grid_open_xsmall_item_v3, 18);
        sparseIntArray.put(f.grid_pre_booked_item, 19);
        sparseIntArray.put(f.grid_recently_browsed_collection, 20);
        sparseIntArray.put(f.grid_recently_browsed_dynamic_collection, 21);
        sparseIntArray.put(f.grid_shopping_list_collection_item, 22);
        sparseIntArray.put(f.grid_steal_open_item_v3, 23);
        sparseIntArray.put(f.grid_themed_open_item_v4_price_first, 24);
        sparseIntArray.put(f.grid_toggle_image_item, 25);
        sparseIntArray.put(f.grid_toggle_lottie_item, 26);
        sparseIntArray.put(f.grid_top_picks, 27);
        sparseIntArray.put(f.grid_top_picks_v2, 28);
        sparseIntArray.put(f.grid_video_reel_item, 29);
        sparseIntArray.put(f.grid_yaml_collection, 30);
        sparseIntArray.put(f.grid_yaml_dynamic_collection, 31);
        sparseIntArray.put(f.grid_ygti_collection, 32);
        sparseIntArray.put(f.grid_ygti_v2, 33);
        sparseIntArray.put(f.im_ck_prebook_price_details, 34);
        sparseIntArray.put(f.three_column_card_item, 35);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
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
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79021a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/grid_bxgy_freebie_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 25);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_bxgy_freebie is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/grid_category_collection_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_category_collection is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/grid_festive_ygti_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_festive_ygti is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/grid_festive_ygti_v2_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_festive_ygti_v2 is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/grid_festive_ygti_v2_price_first_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_festive_ygti_v2_price_first is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/grid_full_width_horizontal_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_full_width_horizontal_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/grid_item_collection_placeholder_0".equals(tag)) {
                            return new l0(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_collection_placeholder is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/grid_item_pass_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_pass is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/grid_item_pass_price_first_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_pass_price_first is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/grid_item_value_perception_widget_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_item_value_perception_widget is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/grid_open_full_item_v3_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_full_item_v3 is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/grid_open_item_horizontal_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_horizontal is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/grid_open_item_v3_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_v3 is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/grid_open_item_v3_cross_sell_0".equals(tag)) {
                            return new l0(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_v3_cross_sell is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/grid_open_item_v4_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_v4 is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/grid_open_item_v4_lite_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_v4_lite is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/grid_open_item_v4_price_first_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_item_v4_price_first is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/grid_open_xsmall_item_v3_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_open_xsmall_item_v3 is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/grid_pre_booked_item_0".equals(tag)) {
                            return new d6(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_pre_booked_item is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/grid_recently_browsed_collection_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_recently_browsed_collection is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/grid_recently_browsed_dynamic_collection_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_recently_browsed_dynamic_collection is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/grid_shopping_list_collection_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_shopping_list_collection_item is invalid. Received: "));
                        return null;
                    case 23:
                        if ("layout/grid_steal_open_item_v3_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_steal_open_item_v3 is invalid. Received: "));
                        return null;
                    case 24:
                        if ("layout/grid_themed_open_item_v4_price_first_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_themed_open_item_v4_price_first is invalid. Received: "));
                        return null;
                    case 25:
                        if ("layout/grid_toggle_image_item_0".equals(tag)) {
                            return new c0(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_toggle_image_item is invalid. Received: "));
                        return null;
                    case 26:
                        if ("layout/grid_toggle_lottie_item_0".equals(tag)) {
                            return new c0(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_toggle_lottie_item is invalid. Received: "));
                        return null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if ("layout/grid_top_picks_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_top_picks is invalid. Received: "));
                        return null;
                    case 28:
                        if ("layout/grid_top_picks_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_top_picks_v2 is invalid. Received: "));
                        return null;
                    case 29:
                        if ("layout/grid_video_reel_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_video_reel_item is invalid. Received: "));
                        return null;
                    case 30:
                        if ("layout/grid_yaml_collection_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_yaml_collection is invalid. Received: "));
                        return null;
                    case 31:
                        if ("layout/grid_yaml_dynamic_collection_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_yaml_dynamic_collection is invalid. Received: "));
                        return null;
                    case 32:
                        if ("layout/grid_ygti_collection_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_ygti_collection is invalid. Received: "));
                        return null;
                    case 33:
                        if ("layout/grid_ygti_v2_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for grid_ygti_v2 is invalid. Received: "));
                        return null;
                    case 34:
                        if ("layout/im_ck_prebook_price_details_0".equals(tag)) {
                            return new l0(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_ck_prebook_price_details is invalid. Received: "));
                        return null;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        if ("layout/three_column_card_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for three_column_card_item is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79021a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79022a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
