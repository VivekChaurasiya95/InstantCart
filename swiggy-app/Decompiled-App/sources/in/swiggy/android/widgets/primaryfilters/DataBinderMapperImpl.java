package in.swiggy.android.widgets.primaryfilters;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79560a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        f79560a = sparseIntArray;
        sparseIntArray.put(e.primary_filter_image_item, 1);
        sparseIntArray.put(e.primary_filter_rectangular_item, 2);
        sparseIntArray.put(e.primary_filter_tabbed_item, 3);
        sparseIntArray.put(e.shimmer_primary_facet, 4);
        sparseIntArray.put(e.veg_mode_toggle_facet_item, 5);
        sparseIntArray.put(e.widget_primary_filter, 6);
        sparseIntArray.put(e.widget_primary_filters_containers, 7);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f79560a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/primary_filter_image_item_0".equals(tag)) {
                            return new e7(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for primary_filter_image_item is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/primary_filter_rectangular_item_0".equals(tag)) {
                            return new e7(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for primary_filter_rectangular_item is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/primary_filter_tabbed_item_0".equals(tag)) {
                            return new e7(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for primary_filter_tabbed_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/shimmer_primary_facet_0".equals(tag)) {
                            return new in.swiggy.android.widgets.primaryfilters.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shimmer_primary_facet is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/veg_mode_toggle_facet_item_0".equals(tag)) {
                            return new l0(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for veg_mode_toggle_facet_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/widget_primary_filter_0".equals(tag)) {
                            return new in.swiggy.android.widgets.primaryfilters.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for widget_primary_filter is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/widget_primary_filters_containers_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for widget_primary_filters_containers is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79560a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79561a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
