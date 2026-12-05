package in.swiggy.android.docamerapaybill;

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
    public static final SparseIntArray f45370a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        f45370a = sparseIntArray;
        sparseIntArray.put(d.activity_pay_bill_dineout, 1);
        sparseIntArray.put(d.bill_input_v2, 2);
        sparseIntArray.put(d.fragment_camera, 3);
        sparseIntArray.put(d.fragment_pay_bill_dineout, 4);
        sparseIntArray.put(d.pay_bill_shimmer, 5);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(25);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dish.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docombinedinventory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f45370a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/activity_pay_bill_dineout_0".equals(tag)) {
                        return new in.swiggy.android.docamerapaybill.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for activity_pay_bill_dineout is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/bill_input_v2_0".equals(tag)) {
                        return new in.swiggy.android.docamerapaybill.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for bill_input_v2 is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/fragment_camera_0".equals(tag)) {
                        return new in.swiggy.android.docamerapaybill.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_camera is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/fragment_pay_bill_dineout_0".equals(tag)) {
                        return new in.swiggy.android.docamerapaybill.databinding.e(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_pay_bill_dineout is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/pay_bill_shimmer_0".equals(tag)) {
                        return new in.swiggy.android.docamerapaybill.databinding.f(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for pay_bill_shimmer is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f45370a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f45371a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
