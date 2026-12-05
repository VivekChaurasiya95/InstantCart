package in.swiggy.android.print;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.menupage.databinding.c0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f62248a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(16);
        f62248a = sparseIntArray;
        sparseIntArray.put(t.activity_print, 1);
        sparseIntArray.put(t.activity_print_document, 2);
        sparseIntArray.put(t.fragment_document_upload_status, 3);
        sparseIntArray.put(t.fragment_file_upload_bottom_sheet, 4);
        sparseIntArray.put(t.fragment_print, 5);
        sparseIntArray.put(t.item_document_upload_status, 6);
        sparseIntArray.put(t.layout_add_btn_v2, 7);
        sparseIntArray.put(t.layout_configuration_items_list_container, 8);
        sparseIntArray.put(t.layout_doc_print_preview_item, 9);
        sparseIntArray.put(t.layout_print_configuration_controllers, 10);
        sparseIntArray.put(t.layout_print_configuration_doc_preview_container, 11);
        sparseIntArray.put(t.layout_selector_item, 12);
        sparseIntArray.put(t.layout_toggle_btn, 13);
        sparseIntArray.put(t.print_cart_crouton_layout, 14);
        sparseIntArray.put(t.print_cart_crouton_shimmer_layout, 15);
        sparseIntArray.put(t.print_configuration_option, 16);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(21);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dash.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.instamart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.logincommon.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.swiggylocation.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.web.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.componentkit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f62248a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_print_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 21);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_print is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/activity_print_document_0".equals(tag)) {
                            return new in.swiggy.android.commonapp.databinding.g(gVar, view, 22);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_print_document is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/fragment_document_upload_status_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_document_upload_status is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/fragment_file_upload_bottom_sheet_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_file_upload_bottom_sheet is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/fragment_print_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for fragment_print is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/item_document_upload_status_0".equals(tag)) {
                            return new c0(gVar, view, 6);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_document_upload_status is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/layout_add_btn_v2_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 27);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_add_btn_v2 is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_configuration_items_list_container_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_configuration_items_list_container is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/layout_doc_print_preview_item_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_doc_print_preview_item is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/layout_print_configuration_controllers_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_print_configuration_controllers is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/layout_print_configuration_doc_preview_container_0".equals(tag)) {
                            return new in.swiggy.android.instamart_widgets.databinding.b(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_print_configuration_doc_preview_container is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/layout_selector_item_0".equals(tag)) {
                            return new in.swiggy.android.clusterwidget.databinding.j(gVar, view, 19);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_selector_item is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/layout_toggle_btn_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 0);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_toggle_btn is invalid. Received: "));
                        return null;
                    case 14:
                        if ("layout/print_cart_crouton_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for print_cart_crouton_layout is invalid. Received: "));
                        return null;
                    case 15:
                        if ("layout/print_cart_crouton_shimmer_layout_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for print_cart_crouton_shimmer_layout is invalid. Received: "));
                        return null;
                    case 16:
                        if ("layout/print_configuration_option_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for print_configuration_option is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f62248a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f62314a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
