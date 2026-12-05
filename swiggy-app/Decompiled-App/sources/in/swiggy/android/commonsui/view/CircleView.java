package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
public class CircleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f32697a;
    public Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32700e;

    public CircleView(Context context) {
        super(context);
        this.f32698c = -1;
        this.f32699d = 0;
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.CircleView, i2, 0);
        this.f32700e = typedArrayObtainStyledAttributes.getColor(in.swiggy.android.commonsui.ui.p.CircleView_circleFillColor, 0);
        this.f32698c = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.CircleView_circleRadius, -1);
        this.f32699d = typedArrayObtainStyledAttributes.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.CircleView_translateYCenter, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f32697a = paint;
        paint.setFlags(1);
        this.f32697a.setStyle(Paint.Style.FILL);
        this.f32697a.setColor(this.f32700e);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setFlags(1);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setColor(this.f32700e);
        this.b.setStrokeWidth(10.0f);
    }

    public int getRadius() {
        return this.f32698c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f32698c == -1) {
            canvas.drawCircle(getWidth() / 2, (getHeight() / 2) + this.f32699d, Math.min(getWidth() / 2, getHeight() / 2), this.f32697a);
        } else {
            canvas.drawCircle(getWidth() / 2, (getHeight() / 2) + this.f32699d, this.f32698c, this.f32697a);
        }
    }

    public void setColor(int i2) {
        this.f32700e = i2;
        invalidate();
    }

    @Keep
    public void setRadius(int i2) {
        this.f32698c = i2;
        invalidate();
    }

    @Keep
    public void setTranslateYCenter(int i2) {
        this.f32699d = i2;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32698c = -1;
        this.f32699d = 0;
        a(attributeSet, 0);
    }

    public CircleView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f32698c = -1;
        this.f32699d = 0;
        a(attributeSet, i2);
    }
}
