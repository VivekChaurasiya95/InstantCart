package in.swiggy.android.reels;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.reels.databinding.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f62432a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        f62432a = sparseIntArray;
        sparseIntArray.put(d.activity_reels, 1);
        sparseIntArray.put(d.fragment_reels, 2);
        sparseIntArray.put(d.item_food_reels, 3);
        sparseIntArray.put(d.item_reels, 4);
        sparseIntArray.put(d.layout_food_reel_education, 5);
        sparseIntArray.put(d.reels_error_layout, 6);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(23);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f62432a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_reels_0".equals(tag)) {
                            return new in.swiggy.android.reels.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_reels is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_reels_0".equals(tag)) {
                            return new in.swiggy.android.reels.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_reels is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_food_reels_0".equals(tag)) {
                            return new in.swiggy.android.reels.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_food_reels is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_reels_0".equals(tag)) {
                            return new in.swiggy.android.reels.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_reels is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_food_reel_education_0".equals(tag)) {
                            return new e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_food_reel_education is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/reels_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.reels.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for reels_error_layout is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f62432a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f62433a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
