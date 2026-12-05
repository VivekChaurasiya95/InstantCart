package in.swiggy.android.searchresults;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.commonapp.databinding.e7;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f63880a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        f63880a = sparseIntArray;
        sparseIntArray.put(k.ai_search_503_error_layout, 1);
        sparseIntArray.put(k.ai_search_loader, 2);
        sparseIntArray.put(k.fragment_out_of_stock, 3);
        sparseIntArray.put(k.im_feedback_halfcard, 4);
        sparseIntArray.put(k.item_did_you_mean_v3, 5);
        sparseIntArray.put(k.search_back_to_top, 6);
        sparseIntArray.put(k.search_categories_popup, 7);
        sparseIntArray.put(k.search_category_item, 8);
        sparseIntArray.put(k.search_pl_shimmer, 9);
        sparseIntArray.put(k.srp_shimmer_layout_compact, 10);
        sparseIntArray.put(k.srp_shimmer_layout_v3, 11);
        sparseIntArray.put(k.suggest_product_layout, 12);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(38);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.contextualtriggerkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.rxcards.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.stackedDiscovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.primaryfilters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f63880a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/ai_search_503_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for ai_search_503_error_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/ai_search_loader_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for ai_search_loader is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/fragment_out_of_stock_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_out_of_stock is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/im_feedback_halfcard_0".equals(tag)) {
                            return new in.swiggy.android.food.databinding.i(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for im_feedback_halfcard is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_did_you_mean_v3_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_did_you_mean_v3 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/search_back_to_top_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_back_to_top is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/search_categories_popup_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_categories_popup is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/search_category_item_0".equals(tag)) {
                            return new e7(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_category_item is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/search_pl_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_pl_shimmer is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/srp_shimmer_layout_compact_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for srp_shimmer_layout_compact is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/srp_shimmer_layout_v3_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for srp_shimmer_layout_v3 is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/suggest_product_layout_0".equals(tag)) {
                            return new in.swiggy.android.searchresults.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for suggest_product_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f63880a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f63928a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
