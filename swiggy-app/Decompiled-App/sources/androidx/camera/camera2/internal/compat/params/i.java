package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f986a;

    public i(int i2, Surface surface) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            this.f986a = new p(new OutputConfiguration(i2, surface));
            return;
        }
        if (i3 >= 28) {
            this.f986a = new o(new n(new OutputConfiguration(i2, surface)));
        } else if (i3 >= 26) {
            this.f986a = new m(new l(new OutputConfiguration(i2, surface)));
        } else {
            this.f986a = new k(new j(new OutputConfiguration(i2, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f986a.equals(((i) obj).f986a);
    }

    public final int hashCode() {
        return this.f986a.hashCode();
    }

    public i(k kVar) {
        this.f986a = kVar;
    }
}
