package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class RoundedFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f32741a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f32746g;

    public /* synthetic */ RoundedFrameLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final float[] getCorners() {
        float f2 = this.f32741a;
        float f3 = this.b;
        float f4 = this.f32743d;
        float f5 = this.f32742c;
        return new float[]{f2, f2, f3, f3, f4, f4, f5, f5};
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f32744e) {
            if (this.f32745f) {
                float[] corners = getCorners();
                float width = getWidth();
                float height = getHeight();
                Path path = new Path();
                path.addRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height), corners, Path.Direction.CW);
                this.f32746g = path;
                this.f32745f = false;
            }
            Path path2 = this.f32746g;
            if (path2 != null) {
                canvas.clipPath(path2);
            }
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setWillNotDraw(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedFrameLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
