package in.swiggy.android.docombinedinventory;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.databinding.f2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f45692a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(11);
        f45692a = sparseIntArray;
        sparseIntArray.put(c.activity_combined_inventory, 1);
        sparseIntArray.put(c.combined_inventory_error_layout, 2);
        sparseIntArray.put(c.combined_inventory_shimmer_v2, 3);
        sparseIntArray.put(c.dineout_combined_inventory_date_slot_item, 4);
        sparseIntArray.put(c.dineout_combined_inventory_deal_note, 5);
        sparseIntArray.put(c.dineout_combined_inventory_guest_and_date_drop_down, 6);
        sparseIntArray.put(c.dineout_combined_inventory_guest_count_item, 7);
        sparseIntArray.put(c.dineout_combined_inventory_guest_count_item_v2, 8);
        sparseIntArray.put(c.dineout_combined_inventory_offer_item_v2, 9);
        sparseIntArray.put(c.dineout_combined_inventory_offer_widget_view_stub, 10);
        sparseIntArray.put(c.fragment_combined_inventory, 11);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(24);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        int i3 = f45692a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_combined_inventory_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_combined_inventory is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/combined_inventory_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for combined_inventory_error_layout is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/combined_inventory_shimmer_v2_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for combined_inventory_shimmer_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dineout_combined_inventory_date_slot_item_0".equals(tag)) {
                            return new f2(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_date_slot_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dineout_combined_inventory_deal_note_0".equals(tag)) {
                            return new f2(gVar, view, 11);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_deal_note is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/dineout_combined_inventory_guest_and_date_drop_down_0".equals(tag)) {
                            return new f2(gVar, view, 12);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_guest_and_date_drop_down is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/dineout_combined_inventory_guest_count_item_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_guest_count_item is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/dineout_combined_inventory_guest_count_item_v2_0".equals(tag)) {
                            return new f2(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_guest_count_item_v2 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/dineout_combined_inventory_offer_item_v2_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.f(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_offer_item_v2 is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/dineout_combined_inventory_offer_widget_view_stub_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.f(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_combined_inventory_offer_widget_view_stub is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/fragment_combined_inventory_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_combined_inventory is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f45692a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f45693a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
