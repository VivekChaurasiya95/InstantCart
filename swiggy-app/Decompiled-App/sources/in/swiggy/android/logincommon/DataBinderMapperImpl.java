package in.swiggy.android.logincommon;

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
    public static final SparseIntArray f55576a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        f55576a = sparseIntArray;
        sparseIntArray.put(c.policy_consent_layout, 1);
        sparseIntArray.put(c.policy_consent_layout_v2, 2);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f55576a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/policy_consent_layout_0".equals(tag)) {
                        return new in.swiggy.android.logincommon.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for policy_consent_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/policy_consent_layout_v2_0".equals(tag)) {
                        return new in.swiggy.android.logincommon.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for policy_consent_layout_v2 is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f55576a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f55577a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
