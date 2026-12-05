package in.swiggy.android.filters;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.i0;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.databinding.f2;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f50703a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(22);
        f50703a = sparseIntArray;
        sparseIntArray.put(g.fragment_bottom_sheet_sort_filter_discovery, 1);
        sparseIntArray.put(g.item_facet_group, 2);
        sparseIntArray.put(g.item_filter_active_button, 3);
        sparseIntArray.put(g.item_filter_active_button_revamped, 4);
        sparseIntArray.put(g.item_filter_active_button_v2, 5);
        sparseIntArray.put(g.item_filter_disabled_selected_chip, 6);
        sparseIntArray.put(g.item_filter_group_button, 7);
        sparseIntArray.put(g.item_filter_group_divider, 8);
        sparseIntArray.put(g.item_filter_group_dropdown, 9);
        sparseIntArray.put(g.item_filter_group_dropdown_revamped, 10);
        sparseIntArray.put(g.item_filter_group_inline, 11);
        sparseIntArray.put(g.item_filter_group_inline_revamped, 12);
        sparseIntArray.put(g.item_filter_group_more_inline, 13);
        sparseIntArray.put(g.item_filter_rec_group_button, 14);
        sparseIntArray.put(g.item_filter_rec_group_dropdown, 15);
        sparseIntArray.put(g.item_filter_suggestion_v2, 16);
        sparseIntArray.put(g.item_filter_toggle_veg_nonveg_chip, 17);
        sparseIntArray.put(g.item_filter_with_animation, 18);
        sparseIntArray.put(g.item_half_card_discovery_layout, 19);
        sparseIntArray.put(g.item_quick_filter_dropdown, 20);
        sparseIntArray.put(g.menu_rating_tooltip, 21);
        sparseIntArray.put(g.view_filter_group, 22);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.base.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart_tooltip_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f50703a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/fragment_bottom_sheet_sort_filter_discovery_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_bottom_sheet_sort_filter_discovery is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/item_facet_group_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_facet_group is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_filter_active_button_0".equals(tag)) {
                            return new f2(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_active_button is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_filter_active_button_revamped_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_active_button_revamped is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_filter_active_button_v2_0".equals(tag)) {
                            return new f2(gVar, view, 23);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_active_button_v2 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/item_filter_disabled_selected_chip_0".equals(tag)) {
                            return new u3(gVar, view, 18);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_disabled_selected_chip is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_filter_group_button_0".equals(tag)) {
                            return new i0(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_button is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/item_filter_group_divider_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_divider is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/item_filter_group_dropdown_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.e(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_dropdown is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/item_filter_group_dropdown_revamped_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.e(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_dropdown_revamped is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/item_filter_group_inline_0".equals(tag)) {
                            return new f2(gVar, view, 24);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_inline is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_filter_group_inline_revamped_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_inline_revamped is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/item_filter_group_more_inline_0".equals(tag)) {
                            return new f2(gVar, view, 25);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_group_more_inline is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/item_filter_rec_group_button_0".equals(tag)) {
                            return new f2(gVar, view, 26);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_rec_group_button is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/item_filter_rec_group_dropdown_0".equals(tag)) {
                            return new f2(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_rec_group_dropdown is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/item_filter_suggestion_v2_0".equals(tag)) {
                            return new u3(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_suggestion_v2 is invalid. Received: "));
                        return null;
                    case 17:
                        if ("layout/item_filter_toggle_veg_nonveg_chip_0".equals(tag)) {
                            return new com.example.widget_inline_filters.databinding.a(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_toggle_veg_nonveg_chip is invalid. Received: "));
                        return null;
                    case 18:
                        if ("layout/item_filter_with_animation_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_filter_with_animation is invalid. Received: "));
                        return null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        if ("layout/item_half_card_discovery_layout_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_half_card_discovery_layout is invalid. Received: "));
                        return null;
                    case 20:
                        if ("layout/item_quick_filter_dropdown_0".equals(tag)) {
                            return new f2(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_quick_filter_dropdown is invalid. Received: "));
                        return null;
                    case 21:
                        if ("layout/menu_rating_tooltip_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_rating_tooltip is invalid. Received: "));
                        return null;
                    case 22:
                        if ("layout/view_filter_group_0".equals(tag)) {
                            return new in.swiggy.android.filters.databinding.j(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_filter_group is invalid. Received: "));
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
        if (viewArr.length != 0 && (i3 = f50703a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 22) {
                if ("layout/view_filter_group_0".equals(tag)) {
                    return new in.swiggy.android.filters.databinding.j(gVar, viewArr);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for view_filter_group is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f50704a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
