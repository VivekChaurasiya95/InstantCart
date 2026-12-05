package in.swiggy.android.widget.compact.item.v2.compose;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends androidx.compose.ui.graphics.painter.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f69731f;

    public a(Drawable drawable) {
        this.f69731f = drawable;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        Drawable drawable = this.f69731f;
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return 9205357640488583168L;
        }
        return (((long) Float.floatToRawIntBits(drawable.getIntrinsicWidth())) << 32) | (((long) Float.floatToRawIntBits(drawable.getIntrinsicHeight())) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        dVar.getClass();
        int iB = kotlin.math.c.b(Float.intBitsToFloat((int) (dVar.h() >> 32)));
        int iB2 = kotlin.math.c.b(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)));
        Drawable drawable = this.f69731f;
        drawable.setBounds(0, 0, iB, iB2);
        drawable.draw(androidx.compose.ui.graphics.d.a(dVar.x0().k()));
    }
}
