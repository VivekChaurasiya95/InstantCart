package coil3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.app.d0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f13451a;

    public a(Bitmap bitmap) {
        this.f13451a = bitmap;
    }

    @Override // coil3.j
    public final long a() {
        return d0.q(this.f13451a);
    }

    @Override // coil3.j
    public final boolean b() {
        return true;
    }

    @Override // coil3.j
    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.f13451a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f13451a, ((a) obj).f13451a);
    }

    @Override // coil3.j
    public final int getHeight() {
        return this.f13451a.getHeight();
    }

    @Override // coil3.j
    public final int getWidth() {
        return this.f13451a.getWidth();
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f13451a.hashCode() * 31);
    }

    public final String toString() {
        return "BitmapImage(bitmap=" + this.f13451a + ", shareable=true)";
    }
}
