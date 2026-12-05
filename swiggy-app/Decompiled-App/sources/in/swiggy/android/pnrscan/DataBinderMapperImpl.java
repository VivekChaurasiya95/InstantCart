package in.swiggy.android.pnrscan;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f62171a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f62171a = sparseIntArray;
        sparseIntArray.put(z.fragment_irctc_pnr_scan, 1);
        sparseIntArray.put(z.fragment_irctc_pnr_scan_error, 2);
        sparseIntArray.put(z.layout_irctc_pnr_scan_loader, 3);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f62171a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/fragment_irctc_pnr_scan_0".equals(tag)) {
                        return new in.swiggy.android.pnrscan.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_irctc_pnr_scan is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/fragment_irctc_pnr_scan_error_0".equals(tag)) {
                        return new in.swiggy.android.pnrscan.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_irctc_pnr_scan_error is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/layout_irctc_pnr_scan_loader_0".equals(tag)) {
                        return new in.swiggy.android.pnrscan.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_irctc_pnr_scan_loader is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f62171a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f62182a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
