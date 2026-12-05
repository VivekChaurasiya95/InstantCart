package in.swiggy.android.blpathways;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f30518a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f30518a = sparseIntArray;
        sparseIntArray.put(k.layout_bl_pathways, 1);
        sparseIntArray.put(k.layout_bl_pathways_item_view, 2);
        sparseIntArray.put(k.layout_bl_pathways_separators, 3);
        sparseIntArray.put(k.layout_vertical_bl_pathways_item_view, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(12);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f30518a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/layout_bl_pathways_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_bl_pathways is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/layout_bl_pathways_item_view_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.d(gVar, view, 0);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_bl_pathways_item_view is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/layout_bl_pathways_separators_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.e(gVar, view, 0);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_bl_pathways_separators is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/layout_vertical_bl_pathways_item_view_0".equals(tag)) {
                        return new in.swiggy.android.blpathways.databinding.d(gVar, view, 1);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_vertical_bl_pathways_item_view is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f30518a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) g.f30613a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
