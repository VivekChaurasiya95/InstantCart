package in.swiggy.android.food.pmm;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class AiSearchPmmBackgroundView extends View {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f50994c = Color.argb(232, 243, 168, 221);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f50995d = Color.argb(238, 255, 198, 237);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f50996e = Color.argb(232, 125, 68, 200);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f50997a;
    public final Paint b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmBackgroundView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f50997a = new Paint(1);
        this.b = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), this.f50997a);
        canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight(), this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == 0 || i3 == 0) {
            return;
        }
        double radians = Math.toRadians(169.1596945411418d);
        float fSin = (float) Math.sin(radians);
        float f2 = -((float) Math.cos(radians));
        float f3 = i2;
        float f4 = i3;
        float fAbs = Math.abs(f4 * f2) + Math.abs(f3 * fSin);
        float f5 = f3 / 2.0f;
        float f6 = fSin * fAbs;
        float f7 = f5 - (f6 / 2.0f);
        float f8 = f2 * fAbs;
        float f9 = (f4 / 2.0f) - (f8 / 2.0f);
        float f10 = (f8 * 1.116f) + f9;
        int i6 = f50995d;
        int i7 = f50996e;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f50997a.setShader(new LinearGradient(f7, f9, (f6 * 1.116f) + f7, f10, new int[]{f50994c, i6, i7}, new float[]{0.040784944f, 0.4793548f, 1.0f}, tileMode));
        this.b.setShader(new RadialGradient(f5, f4 * 0.39f, f3 * 0.48f, new int[]{Color.argb(255, 255, 255, 255), Color.argb(190, 255, 255, 255), Color.argb(22, 255, 255, 255), Color.argb(1, 255, 255, 255), 0}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.48f, 0.9f, 0.98f, 1.0f}, tileMode));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmBackgroundView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AiSearchPmmBackgroundView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
