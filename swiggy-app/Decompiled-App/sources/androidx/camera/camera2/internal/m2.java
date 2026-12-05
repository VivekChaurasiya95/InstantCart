package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 extends i2 {
    public final f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f1136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f1137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.d f1138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q1 f1139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.auth.api.signin.internal.h f1140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.concurrent.futures.m f1141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.concurrent.futures.j f1142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.camera.core.impl.utils.futures.d f1143j;
    public final androidx.camera.core.impl.utils.executor.d o;
    public ArrayList q;
    public androidx.camera.core.impl.utils.futures.n r;
    public final androidx.camera.camera2.internal.compat.workaround.c s;
    public final in.swiggy.android.mvvm.home.e1 t;
    public final androidx.appcompat.app.t0 u;
    public final androidx.camera.camera2.internal.compat.workaround.f v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1135a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f1144k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1145l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1146m = false;
    public boolean n = false;
    public final Object p = new Object();
    public final AtomicBoolean w = new AtomicBoolean(false);

    public m2(androidx.camera.core.impl.f1 f1Var, androidx.camera.core.impl.f1 f1Var2, f2 f2Var, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar, Handler handler) {
        this.b = f2Var;
        this.f1136c = handler;
        this.f1137d = kVar;
        this.f1138e = dVar;
        this.s = new androidx.camera.camera2.internal.compat.workaround.c(f1Var, f1Var2);
        this.u = new androidx.appcompat.app.t0(f1Var.a(CaptureSessionStuckQuirk.class) || f1Var.a(IncorrectCaptureStateQuirk.class));
        in.swiggy.android.mvvm.home.e1 e1Var = new in.swiggy.android.mvvm.home.e1();
        e1Var.f57568a = (CaptureSessionOnClosedNotCalledQuirk) f1Var2.b(CaptureSessionOnClosedNotCalledQuirk.class);
        this.t = e1Var;
        this.v = new androidx.camera.camera2.internal.compat.workaround.f(f1Var2, 0);
        this.o = dVar;
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void a(m2 m2Var) {
        Objects.requireNonNull(this.f1139f);
        this.f1139f.a(m2Var);
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void b(m2 m2Var) {
        Objects.requireNonNull(this.f1139f);
        this.f1139f.b(m2Var);
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void c(m2 m2Var) {
        androidx.concurrent.futures.m mVar;
        synchronized (this.p) {
            this.s.a(this.q);
        }
        l("onClosed()");
        synchronized (this.f1135a) {
            try {
                if (this.f1145l) {
                    mVar = null;
                } else {
                    this.f1145l = true;
                    in.swiggy.android.feature.logout.a.n(this.f1141h, "Need to call openCaptureSession before using this API.");
                    mVar = this.f1141h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f1135a) {
            try {
                List list = this.f1144k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((androidx.camera.core.impl.h0) it.next()).b();
                    }
                    this.f1144k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.u.r();
        if (mVar != null) {
            mVar.addListener(new j2(this, m2Var, 0), in.swiggy.android.dodineoutwidgets.di.a.m());
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void d(m2 m2Var) {
        m2 m2Var2;
        Objects.requireNonNull(this.f1139f);
        synchronized (this.f1135a) {
            try {
                List list = this.f1144k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((androidx.camera.core.impl.h0) it.next()).b();
                    }
                    this.f1144k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.u.r();
        f2 f2Var = this.b;
        Iterator it2 = f2Var.S().iterator();
        while (it2.hasNext() && (m2Var2 = (m2) it2.next()) != this) {
            synchronized (m2Var2.f1135a) {
                try {
                    List list2 = m2Var2.f1144k;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((androidx.camera.core.impl.h0) it3.next()).b();
                        }
                        m2Var2.f1144k = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m2Var2.u.r();
        }
        synchronized (f2Var.b) {
            ((LinkedHashSet) f2Var.f1070e).remove(this);
        }
        this.f1139f.d(m2Var);
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void e(m2 m2Var) {
        ArrayList arrayList;
        m2 m2Var2;
        m2 m2Var3;
        m2 m2Var4;
        l("Session onConfigured()");
        in.swiggy.android.mvvm.home.e1 e1Var = this.t;
        f2 f2Var = this.b;
        synchronized (f2Var.b) {
            arrayList = new ArrayList((LinkedHashSet) f2Var.f1070e);
        }
        ArrayList arrayListM = this.b.M();
        if (((CaptureSessionOnClosedNotCalledQuirk) e1Var.f57568a) != null) {
            LinkedHashSet<m2> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext() && (m2Var4 = (m2) it.next()) != m2Var) {
                linkedHashSet.add(m2Var4);
            }
            for (m2 m2Var5 : linkedHashSet) {
                m2Var5.getClass();
                m2Var5.d(m2Var5);
            }
        }
        Objects.requireNonNull(this.f1139f);
        f2 f2Var2 = this.b;
        synchronized (f2Var2.b) {
            ((LinkedHashSet) f2Var2.f1068c).add(this);
            ((LinkedHashSet) f2Var2.f1070e).remove(this);
        }
        Iterator it2 = f2Var2.S().iterator();
        while (it2.hasNext() && (m2Var3 = (m2) it2.next()) != this) {
            synchronized (m2Var3.f1135a) {
                try {
                    List list = m2Var3.f1144k;
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((androidx.camera.core.impl.h0) it3.next()).b();
                        }
                        m2Var3.f1144k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m2Var3.u.r();
        }
        this.f1139f.e(m2Var);
        if (((CaptureSessionOnClosedNotCalledQuirk) e1Var.f57568a) != null) {
            LinkedHashSet<m2> linkedHashSet2 = new LinkedHashSet();
            Iterator it4 = arrayListM.iterator();
            while (it4.hasNext() && (m2Var2 = (m2) it4.next()) != m2Var) {
                linkedHashSet2.add(m2Var2);
            }
            for (m2 m2Var6 : linkedHashSet2) {
                m2Var6.getClass();
                m2Var6.c(m2Var6);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void f(m2 m2Var) {
        Objects.requireNonNull(this.f1139f);
        this.f1139f.f(m2Var);
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void g(m2 m2Var) {
        int i2;
        androidx.concurrent.futures.m mVar;
        synchronized (this.f1135a) {
            try {
                i2 = 1;
                if (this.n) {
                    mVar = null;
                } else {
                    this.n = true;
                    in.swiggy.android.feature.logout.a.n(this.f1141h, "Need to call openCaptureSession before using this API.");
                    mVar = this.f1141h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mVar != null) {
            mVar.addListener(new j2(this, m2Var, i2), in.swiggy.android.dodineoutwidgets.di.a.m());
        }
    }

    @Override // androidx.camera.camera2.internal.i2
    public final void h(m2 m2Var, Surface surface) {
        Objects.requireNonNull(this.f1139f);
        this.f1139f.h(m2Var, surface);
    }

    public final int i(ArrayList arrayList, o oVar) {
        CameraCaptureSession.CaptureCallback captureCallbackF = this.u.f(oVar);
        in.swiggy.android.feature.logout.a.n(this.f1140g, "Need to call openCaptureSession before using this API.");
        return ((com.google.net.cronet.okhttptransport.b) this.f1140g.b).p(arrayList, this.f1137d, captureCallbackF);
    }

    public final void j() {
        int i2 = 1;
        if (!this.w.compareAndSet(false, true)) {
            l("close() has been called. Skip this invocation.");
            return;
        }
        if (this.v.f1037a) {
            try {
                l("Call abortCaptures() before closing session.");
                in.swiggy.android.feature.logout.a.n(this.f1140g, "Need to call openCaptureSession before using this API.");
                ((CameraCaptureSession) ((com.google.net.cronet.okhttptransport.b) this.f1140g.b).f23455a).abortCaptures();
            } catch (Exception e2) {
                l("Exception when calling abortCaptures()" + e2);
            }
        }
        l("Session call close()");
        this.u.l().addListener(new k2(this, i2), this.f1137d);
    }

    public final void k(CameraCaptureSession cameraCaptureSession) {
        if (this.f1140g == null) {
            this.f1140g = new com.google.android.gms.auth.api.signin.internal.h(cameraCaptureSession, this.f1136c);
        }
    }

    public final void l(String str) {
        in.swiggy.android.instamart_widgets.di.b.s("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final boolean m() {
        boolean z;
        synchronized (this.f1135a) {
            z = this.f1141h != null;
        }
        return z;
    }

    public final com.google.common.util.concurrent.j n(CameraDevice cameraDevice, androidx.camera.camera2.internal.compat.params.t tVar, List list) {
        com.google.common.util.concurrent.j jVarD;
        synchronized (this.p) {
            try {
                ArrayList<m2> arrayListM = this.b.M();
                ArrayList arrayList = new ArrayList();
                for (m2 m2Var : arrayListM) {
                    long j2 = 1500;
                    arrayList.add(in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(j2, m2Var.u.l(), m2Var.o, 1)));
                }
                androidx.camera.core.impl.utils.futures.n nVar = new androidx.camera.core.impl.utils.futures.n(new ArrayList(arrayList), false, in.swiggy.android.dodineoutwidgets.di.a.m());
                this.r = nVar;
                jVarD = androidx.camera.core.impl.utils.futures.k.d(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(nVar), new l2(this, cameraDevice, tVar, list), this.f1137d));
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVarD;
    }

    public final int o(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback captureCallbackF = this.u.f(captureCallback);
        in.swiggy.android.feature.logout.a.n(this.f1140g, "Need to call openCaptureSession before using this API.");
        return ((com.google.net.cronet.okhttptransport.b) this.f1140g.b).E(captureRequest, this.f1137d, captureCallbackF);
    }

    public final com.google.common.util.concurrent.j p(ArrayList arrayList) {
        synchronized (this.f1135a) {
            try {
                if (this.f1146m) {
                    return new androidx.camera.core.impl.utils.futures.m(new CancellationException("Opener is disabled"), 1);
                }
                androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(com.google.android.play.core.splitinstall.l.f0(arrayList, this.f1137d, this.f1138e)), new w(2, this, arrayList), this.f1137d);
                this.f1143j = bVarF;
                return androidx.camera.core.impl.utils.futures.k.d(bVarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        boolean z;
        synchronized (this.p) {
            try {
                if (m()) {
                    this.s.a(this.q);
                } else {
                    androidx.camera.core.impl.utils.futures.n nVar = this.r;
                    if (nVar != null) {
                        nVar.cancel(true);
                    }
                }
                androidx.camera.core.impl.utils.futures.d dVar = null;
                try {
                    synchronized (this.f1135a) {
                        try {
                            if (!this.f1146m) {
                                androidx.camera.core.impl.utils.futures.d dVar2 = this.f1143j;
                                dVar = dVar2 != null ? dVar2 : null;
                                this.f1146m = true;
                            }
                            z = !m();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (dVar != null) {
                        dVar.cancel(true);
                    }
                } catch (Throwable th2) {
                    if (dVar != null) {
                        dVar.cancel(true);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return z;
    }

    public final com.google.android.gms.auth.api.signin.internal.h r() {
        this.f1140g.getClass();
        return this.f1140g;
    }
}
