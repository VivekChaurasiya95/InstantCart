package in.swiggy.android.food.pmm;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class AiSearchPmmSearchBarGlowView extends View {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f51009d = Color.rgb(0, 80, 255);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51010e = Color.rgb(221, 32, 227);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f51011f = Color.rgb(208, 77, 14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f51012a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f51013c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmSearchBarGlowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        float f2 = getResources().getDisplayMetrics().density;
        this.f51012a = f2;
        this.b = new RectF();
        Paint paint = new Paint(1);
        paint.setAlpha(69);
        paint.setMaskFilter(new BlurMaskFilter(f2 * 13.05f, BlurMaskFilter.Blur.NORMAL));
        this.f51013c = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        RectF rectF = this.b;
        if (rectF.isEmpty()) {
            return;
        }
        float f2 = this.f51012a * 16.0f;
        canvas.drawRoundRect(rectF, f2, f2, this.f51013c);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        float f2 = this.f51012a;
        float f3 = 15.0f * f2;
        float f4 = f2 * 16.0f;
        float f5 = i2;
        float f6 = f3 * 2.0f;
        RectF rectF = this.b;
        if (f5 > f6) {
            float f7 = i3;
            if (f7 > 2.0f * f4) {
                rectF.set(f3, f4, f5 - f3, f7 - f4);
                this.f51013c.setShader(new LinearGradient(rectF.left, rectF.centerY(), rectF.right, rectF.centerY(), new int[]{f51009d, f51010e, f51011f}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5009f, 1.0f}, Shader.TileMode.CLAMP));
                return;
            }
        }
        rectF.setEmpty();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiSearchPmmSearchBarGlowView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ AiSearchPmmSearchBarGlowView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
