package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f74010a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74011c;

    public r0(Context context) {
        super(context, null);
        this.f74010a = LazyKt.lazy(new l0(1));
    }

    private final void setSwatchColor(int i2) {
        if (this.b == i2) {
            return;
        }
        this.b = i2;
        getSwatchDrawable().setColor(i2);
        invalidate();
    }

    private final void setSwatchSizePx(int i2) {
        if (this.f74011c == i2) {
            return;
        }
        this.f74011c = i2;
        requestLayout();
    }

    public final void a(int i2, int i3) {
        setSwatchColor(i2);
        setSwatchSizePx(i3);
    }

    @NotNull
    public final GradientDrawable getSwatchDrawable() {
        return (GradientDrawable) this.f74010a.getF87262a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f74011c <= 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int i2 = this.f74011c;
        int iA = defpackage.w.a(width, i2, 2, paddingLeft);
        int iA2 = defpackage.w.a(height, i2, 2, paddingTop);
        GradientDrawable swatchDrawable = getSwatchDrawable();
        int i3 = this.f74011c;
        swatchDrawable.setBounds(iA, iA2, iA + i3, i3 + iA2);
        getSwatchDrawable().draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(View.resolveSize(getPaddingRight() + getPaddingLeft() + this.f74011c, i2), View.resolveSize(getPaddingBottom() + getPaddingTop() + this.f74011c, i3));
    }
}
