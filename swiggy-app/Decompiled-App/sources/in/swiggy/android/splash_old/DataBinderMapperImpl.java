package in.swiggy.android.splash_old;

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
    public static final SparseIntArray f64504a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f64504a = sparseIntArray;
        sparseIntArray.put(d.android_12_or_above_splash_item, 1);
        sparseIntArray.put(d.fragment_splash_location, 2);
        sparseIntArray.put(d.swiggy_splash_view_item, 3);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f64504a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/android_12_or_above_splash_item_0".equals(tag)) {
                        return new in.swiggy.android.splash_old.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for android_12_or_above_splash_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/fragment_splash_location_0".equals(tag)) {
                        return new in.swiggy.android.splash_old.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_splash_location is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/swiggy_splash_view_item_0".equals(tag)) {
                        return new in.swiggy.android.splash_old.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for swiggy_splash_view_item is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f64504a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f64505a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
