package in.swiggy.android.searchcommons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.menupage.databinding.c0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f63480a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f63480a = sparseIntArray;
        sparseIntArray.put(k.im_search_tab_item, 1);
        sparseIntArray.put(k.im_search_tab_item_v2, 2);
        sparseIntArray.put(k.item_search_gutter_view, 3);
        sparseIntArray.put(k.layout_gifting_search_error, 4);
        sparseIntArray.put(k.layout_search_error, 5);
        sparseIntArray.put(k.search_tab_bar, 6);
        sparseIntArray.put(k.search_tab_bar_vertical, 7);
        sparseIntArray.put(k.search_tab_item_ux4, 8);
        sparseIntArray.put(k.search_text_loader_layout, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(19);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f63480a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/im_search_tab_item_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.m(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_search_tab_item is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/im_search_tab_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.m(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_search_tab_item_v2 is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_search_gutter_view_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_search_gutter_view is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/layout_gifting_search_error_0".equals(tag)) {
                            return new in.swiggy.android.searchcommons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_gifting_search_error is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_search_error_0".equals(tag)) {
                            return new in.swiggy.android.searchcommons.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_search_error is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/search_tab_bar_0".equals(tag)) {
                            return new in.swiggy.android.searchcommons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_tab_bar is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/search_tab_bar_vertical_0".equals(tag)) {
                            return new in.swiggy.android.searchcommons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_tab_bar_vertical is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/search_tab_item_ux4_0".equals(tag)) {
                            return new c0(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_tab_item_ux4 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/search_text_loader_layout_0".equals(tag)) {
                            return new in.swiggy.android.searchcommons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_text_loader_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f63480a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) e.f63490a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
