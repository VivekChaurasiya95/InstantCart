package in.swiggy.android.widgets.multisizemxn;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79558a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f79558a = sparseIntArray;
        sparseIntArray.put(d.layout_expiry_lottie, 1);
        sparseIntArray.put(d.layout_sg_background, 2);
        sparseIntArray.put(d.layout_sg_dynamic_creative_item, 3);
        sparseIntArray.put(d.layout_sg_image_background, 4);
        sparseIntArray.put(d.layout_sg_image_item, 5);
        sparseIntArray.put(d.layout_sg_lottie_background, 6);
        sparseIntArray.put(d.layout_sg_lottie_item, 7);
        sparseIntArray.put(d.layout_sg_video_background, 8);
        sparseIntArray.put(d.widget_staggered_grid, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(18);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f79558a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/layout_expiry_lottie_0".equals(tag)) {
                            return new l0(gVar, view, 15);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_expiry_lottie is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/layout_sg_background_0".equals(tag)) {
                            return new in.swiggy.android.widgets.multisizemxn.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_background is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/layout_sg_dynamic_creative_item_0".equals(tag)) {
                            return new in.swiggy.android.widgets.multisizemxn.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_dynamic_creative_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/layout_sg_image_background_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_image_background is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_sg_image_item_0".equals(tag)) {
                            return new in.swiggy.android.widgets.multisizemxn.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_image_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/layout_sg_lottie_background_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_lottie_background is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_sg_lottie_item_0".equals(tag)) {
                            return new l0(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_lottie_item is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_sg_video_background_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_sg_video_background is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/widget_staggered_grid_0".equals(tag)) {
                            return new in.swiggy.android.widgets.multisizemxn.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for widget_staggered_grid is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79558a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79559a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
