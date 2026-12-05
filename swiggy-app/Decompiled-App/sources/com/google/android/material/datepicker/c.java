package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.x0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.databinding.r1;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22071a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f22074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22075f;

    public c(Context context) {
        context.getClass();
        this.b = context;
        this.f22074e = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 8));
        ThemeColorMode themeColorModeS0 = kotlin.jvm.internal.m.s0(context);
        ThemeColorMode themeColorMode = ThemeColorMode.Light;
        themeColorMode = themeColorModeS0 == themeColorMode ? ThemeColorMode.Dark : themeColorMode;
        this.f22075f = themeColorMode;
        int i2 = in.swiggy.dls.componentkit.overflow.datamodels.c.f81456a[themeColorMode.ordinal()];
        this.f22071a = i2 != 1 ? i2 != 2 ? in.swiggy.dls.componentkit.f.dls_ck_black_round_corner_rad_16 : in.swiggy.dls.componentkit.f.dls_ck_black_round_corner_rad_16 : in.swiggy.dls.componentkit.f.dls_ck_white_round_corner;
    }

    public static c a(Context context, int i2) {
        in.swiggy.android.feature.logout.a.j(i2 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, com.google.android.material.l.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListM2 = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListM3 = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.MaterialCalendarItem_itemStrokeWidth, 0);
        com.google.android.material.shape.o oVarA = com.google.android.material.shape.o.a(context, typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialCalendarItem_itemShapeAppearanceOverlay, 0), new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new c(colorStateListM, colorStateListM2, colorStateListM3, dimensionPixelSize, oVarA, rect);
    }

    public r1 b() {
        Object f87262a = ((Lazy) this.f22074e).getF87262a();
        f87262a.getClass();
        return (r1) f87262a;
    }

    public void c(int i2, int i3, View view, boolean z) {
        c cVar;
        int i4;
        int i5;
        View view2;
        Function2 function2;
        PopupWindow popupWindow;
        view.getClass();
        if (!view.isAttachedToWindow() || view.getWindowToken() == null) {
            return;
        }
        PopupWindow popupWindow2 = (PopupWindow) this.f22073d;
        View contentView = popupWindow2 != null ? popupWindow2.getContentView() : null;
        if (contentView == null) {
            return;
        }
        contentView.measure(0, 0);
        int measuredWidth = contentView.getMeasuredWidth();
        if (!z) {
            cVar = this;
            i4 = i2;
            i5 = i3;
            view2 = view;
        } else if (!contentView.isLaidOut() || contentView.isLayoutRequested()) {
            cVar = this;
            i4 = i2;
            i5 = i3;
            view2 = view;
            contentView.addOnLayoutChangeListener(new in.swiggy.dls.componentkit.overflow.datamodels.d(measuredWidth, cVar, i4, view2, i5));
        } else {
            if (contentView.getWidth() != measuredWidth) {
                PopupWindow popupWindow3 = (PopupWindow) this.f22073d;
                if (Intrinsics.e(popupWindow3 != null ? Boolean.valueOf(popupWindow3.isShowing()) : null, Boolean.TRUE) && (popupWindow = (PopupWindow) this.f22073d) != null) {
                    popupWindow.dismiss();
                }
                int i6 = -(contentView.getMeasuredWidth() - i2);
                PopupWindow popupWindow4 = (PopupWindow) this.f22073d;
                if (popupWindow4 != null) {
                    com.google.android.play.core.splitinstall.o.N(popupWindow4, view, i6, i3);
                }
                in.swiggy.dls.componentkit.overflow.datamodels.e eVar = (in.swiggy.dls.componentkit.overflow.datamodels.e) this.f22072c;
                if (eVar != null && (function2 = eVar.f81464e) != null) {
                    ArrayList arrayList = eVar.f81461a;
                    PopupWindow popupWindow5 = (PopupWindow) this.f22073d;
                    function2.invoke(arrayList, Boolean.valueOf(popupWindow5 != null ? popupWindow5.isShowing() : false));
                }
            }
            cVar = this;
            i4 = i2;
            i5 = i3;
            view2 = view;
        }
        int i7 = z ? 0 : i4;
        PopupWindow popupWindow6 = (PopupWindow) cVar.f22073d;
        if (popupWindow6 != null) {
            com.google.android.play.core.splitinstall.o.N(popupWindow6, view2, i7, i5);
        }
    }

    public void d(TextView textView) {
        com.google.android.material.shape.i iVar = new com.google.android.material.shape.i();
        com.google.android.material.shape.i iVar2 = new com.google.android.material.shape.i();
        com.google.android.material.shape.o oVar = (com.google.android.material.shape.o) this.f22075f;
        iVar.setShapeAppearanceModel(oVar);
        iVar2.setShapeAppearanceModel(oVar);
        iVar.l((ColorStateList) this.f22073d);
        float f2 = this.f22071a;
        ColorStateList colorStateList = (ColorStateList) this.f22074e;
        iVar.f22313a.f22309j = f2;
        iVar.invalidateSelf();
        iVar.q(colorStateList);
        ColorStateList colorStateList2 = (ColorStateList) this.f22072c;
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList2.withAlpha(30), iVar, iVar2);
        Rect rect = (Rect) this.b;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap weakHashMap = x0.f10008a;
        textView.setBackground(insetDrawable);
    }

    public c(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i2, com.google.android.material.shape.o oVar, Rect rect) {
        in.swiggy.android.feature.logout.a.l(rect.left);
        in.swiggy.android.feature.logout.a.l(rect.top);
        in.swiggy.android.feature.logout.a.l(rect.right);
        in.swiggy.android.feature.logout.a.l(rect.bottom);
        this.b = rect;
        this.f22072c = colorStateList2;
        this.f22073d = colorStateList;
        this.f22074e = colorStateList3;
        this.f22071a = i2;
        this.f22075f = oVar;
    }
}
