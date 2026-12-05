package in.swiggy.android.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.print.w;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedDocPreviewView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68165a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f68167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f68169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f68170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f68171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f68172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f68173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f68174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f68175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f68176m;
    public i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDocPreviewView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f68165a = true;
        int i3 = (int) (4.0f * getResources().getDisplayMetrics().density);
        this.b = i3;
        int i4 = (int) (7.0f * getResources().getDisplayMetrics().density);
        this.f68166c = i4;
        int iC = c(in.swiggy.android.dls.g.chalk100, in.swiggy.android.commonsui.ui.f.white);
        this.f68168e = iC;
        int iC2 = c(in.swiggy.android.commonsui.ui.f.ten_percent_black, in.swiggy.android.commonsui.ui.f.transparent);
        this.f68170g = iC2;
        float dimension = (int) (2.0f * getResources().getDisplayMetrics().density);
        this.f68171h = dimension;
        this.f68173j = 0.9f;
        this.f68174k = 0.8f;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f68175l = appCompatImageView;
        setClipToPadding(false);
        setClipChildren(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w.StackedDocPreviewView, i2, 0);
            typedArrayObtainStyledAttributes.getClass();
            this.f68165a = typedArrayObtainStyledAttributes.getBoolean(w.StackedDocPreviewView_stackEnabled, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.StackedDocPreviewView_stackVerticalOffset, i3);
            this.b = dimensionPixelSize < 0 ? 0 : dimensionPixelSize;
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.StackedDocPreviewView_stackHorizontalOffset, i4);
            this.f68166c = dimensionPixelSize2 < 0 ? 0 : dimensionPixelSize2;
            int i5 = w.StackedDocPreviewView_stackCornerRadius;
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(i5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.f68167d = dimension2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : dimension2;
            this.f68168e = typedArrayObtainStyledAttributes.getColor(w.StackedDocPreviewView_stackPageBackgroundColor, iC);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(w.StackedDocPreviewView_stackStrokeWidth, 0);
            this.f68169f = dimensionPixelSize3 >= 0 ? dimensionPixelSize3 : 0;
            this.f68170g = typedArrayObtainStyledAttributes.getColor(w.StackedDocPreviewView_stackStrokeColor, iC2);
            float fC = r.c(typedArrayObtainStyledAttributes.getFloat(w.StackedDocPreviewView_stackMaxAlpha, 0.9f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            this.f68173j = fC;
            float fC2 = r.c(typedArrayObtainStyledAttributes.getFloat(w.StackedDocPreviewView_stackMinAlpha, 0.8f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            this.f68174k = fC2;
            if (fC2 > fC) {
                this.f68174k = fC;
                this.f68173j = fC2;
            }
            if (typedArrayObtainStyledAttributes.hasValue(w.StackedDocPreviewView_stackMaxElevation)) {
                dimension = typedArrayObtainStyledAttributes.getDimension(w.StackedDocPreviewView_stackMaxElevation, dimension);
            } else if (typedArrayObtainStyledAttributes.hasValue(w.StackedDocPreviewView_stackElevation)) {
                dimension = typedArrayObtainStyledAttributes.getDimension(w.StackedDocPreviewView_stackElevation, dimension);
            }
            dimension = dimension < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : dimension;
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(w.StackedDocPreviewView_stackMinElevation, this.f68172i);
            f2 = dimension3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? dimension3 : f2;
            this.f68171h = dimension;
            this.f68172i = f2;
            if (f2 > dimension) {
                this.f68172i = dimension;
                this.f68171h = f2;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final MaterialCardView a() {
        MaterialCardView materialCardView = new MaterialCardView(getContext());
        materialCardView.setClickable(false);
        materialCardView.setFocusable(false);
        materialCardView.setImportantForAccessibility(2);
        materialCardView.setCardBackgroundColor(this.f68168e);
        materialCardView.setRadius(this.f68167d);
        materialCardView.setUseCompatPadding(false);
        materialCardView.setPreventCornerOverlap(false);
        int i2 = this.f68169f;
        if (i2 > 0) {
            materialCardView.setStrokeWidth(i2);
            materialCardView.setStrokeColor(this.f68170g);
        }
        return materialCardView;
    }

    public final void b() {
        ViewParent parent = this.f68175l.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f68175l);
        }
        removeAllViews();
        int i2 = (this.f68165a ? 3 : 1) - 1;
        int i3 = this.b;
        int i4 = i2 * i3;
        if (i2 > 0) {
            while (i2 > 0) {
                int i5 = this.f68166c * i2;
                int i6 = i4 - (i2 * i3);
                if (i6 < 0) {
                    i6 = 0;
                }
                float f2 = this.f68173j;
                float fA = a1.a(this.f68174k, f2, (i2 - 1) / 1.0f, f2);
                MaterialCardView materialCardViewA = a();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.setMarginStart(i5);
                layoutParams.setMarginEnd(i5);
                layoutParams.topMargin = i6;
                materialCardViewA.setLayoutParams(layoutParams);
                materialCardViewA.setCardElevation(this.f68172i);
                materialCardViewA.setAlpha(fA);
                addView(materialCardViewA);
                i2--;
            }
        }
        MaterialCardView materialCardViewA2 = a();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = i4;
        materialCardViewA2.setLayoutParams(layoutParams2);
        materialCardViewA2.setCardElevation(this.f68171h);
        materialCardViewA2.setClipChildren(true);
        materialCardViewA2.setClipToPadding(true);
        ViewGroup.LayoutParams layoutParams3 = this.f68175l.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        ImageView imageView = this.f68175l;
        if (layoutParams4 == null) {
            layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.gravity = 17;
        }
        imageView.setLayoutParams(layoutParams4);
        materialCardViewA2.addView(this.f68175l);
        addView(materialCardViewA2);
        requestLayout();
        invalidate();
        j jVar = this.f68176m;
        if (jVar != null) {
            d(jVar.b, jVar.f68270c, jVar.f68269a);
        }
    }

    public final int c(int i2, int i3) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(getContext().getColor(i2));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = Integer.valueOf(getContext().getColor(i3));
        }
        return ((Number) failure).intValue();
    }

    public final void d(int i2, int i3, boolean z) {
        this.f68176m = new j(z, i2, i3);
        int i4 = this.f68165a ? this.b * 2 : 0;
        if (i2 < 0) {
            i2 = 0;
        }
        int i5 = i3 - i4;
        int i6 = i5 >= 0 ? i5 : 0;
        i iVar = this.n;
        if (iVar != null) {
            this.f68175l.removeCallbacks(iVar);
        }
        i iVar2 = new i(this, z, i2, i6);
        this.n = iVar2;
        this.f68175l.post(iVar2);
    }

    @NotNull
    public final ImageView getOrCreateImageView$instamart_print() {
        return this.f68175l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.n;
        if (iVar != null) {
            this.f68175l.removeCallbacks(iVar);
        }
        this.n = null;
        this.f68176m = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            if (getChildCount() != 1 || !(getChildAt(0) instanceof ImageView)) {
                defpackage.e.f("StackedDocPreviewView supports at most one ImageView child.");
                return;
            }
            View childAt = getChildAt(0);
            childAt.getClass();
            this.f68175l = (ImageView) childAt;
            removeAllViews();
        }
        b();
    }

    public final void setGrayscale(boolean z) {
        if (!z) {
            this.f68175l.clearColorFilter();
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f68175l.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final void setStackEnabled(boolean z) {
        if (this.f68165a == z) {
            return;
        }
        this.f68165a = z;
        b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedDocPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedDocPreviewView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ StackedDocPreviewView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
