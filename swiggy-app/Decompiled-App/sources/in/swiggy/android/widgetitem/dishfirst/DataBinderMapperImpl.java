package in.swiggy.android.widgetitem.dishfirst;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79426a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f79426a = sparseIntArray;
        sparseIntArray.put(x.grid_dish_compact_item, 1);
        sparseIntArray.put(x.grid_dish_first_immersive_compact_item, 2);
        sparseIntArray.put(x.grid_dish_first_immersive_compact_item_value_saver, 3);
        sparseIntArray.put(x.grid_dish_first_immersive_item, 4);
        sparseIntArray.put(x.grid_dish_first_item, 5);
        sparseIntArray.put(x.grid_dish_first_item_value_offer, 6);
        sparseIntArray.put(x.grid_dish_first_revamped_item_toing, 7);
        sparseIntArray.put(x.grid_dish_first_revamped_item_toing_bold_v2, 8);
        sparseIntArray.put(x.grid_dish_first_revamped_item_toing_v2, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79426a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/grid_dish_compact_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_compact_item is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/grid_dish_first_immersive_compact_item_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_immersive_compact_item is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/grid_dish_first_immersive_compact_item_value_saver_0".equals(tag)) {
                            return new in.swiggy.android.widget_instamart_item.databinding.a(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_immersive_compact_item_value_saver is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/grid_dish_first_immersive_item_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_immersive_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/grid_dish_first_item_0".equals(tag)) {
                            return new l0(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_item is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/grid_dish_first_item_value_offer_0".equals(tag)) {
                            return new l0(gVar, view, 14);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_item_value_offer is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/grid_dish_first_revamped_item_toing_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_revamped_item_toing is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/grid_dish_first_revamped_item_toing_bold_v2_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_revamped_item_toing_bold_v2 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/grid_dish_first_revamped_item_toing_v2_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for grid_dish_first_revamped_item_toing_v2 is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79426a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) b.f79434a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
