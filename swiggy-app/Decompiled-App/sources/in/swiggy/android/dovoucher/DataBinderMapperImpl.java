package in.swiggy.android.dovoucher;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.databinding.f2;
import in.swiggy.android.dovoucher.databinding.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f47385a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        f47385a = sparseIntArray;
        sparseIntArray.put(c.dineout_steal_deal_error_layout, 1);
        sparseIntArray.put(c.fragment_voucher_detail_dialog, 2);
        sparseIntArray.put(c.item_dine_cash_voucher_card_dineout, 3);
        sparseIntArray.put(c.item_voucher_card_dineout, 4);
        sparseIntArray.put(c.layout_voucher_cart_crouton, 5);
        sparseIntArray.put(c.voucher_card_shimmer, 6);
        sparseIntArray.put(c.widget_voucher_cart_crouton, 7);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docombinedinventory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f47385a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/dineout_steal_deal_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.dovoucher.databinding.a(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_steal_deal_error_layout is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_voucher_detail_dialog_0".equals(tag)) {
                            return new in.swiggy.android.dovoucher.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_voucher_detail_dialog is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_dine_cash_voucher_card_dineout_0".equals(tag)) {
                            return new f2(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_dine_cash_voucher_card_dineout is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_voucher_card_dineout_0".equals(tag)) {
                            return new f2(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_voucher_card_dineout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_voucher_cart_crouton_0".equals(tag)) {
                            return new in.swiggy.android.dovoucher.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_voucher_cart_crouton is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/voucher_card_shimmer_0".equals(tag)) {
                            return new e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for voucher_card_shimmer is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/widget_voucher_cart_crouton_0".equals(tag)) {
                            return new in.swiggy.android.dovoucher.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for widget_voucher_cart_crouton is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = f47385a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 1) {
                if ("layout/dineout_steal_deal_error_layout_0".equals(tag)) {
                    return new in.swiggy.android.dovoucher.databinding.a(gVar, viewArr);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_steal_deal_error_layout is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f47386a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
