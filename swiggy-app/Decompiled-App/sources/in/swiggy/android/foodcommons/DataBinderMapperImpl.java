package in.swiggy.android.foodcommons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.foodcommons.databinding.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f51337a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(9);
        f51337a = sparseIntArray;
        sparseIntArray.put(f.back_to_top, 1);
        sparseIntArray.put(f.contextual_trigger_view, 2);
        sparseIntArray.put(f.empty_results_state, 3);
        sparseIntArray.put(f.explore_page_error_layout, 4);
        sparseIntArray.put(f.fragment_bottom_sheet_voice, 5);
        sparseIntArray.put(f.gourmet_dark_empty_results_state, 6);
        sparseIntArray.put(f.match_hour_floaty_stub, 7);
        sparseIntArray.put(f.restaurant_hidden_feedback_screen, 8);
        sparseIntArray.put(f.search_facets_bar_v2, 9);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(55);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.bottombar.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.clusterwidget.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonapp_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.contextualtriggerkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.crosspollination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.discovery.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dynamicwidget_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.foodcart_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.grouporder.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_widgets_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.lottieloader.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.nux_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.overlays.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pageconfigs.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.pagination.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchcommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchresults.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.smart_filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.splash_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.restaurant.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_instamart_item_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.multisizemxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgets.primaryfilters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f51337a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/back_to_top_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for back_to_top is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/contextual_trigger_view_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for contextual_trigger_view is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/empty_results_state_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for empty_results_state is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/explore_page_error_layout_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for explore_page_error_layout is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/fragment_bottom_sheet_voice_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_bottom_sheet_voice is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/gourmet_dark_empty_results_state_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for gourmet_dark_empty_results_state is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/match_hour_floaty_stub_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for match_hour_floaty_stub is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/restaurant_hidden_feedback_screen_0".equals(tag)) {
                            return new in.swiggy.android.foodcommons.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for restaurant_hidden_feedback_screen is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/search_facets_bar_v2_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for search_facets_bar_v2 is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f51337a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f51338a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
