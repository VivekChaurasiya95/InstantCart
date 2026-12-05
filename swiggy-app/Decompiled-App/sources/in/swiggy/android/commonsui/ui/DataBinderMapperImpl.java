package in.swiggy.android.commonsui.ui;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f32389a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(14);
        f32389a = sparseIntArray;
        sparseIntArray.put(l.add_to_cart_view, 1);
        sparseIntArray.put(l.crouton_view, 2);
        sparseIntArray.put(l.crouton_view_v4, 3);
        sparseIntArray.put(l.custom_dialog_layout_new, 4);
        sparseIntArray.put(l.custom_dialog_v4_layout, 5);
        sparseIntArray.put(l.exoplayer_custom_video_layout, 6);
        sparseIntArray.put(l.fragment_bottomsheet, 7);
        sparseIntArray.put(l.full_screen_video_activity, 8);
        sparseIntArray.put(l.menu_header_stories, 9);
        sparseIntArray.put(l.progress_loading_layout, 10);
        sparseIntArray.put(l.snackbar_layout, 11);
        sparseIntArray.put(l.toolbar, 12);
        sparseIntArray.put(l.toolbar_advanced, 13);
        sparseIntArray.put(l.view_illustration_details, 14);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f32389a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/add_to_cart_view_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for add_to_cart_view is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/crouton_view_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for crouton_view is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/crouton_view_v4_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for crouton_view_v4 is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/custom_dialog_layout_new_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_dialog_layout_new is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/custom_dialog_v4_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for custom_dialog_v4_layout is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/exoplayer_custom_video_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for exoplayer_custom_video_layout is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/fragment_bottomsheet_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_bottomsheet is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/full_screen_video_activity_0".equals(tag)) {
                            return new in.swiggy.android.blpathways.databinding.d(gVar, view, 13);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for full_screen_video_activity is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/menu_header_stories_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.l(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for menu_header_stories is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/progress_loading_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.m(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for progress_loading_layout is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/snackbar_layout_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for snackbar_layout is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/toolbar_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.o(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for toolbar is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/toolbar_advanced_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.n(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for toolbar_advanced is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/view_illustration_details_0".equals(tag)) {
                            return new in.swiggy.android.commonsui.ui.databinding.p(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for view_illustration_details is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f32389a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f32390a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
