package in.swiggy.dls.im.componentkit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoFeedScrollIndicatorView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f83417f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83418a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f83419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f83420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f83421e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFeedScrollIndicatorView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(a.im_ck_reels_scroll_track_color));
        this.f83419c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(context.getColor(a.im_ck_reels_scroll_thumb_color));
        this.f83420d = paint2;
        this.f83421e = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(this, 15));
    }

    private final float getThumbHeightPx() {
        return ((Number) this.f83421e.getF87262a()).floatValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f83418a <= 1 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f2 = width / 2.0f;
        canvas.drawRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height, f2, f2, this.f83419c);
        float thumbHeightPx = height - getThumbHeightPx();
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (thumbHeightPx < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            thumbHeightPx = 0.0f;
        }
        int i2 = this.f83418a;
        if (i2 > 1) {
            f3 = this.b / (i2 - 1);
        }
        float f4 = f3 * thumbHeightPx;
        canvas.drawRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, width, Math.min(getThumbHeightPx() + f4, height), f2, f2, this.f83420d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoFeedScrollIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoFeedScrollIndicatorView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VideoFeedScrollIndicatorView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
