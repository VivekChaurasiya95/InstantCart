package in.swiggy.android.restaurantlistingpage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f62856a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        f62856a = sparseIntArray;
        sparseIntArray.put(d.layout_restaurant_listing, 1);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(27);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dish.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcartcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f62856a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 1) {
                if ("layout/layout_restaurant_listing_0".equals(tag)) {
                    return new in.swiggy.android.restaurantlistingpage.databinding.a(gVar, view);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for layout_restaurant_listing is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f62856a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f62857a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
