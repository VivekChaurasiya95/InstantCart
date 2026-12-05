package in.swiggy.dls.common_component_kit.view.dotIndicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.dls.common_component_kit.g;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class CanvasDotIndicator extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79844a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f79846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f79847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f79848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f79849g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasDotIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f79844a = 2;
        this.b = 20.0f;
        this.f79845c = 40.0f;
        this.f79847e = -16776961;
        this.f79848f = -7829368;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f79849g = paint;
        int[] iArr = g.CanvasDotIndicator;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.b = typedArrayObtainStyledAttributes.getDimension(g.CanvasDotIndicator_dotSize, 20.0f);
        this.f79845c = typedArrayObtainStyledAttributes.getDimension(g.CanvasDotIndicator_dotSpacing, 40.0f);
        this.f79847e = typedArrayObtainStyledAttributes.getColor(g.CanvasDotIndicator_activeDotColor, -16776961);
        this.f79848f = typedArrayObtainStyledAttributes.getColor(g.CanvasDotIndicator_inactiveDotColor, -7829368);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int i2 = this.f79844a;
        float f2 = this.b;
        float f3 = this.f79845c;
        float f4 = (width - (((i2 - 1) * f3) + (i2 * f2))) / 2.0f;
        int i3 = height / 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = i4 == this.f79846d ? this.f79847e : this.f79848f;
            Paint paint = this.f79849g;
            paint.setColor(i5);
            canvas.drawCircle(((f2 + f3) * i4) + f4, i3, f2 / 2.0f, paint);
            i4++;
        }
    }

    public final void setSize(int i2) {
        this.f79844a = i2;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CanvasDotIndicator(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CanvasDotIndicator(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
