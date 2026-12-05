package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f995a;
    public final g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f997d = null;

    public r(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, g1 g1Var) {
        this.f995a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.b = g1Var;
        this.f996c = kVar;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final void a(h hVar) {
        this.f997d = hVar;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final List b() {
        return this.f995a;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final Object c() {
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final h d() {
        return this.f997d;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            List list = rVar.f995a;
            if (Objects.equals(this.f997d, rVar.f997d)) {
                List list2 = this.f995a;
                if (list2.size() == list.size()) {
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        if (((i) list2.get(i2)).equals(list.get(i2))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final CameraCaptureSession.StateCallback f() {
        return this.b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final void g(CaptureRequest captureRequest) {
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final Executor getExecutor() {
        return this.f996c;
    }

    public final int hashCode() {
        int iHashCode = this.f995a.hashCode() ^ 31;
        int i2 = (iHashCode << 5) - iHashCode;
        h hVar = this.f997d;
        int iHashCode2 = (hVar == null ? 0 : hVar.f985a.f984a.hashCode()) ^ i2;
        return (iHashCode2 << 5) - iHashCode2;
    }
}
