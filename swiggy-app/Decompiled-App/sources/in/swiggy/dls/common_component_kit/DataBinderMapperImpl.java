package in.swiggy.dls.common_component_kit;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79593a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f79593a = sparseIntArray;
        sparseIntArray.put(e.dls_ck_custom_toast, 1);
        sparseIntArray.put(e.dls_ck_expiry_timer, 2);
        sparseIntArray.put(e.dls_ck_nudge_call_out_widget, 3);
        sparseIntArray.put(e.dls_ck_widget_radial_filters, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79593a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/dls_ck_custom_toast_0".equals(tag)) {
                        return new in.swiggy.dls.common_component_kit.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_custom_toast is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/dls_ck_expiry_timer_0".equals(tag)) {
                        return new in.swiggy.dls.common_component_kit.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_expiry_timer is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/dls_ck_nudge_call_out_widget_0".equals(tag)) {
                        return new in.swiggy.dls.common_component_kit.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_nudge_call_out_widget is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/dls_ck_widget_radial_filters_0".equals(tag)) {
                        return new in.swiggy.dls.common_component_kit.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dls_ck_widget_radial_filters is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79593a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79594a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
