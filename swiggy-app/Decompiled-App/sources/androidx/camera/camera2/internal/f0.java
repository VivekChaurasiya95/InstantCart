package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f1062a;
    public final androidx.camera.core.impl.utils.executor.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e0 f1063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f1064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f1065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f1066f;

    public f0(g0 g0Var, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar, long j2) {
        this.f1066f = g0Var;
        this.f1062a = kVar;
        this.b = dVar;
        this.f1065e = new d0(this, j2);
    }

    public final boolean a() {
        if (this.f1064d == null) {
            return false;
        }
        this.f1066f.u("Cancelling scheduled re-open: " + this.f1063c, null);
        this.f1063c.b = true;
        this.f1063c = null;
        this.f1064d.cancel(false);
        this.f1064d = null;
        return true;
    }

    public final void b() {
        in.swiggy.android.feature.logout.a.o(this.f1063c == null, null);
        in.swiggy.android.feature.logout.a.o(this.f1064d == null, null);
        d0 d0Var = this.f1065e;
        d0Var.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (d0Var.b == -1) {
            d0Var.b = jUptimeMillis;
        }
        long j2 = jUptimeMillis - d0Var.b;
        long jB = d0Var.b();
        g0 g0Var = this.f1066f;
        if (j2 >= jB) {
            d0Var.b = -1L;
            in.swiggy.android.instamart_widgets.di.b.u("Camera2CameraImpl", "Camera reopening attempted for " + d0Var.b() + "ms without success.");
            g0Var.G(Camera2CameraImpl$InternalState.PENDING_OPEN, null, false);
            return;
        }
        this.f1063c = new e0(this, this.f1062a);
        g0Var.u("Attempting camera re-open in " + d0Var.a() + "ms: " + this.f1063c + " activeResuming = " + g0Var.D, null);
        this.f1064d = this.b.schedule(this.f1063c, (long) d0Var.a(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        g0 g0Var = this.f1066f;
        if (!g0Var.D) {
            return false;
        }
        int i2 = g0Var.f1086l;
        return i2 == 1 || i2 == 2;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f1066f.u("CameraDevice.onClosed()", null);
        in.swiggy.android.feature.logout.a.o(this.f1066f.f1085k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
        int iOrdinal = this.f1066f.f1079e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            in.swiggy.android.feature.logout.a.o(this.f1066f.n.isEmpty(), null);
            this.f1066f.s();
            return;
        }
        if (iOrdinal != 5 && iOrdinal != 6) {
            androidx.core.view.d2.n(this.f1066f.f1079e, "Camera closed while in state: ");
            return;
        }
        g0 g0Var = this.f1066f;
        int i2 = g0Var.f1086l;
        if (i2 == 0) {
            g0Var.K(false);
        } else {
            g0Var.u("Camera closed due to error: ".concat(g0.w(i2)), null);
            b();
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f1066f.u("CameraDevice.onDisconnected()", null);
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i2) {
        g0 g0Var = this.f1066f;
        g0Var.f1085k = cameraDevice;
        g0Var.f1086l = i2;
        e eVar = g0Var.H;
        ((g0) eVar.b).u("Camera receive onErrorCallback", null);
        eVar.d();
        int iOrdinal = this.f1066f.f1079e.ordinal();
        if (iOrdinal != 1) {
            switch (iOrdinal) {
                case 4:
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    String id = cameraDevice.getId();
                    String strW = g0.w(i2);
                    String strName = this.f1066f.f1079e.name();
                    StringBuilder sbW = defpackage.w.w("CameraDevice.onError(): ", id, " failed with ", strW, " while in ");
                    sbW.append(strName);
                    sbW.append(" state. Will attempt recovering from error.");
                    in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraImpl", sbW.toString());
                    in.swiggy.android.feature.logout.a.o(this.f1066f.f1079e == Camera2CameraImpl$InternalState.OPENING || this.f1066f.f1079e == Camera2CameraImpl$InternalState.OPENED || this.f1066f.f1079e == Camera2CameraImpl$InternalState.CONFIGURED || this.f1066f.f1079e == Camera2CameraImpl$InternalState.REOPENING || this.f1066f.f1079e == Camera2CameraImpl$InternalState.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + this.f1066f.f1079e);
                    int i3 = 3;
                    if (i2 == 1 || i2 == 2 || i2 == 4) {
                        in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraImpl", l.q("Attempt to reopen camera[", cameraDevice.getId(), "] after error[", g0.w(i2), "]"));
                        g0 g0Var2 = this.f1066f;
                        in.swiggy.android.feature.logout.a.o(g0Var2.f1086l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
                        if (i2 == 1) {
                            i3 = 2;
                        } else if (i2 == 2) {
                            i3 = 1;
                        }
                        g0Var2.G(Camera2CameraImpl$InternalState.REOPENING, new androidx.camera.core.e(i3, null), true);
                        g0Var2.r();
                    } else {
                        in.swiggy.android.instamart_widgets.di.b.u("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ComposeSessionReplayConstants.Formats.COLON_SPACE + g0.w(i2) + " closing camera.");
                        this.f1066f.G(Camera2CameraImpl$InternalState.CLOSING, new androidx.camera.core.e(i2 == 3 ? 5 : 6, null), true);
                        this.f1066f.r();
                    }
                    break;
                default:
                    androidx.core.view.d2.n(this.f1066f.f1079e, "onError() should not be possible from state: ");
                    break;
            }
            return;
        }
        String id2 = cameraDevice.getId();
        String strW2 = g0.w(i2);
        String strName2 = this.f1066f.f1079e.name();
        StringBuilder sbW2 = defpackage.w.w("CameraDevice.onError(): ", id2, " failed with ", strW2, " while in ");
        sbW2.append(strName2);
        sbW2.append(" state. Will finish closing camera.");
        in.swiggy.android.instamart_widgets.di.b.u("Camera2CameraImpl", sbW2.toString());
        this.f1066f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f1066f.u("CameraDevice.onOpened()", null);
        g0 g0Var = this.f1066f;
        g0Var.f1085k = cameraDevice;
        g0Var.f1086l = 0;
        this.f1065e.b = -1L;
        int iOrdinal = g0Var.f1079e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            in.swiggy.android.feature.logout.a.o(this.f1066f.n.isEmpty(), null);
            this.f1066f.f1085k.close();
            this.f1066f.f1085k = null;
        } else {
            if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                androidx.core.view.d2.n(this.f1066f.f1079e, "onOpened() should not be possible from state: ");
                return;
            }
            this.f1066f.F(Camera2CameraImpl$InternalState.OPENED);
            androidx.camera.core.impl.a0 a0Var = this.f1066f.r;
            String id = cameraDevice.getId();
            g0 g0Var2 = this.f1066f;
            if (a0Var.e(id, g0Var2.q.f(g0Var2.f1085k.getId()))) {
                this.f1066f.C();
            }
        }
    }
}
