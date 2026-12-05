package in.swiggy.android.mndutils;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f57084a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f57084a = sparseIntArray;
        sparseIntArray.put(k.dineout_lite_switching_layout, 1);
        sparseIntArray.put(k.dineout_no_internet_error_layout, 2);
        sparseIntArray.put(k.dineout_scenes_error_layout, 3);
        sparseIntArray.put(k.stub_voucher_cart_crouton, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(18);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.addresskit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.bottombar.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.contextualtriggerkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f57084a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/dineout_lite_switching_layout_0".equals(tag)) {
                        return new in.swiggy.android.mndutils.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_lite_switching_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/dineout_no_internet_error_layout_0".equals(tag)) {
                        return new in.swiggy.android.mndutils.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_no_internet_error_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/dineout_scenes_error_layout_0".equals(tag)) {
                        return new in.swiggy.android.mndutils.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_scenes_error_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/stub_voucher_cart_crouton_0".equals(tag)) {
                        return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 8);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for stub_voucher_cart_crouton is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f57084a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) c.f57087a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
