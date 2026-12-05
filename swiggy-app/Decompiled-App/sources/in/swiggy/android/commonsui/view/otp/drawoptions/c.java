package in.swiggy.android.commonsui.view.otp.drawoptions;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32879a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f32882e = new Rect();

    public c(int i2, int i3, float f2, float f3) {
        this.f32879a = i2;
        this.b = i3;
        this.f32880c = f2;
        this.f32881d = f3;
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final in.swiggy.android.commonsui.view.otp.coordinates.a a(int i2) {
        int i3 = this.f32879a;
        int i4 = i2 * i3;
        float f2 = this.f32880c;
        return new in.swiggy.android.commonsui.view.otp.coordinates.c(new RectF(i4 + f2, 5.0f, (i4 + i3) - f2, this.b - this.f32881d));
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final void b(Canvas canvas, Paint paint, in.swiggy.android.commonsui.view.otp.coordinates.a aVar) {
        paint.getClass();
        if (aVar instanceof in.swiggy.android.commonsui.view.otp.coordinates.c) {
            in.swiggy.android.commonsui.view.otp.coordinates.c cVar = (in.swiggy.android.commonsui.view.otp.coordinates.c) aVar;
            if (canvas != null) {
                canvas.drawRoundRect(cVar.f32874a, 25.0f, 25.0f, paint);
            }
        }
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final void c(Canvas canvas, String str, Paint paint, in.swiggy.android.commonsui.view.otp.coordinates.a aVar) {
        paint.getClass();
        if (aVar instanceof in.swiggy.android.commonsui.view.otp.coordinates.c) {
            RectF rectF = ((in.swiggy.android.commonsui.view.otp.coordinates.c) aVar).f32874a;
            float f2 = rectF.right;
            float f3 = rectF.left;
            float fA = l.a(f2, f3, 2.0f, f3);
            if (str == null || canvas == null) {
                return;
            }
            String string = str.toString();
            float f4 = (this.b - this.f32881d) / 2.0f;
            String string2 = str.toString();
            Rect rect = this.f32882e;
            paint.getTextBounds(string2, 0, 1, rect);
            canvas.drawText(string, fA, f4 + (rect.height() / 2), paint);
        }
    }
}
