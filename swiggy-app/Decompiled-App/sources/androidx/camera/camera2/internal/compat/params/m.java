package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public class m extends k {
    @Override // androidx.camera.camera2.internal.compat.params.k
    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public Object c() {
        Object obj = this.f990a;
        in.swiggy.android.feature.logout.a.i(obj instanceof l);
        return ((l) obj).f991a;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public String d() {
        return ((l) this.f990a).b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public final boolean e() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public void f(long j2) {
        ((l) this.f990a).f992c = j2;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public void h(String str) {
        ((l) this.f990a).b = str;
    }
}
