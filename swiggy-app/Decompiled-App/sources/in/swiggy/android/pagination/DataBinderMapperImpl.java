package in.swiggy.android.pagination;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f61599a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        f61599a = sparseIntArray;
        sparseIntArray.put(g.empty_space_view, 1);
        sparseIntArray.put(g.layout_listing_pagination_retry_item, 2);
        sparseIntArray.put(g.layout_listinng_item_end, 3);
        sparseIntArray.put(g.listing_pagination_layout, 4);
        sparseIntArray.put(g.view_divider, 5);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f61599a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/empty_space_view_0".equals(tag)) {
                        return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 25);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for empty_space_view is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/layout_listing_pagination_retry_item_0".equals(tag)) {
                        return new in.swiggy.android.pagination.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_listing_pagination_retry_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/layout_listinng_item_end_0".equals(tag)) {
                        return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 23);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_listinng_item_end is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/listing_pagination_layout_0".equals(tag)) {
                        return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 24);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for listing_pagination_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/view_divider_0".equals(tag)) {
                        return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 26);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for view_divider is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f61599a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f61600a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
