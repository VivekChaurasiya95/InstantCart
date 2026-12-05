package in.swiggy.android.web;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.track.databinding.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f68536a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        f68536a = sparseIntArray;
        sparseIntArray.put(f.custom_intent_chooser_bottomsheet, 1);
        sparseIntArray.put(f.custom_intent_chooser_bottomsheet_v2, 2);
        sparseIntArray.put(f.custom_intent_chooser_item, 3);
        sparseIntArray.put(f.custom_intent_chooser_item_v2, 4);
        sparseIntArray.put(f.view_instamart_loader, 5);
        sparseIntArray.put(f.view_quiz_loader, 6);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(11);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f68536a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/custom_intent_chooser_bottomsheet_0".equals(tag)) {
                            return new in.swiggy.android.web.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_intent_chooser_bottomsheet is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/custom_intent_chooser_bottomsheet_v2_0".equals(tag)) {
                            return new in.swiggy.android.web.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_intent_chooser_bottomsheet_v2 is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/custom_intent_chooser_item_0".equals(tag)) {
                            return new l0(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_intent_chooser_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/custom_intent_chooser_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_intent_chooser_item_v2 is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/view_instamart_loader_0".equals(tag)) {
                            return new in.swiggy.android.web.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_instamart_loader is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/view_quiz_loader_0".equals(tag)) {
                            return new in.swiggy.android.web.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_quiz_loader is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f68536a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f68539a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
