package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public class o extends m {
    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public Object c() {
        Object obj = this.f990a;
        in.swiggy.android.feature.logout.a.i(obj instanceof n);
        return ((n) obj).f993a;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public final String d() {
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public void f(long j2) {
        ((n) this.f990a).b = j2;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.k
    public final void h(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
