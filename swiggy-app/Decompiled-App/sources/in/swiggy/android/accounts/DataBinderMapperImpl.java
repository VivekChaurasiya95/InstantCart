package in.swiggy.android.accounts;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f29258a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        f29258a = sparseIntArray;
        sparseIntArray.put(f.account_help_pill, 1);
        sparseIntArray.put(f.activity_accounts_container, 2);
        sparseIntArray.put(f.custom_drop_down_menu, 3);
        sparseIntArray.put(f.fragment_account_litho, 4);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.logincommon.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.networkutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.overlays.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f29258a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/account_help_pill_0".equals(tag)) {
                        return new in.swiggy.android.accounts.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for account_help_pill is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/activity_accounts_container_0".equals(tag)) {
                        return new in.swiggy.android.accounts.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for activity_accounts_container is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/custom_drop_down_menu_0".equals(tag)) {
                        return new in.swiggy.android.accounts.databinding.c(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for custom_drop_down_menu is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/fragment_account_litho_0".equals(tag)) {
                        return new in.swiggy.android.accounts.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_account_litho is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f29258a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) b.f29261a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
