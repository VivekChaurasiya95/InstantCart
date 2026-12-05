package in.swiggy.android.searchpagecommons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f63815a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        f63815a = sparseIntArray;
        sparseIntArray.put(e.filter_popup_clearall_item, 1);
        sparseIntArray.put(e.filter_popup_item, 2);
        sparseIntArray.put(e.filter_tool_tip_popup, 3);
        sparseIntArray.put(e.filter_tool_tip_popup_ux4, 4);
        sparseIntArray.put(e.search_filter_popup, 5);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(30);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchlanding.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f63815a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/filter_popup_clearall_item_0".equals(tag)) {
                        return new in.swiggy.android.searchpagecommons.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for filter_popup_clearall_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/filter_popup_item_0".equals(tag)) {
                        return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 25);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for filter_popup_item is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/filter_tool_tip_popup_0".equals(tag)) {
                        return new in.swiggy.android.searchpagecommons.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for filter_tool_tip_popup is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/filter_tool_tip_popup_ux4_0".equals(tag)) {
                        return new in.swiggy.android.searchpagecommons.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for filter_tool_tip_popup_ux4 is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/search_filter_popup_0".equals(tag)) {
                        return new in.swiggy.android.searchpagecommons.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for search_filter_popup is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f63815a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f63820a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
