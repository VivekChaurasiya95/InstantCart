package in.swiggy.android.customisationsheets;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f39204a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f39204a = sparseIntArray;
        sparseIntArray.put(e.customisation_item_layout, 1);
        sparseIntArray.put(e.individual_item_customisation_bottom_sheet_layout, 2);
        sparseIntArray.put(e.individual_items_half_card_host, 3);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.toing.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f39204a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/customisation_item_layout_0".equals(tag)) {
                        return new in.swiggy.android.customisationsheets.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for customisation_item_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/individual_item_customisation_bottom_sheet_layout_0".equals(tag)) {
                        return new in.swiggy.android.customisationsheets.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for individual_item_customisation_bottom_sheet_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/individual_items_half_card_host_0".equals(tag)) {
                        return new in.swiggy.android.customisationsheets.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for individual_items_half_card_host is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f39204a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f39205a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
