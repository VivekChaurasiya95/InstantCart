package in.swiggy.android.crosspollination;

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
    public static final SparseIntArray f39118a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f39118a = sparseIntArray;
        sparseIntArray.put(e.bottom_media_sheet, 1);
        sparseIntArray.put(e.layout_bottom_media_sheet, 2);
        sparseIntArray.put(e.layout_product_expiry_alert, 3);
        sparseIntArray.put(e.product_expiry_alert_view, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f39118a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/bottom_media_sheet_0".equals(tag)) {
                        return new in.swiggy.android.crosspollination.databinding.a(gVar, new View[]{view});
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for bottom_media_sheet is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/layout_bottom_media_sheet_0".equals(tag)) {
                        return new in.swiggy.android.crosspollination.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_bottom_media_sheet is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/layout_product_expiry_alert_0".equals(tag)) {
                        return new in.swiggy.android.crosspollination.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for layout_product_expiry_alert is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/product_expiry_alert_view_0".equals(tag)) {
                        return new in.swiggy.android.crosspollination.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for product_expiry_alert_view is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = f39118a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 1) {
                if ("layout/bottom_media_sheet_0".equals(tag)) {
                    return new in.swiggy.android.crosspollination.databinding.a(gVar, viewArr);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for bottom_media_sheet is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) c.f39120a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
