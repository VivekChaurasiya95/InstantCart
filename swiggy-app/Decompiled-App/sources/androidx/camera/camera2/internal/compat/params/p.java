package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends o {
    @Override // androidx.camera.camera2.internal.compat.params.o, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public final Object c() {
        Object obj = this.f990a;
        in.swiggy.android.feature.logout.a.i(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // androidx.camera.camera2.internal.compat.params.o, androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public final void f(long j2) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j2);
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public final void g(int i2) {
        ((OutputConfiguration) c()).setMirrorMode(i2);
    }

    @Override // androidx.camera.camera2.internal.compat.params.k
    public final void i(long j2) {
        if (j2 == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j2);
    }
}
