package in.swiggy.android.clusterwidget;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f31127a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        f31127a = sparseIntArray;
        sparseIntArray.put(q.im_cluster_shimmer_view, 1);
        sparseIntArray.put(q.item_cluster_shimmer, 2);
        sparseIntArray.put(q.item_cluster_widget_layout, 3);
        sparseIntArray.put(q.item_cluster_widget_lottie_background, 4);
        sparseIntArray.put(q.retry_cluster_widget_view, 5);
        sparseIntArray.put(q.sampling_refresh_error_view, 6);
        sparseIntArray.put(q.sampling_refresh_loading_view, 7);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(25);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.bottombar.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.rive.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f31127a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/im_cluster_shimmer_view_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for im_cluster_shimmer_view is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/item_cluster_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_cluster_shimmer is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_cluster_widget_layout_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_cluster_widget_layout is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_cluster_widget_lottie_background_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_cluster_widget_lottie_background is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/retry_cluster_widget_view_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for retry_cluster_widget_view is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/sampling_refresh_error_view_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for sampling_refresh_error_view is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/sampling_refresh_loading_view_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for sampling_refresh_loading_view is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f31127a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) m.f31211a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
