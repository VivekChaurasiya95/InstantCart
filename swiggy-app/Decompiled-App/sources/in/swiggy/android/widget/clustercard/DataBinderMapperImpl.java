package in.swiggy.android.widget.clustercard;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f69263a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        f69263a = sparseIntArray;
        sparseIntArray.put(y.cluster_card_container_layout, 1);
        sparseIntArray.put(y.grid_item_widget, 2);
        sparseIntArray.put(y.grid_items_collection_cluster_card, 3);
        sparseIntArray.put(y.grid_items_collection_cluster_card_empty_item, 4);
        sparseIntArray.put(y.grid_items_collection_cluster_card_error_item, 5);
        sparseIntArray.put(y.grid_items_collection_cluster_card_last_deal_image, 6);
        sparseIntArray.put(y.grid_items_collection_cluster_card_loading_item, 7);
        sparseIntArray.put(y.grid_items_collection_cluster_card_refresh_overlay, 8);
        sparseIntArray.put(y.grid_items_collection_cluster_card_tab_item, 9);
        sparseIntArray.put(y.item_pass_cluster_card, 10);
        sparseIntArray.put(y.layout_cluster_card_failure_item, 11);
        sparseIntArray.put(y.layout_cluster_card_shimmer_item, 12);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(28);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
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
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f69263a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/cluster_card_container_layout_0".equals(tag)) {
                            return new l0(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for cluster_card_container_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/grid_item_widget_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_item_widget is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/grid_items_collection_cluster_card_0".equals(tag)) {
                            return new in.swiggy.android.widget.clustercard.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/grid_items_collection_cluster_card_empty_item_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_empty_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/grid_items_collection_cluster_card_error_item_0".equals(tag)) {
                            return new e7(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_error_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/grid_items_collection_cluster_card_last_deal_image_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_last_deal_image is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/grid_items_collection_cluster_card_loading_item_0".equals(tag)) {
                            return new l0(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_loading_item is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/grid_items_collection_cluster_card_refresh_overlay_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_refresh_overlay is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/grid_items_collection_cluster_card_tab_item_0".equals(tag)) {
                            return new c0(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_items_collection_cluster_card_tab_item is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/item_pass_cluster_card_0".equals(tag)) {
                            return new l0(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_pass_cluster_card is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/layout_cluster_card_failure_item_0".equals(tag)) {
                            return new c0(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_cluster_card_failure_item is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/layout_cluster_card_shimmer_item_0".equals(tag)) {
                            return new in.swiggy.android.widget.clustercard.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_cluster_card_shimmer_item is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f69263a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) u.f69489a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
