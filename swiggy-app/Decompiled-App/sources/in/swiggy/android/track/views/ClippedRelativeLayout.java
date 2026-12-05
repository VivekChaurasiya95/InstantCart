package in.swiggy.android.track.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class ClippedRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f67861a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f67862c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippedRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f67861a = -1.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        int iSave = canvas.save();
        try {
            if (getRadius() != -1.0f) {
                Path path = new Path();
                path.addCircle(this.b, this.f67862c, getRadius(), Path.Direction.CCW);
                canvas.clipPath(path);
            }
            super.dispatchDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final float getRadius() {
        return this.f67861a;
    }

    public final void setRadius(float f2) {
        this.f67861a = f2;
        invalidate();
    }

    public /* synthetic */ ClippedRelativeLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
