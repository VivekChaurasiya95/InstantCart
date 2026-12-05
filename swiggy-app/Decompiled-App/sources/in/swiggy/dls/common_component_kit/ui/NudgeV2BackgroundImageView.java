package in.swiggy.dls.common_component_kit.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class NudgeV2BackgroundImageView extends ShapeableImageView {
    public final Paint t;
    public final Path u;
    public int v;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NudgeV2BackgroundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.t = paint;
        this.u = new Path();
    }

    public final void e() {
        int width = getWidth();
        Path path = this.u;
        if (width <= 0 || getHeight() <= 0) {
            path.reset();
            return;
        }
        float width2 = getWidth();
        float height = getHeight();
        float f2 = width2 * 0.06f;
        float f3 = height * 0.2f;
        path.reset();
        path.moveTo(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO);
        float f4 = f3 * 0.5523f;
        float f5 = 0.44770002f * f2;
        path.cubicTo(b.DEFAULT_ASPECT_RATIO, f4, f5, f3, f2, f3);
        float f6 = width2 - f2;
        path.lineTo(f6, f3);
        float f7 = width2 - f5;
        path.cubicTo(f7, f3, width2, f4, width2, b.DEFAULT_ASPECT_RATIO);
        path.lineTo(width2, height);
        float f8 = height - f4;
        float f9 = height - f3;
        path.cubicTo(width2, f8, f7, f9, f6, f9);
        path.lineTo(f2, f9);
        path.cubicTo(f5, f9, b.DEFAULT_ASPECT_RATIO, f8, b.DEFAULT_ASPECT_RATIO, height);
        path.close();
    }

    public final void f(int i2, boolean z) {
        if (z == this.w && i2 == this.v) {
            return;
        }
        this.w = z;
        this.v = i2;
        this.t.setColor(i2);
        if (z) {
            e();
        } else {
            this.u.reset();
        }
        invalidate();
    }

    @Override // com.google.android.material.imageview.ShapeableImageView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.w) {
            Path path = this.u;
            if (!path.isEmpty()) {
                int iSave = canvas.save();
                canvas.drawPath(path, this.t);
                canvas.clipPath(path);
                super.onDraw(canvas);
                canvas.restoreToCount(iSave);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // com.google.android.material.imageview.ShapeableImageView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.w) {
            e();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NudgeV2BackgroundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NudgeV2BackgroundImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NudgeV2BackgroundImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
