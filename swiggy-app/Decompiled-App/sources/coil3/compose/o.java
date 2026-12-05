package coil3.compose;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.v;
import androidx.work.impl.model.z;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends androidx.compose.ui.graphics.painter.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13517f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f13518g;

    public o(Drawable drawable) {
        drawable.getClass();
        this.f13518g = drawable;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        int i2 = this.f13517f;
        Object obj = this.f13518g;
        switch (i2) {
            case 0:
                coil3.j jVar = (coil3.j) obj;
                int width = jVar.getWidth();
                float f2 = width > 0 ? width : Float.NaN;
                int height = jVar.getHeight();
                return (((long) Float.floatToRawIntBits(height > 0 ? height : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                    return 9205357640488583168L;
                }
                return (((long) Float.floatToRawIntBits(drawable.getIntrinsicHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(drawable.getIntrinsicWidth())) << 32);
        }
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        int i2 = this.f13517f;
        Object obj = this.f13518g;
        switch (i2) {
            case 0:
                coil3.j jVar = (coil3.j) obj;
                int width = jVar.getWidth();
                float fIntBitsToFloat = width > 0 ? Float.intBitsToFloat((int) (dVar.h() >> 32)) / width : 1.0f;
                int height = jVar.getHeight();
                float fIntBitsToFloat2 = height > 0 ? Float.intBitsToFloat((int) (4294967295L & dVar.h())) / height : 1.0f;
                z zVarX0 = dVar.x0();
                long jY = zVarX0.y();
                zVarX0.k().save();
                try {
                    ((v) zVarX0.b).x(fIntBitsToFloat, fIntBitsToFloat2, 0L);
                    jVar.c(androidx.compose.ui.graphics.d.a(dVar.x0().k()));
                    return;
                } finally {
                    w.C(zVarX0, jY);
                }
            default:
                dVar.getClass();
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(0, 0, kotlin.math.c.b(Float.intBitsToFloat((int) (dVar.h() >> 32))), kotlin.math.c.b(Float.intBitsToFloat((int) (4294967295L & dVar.h()))));
                drawable.draw(androidx.compose.ui.graphics.d.a(dVar.x0().k()));
                return;
        }
    }

    public o(coil3.j jVar) {
        this.f13518g = jVar;
    }
}
