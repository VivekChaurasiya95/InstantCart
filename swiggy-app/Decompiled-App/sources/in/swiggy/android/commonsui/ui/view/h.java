package in.swiggy.android.commonsui.ui.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f32498a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable.Orientation f32499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f32500d;

    public h(GradientDrawable.Orientation orientation, float[] fArr, int[] iArr) {
        orientation.getClass();
        this.f32498a = iArr;
        this.b = fArr;
        this.f32499c = orientation;
        this.f32500d = new Paint(1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        List listJ;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        canvas.getClass();
        switch (g.f32497a[this.f32499c.ordinal()]) {
            case 1:
                listJ = a0.j(fValueOf, fValueOf, Float.valueOf(getBounds().width()), fValueOf);
                break;
            case 2:
                listJ = a0.j(fValueOf, fValueOf, fValueOf, Float.valueOf(getBounds().height()));
                break;
            case 3:
                listJ = a0.j(Float.valueOf(getBounds().width()), Float.valueOf(getBounds().height()), fValueOf, fValueOf);
                break;
            case 4:
                listJ = a0.j(Float.valueOf(getBounds().width()), fValueOf, fValueOf, Float.valueOf(getBounds().height()));
                break;
            case 5:
                listJ = a0.j(fValueOf, fValueOf, Float.valueOf(getBounds().width()), Float.valueOf(getBounds().height()));
                break;
            case 6:
                listJ = a0.j(Float.valueOf(getBounds().width()), fValueOf, fValueOf, Float.valueOf(getBounds().height()));
                break;
            default:
                listJ = a0.j(fValueOf, fValueOf, Float.valueOf(getBounds().width()), Float.valueOf(getBounds().height()));
                break;
        }
        LinearGradient linearGradient = new LinearGradient(((Number) listJ.get(0)).floatValue(), ((Number) listJ.get(1)).floatValue(), ((Number) listJ.get(2)).floatValue(), ((Number) listJ.get(3)).floatValue(), this.f32498a, this.b, Shader.TileMode.CLAMP);
        Paint paint = this.f32500d;
        paint.setShader(linearGradient);
        canvas.drawRect(getBounds(), paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f32500d.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f32500d.setColorFilter(colorFilter);
    }
}
