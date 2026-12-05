package in.swiggy.android.instamart_widgets.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import in.swiggy.android.instamart_widgets.b;
import in.swiggy.android.instamart_widgets.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class PriceLockProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54951a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f54954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f54955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f54956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f54957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f54958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f54959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f54960k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceLockProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = 100;
        this.f54952c = context.getColor(b.price_lock_progress_cap);
        this.f54953d = context.getColor(b.price_lock_progress_fill);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f54954e = 11.0f * f2;
        this.f54955f = 4.0f * f2;
        this.f54956g = f2 * 2.0f;
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(b.price_lock_progress_track));
        this.f54957h = paint;
        this.f54958i = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setColor(context.getColor(b.price_lock_progress_top_layer));
        this.f54959j = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(this.f54952c);
        this.f54960k = paint3;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.PriceLockProgressView);
            typedArrayObtainStyledAttributes.getClass();
            setCapColor(typedArrayObtainStyledAttributes.getColor(i.PriceLockProgressView_capColor, this.f54952c));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int getCapColor() {
        return this.f54952c;
    }

    public final int getMax() {
        return this.b;
    }

    public final int getProgress() {
        return this.f54951a;
    }

    public final int getProgressBarFillColor() {
        return this.f54953d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        float width = getWidth();
        float height = getHeight();
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
        Paint paint = this.f54957h;
        float f2 = this.f54954e;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        int i2 = this.b;
        float fC = i2 > 0 ? r.c(this.f54951a / i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) : 0.0f;
        if (fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float f3 = width * fC;
        int i3 = this.f54953d;
        Paint paint2 = this.f54958i;
        paint2.setColor(i3);
        canvas.save();
        canvas.clipRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, height);
        canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height), f2, f2, paint2);
        canvas.restore();
        canvas.save();
        float f4 = this.f54956g;
        canvas.clipRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, height - f4);
        canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height - f4), f2, f2, this.f54959j);
        canvas.restore();
        if (fC == 1.0f) {
            return;
        }
        float f5 = this.f54955f;
        canvas.drawRect(f3 - (f5 / 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3 + (f5 / 2.0f), height, this.f54960k);
    }

    public final void setCapColor(int i2) {
        this.f54952c = i2;
        this.f54960k.setColor(i2);
        invalidate();
    }

    public final void setMax(int i2) {
        if (i2 <= 0) {
            return;
        }
        this.b = i2;
        invalidate();
    }

    public final void setProgress(int i2) {
        this.f54951a = i2;
        invalidate();
    }

    public final void setProgressBarFillColor(int i2) {
        this.f54953d = i2;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceLockProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceLockProgressView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PriceLockProgressView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
