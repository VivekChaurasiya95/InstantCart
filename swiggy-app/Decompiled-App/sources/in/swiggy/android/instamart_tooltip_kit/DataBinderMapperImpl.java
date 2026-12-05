package in.swiggy.android.instamart_tooltip_kit;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f54267a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        f54267a = sparseIntArray;
        sparseIntArray.put(r0.tooltip_de_cx_ftue_chat, 1);
        sparseIntArray.put(r0.tooltip_dinecash, 2);
        sparseIntArray.put(r0.tooltip_final_price, 3);
        sparseIntArray.put(r0.tooltip_maxsaverr, 4);
        sparseIntArray.put(r0.tooltip_order_info, 5);
        sparseIntArray.put(r0.tooltip_switch, 6);
        sparseIntArray.put(r0.tooltip_valuesaver, 7);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(35);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.couponlessoffers.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.customisationsheets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.giftstore_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f54267a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/tooltip_de_cx_ftue_chat_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_de_cx_ftue_chat is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/tooltip_dinecash_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_dinecash is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/tooltip_final_price_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_final_price is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/tooltip_maxsaverr_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_maxsaverr is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/tooltip_order_info_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_order_info is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/tooltip_switch_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.k(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_switch is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/tooltip_valuesaver_0".equals(tag)) {
                            return new in.swiggy.android.instamart_tooltip_kit.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for tooltip_valuesaver is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f54267a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) c.f54323a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
