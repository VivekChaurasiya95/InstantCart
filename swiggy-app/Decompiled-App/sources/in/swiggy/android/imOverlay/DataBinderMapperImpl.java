package in.swiggy.android.imOverlay;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.imOverlay.databinding.h;
import in.swiggy.android.imOverlay.databinding.i;
import in.swiggy.android.imOverlay.databinding.j;
import in.swiggy.android.imOverlay.databinding.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f52513a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        f52513a = sparseIntArray;
        sparseIntArray.put(f.activity_mini_overlay_wrapper, 1);
        sparseIntArray.put(f.fragment_im_fullscreen_preview, 2);
        sparseIntArray.put(f.fragment_mini_overlay, 3);
        sparseIntArray.put(f.item_detail_strip, 4);
        sparseIntArray.put(f.layout_mini_mxn_crouton, 5);
        sparseIntArray.put(f.mini_mxn_fragment_layout, 6);
        sparseIntArray.put(f.mini_mxn_fragment_shimmer, 7);
        sparseIntArray.put(f.mini_mxn_price_crouton, 8);
        sparseIntArray.put(f.mini_mxn_single_item_price_crouton, 9);
        sparseIntArray.put(f.multivariant_halfcard, 10);
        sparseIntArray.put(f.multivariant_hc_shimmer, 11);
        sparseIntArray.put(f.multivariant_hc_shimmer_v2, 12);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(43);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.blpathways.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.couponlessoffers.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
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
        int i3 = f52513a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_mini_overlay_wrapper_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_mini_overlay_wrapper is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_im_fullscreen_preview_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_im_fullscreen_preview is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/fragment_mini_overlay_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_mini_overlay is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_detail_strip_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_detail_strip is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_mini_mxn_crouton_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_mini_mxn_crouton is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/mini_mxn_fragment_layout_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for mini_mxn_fragment_layout is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/mini_mxn_fragment_shimmer_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for mini_mxn_fragment_shimmer is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/mini_mxn_price_crouton_0".equals(tag)) {
                            return new in.swiggy.android.imOverlay.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for mini_mxn_price_crouton is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/mini_mxn_single_item_price_crouton_0".equals(tag)) {
                            return new h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for mini_mxn_single_item_price_crouton is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/multivariant_halfcard_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for multivariant_halfcard is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/multivariant_hc_shimmer_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for multivariant_hc_shimmer is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/multivariant_hc_shimmer_v2_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for multivariant_hc_shimmer_v2 is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f52513a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f52516a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
