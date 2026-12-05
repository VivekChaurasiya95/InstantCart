package in.swiggy.dls.componentkit.view.dashedline.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.componentkit.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkDashedLineView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f82283a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkDashedLineView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.f82283a = paint;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n.DlsCkDashedLineView, 0, 0);
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(n.DlsCkDashedLineView_dlsCkDashWidth, 9.0f);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(n.DlsCkDashedLineView_dlsCkDashGap, 4.0f);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(n.DlsCkDashedLineView_dlsCkLineWidth, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            paint.setStrokeWidth(dimension3);
            paint.setPathEffect(new DashPathEffect(new float[]{dimension, dimension2}, b.DEFAULT_ASPECT_RATIO));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        canvas.drawLine(b.DEFAULT_ASPECT_RATIO, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.f82283a);
    }

    public final void setLineColor(@NotNull TextColor textColor) {
        textColor.getClass();
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        this.f82283a.setColor(getContext().getColor(m.O(theme, textColor.getColorAttr())));
        invalidate();
    }

    public final void setLineColor(int i2) {
        this.f82283a.setColor(getContext().getColor(i2));
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkDashedLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCkDashedLineView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DlsCkDashedLineView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
