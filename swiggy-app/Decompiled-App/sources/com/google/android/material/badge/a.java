package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.x0;
import com.google.android.material.b;
import com.google.android.material.d;
import com.google.android.material.internal.h;
import com.google.android.material.j;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.resources.e;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable implements h {
    public static final int q = k.Widget_MaterialComponents_Badge;
    public static final int r = b.badgeStyle;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f21908a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.material.internal.i f21909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f21910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f21911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f21912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BadgeDrawable$SavedState f21914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f21918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f21919m;
    public float n;
    public WeakReference o;
    public WeakReference p;

    public a(Context context) {
        e eVar;
        Context context2;
        WeakReference weakReference = new WeakReference(context);
        this.f21908a = weakReference;
        com.google.android.material.internal.k.c(context, com.google.android.material.internal.k.b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f21910d = new Rect();
        this.b = new i();
        this.f21911e = resources.getDimensionPixelSize(d.mtrl_badge_radius);
        this.f21913g = resources.getDimensionPixelSize(d.mtrl_badge_long_text_horizontal_padding);
        this.f21912f = resources.getDimensionPixelSize(d.mtrl_badge_with_text_radius);
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i(this);
        this.f21909c = iVar;
        iVar.f22191a.setTextAlign(Paint.Align.CENTER);
        BadgeDrawable$SavedState badgeDrawable$SavedState = new BadgeDrawable$SavedState();
        badgeDrawable$SavedState.f21897c = 255;
        badgeDrawable$SavedState.f21898d = -1;
        int i2 = k.TextAppearance_MaterialComponents_Badge;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, l.TextAppearance);
        typedArrayObtainStyledAttributes.getDimension(l.TextAppearance_android_textSize, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColor);
        com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorHint);
        com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorLink);
        typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_textStyle, 0);
        typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_typeface, 1);
        int i3 = l.TextAppearance_fontFamily;
        i3 = typedArrayObtainStyledAttributes.hasValue(i3) ? i3 : l.TextAppearance_android_fontFamily;
        typedArrayObtainStyledAttributes.getResourceId(i3, 0);
        typedArrayObtainStyledAttributes.getString(i3);
        typedArrayObtainStyledAttributes.getBoolean(l.TextAppearance_textAllCaps, false);
        com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_shadowColor);
        typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDx, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDy, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i2, l.MaterialTextAppearance);
        typedArrayObtainStyledAttributes2.hasValue(l.MaterialTextAppearance_android_letterSpacing);
        typedArrayObtainStyledAttributes2.getFloat(l.MaterialTextAppearance_android_letterSpacing, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes2.recycle();
        badgeDrawable$SavedState.b = colorStateListM.getDefaultColor();
        badgeDrawable$SavedState.f21900f = context.getString(j.mtrl_badge_numberless_content_description);
        badgeDrawable$SavedState.f21901g = com.google.android.material.i.mtrl_badge_content_description;
        badgeDrawable$SavedState.f21902h = j.mtrl_exceed_max_badge_number_content_description;
        badgeDrawable$SavedState.f21904j = true;
        this.f21914h = badgeDrawable$SavedState;
        int i4 = k.TextAppearance_MaterialComponents_Badge;
        Context context3 = (Context) weakReference.get();
        if (context3 == null || iVar.f22195f == (eVar = new e(context3, i4)) || (context2 = (Context) weakReference.get()) == null) {
            return;
        }
        iVar.b(eVar, context2);
        f();
    }

    @Override // com.google.android.material.internal.h
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        if (c() <= this.f21917k) {
            return NumberFormat.getInstance().format(c());
        }
        Context context = (Context) this.f21908a.get();
        return context == null ? "" : context.getString(j.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f21917k), "+");
    }

    public final int c() {
        if (d()) {
            return this.f21914h.f21898d;
        }
        return 0;
    }

    public final boolean d() {
        return this.f21914h.f21898d != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.f21914h.f21897c == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (d()) {
            Rect rect = new Rect();
            String strB = b();
            com.google.android.material.internal.i iVar = this.f21909c;
            iVar.f22191a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.f21915i, this.f21916j + (rect.height() / 2), iVar.f22191a);
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.o = new WeakReference(view);
        this.p = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        Context context = (Context) this.f21908a.get();
        WeakReference weakReference = this.o;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f21910d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.p;
        FrameLayout frameLayout = weakReference2 != null ? (FrameLayout) weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        BadgeDrawable$SavedState badgeDrawable$SavedState = this.f21914h;
        int i2 = badgeDrawable$SavedState.f21906l + badgeDrawable$SavedState.n;
        int i3 = badgeDrawable$SavedState.f21903i;
        if (i3 == 8388691 || i3 == 8388693) {
            this.f21916j = rect3.bottom - i2;
        } else {
            this.f21916j = rect3.top + i2;
        }
        int iC = c();
        float f2 = this.f21912f;
        if (iC <= 9) {
            if (!d()) {
                f2 = this.f21911e;
            }
            this.f21918l = f2;
            this.n = f2;
            this.f21919m = f2;
        } else {
            this.f21918l = f2;
            this.n = f2;
            this.f21919m = (this.f21909c.a(b()) / 2.0f) + this.f21913g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(d() ? d.mtrl_badge_text_horizontal_edge_offset : d.mtrl_badge_horizontal_edge_offset);
        int i4 = badgeDrawable$SavedState.f21905k + badgeDrawable$SavedState.f21907m;
        int i5 = badgeDrawable$SavedState.f21903i;
        if (i5 == 8388659 || i5 == 8388691) {
            WeakHashMap weakHashMap = x0.f10008a;
            this.f21915i = view.getLayoutDirection() == 0 ? (rect3.left - this.f21919m) + dimensionPixelSize + i4 : ((rect3.right + this.f21919m) - dimensionPixelSize) - i4;
        } else {
            WeakHashMap weakHashMap2 = x0.f10008a;
            this.f21915i = view.getLayoutDirection() == 0 ? ((rect3.right + this.f21919m) - dimensionPixelSize) - i4 : (rect3.left - this.f21919m) + dimensionPixelSize + i4;
        }
        float f3 = this.f21915i;
        float f4 = this.f21916j;
        float f5 = this.f21919m;
        float f6 = this.n;
        rect2.set((int) (f3 - f5), (int) (f4 - f6), (int) (f3 + f5), (int) (f4 + f6));
        float f7 = this.f21918l;
        i iVar = this.b;
        m mVarE = iVar.f22313a.f22301a.e();
        mVarE.b(f7);
        iVar.setShapeAppearanceModel(mVarE.a());
        if (rect.equals(rect2)) {
            return;
        }
        iVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f21914h.f21897c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f21910d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f21910d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f21914h.f21897c = i2;
        this.f21909c.f22191a.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
