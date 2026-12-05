package in.swiggy.dls.common_component_kit.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SemiCircleBackgroundView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f79803a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f79804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f79805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f79806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemiCircleBackgroundView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f79803a = getResources().getDimensionPixelSize(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_20dp);
        this.b = getResources().getDimensionPixelSize(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_8dp);
        Paint paint = new Paint(1);
        paint.setColor(in.swiggy.android.feature.logout.a.g0(context, f.colorBackgroundPrimary));
        this.f79804c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(in.swiggy.android.feature.logout.a.g0(context, f.colorBackgroundButtonDisabled));
        paint2.setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_2dp) / 2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        this.f79805d = paint2;
        this.f79806e = 0.5f;
    }

    public final void a(CardThemeColor cardThemeColor, float f2) {
        cardThemeColor.getClass();
        Context context = getContext();
        context.getClass();
        int iG0 = in.swiggy.android.feature.logout.a.g0(context, cardThemeColor.getColorAttr());
        Paint paint = this.f79805d;
        paint.setColor(iG0);
        Context context2 = getContext();
        context2.getClass();
        paint.setStrokeWidth(m.k(f2, context2));
        invalidate();
    }

    public final float getCircleRadius() {
        return this.b;
    }

    public final float getCornerRadius() {
        return this.f79803a;
    }

    public final float getPercentage() {
        return this.f79806e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Path path = new Path();
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
        float f2 = this.f79803a;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        Path path2 = new Path();
        float height = getHeight() * this.f79806e;
        float f3 = this.b;
        Path.Direction direction2 = Path.Direction.CCW;
        path2.addCircle(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height, f3, direction2);
        path2.addCircle(getWidth(), getHeight() * this.f79806e, this.b, direction2);
        canvas.clipPath(path2, Region.Op.DIFFERENCE);
        Path path3 = new Path();
        RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
        float f4 = this.f79803a;
        path3.addRoundRect(rectF2, f4, f4, direction);
        path3.addCircle(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getHeight() * this.f79806e, this.b, direction);
        path3.addCircle(getWidth(), getHeight() * this.f79806e, this.b, direction);
        canvas.drawPath(path, this.f79804c);
        canvas.clipPath(path3);
        canvas.drawPath(path3, this.f79805d);
    }

    public final void setCircleRadius(float f2) {
        this.b = f2;
    }

    public final void setCornerRadius(float f2) {
        this.f79803a = f2;
    }

    public final void setFillColor(@NotNull CardThemeColor cardThemeColor) {
        cardThemeColor.getClass();
        Context context = getContext();
        context.getClass();
        this.f79804c.setColor(in.swiggy.android.feature.logout.a.g0(context, cardThemeColor.getColorAttr()));
        invalidate();
    }

    public final void setPercentage(float f2) {
        this.f79806e = f2;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SemiCircleBackgroundView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SemiCircleBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    public /* synthetic */ SemiCircleBackgroundView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
