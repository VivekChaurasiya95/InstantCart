package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.core.view.d2;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends j1 {
    public static k1 d(w1 w1Var, Size size) {
        if (((androidx.camera.camera2.internal.e1) w1Var.i(w1.x0, null)) == null) {
            d2.n((String) w1Var.i(androidx.camera.core.internal.l.J0, w1Var.toString()), "Implementation is missing option unpacker for ");
            return null;
        }
        k1 k1Var = new k1();
        o1 o1Var = (o1) w1Var.i(w1.v0, null);
        a1 a1Var = a1.f1420c;
        int i2 = o1.a().f1522g.f1431c;
        if (o1Var != null) {
            i2 = o1Var.f1522g.f1431c;
            for (CameraDevice.StateCallback stateCallback : o1Var.f1518c) {
                ArrayList arrayList = k1Var.f1485c;
                if (!arrayList.contains(stateCallback)) {
                    arrayList.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : o1Var.f1519d) {
                ArrayList arrayList2 = k1Var.f1486d;
                if (!arrayList2.contains(stateCallback2)) {
                    arrayList2.add(stateCallback2);
                }
            }
            k1Var.b.a(o1Var.f1522g.f1433e);
            a1Var = o1Var.f1522g.b;
        }
        androidx.camera.camera2.internal.d1 d1Var = k1Var.b;
        d1Var.getClass();
        d1Var.f1050e = v0.m(a1Var);
        if (w1Var instanceof b1) {
            Rational rational = androidx.camera.camera2.internal.compat.workaround.e.f1036a;
            if (((PreviewPixelHDRnetQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(PreviewPixelHDRnetQuirk.class)) != null && !androidx.camera.camera2.internal.compat.workaround.e.f1036a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                v0 v0VarJ = v0.j();
                v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.TONEMAP_MODE), 2);
                k1Var.b.c(new androidx.camera.camera2.impl.b(a1.b(v0VarJ), 7));
            }
        }
        k1Var.b.f1047a = ((Integer) w1Var.i(androidx.camera.camera2.impl.b.f902d, Integer.valueOf(i2))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) w1Var.i(androidx.camera.camera2.impl.b.f904f, new androidx.camera.camera2.internal.j1());
        ArrayList arrayList3 = k1Var.f1485c;
        if (!arrayList3.contains(stateCallback3)) {
            arrayList3.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) w1Var.i(androidx.camera.camera2.impl.b.f905g, new androidx.camera.camera2.internal.h1());
        ArrayList arrayList4 = k1Var.f1486d;
        if (!arrayList4.contains(stateCallback4)) {
            arrayList4.add(stateCallback4);
        }
        androidx.camera.camera2.internal.l1 l1Var = new androidx.camera.camera2.internal.l1((CameraCaptureSession.CaptureCallback) w1Var.i(androidx.camera.camera2.impl.b.f906h, new androidx.camera.camera2.internal.l0()));
        k1Var.b.b(l1Var);
        ArrayList arrayList5 = k1Var.f1487e;
        if (!arrayList5.contains(l1Var)) {
            arrayList5.add(l1Var);
        }
        c cVar = w1.H0;
        Integer num = (Integer) w1Var.i(cVar, 0);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            androidx.camera.camera2.internal.d1 d1Var2 = k1Var.b;
            d1Var2.getClass();
            if (iIntValue != 0) {
                ((v0) d1Var2.f1050e).r(cVar, num);
            }
        }
        int iS = w1Var.s();
        if (iS != 0) {
            androidx.camera.camera2.internal.d1 d1Var3 = k1Var.b;
            d1Var3.getClass();
            if (iS != 0) {
                ((v0) d1Var3.f1050e).r(w1.G0, Integer.valueOf(iS));
            }
        }
        v0 v0VarJ2 = v0.j();
        c cVar2 = androidx.camera.camera2.impl.b.f907i;
        v0VarJ2.r(cVar2, (String) w1Var.i(cVar2, null));
        c cVar3 = androidx.camera.camera2.impl.b.f903e;
        Long l2 = (Long) w1Var.i(cVar3, -1L);
        l2.getClass();
        v0VarJ2.r(cVar3, l2);
        k1Var.b.c(v0VarJ2);
        k1Var.b.c(androidx.camera.camera2.impl.a.d(w1Var).c());
        return k1Var;
    }

    public final void a(e0 e0Var) {
        this.b.c(e0Var);
    }

    public final void b(h0 h0Var, androidx.camera.core.w wVar, int i2) {
        androidx.camera.core.imagecapture.k kVarA = e.a(h0Var);
        if (wVar == null) {
            com.google.gson.internal.c.s("Null dynamicRange");
            return;
        }
        kVarA.f1368f = wVar;
        kVarA.f1367e = Integer.valueOf(i2);
        this.f1484a.add(kVarA.i());
        ((HashSet) this.b.f1049d).add(h0Var);
    }

    public final o1 c() {
        return new o1(new ArrayList(this.f1484a), new ArrayList(this.f1485c), new ArrayList(this.f1486d), new ArrayList(this.f1487e), this.b.d(), this.f1488f, this.f1489g, this.f1490h);
    }
}
