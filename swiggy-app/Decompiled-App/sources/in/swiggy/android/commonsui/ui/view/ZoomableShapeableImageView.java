package in.swiggy.android.commonsui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.commonsui.ui.p;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class ZoomableShapeableImageView extends ShapeableImageView {
    public float t;
    public final Matrix u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZoomableShapeableImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.t = 1.0f;
        this.u = new Matrix();
        setScaleType(ImageView.ScaleType.MATRIX);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, p.ZoomableShapeableImageView, 0, 0);
        try {
            this.t = typedArrayObtainStyledAttributes.getFloat(p.ZoomableShapeableImageView_zoomFactor, 1.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void e() {
        Drawable drawable = getDrawable();
        if (drawable == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float fMin = Math.min(width / intrinsicWidth, height / intrinsicHeight);
        Matrix matrix = this.u;
        matrix.reset();
        float f2 = this.t;
        matrix.setScale(fMin * f2, f2 * fMin);
        float f3 = this.t;
        matrix.postTranslate((width - ((intrinsicWidth * fMin) * f3)) / 2.0f, (height - ((intrinsicHeight * fMin) * f3)) / 2.0f);
        setImageMatrix(matrix);
        invalidate();
    }

    @Override // com.google.android.material.imageview.ShapeableImageView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        e();
    }

    public final void setZoom(float f2) {
        this.t = f2;
        e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomableShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZoomableShapeableImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ZoomableShapeableImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
