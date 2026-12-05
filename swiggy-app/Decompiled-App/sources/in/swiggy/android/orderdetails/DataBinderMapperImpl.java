package in.swiggy.android.orderdetails;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.dash.databinding.g1;
import in.swiggy.android.menupage.databinding.c0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f61167a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(17);
        f61167a = sparseIntArray;
        sparseIntArray.put(g.activity_order_details, 1);
        sparseIntArray.put(g.fragment_order_detail, 2);
        sparseIntArray.put(g.item_dash_divider_layout, 3);
        sparseIntArray.put(g.item_dash_faded_layout, 4);
        sparseIntArray.put(g.item_decx_chat_entry, 5);
        sparseIntArray.put(g.item_divider_layout, 6);
        sparseIntArray.put(g.item_empty_space_layout, 7);
        sparseIntArray.put(g.item_gray_space_layout, 8);
        sparseIntArray.put(g.item_order_fooditem_layout, 9);
        sparseIntArray.put(g.item_order_paymentitem_layout, 10);
        sparseIntArray.put(g.item_order_summary, 11);
        sparseIntArray.put(g.item_order_title_layout, 12);
        sparseIntArray.put(g.item_row_help_conversation, 13);
        sparseIntArray.put(g.item_space_layout, 14);
        sparseIntArray.put(g.pager_orderdetails, 15);
        sparseIntArray.put(g.toing_error_layout, 16);
        sparseIntArray.put(g.v2_item_illustration_details, 17);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(24);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dash.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.networkutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.track.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f61167a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_order_details_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_order_details is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/fragment_order_detail_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_order_detail is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_dash_divider_layout_0".equals(tag)) {
                            return new g1(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_dash_divider_layout is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_dash_faded_layout_0".equals(tag)) {
                            return new g1(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_dash_faded_layout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_decx_chat_entry_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_decx_chat_entry is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/item_divider_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_divider_layout is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_empty_space_layout_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_empty_space_layout is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/item_gray_space_layout_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 7);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_gray_space_layout is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/item_order_fooditem_layout_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_order_fooditem_layout is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/item_order_paymentitem_layout_0".equals(tag)) {
                            return new in.swiggy.android.mxn.databinding.b(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_order_paymentitem_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/item_order_summary_0".equals(tag)) {
                            return new c0(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_order_summary is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_order_title_layout_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_order_title_layout is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/item_row_help_conversation_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_row_help_conversation is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/item_space_layout_0".equals(tag)) {
                            return new g1(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_space_layout is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/pager_orderdetails_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for pager_orderdetails is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/toing_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for toing_error_layout is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/v2_item_illustration_details_0".equals(tag)) {
                            return new in.swiggy.android.orderdetails.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for v2_item_illustration_details is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f61167a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f61168a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
