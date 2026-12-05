package in.swiggy.android.widget.grid.restaurant.cards;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f72834a = new SparseIntArray(0);

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(22);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget.shared.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.rxcards.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        if (f72834a.get(i2) <= 0 || view.getTag() != null) {
            return null;
        }
        kotlinx.io.a.s("view must have a tag");
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f72834a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f72835a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
