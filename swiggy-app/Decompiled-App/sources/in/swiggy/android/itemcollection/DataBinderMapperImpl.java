package in.swiggy.android.itemcollection;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.docombinedinventory.databinding.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f55328a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f55328a = sparseIntArray;
        sparseIntArray.put(c.item_collection_quicks_dish_item, 1);
        sparseIntArray.put(c.item_collection_quicks_dish_title, 2);
        sparseIntArray.put(c.quicks_empty_state, 3);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f55328a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/item_collection_quicks_dish_item_0".equals(tag)) {
                        return new in.swiggy.android.itemcollection.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_collection_quicks_dish_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/item_collection_quicks_dish_title_0".equals(tag)) {
                        return new e(gVar, view, 6);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for item_collection_quicks_dish_title is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/quicks_empty_state_0".equals(tag)) {
                        return new com.example.widget_inline_filters.databinding.a(gVar, view, 27);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for quicks_empty_state is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f55328a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) b.f55330a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
