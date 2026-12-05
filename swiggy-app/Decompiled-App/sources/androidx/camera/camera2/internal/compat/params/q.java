package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.camera.camera2.internal.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SessionConfiguration f994a;
    public final List b;

    public q(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, g1 g1Var) {
        i iVar;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, t.a(arrayList), kVar, g1Var);
        this.f994a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                iVar = null;
            } else {
                int i2 = Build.VERSION.SDK_INT;
                iVar = new i(i2 >= 33 ? new p(outputConfiguration) : i2 >= 28 ? new o(new n(outputConfiguration)) : i2 >= 26 ? new m(new l(outputConfiguration)) : new k(new j(outputConfiguration)));
            }
            arrayList2.add(iVar);
        }
        this.b = Collections.unmodifiableList(arrayList2);
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final void a(h hVar) {
        this.f994a.setInputConfiguration(hVar.f985a.f984a);
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final List b() {
        return this.b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final Object c() {
        return this.f994a;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final h d() {
        return h.a(this.f994a.getInputConfiguration());
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final int e() {
        return this.f994a.getSessionType();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return Objects.equals(this.f994a, ((q) obj).f994a);
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final CameraCaptureSession.StateCallback f() {
        return this.f994a.getStateCallback();
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final void g(CaptureRequest captureRequest) {
        this.f994a.setSessionParameters(captureRequest);
    }

    @Override // androidx.camera.camera2.internal.compat.params.s
    public final Executor getExecutor() {
        return this.f994a.getExecutor();
    }

    public final int hashCode() {
        return this.f994a.hashCode();
    }
}
