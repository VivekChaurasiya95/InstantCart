package in.swiggy.android.menupage.view;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56803a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f56805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f56806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GradientDrawable.Orientation f56807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f56808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f56809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f56810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f56811j;

    public c(float f2, float[] fArr, int[] iArr, float[] fArr2) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        orientation.getClass();
        this.f56803a = f2;
        this.b = fArr;
        this.f56804c = -1;
        this.f56805d = iArr;
        this.f56806e = fArr2;
        this.f56807f = orientation;
        this.f56808g = new Paint(1);
        this.f56809h = new Paint(1);
        this.f56810i = new Path();
        this.f56811j = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        List listJ;
        canvas.getClass();
        Rect bounds = getBounds();
        RectF rectF = this.f56811j;
        rectF.set(bounds);
        switch (b.f56802a[this.f56807f.ordinal()]) {
            case 1:
                listJ = a0.j(Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.left), Float.valueOf(rectF.bottom));
                break;
            case 2:
                listJ = a0.j(Float.valueOf(rectF.right), Float.valueOf(rectF.top), Float.valueOf(rectF.left), Float.valueOf(rectF.top));
                break;
            case 3:
                listJ = a0.j(Float.valueOf(rectF.left), Float.valueOf(rectF.bottom), Float.valueOf(rectF.left), Float.valueOf(rectF.top));
                break;
            case 4:
                listJ = a0.j(Float.valueOf(rectF.left), Float.valueOf(rectF.bottom), Float.valueOf(rectF.right), Float.valueOf(rectF.top));
                break;
            case 5:
                listJ = a0.j(Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.bottom));
                break;
            case 6:
                listJ = a0.j(Float.valueOf(rectF.right), Float.valueOf(rectF.top), Float.valueOf(rectF.left), Float.valueOf(rectF.bottom));
                break;
            case 7:
                listJ = a0.j(Float.valueOf(rectF.right), Float.valueOf(rectF.bottom), Float.valueOf(rectF.left), Float.valueOf(rectF.top));
                break;
            default:
                listJ = a0.j(Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.top));
                break;
        }
        LinearGradient linearGradient = new LinearGradient(((Number) listJ.get(0)).floatValue(), ((Number) listJ.get(1)).floatValue(), ((Number) listJ.get(2)).floatValue(), ((Number) listJ.get(3)).floatValue(), this.f56805d, this.f56806e, Shader.TileMode.CLAMP);
        Paint paint = this.f56808g;
        paint.setShader(linearGradient);
        Path path = this.f56810i;
        path.reset();
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.b;
        path.addRoundRect(rectF, fArr, direction);
        canvas.drawPath(path, paint);
        float f2 = this.f56803a;
        rectF.inset(f2, f2);
        int i2 = this.f56804c;
        Paint paint2 = this.f56809h;
        paint2.setColor(i2);
        path.reset();
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            float f3 = fArr[i3];
            arrayList.add(Float.valueOf(f3 - (f2 > f3 ? f3 : f2)));
        }
        path.addRoundRect(rectF, CollectionsKt.B0(arrayList), Path.Direction.CW);
        canvas.drawPath(path, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f56808g.setAlpha(i2);
        this.f56809h.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f56808g.setColorFilter(colorFilter);
        this.f56809h.setColorFilter(colorFilter);
    }
}
