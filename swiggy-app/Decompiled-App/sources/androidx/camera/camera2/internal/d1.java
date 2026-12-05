package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1047a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f1051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1053h;

    public d1(androidx.camera.core.impl.c0 c0Var) {
        HashSet hashSet = new HashSet();
        this.f1049d = hashSet;
        this.f1050e = androidx.camera.core.impl.v0.j();
        this.f1047a = -1;
        this.b = false;
        ArrayList arrayList = new ArrayList();
        this.f1051f = arrayList;
        this.f1048c = false;
        this.f1052g = androidx.camera.core.impl.x0.a();
        hashSet.addAll(c0Var.f1430a);
        this.f1050e = androidx.camera.core.impl.v0.m(c0Var.b);
        this.f1047a = c0Var.f1431c;
        arrayList.addAll(c0Var.f1433e);
        this.f1048c = c0Var.f1434f;
        androidx.camera.core.impl.s1 s1Var = c0Var.f1435g;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : s1Var.f1534a.keySet()) {
            arrayMap.put(str, s1Var.f1534a.get(str));
        }
        this.f1052g = new androidx.camera.core.impl.x0(arrayMap);
        this.b = c0Var.f1432d;
    }

    public static boolean f(TotalCaptureResult totalCaptureResult, boolean z) {
        CameraCaptureMetaData$AeMode cameraCaptureMetaData$AeMode;
        CameraCaptureMetaData$AwbMode cameraCaptureMetaData$AwbMode;
        if (totalCaptureResult != null) {
            e eVar = new e(androidx.camera.core.impl.s1.b, totalCaptureResult);
            Set set = androidx.camera.core.impl.f0.f1447a;
            boolean z2 = eVar.e() == CameraCaptureMetaData$AfMode.OFF || eVar.e() == CameraCaptureMetaData$AfMode.UNKNOWN || androidx.camera.core.impl.f0.f1447a.contains(eVar.o());
            Object obj = eVar.b;
            Integer num = (Integer) ((CaptureResult) obj).get(CaptureResult.CONTROL_AE_MODE);
            if (num == null) {
                cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.UNKNOWN;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.OFF;
                } else if (iIntValue == 1) {
                    cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON;
                } else if (iIntValue == 2) {
                    cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_AUTO_FLASH;
                } else if (iIntValue == 3) {
                    cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH;
                } else if (iIntValue != 4) {
                    cameraCaptureMetaData$AeMode = (iIntValue == 5 && Build.VERSION.SDK_INT >= 28) ? CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH : CameraCaptureMetaData$AeMode.UNKNOWN;
                } else {
                    cameraCaptureMetaData$AeMode = CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE;
                }
            }
            boolean z3 = cameraCaptureMetaData$AeMode == CameraCaptureMetaData$AeMode.OFF;
            boolean z4 = !z ? !(z3 || androidx.camera.core.impl.f0.f1448c.contains(eVar.x())) : !(z3 || androidx.camera.core.impl.f0.f1449d.contains(eVar.x()));
            Integer num2 = (Integer) ((CaptureResult) obj).get(CaptureResult.CONTROL_AWB_MODE);
            if (num2 != null) {
                switch (num2.intValue()) {
                    case 0:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.OFF;
                        break;
                    case 1:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.AUTO;
                        break;
                    case 2:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.INCANDESCENT;
                        break;
                    case 3:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.FLUORESCENT;
                        break;
                    case 4:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.WARM_FLUORESCENT;
                        break;
                    case 5:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.DAYLIGHT;
                        break;
                    case 6:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.CLOUDY_DAYLIGHT;
                        break;
                    case 7:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.TWILIGHT;
                        break;
                    case 8:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.SHADE;
                        break;
                    default:
                        cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.UNKNOWN;
                        break;
                }
            } else {
                cameraCaptureMetaData$AwbMode = CameraCaptureMetaData$AwbMode.UNKNOWN;
            }
            boolean z5 = cameraCaptureMetaData$AwbMode == CameraCaptureMetaData$AwbMode.OFF || androidx.camera.core.impl.f0.b.contains(eVar.r());
            in.swiggy.android.instamart_widgets.di.b.s("ConvergenceUtils", "checkCaptureResult, AE=" + eVar.x() + " AF =" + eVar.o() + " AWB=" + eVar.r());
            if (z2 && z4 && z5) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(int i2, TotalCaptureResult totalCaptureResult) {
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i2);
        if (i2 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    defpackage.e.d(i2);
                }
            }
            return false;
        }
        return true;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((androidx.camera.core.impl.j) it.next());
        }
    }

    public void b(androidx.camera.core.impl.j jVar) {
        ArrayList arrayList = (ArrayList) this.f1051f;
        if (arrayList.contains(jVar)) {
            return;
        }
        arrayList.add(jVar);
    }

    public void c(androidx.camera.core.impl.e0 e0Var) {
        for (androidx.camera.core.impl.c cVar : e0Var.a()) {
            androidx.camera.core.impl.v0 v0Var = (androidx.camera.core.impl.v0) this.f1050e;
            v0Var.getClass();
            try {
                v0Var.e(cVar);
            } catch (IllegalArgumentException unused) {
            }
            ((androidx.camera.core.impl.v0) this.f1050e).p(cVar, e0Var.h(cVar), e0Var.e(cVar));
        }
    }

    public androidx.camera.core.impl.c0 d() {
        ArrayList arrayList = new ArrayList((HashSet) this.f1049d);
        androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b((androidx.camera.core.impl.v0) this.f1050e);
        int i2 = this.f1047a;
        boolean z = this.b;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.f1051f);
        boolean z2 = this.f1048c;
        androidx.camera.core.impl.x0 x0Var = (androidx.camera.core.impl.x0) this.f1052g;
        androidx.camera.core.impl.s1 s1Var = androidx.camera.core.impl.s1.b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : x0Var.f1534a.keySet()) {
            arrayMap.put(str, x0Var.f1534a.get(str));
        }
        return new androidx.camera.core.impl.c0(arrayList, a1VarB, i2, z, arrayList2, z2, new androidx.camera.core.impl.s1(arrayMap), (androidx.camera.core.impl.m) this.f1053h);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0087  */
    public v0 e(int i2, int i3, int i4) {
        boolean z;
        int i5;
        q qVar = (q) this.f1049d;
        androidx.camera.core.impl.f1 f1Var = (androidx.camera.core.impl.f1) this.f1051f;
        androidx.camera.camera2.internal.compat.workaround.a aVar = new androidx.camera.camera2.internal.compat.workaround.a(f1Var, 1);
        int i6 = this.f1047a;
        Object obj = this.f1052g;
        v0 v0Var = new v0(i6, (androidx.camera.core.impl.utils.executor.k) obj, (androidx.camera.core.impl.utils.executor.d) this.f1053h, qVar, this.f1048c, aVar);
        ArrayList arrayList = v0Var.f1256h;
        if (i2 == 0) {
            arrayList.add(new p0(qVar));
        }
        if (i3 != 3) {
            if (this.b) {
                boolean z2 = ((androidx.camera.camera2.internal.compat.workaround.f) this.f1050e).f1037a;
                if (z2 || this.f1047a == 3 || i4 == 1) {
                    if (!z2) {
                        int i7 = ((AtomicInteger) qVar.o.b).get();
                        in.swiggy.android.instamart_widgets.di.b.s("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + i7);
                        z = i7 <= 0;
                    }
                    i5 = i3;
                    arrayList.add(new c1(qVar, i5, (androidx.camera.core.impl.utils.executor.k) obj, (androidx.camera.core.impl.utils.executor.d) this.f1053h, z));
                } else {
                    arrayList.add(new o0(qVar, i3, aVar));
                }
            }
            StringBuilder sbU = defpackage.w.u("createPipeline: captureMode = ", ", flashMode = ", i2, i5, ", flashType = ");
            sbU.append(i4);
            sbU.append(", pipeline tasks = ");
            sbU.append(arrayList);
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", sbU.toString());
            return v0Var;
        }
        arrayList.add(new a1(qVar, (androidx.camera.core.impl.utils.executor.k) obj, (androidx.camera.core.impl.utils.executor.d) this.f1053h, new i.c(f1Var)));
        i5 = i3;
        StringBuilder sbU2 = defpackage.w.u("createPipeline: captureMode = ", ", flashMode = ", i2, i5, ", flashType = ");
        sbU2.append(i4);
        sbU2.append(", pipeline tasks = ");
        sbU2.append(arrayList);
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", sbU2.toString());
        return v0Var;
    }

    public d1() {
        this.f1049d = new HashSet();
        this.f1050e = androidx.camera.core.impl.v0.j();
        this.f1047a = -1;
        this.b = false;
        this.f1051f = new ArrayList();
        this.f1048c = false;
        this.f1052g = androidx.camera.core.impl.x0.a();
    }

    public d1(q qVar, androidx.camera.camera2.internal.compat.l lVar, androidx.camera.core.impl.f1 f1Var, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar) {
        this.f1047a = 1;
        this.f1049d = qVar;
        Integer num = (Integer) lVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f1048c = num != null && num.intValue() == 2;
        this.f1052g = kVar;
        this.f1053h = dVar;
        this.f1051f = f1Var;
        this.f1050e = new androidx.camera.camera2.internal.compat.workaround.f(f1Var, 3);
        this.b = in.swiggy.android.instamart_widgets.di.a.s(new n0(lVar));
    }
}
