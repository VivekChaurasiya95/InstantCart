package androidx.compose.foundation;

import android.widget.Magnifier;

/* JADX INFO: loaded from: classes3.dex */
public class z1 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f5336a;

    public z1(Magnifier magnifier) {
        this.f5336a = magnifier;
    }

    @Override // androidx.compose.foundation.x1
    public void a(long j2, long j3) {
        this.f5336a.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public final void b() {
        this.f5336a.dismiss();
    }

    public final long c() {
        return (((long) this.f5336a.getWidth()) << 32) | (((long) this.f5336a.getHeight()) & 4294967295L);
    }

    public final void d() {
        this.f5336a.update();
    }
}
