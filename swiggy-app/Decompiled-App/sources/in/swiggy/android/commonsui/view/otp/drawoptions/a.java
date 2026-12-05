package in.swiggy.android.commonsui.view.otp.drawoptions;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32875a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f32876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32878e;

    public a(float f2, float f3, float f4, int i2, int i3) {
        this.f32875a = i2;
        this.b = i3;
        this.f32876c = f2;
        this.f32877d = f3;
        this.f32878e = f4;
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final in.swiggy.android.commonsui.view.otp.coordinates.a a(int i2) {
        int i3 = this.f32875a;
        int i4 = i2 * i3;
        float f2 = this.f32876c;
        float f3 = i4 + f2;
        float f4 = (i4 + i3) - f2;
        float f5 = this.b - this.f32877d;
        return new in.swiggy.android.commonsui.view.otp.coordinates.b(f3, f5, f4, f5);
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final void b(Canvas canvas, Paint paint, in.swiggy.android.commonsui.view.otp.coordinates.a aVar) {
        paint.getClass();
        if (!(aVar instanceof in.swiggy.android.commonsui.view.otp.coordinates.b) || canvas == null) {
            return;
        }
        in.swiggy.android.commonsui.view.otp.coordinates.b bVar = (in.swiggy.android.commonsui.view.otp.coordinates.b) aVar;
        canvas.drawLine(bVar.f32871a, bVar.b, bVar.f32872c, bVar.f32873d, paint);
    }

    @Override // in.swiggy.android.commonsui.view.otp.drawoptions.b
    public final void c(Canvas canvas, String str, Paint paint, in.swiggy.android.commonsui.view.otp.coordinates.a aVar) {
        paint.getClass();
        if (str == null || !(aVar instanceof in.swiggy.android.commonsui.view.otp.coordinates.b)) {
            return;
        }
        in.swiggy.android.commonsui.view.otp.coordinates.b bVar = (in.swiggy.android.commonsui.view.otp.coordinates.b) aVar;
        float f2 = bVar.f32872c;
        float f3 = bVar.f32871a;
        float fA = l.a(f2, f3, 2.0f, f3);
        if (canvas != null) {
            canvas.drawText(str.toString(), fA, this.f32878e, paint);
        }
    }
}
