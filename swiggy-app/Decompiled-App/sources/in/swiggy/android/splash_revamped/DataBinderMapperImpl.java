package in.swiggy.android.splash_revamped;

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
    public static final SparseIntArray f64506a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f64506a = sparseIntArray;
        sparseIntArray.put(d.address_bar_view, 1);
        sparseIntArray.put(d.fragment_splash_location_new, 2);
        sparseIntArray.put(d.fragment_splash_location_simple, 3);
        sparseIntArray.put(d.home_shimmer_discovery_without_address_bar_and_search, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(16);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f64506a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/address_bar_view_0".equals(tag)) {
                        return new in.swiggy.android.splash_revamped.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for address_bar_view is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/fragment_splash_location_new_0".equals(tag)) {
                        return new in.swiggy.android.splash_revamped.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_splash_location_new is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/fragment_splash_location_simple_0".equals(tag)) {
                        return new in.swiggy.android.splash_revamped.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_splash_location_simple is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/home_shimmer_discovery_without_address_bar_and_search_0".equals(tag)) {
                        return new in.swiggy.android.splash_revamped.databinding.f(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for home_shimmer_discovery_without_address_bar_and_search is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f64506a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f64507a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
