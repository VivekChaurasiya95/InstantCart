package in.swiggy.android.widget.stackedDiscovery;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.clusterwidget.databinding.j;
import in.swiggy.android.widget.stackedDiscovery.databinding.d;
import in.swiggy.android.widget.stackedDiscovery.databinding.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f78559a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f78559a = sparseIntArray;
        sparseIntArray.put(c.layout_stacked_discovery_footer, 1);
        sparseIntArray.put(c.layout_stacked_discovery_tab_item, 2);
        sparseIntArray.put(c.layout_stacked_discovery_tabs_grid, 3);
        sparseIntArray.put(c.layout_stacked_discovery_widget, 4);
        sparseIntArray.put(c.layout_stacked_items_shimmer, 5);
        sparseIntArray.put(c.layout_tab_item_image_above_text, 6);
        sparseIntArray.put(c.layout_tab_item_image_leading_text, 7);
        sparseIntArray.put(c.parallel_white_lines, 8);
        sparseIntArray.put(c.stacked_discovery_instamart_error_layout, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(22);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f78559a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/layout_stacked_discovery_footer_0".equals(tag)) {
                            return new in.swiggy.android.widget.stackedDiscovery.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_stacked_discovery_footer is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/layout_stacked_discovery_tab_item_0".equals(tag)) {
                            return new j(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_stacked_discovery_tab_item is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/layout_stacked_discovery_tabs_grid_0".equals(tag)) {
                            return new in.swiggy.android.widget.stackedDiscovery.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_stacked_discovery_tabs_grid is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/layout_stacked_discovery_widget_0".equals(tag)) {
                            return new in.swiggy.android.widget.stackedDiscovery.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_stacked_discovery_widget is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_stacked_items_shimmer_0".equals(tag)) {
                            return new d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_stacked_items_shimmer is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/layout_tab_item_image_above_text_0".equals(tag)) {
                            return new j(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_tab_item_image_above_text is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_tab_item_image_leading_text_0".equals(tag)) {
                            return new j(gVar, view, 25);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_tab_item_image_leading_text is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/parallel_white_lines_0".equals(tag)) {
                            return new e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for parallel_white_lines is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/stacked_discovery_instamart_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.widget.stackedDiscovery.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for stacked_discovery_instamart_error_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f78559a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f78560a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
