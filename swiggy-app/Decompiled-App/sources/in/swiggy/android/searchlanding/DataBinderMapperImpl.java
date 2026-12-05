package in.swiggy.android.searchlanding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f63593a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        f63593a = sparseIntArray;
        sparseIntArray.put(o.gradient_searches_shimmer, 1);
        sparseIntArray.put(o.pre_search_shimmer_layout, 2);
        sparseIntArray.put(o.search_landing_shimmer, 3);
        sparseIntArray.put(o.search_recent_header, 4);
        sparseIntArray.put(o.search_recent_item, 5);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.overlays.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f63593a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/gradient_searches_shimmer_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 23);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for gradient_searches_shimmer is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/pre_search_shimmer_layout_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 24);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for pre_search_shimmer_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/search_landing_shimmer_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 25);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_landing_shimmer is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/search_recent_header_0".equals(tag)) {
                        return new in.swiggy.android.mxn.databinding.b(gVar, view, 9);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_recent_header is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/search_recent_item_0".equals(tag)) {
                        return new in.swiggy.android.searchlanding.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for search_recent_item is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f63593a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f63665a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
