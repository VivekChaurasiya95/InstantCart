package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f1415a = new StringBuilder();
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.camera2.internal.concurrent.a f1417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1419f;

    public a0(androidx.camera.camera2.internal.concurrent.a aVar) {
        Object obj = new Object();
        this.b = obj;
        this.f1418e = new HashMap();
        this.f1416c = 1;
        synchronized (obj) {
            this.f1417d = aVar;
            this.f1419f = this.f1416c;
        }
    }

    public static void c(androidx.camera.camera2.internal.g0 g0Var, CameraInternal$State cameraInternal$State) {
        if (com.bumptech.glide.d.b0()) {
            com.bumptech.glide.d.u0(cameraInternal$State.ordinal(), "CX:State[" + g0Var + "]");
        }
    }

    public final z a(String str) {
        HashMap map = this.f1418e;
        for (androidx.camera.core.l lVar : map.keySet()) {
            if (str.equals(lVar.b().b())) {
                return (z) map.get(lVar);
            }
        }
        return null;
    }

    public final void b() {
        boolean zN = in.swiggy.android.instamart_widgets.di.b.N("CameraStateRegistry");
        StringBuilder sb = this.f1415a;
        if (zN) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i2 = 0;
        for (Map.Entry entry : this.f1418e.entrySet()) {
            if (in.swiggy.android.instamart_widgets.di.b.N("CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((androidx.camera.core.l) entry.getKey()).toString(), ((z) entry.getValue()).f1644a != null ? ((z) entry.getValue()).f1644a.toString() : "UNKNOWN"));
            }
            CameraInternal$State cameraInternal$State = ((z) entry.getValue()).f1644a;
            if (cameraInternal$State != null && cameraInternal$State.holdsCameraSlot()) {
                i2++;
            }
        }
        if (in.swiggy.android.instamart_widgets.di.b.N("CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append(defpackage.w.l("Open count: ", " (Max allowed: ", i2, this.f1416c, ")"));
            in.swiggy.android.instamart_widgets.di.b.s("CameraStateRegistry", sb.toString());
        }
        this.f1419f = Math.max(this.f1416c - i2, 0);
    }

    public final boolean d(androidx.camera.camera2.internal.g0 g0Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z zVar = (z) this.f1418e.get(g0Var);
                in.swiggy.android.feature.logout.a.n(zVar, "Camera must first be registered with registerCamera()");
                z = true;
                if (in.swiggy.android.instamart_widgets.di.b.N("CameraStateRegistry")) {
                    this.f1415a.setLength(0);
                    StringBuilder sb = this.f1415a;
                    Locale locale = Locale.US;
                    int i2 = this.f1419f;
                    CameraInternal$State cameraInternal$State = zVar.f1644a;
                    boolean z2 = cameraInternal$State != null && cameraInternal$State.holdsCameraSlot();
                    sb.append("tryOpenCamera(" + g0Var + ") [Available Cameras: " + i2 + ", Already Open: " + z2 + " (Previous state: " + zVar.f1644a + ")]");
                }
                if (this.f1419f > 0) {
                    CameraInternal$State cameraInternal$State2 = CameraInternal$State.OPENING;
                    zVar.f1644a = cameraInternal$State2;
                    c(g0Var, cameraInternal$State2);
                } else {
                    CameraInternal$State cameraInternal$State3 = zVar.f1644a;
                    if (cameraInternal$State3 != null && cameraInternal$State3.holdsCameraSlot()) {
                        CameraInternal$State cameraInternal$State4 = CameraInternal$State.OPENING;
                        zVar.f1644a = cameraInternal$State4;
                        c(g0Var, cameraInternal$State4);
                    } else {
                        z = false;
                    }
                }
                if (in.swiggy.android.instamart_widgets.di.b.N("CameraStateRegistry")) {
                    StringBuilder sb2 = this.f1415a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    in.swiggy.android.instamart_widgets.di.b.s("CameraStateRegistry", this.f1415a.toString());
                }
                if (z) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean e(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.f1417d.b != 2) {
                    return true;
                }
                z zVarA = a(str);
                CameraInternal$State cameraInternal$State = zVarA != null ? zVarA.f1644a : null;
                z zVarA2 = str2 != null ? a(str2) : null;
                CameraInternal$State cameraInternal$State2 = zVarA2 != null ? zVarA2.f1644a : null;
                CameraInternal$State cameraInternal$State3 = CameraInternal$State.OPEN;
                boolean z2 = cameraInternal$State3.equals(cameraInternal$State) || CameraInternal$State.CONFIGURED.equals(cameraInternal$State);
                boolean z3 = cameraInternal$State3.equals(cameraInternal$State2) || CameraInternal$State.CONFIGURED.equals(cameraInternal$State2);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
