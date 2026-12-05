package in.swiggy.android.imshoppinglist;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.databinding.f2;
import in.swiggy.android.imshoppinglist.databinding.i;
import in.swiggy.android.imshoppinglist.databinding.k;
import in.swiggy.android.imshoppinglist.databinding.l;
import in.swiggy.android.imshoppinglist.databinding.m;
import in.swiggy.android.imshoppinglist.databinding.n;
import in.swiggy.android.imshoppinglist.databinding.o;
import in.swiggy.android.imshoppinglist.databinding.q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f53043a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(16);
        f53043a = sparseIntArray;
        sparseIntArray.put(e.activity_shopping_list, 1);
        sparseIntArray.put(e.activity_shopping_list_search, 2);
        sparseIntArray.put(e.activity_shopping_list_v2, 3);
        sparseIntArray.put(e.dialog_generic_shopping_list, 4);
        sparseIntArray.put(e.dls_loader_item_layout, 5);
        sparseIntArray.put(e.fragment_save_shopping_list_popup, 6);
        sparseIntArray.put(e.fragment_shopping_list, 7);
        sparseIntArray.put(e.fragment_shopping_list_results, 8);
        sparseIntArray.put(e.fragment_shopping_list_search, 9);
        sparseIntArray.put(e.instamart_shopping_list_variant_selection_layout, 10);
        sparseIntArray.put(e.layout_shopping_list_fragment_header, 11);
        sparseIntArray.put(e.layout_shopping_list_fragment_v2, 12);
        sparseIntArray.put(e.layout_shopping_list_fragment_v2_half_card, 13);
        sparseIntArray.put(e.layout_shopping_list_search_info_popup, 14);
        sparseIntArray.put(e.shopping_list_result_section, 15);
        sparseIntArray.put(e.shopping_list_search_query, 16);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(45);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.couponlessoffers.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.payment.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchsuggestion.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_grid_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f53043a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_shopping_list_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 16);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_shopping_list is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/activity_shopping_list_search_0".equals(tag)) {
                            return new in.swiggy.android.imshoppinglist.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_shopping_list_search is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/activity_shopping_list_v2_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_shopping_list_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dialog_generic_shopping_list_0".equals(tag)) {
                            return new in.swiggy.android.imshoppinglist.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dialog_generic_shopping_list is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dls_loader_item_layout_0".equals(tag)) {
                            return new f2(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dls_loader_item_layout is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/fragment_save_shopping_list_popup_0".equals(tag)) {
                            return new in.swiggy.android.imshoppinglist.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_save_shopping_list_popup is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/fragment_shopping_list_0".equals(tag)) {
                            return new in.swiggy.android.imshoppinglist.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_shopping_list is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/fragment_shopping_list_results_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_shopping_list_results is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/fragment_shopping_list_search_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_shopping_list_search is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/instamart_shopping_list_variant_selection_layout_0".equals(tag)) {
                            return new in.swiggy.android.docombinedinventory.databinding.e(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for instamart_shopping_list_variant_selection_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/layout_shopping_list_fragment_header_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_shopping_list_fragment_header is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/layout_shopping_list_fragment_v2_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_shopping_list_fragment_v2 is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/layout_shopping_list_fragment_v2_half_card_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_shopping_list_fragment_v2_half_card is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/layout_shopping_list_search_info_popup_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_shopping_list_search_info_popup is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/shopping_list_result_section_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shopping_list_result_section is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/shopping_list_search_query_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for shopping_list_search_query is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f53043a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) b.f53045a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
