package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f1134a = new m0();

    public void a(androidx.camera.core.impl.w1 w1Var, d1 d1Var) {
        androidx.camera.core.impl.c0 c0Var = (androidx.camera.core.impl.c0) w1Var.i(androidx.camera.core.impl.w1.w0, null);
        androidx.camera.core.impl.a1 a1Var = androidx.camera.core.impl.a1.f1420c;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.c0.f1427i;
        HashSet hashSet = new HashSet();
        androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
        ArrayList arrayList = new ArrayList();
        androidx.camera.core.impl.x0 x0VarA = androidx.camera.core.impl.x0.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b(v0VarJ);
        ArrayList arrayList3 = new ArrayList(arrayList);
        androidx.camera.core.impl.s1 s1Var = androidx.camera.core.impl.s1.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = x0VarA.f1534a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i2 = -1;
        new androidx.camera.core.impl.c0(arrayList2, a1VarB, -1, false, arrayList3, false, new androidx.camera.core.impl.s1(arrayMap), null);
        if (c0Var != null) {
            i2 = c0Var.f1431c;
            d1Var.a(c0Var.f1433e);
            a1Var = c0Var.b;
        }
        d1Var.f1050e = androidx.camera.core.impl.v0.m(a1Var);
        d1Var.f1047a = ((Integer) w1Var.i(androidx.camera.camera2.impl.b.f902d, Integer.valueOf(i2))).intValue();
        d1Var.b(new l1((CameraCaptureSession.CaptureCallback) w1Var.i(androidx.camera.camera2.impl.b.f906h, new l0())));
        d1Var.c(androidx.camera.camera2.impl.a.d(w1Var).c());
    }
}
