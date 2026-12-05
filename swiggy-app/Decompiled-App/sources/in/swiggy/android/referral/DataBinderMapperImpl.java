package in.swiggy.android.referral;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f62518a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(13);
        f62518a = sparseIntArray;
        sparseIntArray.put(f.activity_referral_xml, 1);
        sparseIntArray.put(f.faq_bottom_sheet, 2);
        sparseIntArray.put(f.item_compact_tracker_item, 3);
        sparseIntArray.put(f.item_referral_compact_tracker, 4);
        sparseIntArray.put(f.item_referral_media_rive, 5);
        sparseIntArray.put(f.item_referral_text_info, 6);
        sparseIntArray.put(f.item_referral_top_bar, 7);
        sparseIntArray.put(f.layout_referral_compact_tracker_content, 8);
        sparseIntArray.put(f.layout_referral_error_content, 9);
        sparseIntArray.put(f.layout_referral_media_rive_content, 10);
        sparseIntArray.put(f.layout_referral_shimmer_content, 11);
        sparseIntArray.put(f.layout_referral_text_info_content, 12);
        sparseIntArray.put(f.layout_referral_top_bar_content, 13);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsFeature.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dlsutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.rive.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f62518a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_referral_xml_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.b(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for activity_referral_xml is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/faq_bottom_sheet_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.c(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for faq_bottom_sheet is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/item_compact_tracker_item_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_compact_tracker_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/item_referral_compact_tracker_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 1);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_referral_compact_tracker is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/item_referral_media_rive_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 2);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_referral_media_rive is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/item_referral_text_info_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 3);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_referral_text_info is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/item_referral_top_bar_0".equals(tag)) {
                            return new in.swiggy.android.print.databinding.f(gVar, view, 4);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for item_referral_top_bar is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/layout_referral_compact_tracker_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.e(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_compact_tracker_content is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/layout_referral_error_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_error_content is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/layout_referral_media_rive_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_media_rive_content is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/layout_referral_shimmer_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_shimmer_content is invalid. Received: "));
                        return null;
                    case 12:
                        if ("layout/layout_referral_text_info_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.i(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_text_info_content is invalid. Received: "));
                        return null;
                    case 13:
                        if ("layout/layout_referral_top_bar_content_0".equals(tag)) {
                            return new in.swiggy.android.referral.databinding.j(gVar, view);
                        }
                        com.google.gson.internal.c.t(defpackage.w.j(tag, "The tag for layout_referral_top_bar_content is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final androidx.databinding.z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f62518a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f62567a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
