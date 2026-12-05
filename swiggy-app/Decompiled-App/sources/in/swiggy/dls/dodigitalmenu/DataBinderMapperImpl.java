package in.swiggy.dls.dodigitalmenu;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.clusterwidget.databinding.j;
import in.swiggy.android.commonapp.databinding.i0;
import in.swiggy.android.menupage.databinding.c0;
import in.swiggy.dls.dodigitalmenu.databinding.i;
import in.swiggy.dls.dodigitalmenu.databinding.k;
import in.swiggy.dls.dodigitalmenu.databinding.l;
import in.swiggy.dls.dodigitalmenu.databinding.m;
import in.swiggy.dls.dodigitalmenu.databinding.n;
import in.swiggy.dls.dodigitalmenu.databinding.o;
import in.swiggy.dls.dodigitalmenu.databinding.p;
import in.swiggy.dls.dodigitalmenu.databinding.q;
import in.swiggy.dls.dodigitalmenu.databinding.s;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f83354a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(22);
        f83354a = sparseIntArray;
        sparseIntArray.put(d.activity_digital_menu, 1);
        sparseIntArray.put(d.digital_menu_error_layout_v2, 2);
        sparseIntArray.put(d.digital_menu_facet_bar, 3);
        sparseIntArray.put(d.digital_menu_filter_container, 4);
        sparseIntArray.put(d.digital_menu_switch_next_category, 5);
        sparseIntArray.put(d.fragment_digital_menu, 6);
        sparseIntArray.put(d.fragment_digital_menu_search, 7);
        sparseIntArray.put(d.item_digital_menu_masthead, 8);
        sparseIntArray.put(d.item_dm_curation_feedback, 9);
        sparseIntArray.put(d.item_grid_dm_menu_shimmer, 10);
        sparseIntArray.put(d.item_parent_category, 11);
        sparseIntArray.put(d.item_parent_category_widget, 12);
        sparseIntArray.put(d.item_single_dm_menu_shimmer, 13);
        sparseIntArray.put(d.layout_digital_menu_empty_state, 14);
        sparseIntArray.put(d.layout_digital_menu_shimmer, 15);
        sparseIntArray.put(d.layout_dm_context_trigger_container, 16);
        sparseIntArray.put(d.layout_dm_curation_shimmer, 17);
        sparseIntArray.put(d.layout_dm_curtain_raiser, 18);
        sparseIntArray.put(d.layout_dm_favorites_shimmer, 19);
        sparseIntArray.put(d.layout_dm_menu_shimmer, 20);
        sparseIntArray.put(d.layout_dm_toolbar_and_menu, 21);
        sparseIntArray.put(d.layout_lda_consent_overlay, 22);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(40);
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
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dodineoutwidgets.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.filters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.giftingCartKit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.itemcollection.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.landingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menu.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.menucommons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.notificationkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.searchkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylynx_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_textbanner.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widgetitem.dishfirst.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f83354a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_digital_menu_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_digital_menu is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/digital_menu_error_layout_v2_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.b(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for digital_menu_error_layout_v2 is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/digital_menu_facet_bar_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for digital_menu_facet_bar is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/digital_menu_filter_container_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for digital_menu_filter_container is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/digital_menu_switch_next_category_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 8);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for digital_menu_switch_next_category is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/fragment_digital_menu_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_digital_menu is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/fragment_digital_menu_search_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_digital_menu_search is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/item_digital_menu_masthead_0".equals(tag)) {
                            return new c0(gVar, view, 20);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_digital_menu_masthead is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/item_dm_curation_feedback_0".equals(tag)) {
                            return new j(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_dm_curation_feedback is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/item_grid_dm_menu_shimmer_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_grid_dm_menu_shimmer is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/item_parent_category_0".equals(tag)) {
                            return new in.swiggy.dls.dodigitalmenu.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_parent_category is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_parent_category_widget_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 9);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_parent_category_widget is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/item_single_dm_menu_shimmer_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_single_dm_menu_shimmer is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/layout_digital_menu_empty_state_0".equals(tag)) {
                            return new in.swiggy.android.widgetitem.dishfirst.databinding.a(gVar, view, 10);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_digital_menu_empty_state is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/layout_digital_menu_shimmer_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_digital_menu_shimmer is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/layout_dm_context_trigger_container_0".equals(tag)) {
                            return new m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_context_trigger_container is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/layout_dm_curation_shimmer_0".equals(tag)) {
                            return new i0(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_curation_shimmer is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/layout_dm_curtain_raiser_0".equals(tag)) {
                            return new n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_curtain_raiser is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/layout_dm_favorites_shimmer_0".equals(tag)) {
                            return new o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_favorites_shimmer is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/layout_dm_menu_shimmer_0".equals(tag)) {
                            return new p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_menu_shimmer is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/layout_dm_toolbar_and_menu_0".equals(tag)) {
                            return new q(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dm_toolbar_and_menu is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/layout_lda_consent_overlay_0".equals(tag)) {
                            return new s(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_lda_consent_overlay is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = f83354a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 2) {
                if ("layout/digital_menu_error_layout_v2_0".equals(tag)) {
                    return new in.swiggy.dls.dodigitalmenu.databinding.b(gVar, viewArr);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for digital_menu_error_layout_v2 is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f83355a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
