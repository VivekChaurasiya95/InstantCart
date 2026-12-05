package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f13592a;

    public e(Drawable drawable) {
        this.f13592a = drawable;
    }

    @Override // coil3.j
    public final long a() {
        Drawable drawable = this.f13592a;
        long jB = ((long) coil3.util.l.b(drawable)) * 4 * ((long) coil3.util.l.a(drawable));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    @Override // coil3.j
    public final boolean b() {
        return false;
    }

    @Override // coil3.j
    public final void c(Canvas canvas) {
        this.f13592a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f13592a, ((e) obj).f13592a);
    }

    @Override // coil3.j
    public final int getHeight() {
        return coil3.util.l.a(this.f13592a);
    }

    @Override // coil3.j
    public final int getWidth() {
        return coil3.util.l.b(this.f13592a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f13592a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.f13592a + ", shareable=false)";
    }
}
