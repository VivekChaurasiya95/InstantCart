package in.swiggy.android.overlays;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f61335a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        f61335a = sparseIntArray;
        sparseIntArray.put(g.overlay_crouton_dark_view, 1);
        sparseIntArray.put(g.overlay_crouton_item_layout, 2);
        sparseIntArray.put(g.overlay_crouton_layout, 3);
        sparseIntArray.put(g.rating_crouton_item_layout, 4);
        sparseIntArray.put(g.rating_crouton_layout, 5);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f61335a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                kotlinx.io.a.s("view must have a tag");
            } else {
                if (i3 == 1) {
                    if ("layout/overlay_crouton_dark_view_0".equals(tag)) {
                        return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 24);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for overlay_crouton_dark_view is invalid. Received: "));
                    return null;
                }
                if (i3 == 2) {
                    if ("layout/overlay_crouton_item_layout_0".equals(tag)) {
                        return new in.swiggy.android.overlays.databinding.a(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for overlay_crouton_item_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 3) {
                    if ("layout/overlay_crouton_layout_0".equals(tag)) {
                        return new in.swiggy.android.overlays.databinding.b(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for overlay_crouton_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 4) {
                    if ("layout/rating_crouton_item_layout_0".equals(tag)) {
                        return new in.swiggy.android.clusterwidget.databinding.i(gVar, view, 23);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for rating_crouton_item_layout is invalid. Received: "));
                    return null;
                }
                if (i3 == 5) {
                    if ("layout/rating_crouton_layout_0".equals(tag)) {
                        return new in.swiggy.android.overlays.databinding.d(gVar, view);
                    }
                    com.google.gson.internal.c.t(w.j(tag, "The tag for rating_crouton_layout is invalid. Received: "));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f61335a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f61345a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
