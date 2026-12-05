package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 extends CameraCaptureSession.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1088a;
    public final Object b;

    public g1(List list) {
        this.f1088a = 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof h1)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        int i2 = this.f1088a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                break;
            case 1:
                m2 m2Var = (m2) obj;
                m2Var.k(cameraCaptureSession);
                m2Var.a(m2Var);
                break;
            default:
                super.onActive(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        int i2 = this.f1088a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    androidx.appcompat.app.d0.D((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession);
                }
                break;
            case 1:
                m2 m2Var = (m2) obj;
                m2Var.k(cameraCaptureSession);
                m2Var.b(m2Var);
                break;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        int i2 = this.f1088a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                break;
            case 1:
                m2 m2Var = (m2) obj;
                m2Var.k(cameraCaptureSession);
                m2Var.c(m2Var);
                break;
            default:
                super.onClosed(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        androidx.concurrent.futures.j jVar;
        switch (this.f1088a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((m2) this.b).k(cameraCaptureSession);
                    m2 m2Var = (m2) this.b;
                    m2Var.d(m2Var);
                    synchronized (((m2) this.b).f1135a) {
                        in.swiggy.android.feature.logout.a.n(((m2) this.b).f1142i, "OpenCaptureSession completer should not null");
                        m2 m2Var2 = (m2) this.b;
                        jVar = m2Var2.f1142i;
                        m2Var2.f1142i = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((m2) this.b).f1135a) {
                        in.swiggy.android.feature.logout.a.n(((m2) this.b).f1142i, "OpenCaptureSession completer should not null");
                        m2 m2Var3 = (m2) this.b;
                        jVar = m2Var3.f1142i;
                        m2Var3.f1142i = null;
                        jVar.d(new IllegalStateException("onConfigureFailed"));
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        androidx.concurrent.futures.j jVar;
        switch (this.f1088a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((m2) this.b).k(cameraCaptureSession);
                    m2 m2Var = (m2) this.b;
                    m2Var.e(m2Var);
                    synchronized (((m2) this.b).f1135a) {
                        in.swiggy.android.feature.logout.a.n(((m2) this.b).f1142i, "OpenCaptureSession completer should not null");
                        m2 m2Var2 = (m2) this.b;
                        jVar = m2Var2.f1142i;
                        m2Var2.f1142i = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((m2) this.b).f1135a) {
                        in.swiggy.android.feature.logout.a.n(((m2) this.b).f1142i, "OpenCaptureSession completer should not null");
                        m2 m2Var3 = (m2) this.b;
                        jVar = m2Var3.f1142i;
                        m2Var3.f1142i = null;
                        jVar.b(null);
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    ((u2) this.b).f1248j = ImageWriter.newInstance(inputSurface, 1);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        int i2 = this.f1088a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                break;
            case 1:
                m2 m2Var = (m2) obj;
                m2Var.k(cameraCaptureSession);
                m2Var.f(m2Var);
                break;
            default:
                super.onReady(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        int i2 = this.f1088a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onSurfacePrepared(cameraCaptureSession, surface);
                }
                break;
            case 1:
                m2 m2Var = (m2) obj;
                m2Var.k(cameraCaptureSession);
                m2Var.h(m2Var, surface);
                break;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                break;
        }
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }

    public /* synthetic */ g1(Object obj, int i2) {
        this.f1088a = i2;
        this.b = obj;
    }
}
