package in.swiggy.dls.componentkit.basecrouton.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f80208a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f80209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f80210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f80211e;

    public d(Context context, String str, Integer num) {
        context.getClass();
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp);
        this.f80208a = dimensionPixelSize;
        this.b = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp);
        Paint paint = new Paint(1);
        this.f80209c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.f80210d = paint2;
        this.f80211e = new RectF();
        int iIntValue = num != null ? num.intValue() : in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
        paint.setColor(iIntValue);
        paint2.setColor(iIntValue);
        paint2.setAlpha(12);
        paint2.setStrokeWidth(dimensionPixelSize);
        paint.setShadowLayer(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Color.parseColor(str));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Paint paint = this.f80209c;
        RectF rectF = this.f80211e;
        float f2 = this.b;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        canvas.drawRoundRect(rectF, f2, f2, this.f80210d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        float f2 = this.f80208a / 2.0f;
        this.f80211e.set(rect.left + f2 + 4.0f, rect.top + f2 + 4.0f, (rect.right - f2) - 4.0f, (rect.bottom - f2) - 4.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f80209c.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f80209c.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
