package in.swiggy.android.widgetitem.menufooter;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f79519a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f79519a = sparseIntArray;
        sparseIntArray.put(e.menu_disclaimer_item_layout, 1);
        sparseIntArray.put(e.menu_license_layout_v4, 2);
        sparseIntArray.put(e.menu_outlet_address_v4, 3);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f79519a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/menu_disclaimer_item_layout_0".equals(tag)) {
                        return new in.swiggy.android.widgetitem.menufooter.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for menu_disclaimer_item_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/menu_license_layout_v4_0".equals(tag)) {
                        return new in.swiggy.android.widgetitem.menufooter.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for menu_license_layout_v4 is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/menu_outlet_address_v4_0".equals(tag)) {
                        return new in.swiggy.android.widgetitem.menufooter.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for menu_outlet_address_v4 is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f79519a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f79520a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
