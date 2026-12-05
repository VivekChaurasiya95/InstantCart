package in.swiggy.android.dogallery;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.e7;
import in.swiggy.android.commonapp.databinding.y;
import in.swiggy.android.dogallery.databinding.i;
import in.swiggy.android.dogallery.databinding.k;
import in.swiggy.android.dogallery.databinding.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f47073a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(13);
        f47073a = sparseIntArray;
        sparseIntArray.put(f.activity_dineout_gallery, 1);
        sparseIntArray.put(f.activity_dineout_menu, 2);
        sparseIntArray.put(f.dineout_error_layout_v2, 3);
        sparseIntArray.put(f.dineout_gallery_image_item, 4);
        sparseIntArray.put(f.dineout_gallery_page_shimmer_v2, 5);
        sparseIntArray.put(f.dineout_menu_image_item, 6);
        sparseIntArray.put(f.dineout_menu_images, 7);
        sparseIntArray.put(f.dineout_scenes_error_layout_v2, 8);
        sparseIntArray.put(f.fragment_dineout_gallery, 9);
        sparseIntArray.put(f.fragment_dineout_gallery_tab, 10);
        sparseIntArray.put(f.fragment_dineout_menu, 11);
        sparseIntArray.put(f.item_gallery_tab_view, 12);
        sparseIntArray.put(f.layout_dineout_toolbar_v2, 13);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.docommonkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f47073a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_dineout_gallery_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_dineout_gallery is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/activity_dineout_menu_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_dineout_menu is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/dineout_error_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.c(gVar, new View[]{view});
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_error_layout_v2 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/dineout_gallery_image_item_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_gallery_image_item is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/dineout_gallery_page_shimmer_v2_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_gallery_page_shimmer_v2 is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/dineout_menu_image_item_0".equals(tag)) {
                            return new y(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_menu_image_item is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/dineout_menu_images_0".equals(tag)) {
                            return new e7(gVar, view, 5);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_menu_images is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/dineout_scenes_error_layout_v2_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_scenes_error_layout_v2 is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/fragment_dineout_gallery_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_dineout_gallery is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/fragment_dineout_gallery_tab_0".equals(tag)) {
                            return new in.swiggy.android.dogallery.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_dineout_gallery_tab is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/fragment_dineout_menu_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_dineout_menu is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/item_gallery_tab_view_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for item_gallery_tab_view is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/layout_dineout_toolbar_v2_0".equals(tag)) {
                            return new l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_dineout_toolbar_v2 is invalid. Received: "));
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
        if (viewArr.length != 0 && (i3 = f47073a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else if (i3 == 3) {
                if ("layout/dineout_error_layout_v2_0".equals(tag)) {
                    return new in.swiggy.android.dogallery.databinding.c(gVar, viewArr);
                }
                com.google.gson.internal.c.t(w.j(tag, "The tag for dineout_error_layout_v2 is invalid. Received: "));
                return null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f47074a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
