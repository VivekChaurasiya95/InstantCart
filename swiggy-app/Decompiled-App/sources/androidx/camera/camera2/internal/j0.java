package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.CameraState$Type;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements androidx.camera.core.impl.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1113a;
    public final androidx.camera.camera2.internal.compat.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.home.e1 f1114c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f1116e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f1118g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.camera.core.impl.f1 f1120i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1115d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i0 f1117f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1119h = null;

    public j0(androidx.camera.camera2.internal.compat.r rVar, String str) {
        str.getClass();
        this.f1113a = str;
        androidx.camera.camera2.internal.compat.l lVarB = rVar.b(str);
        this.b = lVarB;
        in.swiggy.android.mvvm.home.e1 e1Var = new in.swiggy.android.mvvm.home.e1();
        e1Var.f57568a = this;
        this.f1114c = e1Var;
        this.f1120i = androidx.transition.o.s(lVarB);
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            in.swiggy.android.instamart_widgets.di.b.h0("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
        }
        this.f1118g = new i0(new androidx.camera.core.d(CameraState$Type.CLOSED, null));
    }

    @Override // androidx.camera.core.impl.u
    public final int a() {
        return i(0);
    }

    @Override // androidx.camera.core.impl.u
    public final String b() {
        return this.f1113a;
    }

    @Override // androidx.camera.core.impl.u
    public final int c() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.LENS_FACING);
        in.swiggy.android.feature.logout.a.j(num != null, "Unable to get the lens facing of the camera.");
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        com.google.gson.internal.c.t(l.j(iIntValue, "The given lens facing integer: ", " can not be recognized."));
        return 0;
    }

    @Override // androidx.camera.core.impl.u
    public final androidx.camera.core.impl.f1 d() {
        return this.f1120i;
    }

    @Override // androidx.camera.core.impl.u
    public final List e(int i2) {
        Size[] sizeArrP = this.b.b().p(i2);
        return sizeArrP != null ? Arrays.asList(sizeArrP) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.u
    public final void f(androidx.camera.core.impl.j jVar) {
        synchronized (this.f1115d) {
            try {
                q qVar = this.f1116e;
                if (qVar != null) {
                    qVar.f1168c.execute(new k(0, qVar, jVar));
                    return;
                }
                ArrayList arrayList = this.f1119h;
                if (arrayList == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Pair) it.next()).first == jVar) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.u
    public final LiveData g() {
        synchronized (this.f1115d) {
            try {
                q qVar = this.f1116e;
                i0 i0Var = this.f1117f;
                if (qVar == null) {
                    if (i0Var == null) {
                        this.f1117f = new i0(0);
                    }
                    return this.f1117f;
                }
                if (i0Var != null) {
                    return i0Var;
                }
                return qVar.f1175j.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.u
    public final String h() {
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // androidx.camera.core.impl.u
    public final int i(int i2) {
        Integer num = (Integer) this.b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return in.swiggy.android.accounts.utils.b.s(in.swiggy.android.accounts.utils.b.E(i2), num.intValue(), 1 == c());
    }

    @Override // androidx.camera.core.impl.u
    public final void j(Executor executor, n nVar) {
        synchronized (this.f1115d) {
            try {
                q qVar = this.f1116e;
                if (qVar != null) {
                    qVar.f1168c.execute(new h(0, qVar, executor, nVar));
                    return;
                }
                if (this.f1119h == null) {
                    this.f1119h = new ArrayList();
                }
                this.f1119h.add(new Pair(nVar, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(q qVar) {
        String strI;
        synchronized (this.f1115d) {
            try {
                this.f1116e = qVar;
                i0 i0Var = this.f1117f;
                if (i0Var != null) {
                    i0Var.a(qVar.f1175j.b);
                }
                ArrayList<Pair> arrayList = this.f1119h;
                if (arrayList != null) {
                    for (Pair pair : arrayList) {
                        q qVar2 = this.f1116e;
                        qVar2.f1168c.execute(new h(0, qVar2, (Executor) pair.second, (androidx.camera.core.impl.j) pair.first));
                    }
                    this.f1119h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Integer num = (Integer) this.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            strI = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iIntValue == 1) {
            strI = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iIntValue == 2) {
            strI = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iIntValue != 3) {
            strI = iIntValue != 4 ? l.i(iIntValue, "Unknown value: ") : "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        } else {
            strI = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        }
        String strConcat = "Device Level: ".concat(strI);
        String strF0 = in.swiggy.android.instamart_widgets.di.b.f0("Camera2CameraInfo");
        if (in.swiggy.android.instamart_widgets.di.b.O(4, strF0)) {
            Log.i(strF0, strConcat);
        }
    }
}
