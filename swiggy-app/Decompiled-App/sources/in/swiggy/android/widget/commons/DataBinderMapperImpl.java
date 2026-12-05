package in.swiggy.android.widget.commons;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f69512a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        f69512a = sparseIntArray;
        sparseIntArray.put(g.card_header, 1);
        sparseIntArray.put(g.card_header_action, 2);
        sparseIntArray.put(g.card_header_dls, 3);
        sparseIntArray.put(g.card_header_dynamic_image_dls, 4);
        sparseIntArray.put(g.layout_header_widget, 5);
        sparseIntArray.put(g.offer_tag_layout, 6);
        sparseIntArray.put(g.player_view, 7);
        sparseIntArray.put(g.separator_config, 8);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f69512a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/card_header_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for card_header is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/card_header_action_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for card_header_action is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/card_header_dls_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for card_header_dls is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/card_header_dynamic_image_dls_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for card_header_dynamic_image_dls is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/layout_header_widget_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for layout_header_widget is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/offer_tag_layout_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for offer_tag_layout is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/player_view_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for player_view is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/separator_config_0".equals(tag)) {
                            return new in.swiggy.android.widget.commons.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for separator_config is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f69512a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f69513a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
