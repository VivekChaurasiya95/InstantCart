package in.swiggy.android.commonsFeature;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f32046a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        f32046a = sparseIntArray;
        sparseIntArray.put(d.swiggy_snackbar, 1);
        sparseIntArray.put(d.swiggy_snackbar_v4, 2);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f32046a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/swiggy_snackbar_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 2);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for swiggy_snackbar is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/swiggy_snackbar_v4_0".equals(tag)) {
                        return new in.swiggy.android.commonapp.databinding.g(gVar, view, 3);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for swiggy_snackbar_v4 is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f32046a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f32047a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
