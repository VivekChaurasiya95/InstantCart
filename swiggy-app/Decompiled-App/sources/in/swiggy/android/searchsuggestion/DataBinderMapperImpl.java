package in.swiggy.android.searchsuggestion;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f64143a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f64143a = sparseIntArray;
        sparseIntArray.put(k.im_search_suggestion_shimmer, 1);
        sparseIntArray.put(k.item_search_suggestion_result, 2);
        sparseIntArray.put(k.item_search_suggestion_result_instamart_v2, 3);
        sparseIntArray.put(k.item_search_suggestion_result_ux4, 4);
        sparseIntArray.put(k.item_search_suggestion_result_v2, 5);
        sparseIntArray.put(k.item_search_suggestion_shimmer, 6);
        sparseIntArray.put(k.item_search_tooltip, 7);
        sparseIntArray.put(k.item_search_tooltip_v2, 8);
        sparseIntArray.put(k.item_show_all_suggestion_v2, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(29);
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
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f64143a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/im_search_suggestion_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.searchsuggestion.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for im_search_suggestion_shimmer is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/item_search_suggestion_result_0".equals(tag)) {
                            return new in.swiggy.android.searchsuggestion.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_result is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_search_suggestion_result_instamart_v2_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.j(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_result_instamart_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_search_suggestion_result_ux4_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.m(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_result_ux4 is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_search_suggestion_result_v2_0".equals(tag)) {
                            return new in.swiggy.android.menupage.databinding.c0(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_result_v2 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/item_search_suggestion_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.searchsuggestion.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_suggestion_shimmer is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_search_tooltip_0".equals(tag)) {
                            return new in.swiggy.android.searchsuggestion.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_tooltip is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/item_search_tooltip_v2_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_search_tooltip_v2 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/item_show_all_suggestion_v2_0".equals(tag)) {
                            return new in.swiggy.android.searchsuggestion.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_show_all_suggestion_v2 is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f64143a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) c.f64165a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
