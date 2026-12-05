package in.swiggy.android.commonsui.view;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
public class PulsingCircle extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32736a;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        float f2 = ((width - (paddingRight + paddingLeft)) / 2) + paddingLeft;
        float paddingBottom = ((height - (getPaddingBottom() + paddingTop)) / 2) + paddingTop;
        canvas.drawCircle(f2, paddingBottom, this.f32736a, null);
        canvas.drawCircle(f2, paddingBottom, this.f32736a, null);
    }

    @Keep
    public void setRadius(int i2) {
        this.f32736a = i2;
        invalidate();
    }
}
