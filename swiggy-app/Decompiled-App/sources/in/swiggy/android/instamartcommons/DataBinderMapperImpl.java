package in.swiggy.android.instamartcommons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.instamartcommons.databinding.i;
import in.swiggy.android.instamartcommons.databinding.j;
import in.swiggy.android.instamartcommons.databinding.k;
import in.swiggy.android.instamartcommons.databinding.l;
import in.swiggy.android.instamartcommons.databinding.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f55055a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(13);
        f55055a = sparseIntArray;
        sparseIntArray.put(e.activity_im_blocking_loader, 1);
        sparseIntArray.put(e.activity_im_reels, 2);
        sparseIntArray.put(e.activity_video_feed, 3);
        sparseIntArray.put(e.fragment_split_page_overlay, 4);
        sparseIntArray.put(e.fragment_video_feed, 5);
        sparseIntArray.put(e.instamart_home_page_shimmer, 6);
        sparseIntArray.put(e.item_video_feed, 7);
        sparseIntArray.put(e.layout_reels_error, 8);
        sparseIntArray.put(e.layout_reels_shimmer, 9);
        sparseIntArray.put(e.layout_unserviceable_banner, 10);
        sparseIntArray.put(e.split_page_default_overlay_container, 11);
        sparseIntArray.put(e.view_similar_listing_layout, 12);
        sparseIntArray.put(e.view_similar_shimmer_layout, 13);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(45);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_grid_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f55055a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_im_blocking_loader_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_im_blocking_loader is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/activity_im_reels_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_im_reels is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/activity_video_feed_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_video_feed is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/fragment_split_page_overlay_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_split_page_overlay is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/fragment_video_feed_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_video_feed is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/instamart_home_page_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for instamart_home_page_shimmer is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_video_feed_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_video_feed is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_reels_error_0".equals(tag)) {
                            return new in.swiggy.android.instamartcommons.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_reels_error is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/layout_reels_shimmer_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_reels_shimmer is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/layout_unserviceable_banner_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_unserviceable_banner is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/split_page_default_overlay_container_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for split_page_default_overlay_container is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/view_similar_listing_layout_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_similar_listing_layout is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/view_similar_shimmer_layout_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_similar_shimmer_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f55055a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f55056a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
