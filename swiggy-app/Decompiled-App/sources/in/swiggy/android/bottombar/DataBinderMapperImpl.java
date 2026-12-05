package in.swiggy.android.bottombar;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f30773a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        f30773a = sparseIntArray;
        sparseIntArray.put(r.dynamic_bottom_bar_image_item, 1);
        sparseIntArray.put(r.dynamic_bottom_bar_image_item_full, 2);
        sparseIntArray.put(r.dynamic_bottom_bar_item, 3);
        sparseIntArray.put(r.dynamic_bottom_bar_item_full_image, 4);
        sparseIntArray.put(r.dynamic_bottom_bar_lottie_item, 5);
        sparseIntArray.put(r.dynamic_bottom_bar_lottie_item_full_size, 6);
        sparseIntArray.put(r.layout_category_tab_lottie_item, 7);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f30773a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/dynamic_bottom_bar_image_item_0".equals(tag)) {
                            return new in.swiggy.android.blpathways.databinding.d(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_image_item is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/dynamic_bottom_bar_image_item_full_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_image_item_full is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/dynamic_bottom_bar_item_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dynamic_bottom_bar_item_full_image_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_item_full_image is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dynamic_bottom_bar_lottie_item_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.g(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_lottie_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/dynamic_bottom_bar_lottie_item_full_size_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.g(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dynamic_bottom_bar_lottie_item_full_size is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_category_tab_lottie_item_0".equals(tag)) {
                            return new in.swiggy.android.bottombar.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_category_tab_lottie_item is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f30773a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) m.f30820a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
