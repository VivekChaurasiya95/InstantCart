package in.swiggy.android.track.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class TopCropLottieAnimationView extends DLSLottieAnimationView {
    public /* synthetic */ TopCropLottieAnimationView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        in.swiggy.android.widget.clustercard.di.a.C(this);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        in.swiggy.android.widget.clustercard.di.a.C(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        in.swiggy.android.widget.clustercard.di.a.C(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopCropLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopCropLottieAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopCropLottieAnimationView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
