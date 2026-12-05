package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class AspectRatioImageViewNew extends CommonImageView {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32696j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioImageViewNew(Context context) {
        super(context);
        context.getClass();
        this.f32695i = 1.0f;
        d(context, null, 0);
    }

    public final void d(Context context, AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.AspectRatioImageViewNew, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.f32695i = typedArrayObtainStyledAttributes.getFloat(in.swiggy.android.commonsui.ui.p.AspectRatioImageViewNew_aspect_ratio, 1.0f);
        this.f32696j = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.AspectRatioImageViewNew_calculateWidth, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z = this.f32696j;
        float f2 = this.f32695i;
        if (z) {
            measuredWidth = (int) (measuredHeight / f2);
        } else {
            measuredHeight = (int) (measuredWidth / f2);
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public final void setAspectRatio(float f2) {
        this.f32695i = f2;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioImageViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f32695i = 1.0f;
        d(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioImageViewNew(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32695i = 1.0f;
        d(context, attributeSet, i2);
    }
}
