package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 extends i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1181a;
    public final Object b;

    public q1(List list, int i2) {
        this.f1181a = i2;
        switch (i2) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                this.b = list.isEmpty() ? new h1() : list.size() == 1 ? (CameraCaptureSession.StateCallback) list.get(0) : new g1(list);
                break;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public void a(m2 m2Var) {
        int i2 = this.f1181a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onActive((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).a(m2Var);
                }
                break;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public void b(m2 m2Var) {
        int i2 = this.f1181a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                androidx.appcompat.app.d0.D((CameraCaptureSession.StateCallback) obj, (CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).b(m2Var);
                }
                break;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public void c(m2 m2Var) {
        int i2 = this.f1181a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onClosed((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).c(m2Var);
                }
                break;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void d(m2 m2Var) {
        switch (this.f1181a) {
            case 0:
                synchronized (((r1) this.b).f1194a) {
                    try {
                        switch (((r1) this.b).f1201i.ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + ((r1) this.b).f1201i);
                            case 3:
                            case 5:
                            case 6:
                                ((r1) this.b).d();
                                break;
                            case 7:
                                in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                                break;
                        }
                        in.swiggy.android.instamart_widgets.di.b.u("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + ((r1) this.b).f1201i);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).d(m2Var);
                }
                return;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void e(m2 m2Var) {
        switch (this.f1181a) {
            case 0:
                synchronized (((r1) this.b).f1194a) {
                    try {
                        switch (((r1) this.b).f1201i.ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: " + ((r1) this.b).f1201i);
                            case 3:
                                r1 r1Var = (r1) this.b;
                                r1Var.f1201i = CaptureSession$State.OPENED;
                                r1Var.f1197e = m2Var;
                                in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "Attempting to send capture request onConfigured");
                                r1 r1Var2 = (r1) this.b;
                                r1Var2.j(r1Var2.f1198f);
                                r1 r1Var3 = (r1) this.b;
                                r1Var3.o.l().addListener(new x(r1Var3, 5), in.swiggy.android.dodineoutwidgets.di.a.m());
                                break;
                            case 5:
                                ((r1) this.b).f1197e = m2Var;
                                break;
                            case 6:
                                m2Var.j();
                                break;
                        }
                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + ((r1) this.b).f1201i);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).e(m2Var);
                }
                return;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void f(m2 m2Var) {
        switch (this.f1181a) {
            case 0:
                synchronized (((r1) this.b).f1194a) {
                    try {
                        if (((r1) this.b).f1201i.ordinal() == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: " + ((r1) this.b).f1201i);
                        }
                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "CameraCaptureSession.onReady() " + ((r1) this.b).f1201i);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).f(m2Var);
                }
                return;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void g(m2 m2Var) {
        switch (this.f1181a) {
            case 0:
                synchronized (((r1) this.b).f1194a) {
                    try {
                        if (((r1) this.b).f1201i == CaptureSession$State.UNINITIALIZED) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: " + ((r1) this.b).f1201i);
                        }
                        in.swiggy.android.instamart_widgets.di.b.s("CaptureSession", "onSessionFinished()");
                        ((r1) this.b).d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).g(m2Var);
                }
                return;
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public void h(m2 m2Var, Surface surface) {
        int i2 = this.f1181a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onSurfacePrepared((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) m2Var.r().b).f23455a, surface);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((i2) it.next()).h(m2Var, surface);
                }
                break;
        }
    }

    private final void i(m2 m2Var) {
    }

    public q1(r1 r1Var) {
        this.f1181a = 0;
        this.b = r1Var;
    }
}
