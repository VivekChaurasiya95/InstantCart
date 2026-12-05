package in.swiggy.android.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class SwiggyRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f68177a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        c(attributeSet);
    }

    public final void c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.viewutils.i.SwiggyRoundImageView);
            typedArrayObtainStyledAttributes.getClass();
            this.f68177a = typedArrayObtainStyledAttributes.getDimension(in.swiggy.android.viewutils.i.SwiggyRoundImageView_imageCornerRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setCornerRadius(int i2) {
        this.f68177a = getResources().getDimension(i2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        androidx.core.graphics.drawable.a aVar = new androidx.core.graphics.drawable.a(getResources(), bitmapDrawable != null ? bitmapDrawable.getBitmap() : null);
        float f2 = this.f68177a;
        if (aVar.f9770g != f2) {
            boolean z = f2 > 0.05f;
            Paint paint = aVar.f9767d;
            if (z) {
                paint.setShader(aVar.f9768e);
            } else {
                paint.setShader(null);
            }
            aVar.f9770g = f2;
            aVar.invalidateSelf();
        }
        super.setImageDrawable(aVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyRoundImageView(Context context) {
        super(context);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyRoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        c(attributeSet);
    }
}
