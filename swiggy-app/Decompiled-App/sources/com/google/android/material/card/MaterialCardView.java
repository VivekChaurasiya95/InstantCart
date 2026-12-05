package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.view.x0;
import com.bumptech.glide.e;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends CardView implements Checkable, z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f22003k = {R.attr.state_checkable};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f22004l = {R.attr.state_checked};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f22005m = {com.google.android.material.b.state_dragged};
    public static final int n = k.Widget_MaterialComponents_CardView;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f22006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f22007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22009j;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i2) {
        int i3 = n;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f22008i = false;
        this.f22009j = false;
        this.f22007h = true;
        TypedArray typedArrayD = com.google.android.material.internal.k.d(getContext(), attributeSet, l.MaterialCardView, i2, i3, new int[0]);
        c cVar = new c(this, attributeSet, i2);
        this.f22006g = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        i iVar = cVar.f22011c;
        iVar.l(cardBackgroundColor);
        cVar.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.h();
        MaterialCardView materialCardView = cVar.f22010a;
        ColorStateList colorStateListM = e.m(materialCardView.getContext(), typedArrayD, l.MaterialCardView_strokeColor);
        cVar.f22021m = colorStateListM;
        if (colorStateListM == null) {
            cVar.f22021m = ColorStateList.valueOf(-1);
        }
        cVar.f22015g = typedArrayD.getDimensionPixelSize(l.MaterialCardView_strokeWidth, 0);
        boolean z = typedArrayD.getBoolean(l.MaterialCardView_android_checkable, false);
        cVar.r = z;
        materialCardView.setLongClickable(z);
        cVar.f22019k = e.m(materialCardView.getContext(), typedArrayD, l.MaterialCardView_checkedIconTint);
        cVar.e(e.r(materialCardView.getContext(), typedArrayD, l.MaterialCardView_checkedIcon));
        cVar.f22014f = typedArrayD.getDimensionPixelSize(l.MaterialCardView_checkedIconSize, 0);
        cVar.f22013e = typedArrayD.getDimensionPixelSize(l.MaterialCardView_checkedIconMargin, 0);
        ColorStateList colorStateListM2 = e.m(materialCardView.getContext(), typedArrayD, l.MaterialCardView_rippleColor);
        cVar.f22018j = colorStateListM2;
        if (colorStateListM2 == null) {
            cVar.f22018j = ColorStateList.valueOf(u.y(materialCardView, com.google.android.material.b.colorControlHighlight));
        }
        ColorStateList colorStateListM3 = e.m(materialCardView.getContext(), typedArrayD, l.MaterialCardView_cardForegroundColor);
        colorStateListM3 = colorStateListM3 == null ? ColorStateList.valueOf(0) : colorStateListM3;
        i iVar2 = cVar.f22012d;
        iVar2.l(colorStateListM3);
        int[] iArr = com.google.android.material.ripple.a.f22282a;
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.f22018j);
        }
        iVar.k(materialCardView.getCardElevation());
        float f2 = cVar.f22015g;
        ColorStateList colorStateList = cVar.f22021m;
        iVar2.f22313a.f22309j = f2;
        iVar2.invalidateSelf();
        iVar2.q(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(iVar));
        Drawable drawableC = materialCardView.isClickable() ? cVar.c() : iVar2;
        cVar.f22016h = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayD.recycle();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f22006g.f22011c.getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public final void b(int i2, int i3, int i4, int i5) {
        c cVar = this.f22006g;
        cVar.b.set(i2, i3, i4, i5);
        cVar.h();
    }

    public final void c() {
        c cVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (cVar = this.f22006g).n) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i2 = bounds.bottom;
        cVar.n.setBounds(bounds.left, bounds.top, bounds.right, i2 - 1);
        cVar.n.setBounds(bounds.left, bounds.top, bounds.right, i2);
    }

    public final void d(int i2, int i3, int i4, int i5) {
        super.b(i2, i3, i4, i5);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f22006g.f22011c.f22313a.f22302c;
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f22006g.f22012d.f22313a.f22302c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f22006g.f22017i;
    }

    public int getCheckedIconMargin() {
        return this.f22006g.f22013e;
    }

    public int getCheckedIconSize() {
        return this.f22006g.f22014f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f22006g.f22019k;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f22006g.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f22006g.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f22006g.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f22006g.b.top;
    }

    public float getProgress() {
        return this.f22006g.f22011c.f22313a.f22308i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f22006g.f22011c.g();
    }

    public ColorStateList getRippleColor() {
        return this.f22006g.f22018j;
    }

    @Override // com.google.android.material.shape.z
    @NonNull
    public o getShapeAppearanceModel() {
        return this.f22006g.f22020l;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f22006g.f22021m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f22006g.f22021m;
    }

    public int getStrokeWidth() {
        return this.f22006g.f22015g;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f22008i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.facebook.appevents.internal.e.U(this, this.f22006g.f22011c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 3);
        c cVar = this.f22006g;
        if (cVar != null && cVar.r) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22003k);
        }
        if (this.f22008i) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22004l);
        }
        if (this.f22009j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22005m);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f22008i);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.f22006g;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.r);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f22008i);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        c cVar = this.f22006g;
        MaterialCardView materialCardView = cVar.f22010a;
        MaterialCardView materialCardView2 = cVar.f22010a;
        if (cVar.o != null) {
            int i6 = cVar.f22013e;
            int i7 = cVar.f22014f;
            int iCeil = (measuredWidth - i6) - i7;
            int iCeil2 = (measuredHeight - i6) - i7;
            if (materialCardView.getUseCompatPadding()) {
                float maxCardElevation = materialCardView2.getMaxCardElevation() * 1.5f;
                boolean zG = cVar.g();
                float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                iCeil2 -= (int) Math.ceil((maxCardElevation + (zG ? cVar.a() : 0.0f)) * 2.0f);
                float maxCardElevation2 = materialCardView2.getMaxCardElevation();
                if (cVar.g()) {
                    fA = cVar.a();
                }
                iCeil -= (int) Math.ceil((maxCardElevation2 + fA) * 2.0f);
            }
            int i8 = iCeil2;
            int i9 = cVar.f22013e;
            WeakHashMap weakHashMap = x0.f10008a;
            if (materialCardView.getLayoutDirection() == 1) {
                i5 = iCeil;
                i4 = i9;
            } else {
                i4 = iCeil;
                i5 = i9;
            }
            cVar.o.setLayerInset(2, i4, cVar.f22013e, i5, i8);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f22007h) {
            c cVar = this.f22006g;
            if (!cVar.q) {
                LogInstrumentation.i("MaterialCardView", "Setting a custom background is not supported.");
                cVar.q = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i2) {
        this.f22006g.f22011c.l(ColorStateList.valueOf(i2));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        c cVar = this.f22006g;
        cVar.f22011c.k(cVar.f22010a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        i iVar = this.f22006g.f22012d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        iVar.l(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f22006g.r = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f22008i != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f22006g.e(drawable);
    }

    public void setCheckedIconMargin(int i2) {
        this.f22006g.f22013e = i2;
    }

    public void setCheckedIconMarginResource(int i2) {
        if (i2 != -1) {
            this.f22006g.f22013e = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconResource(int i2) {
        this.f22006g.e(e.q(getContext(), i2));
    }

    public void setCheckedIconSize(int i2) {
        this.f22006g.f22014f = i2;
    }

    public void setCheckedIconSizeResource(int i2) {
        if (i2 != 0) {
            this.f22006g.f22014f = getResources().getDimensionPixelSize(i2);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.f22006g;
        cVar.f22019k = colorStateList;
        Drawable drawable = cVar.f22017i;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        c cVar = this.f22006g;
        if (cVar != null) {
            Drawable drawable = cVar.f22016h;
            MaterialCardView materialCardView = cVar.f22010a;
            Drawable drawableC = materialCardView.isClickable() ? cVar.c() : cVar.f22012d;
            cVar.f22016h = drawableC;
            if (drawable != drawableC) {
                if (materialCardView.getForeground() instanceof InsetDrawable) {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                } else {
                    materialCardView.setForeground(cVar.d(drawableC));
                }
            }
        }
    }

    public void setDragged(boolean z) {
        if (this.f22009j != z) {
            this.f22009j = z;
            refreshDrawableState();
            c();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.f22006g.i();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        c cVar = this.f22006g;
        cVar.i();
        cVar.h();
    }

    public void setProgress(float f2) {
        c cVar = this.f22006g;
        cVar.f22011c.m(f2);
        i iVar = cVar.f22012d;
        if (iVar != null) {
            iVar.m(f2);
        }
        i iVar2 = cVar.p;
        if (iVar2 != null) {
            iVar2.m(f2);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f2) {
        super.setRadius(f2);
        c cVar = this.f22006g;
        m mVarE = cVar.f22020l.e();
        mVarE.b(f2);
        cVar.f(mVarE.a());
        cVar.f22016h.invalidateSelf();
        if (cVar.g() || (cVar.f22010a.getPreventCornerOverlap() && !cVar.f22011c.j())) {
            cVar.h();
        }
        if (cVar.g()) {
            cVar.i();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.f22006g;
        cVar.f22018j = colorStateList;
        int[] iArr = com.google.android.material.ripple.a.f22282a;
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i2) {
        ColorStateList colorStateListB = androidx.compose.ui.graphics.b.b(getContext(), i2);
        c cVar = this.f22006g;
        cVar.f22018j = colorStateListB;
        int[] iArr = com.google.android.material.ripple.a.f22282a;
        RippleDrawable rippleDrawable = cVar.n;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListB);
        }
    }

    @Override // com.google.android.material.shape.z
    public void setShapeAppearanceModel(@NonNull o oVar) {
        setClipToOutline(oVar.d(getBoundsAsRectF()));
        this.f22006g.f(oVar);
    }

    public void setStrokeColor(int i2) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        c cVar = this.f22006g;
        if (cVar.f22021m == colorStateListValueOf) {
            return;
        }
        cVar.f22021m = colorStateListValueOf;
        i iVar = cVar.f22012d;
        iVar.f22313a.f22309j = cVar.f22015g;
        iVar.invalidateSelf();
        iVar.q(colorStateListValueOf);
    }

    public void setStrokeWidth(int i2) {
        c cVar = this.f22006g;
        if (i2 == cVar.f22015g) {
            return;
        }
        cVar.f22015g = i2;
        i iVar = cVar.f22012d;
        ColorStateList colorStateList = cVar.f22021m;
        iVar.f22313a.f22309j = i2;
        iVar.invalidateSelf();
        iVar.q(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        c cVar = this.f22006g;
        cVar.i();
        cVar.h();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.f22006g;
        if (cVar != null && cVar.r && isEnabled()) {
            this.f22008i = !this.f22008i;
            refreshDrawableState();
            c();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f22006g.f22011c.l(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f22006g;
        if (cVar.f22021m == colorStateList) {
            return;
        }
        cVar.f22021m = colorStateList;
        i iVar = cVar.f22012d;
        iVar.f22313a.f22309j = cVar.f22015g;
        iVar.invalidateSelf();
        iVar.q(colorStateList);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.materialCardViewStyle);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }
}
