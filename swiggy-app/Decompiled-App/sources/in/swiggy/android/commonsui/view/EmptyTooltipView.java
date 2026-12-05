package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class EmptyTooltipView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32714a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f32715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f32718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyTooltipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        float fQ = com.google.android.play.core.appupdate.b.Q(1.0f, context);
        this.b = fQ;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fQ);
        paint.setColor(getStrokeColor());
        paint.setAntiAlias(true);
        this.f32715c = paint;
        this.f32716d = 30.0f * getResources().getDisplayMetrics().density;
        this.f32717e = 10.0f * getResources().getDisplayMetrics().density;
        this.f32718f = 20.0f * getResources().getDisplayMetrics().density;
    }

    private final int getStrokeColor() {
        return this.f32714a ? getContext().getColor(in.swiggy.android.commonsui.ui.f.white) : getContext().getColor(in.swiggy.android.commonsui.ui.f.empty_tooltip_stroke_color);
    }

    public final void a(float f2, boolean z) {
        this.f32714a = z;
        this.f32719g = f2;
        this.f32715c.setColor(getStrokeColor());
        invalidate();
    }

    public final float getPointerPosition() {
        return this.f32719g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Path path = new Path();
        float f2 = this.f32719g;
        float f3 = this.b;
        float f4 = this.f32717e;
        path.moveTo(f2, (f3 / 2.0f) + f4);
        float f5 = this.f32719g;
        float f6 = this.f32718f;
        path.lineTo((f6 / 2.0f) + f5, f3 / 2.0f);
        path.lineTo(this.f32719g + f6, (f3 / 2.0f) + f4);
        float width = getWidth();
        float f7 = this.f32716d;
        path.arcTo((width - f7) - (f3 / 2.0f), (f3 / 2.0f) + f4, getWidth() - (f3 / 2.0f), f4 + f7 + (f3 / 2.0f), 270.0f, 90.0f, false);
        path.lineTo(getWidth() - (f3 / 2.0f), (getHeight() - f7) - (f3 / 2.0f));
        path.arcTo((getWidth() - f7) - (f3 / 2.0f), (getHeight() - f7) - (f3 / 2.0f), getWidth() - (f3 / 2.0f), getHeight() - (f3 / 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, false);
        path.lineTo((f3 / 2.0f) + f7, getHeight() - (f3 / 2.0f));
        path.arcTo(f3 / 2.0f, (getHeight() - f7) - (f3 / 2.0f), (f3 / 2.0f) + f7, getHeight() - (f3 / 2.0f), 90.0f, 90.0f, false);
        path.lineTo(f3 / 2.0f, (f3 / 2.0f) + f4 + f7);
        path.arcTo(f3 / 2.0f, (f3 / 2.0f) + f4, (f3 / 2.0f) + f7, (f3 / 2.0f) + f4 + f7, 180.0f, 90.0f, false);
        path.close();
        canvas.drawPath(path, this.f32715c);
    }
}
