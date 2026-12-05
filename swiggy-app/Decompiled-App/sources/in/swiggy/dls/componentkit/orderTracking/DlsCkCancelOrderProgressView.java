package in.swiggy.dls.componentkit.orderTracking;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.dls.componentkit.n;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkCancelOrderProgressView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81242a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f81245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f81246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f81247g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkCancelOrderProgressView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f81242a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.DlsCkCancelOrderProgressView, i2, i3);
        typedArrayObtainStyledAttributes.getClass();
        this.f81242a = typedArrayObtainStyledAttributes.getInt(n.DlsCkCancelOrderProgressView_dls_ck_maxBarCount, 1);
        this.b = typedArrayObtainStyledAttributes.getInt(n.DlsCkCancelOrderProgressView_dls_ck_activeBarCount, 0);
        this.f81243c = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkCancelOrderProgressView_dls_ck_barWidth, 50);
        this.f81244d = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkCancelOrderProgressView_dls_ck_barMargin, 10);
        this.f81245e = typedArrayObtainStyledAttributes.getDrawable(n.DlsCkCancelOrderProgressView_dls_ck_activeBarDrawable);
        this.f81246f = typedArrayObtainStyledAttributes.getDrawable(n.DlsCkCancelOrderProgressView_dls_ck_inactiveBarDrawable);
        if (typedArrayObtainStyledAttributes.hasValue(n.DlsCkCancelOrderProgressView_dls_ck_activeBarTint)) {
            this.f81247g = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(n.DlsCkCancelOrderProgressView_dls_ck_activeBarTint, 0));
        }
        a();
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f81243c, -1);
        layoutParams.setMarginEnd(this.f81244d);
        int i2 = this.f81242a;
        int i3 = 0;
        while (i3 < i2) {
            View view = new View(getContext());
            view.setLayoutParams(layoutParams);
            b(view, i3 < this.b);
            addView(view);
            i3++;
        }
    }

    public final void b(View view, boolean z) {
        Integer num;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        if (!z) {
            if (view != null) {
                view.setBackground(this.f81246f);
                return;
            }
            return;
        }
        Drawable drawable = this.f81245e;
        Drawable drawableMutate = (drawable == null || (constantState = drawable.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null) ? null : drawableNewDrawable.mutate();
        if (drawableMutate != null && (num = this.f81247g) != null) {
            num.getClass();
            drawableMutate.setTint(num.intValue());
        }
        if (view != null) {
            if (drawableMutate != null) {
                drawable = drawableMutate;
            }
            view.setBackground(drawable);
        }
    }

    public final void setActiveBarCount(int i2) {
        int i3 = this.f81242a;
        if (i2 > i3) {
            i2 = i3;
        }
        this.b = i2;
        int i4 = 0;
        while (i4 < i3) {
            b(getChildAt(i4), i4 < this.b);
            i4++;
        }
    }

    public final void setActiveBarTint(int i2) {
        this.f81247g = Integer.valueOf(i2);
        int i3 = this.f81242a;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 < this.b) {
                b(getChildAt(i4), true);
            }
        }
    }

    public final void setMaxBarCount(int i2) {
        if (i2 == this.f81242a) {
            return;
        }
        this.f81242a = i2;
        removeAllViews();
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkCancelOrderProgressView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkCancelOrderProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    public /* synthetic */ DlsCkCancelOrderProgressView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
