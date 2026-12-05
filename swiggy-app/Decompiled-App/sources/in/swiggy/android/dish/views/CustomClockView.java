package in.swiggy.android.dish.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.dls.g;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomClockView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43855f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f43856a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f43857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f43858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f43859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomClockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(g.orange1));
        paint.setStyle(Paint.Style.FILL);
        this.f43856a = paint;
        this.b = 12;
        this.f43857c = 2.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i2 >= i3) {
                return;
            }
            double radians = Math.toRadians((360.0d / ((double) i3)) * ((double) i2));
            double d2 = this.f43859e * this.f43858d;
            canvas.drawCircle((float) ((Math.cos(radians) * d2) + ((double) width)), (float) ((Math.sin(radians) * d2) + ((double) height)), this.f43857c, this.f43856a);
            i2++;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.f43858d = i2 * 1.1f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomClockView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CustomClockView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
