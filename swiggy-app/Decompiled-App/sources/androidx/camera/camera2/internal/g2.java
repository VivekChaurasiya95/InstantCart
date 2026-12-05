package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.camera.core.impl.c f1089a = new androidx.camera.core.impl.c("camera2.streamSpec.streamUseCase", Long.TYPE, null);
    public static final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f1090c;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        f1090c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType = UseCaseConfigFactory$CaptureType.PREVIEW;
            hashSet.add(useCaseConfigFactory$CaptureType);
            UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType2 = UseCaseConfigFactory$CaptureType.METERING_REPEATING;
            hashSet.add(useCaseConfigFactory$CaptureType2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(useCaseConfigFactory$CaptureType);
            hashSet2.add(useCaseConfigFactory$CaptureType2);
            hashSet2.add(UseCaseConfigFactory$CaptureType.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType3 = UseCaseConfigFactory$CaptureType.IMAGE_CAPTURE;
            hashSet3.add(useCaseConfigFactory$CaptureType3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType4 = UseCaseConfigFactory$CaptureType.VIDEO_CAPTURE;
            hashSet4.add(useCaseConfigFactory$CaptureType4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(useCaseConfigFactory$CaptureType);
            hashSet5.add(useCaseConfigFactory$CaptureType3);
            hashSet5.add(useCaseConfigFactory$CaptureType4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(useCaseConfigFactory$CaptureType);
            hashSet6.add(useCaseConfigFactory$CaptureType4);
            map2.put(3L, hashSet6);
        }
    }

    public static boolean a(androidx.camera.camera2.internal.compat.l lVar, List list) {
        long[] jArr;
        if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) lVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j2 : jArr) {
                hashSet.add(Long.valueOf(j2));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!hashSet.contains(Long.valueOf(((androidx.camera.core.impl.h) it.next()).f1458c))) {
                }
            }
            return true;
        }
        return false;
    }

    public static androidx.camera.camera2.impl.b b(androidx.camera.core.impl.e0 e0Var, long j2) {
        androidx.camera.core.impl.c cVar = f1089a;
        if (e0Var.c(cVar) && ((Long) e0Var.e(cVar)).longValue() == j2) {
            return null;
        }
        androidx.camera.core.impl.v0 v0VarM = androidx.camera.core.impl.v0.m(e0Var);
        v0VarM.r(cVar, Long.valueOf(j2));
        return new androidx.camera.camera2.impl.b(v0VarM, 7);
    }

    public static boolean c(UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType, long j2, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (useCaseConfigFactory$CaptureType != UseCaseConfigFactory$CaptureType.STREAM_SHARING) {
            Long lValueOf = Long.valueOf(j2);
            HashMap map = b;
            return map.containsKey(lValueOf) && ((Set) map.get(Long.valueOf(j2))).contains(useCaseConfigFactory$CaptureType);
        }
        Long lValueOf2 = Long.valueOf(j2);
        HashMap map2 = f1090c;
        if (!map2.containsKey(lValueOf2)) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j2));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((UseCaseConfigFactory$CaptureType) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(androidx.camera.camera2.internal.compat.l lVar) {
        long[] jArr;
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) lVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    public static boolean e(androidx.camera.core.impl.e0 e0Var, UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType) {
        if (((Boolean) e0Var.i(androidx.camera.core.impl.w1.D0, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.b;
        if (e0Var.c(cVar)) {
            return n2.f1152a[useCaseConfigFactory$CaptureType.ordinal()] == 1 && ((Integer) e0Var.e(cVar)).intValue() == 2;
        }
        return false;
    }

    public static boolean f(androidx.camera.camera2.internal.compat.l lVar, ArrayList arrayList, HashMap map, HashMap map2) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList<androidx.camera.core.impl.w1> arrayList2 = new ArrayList(map.keySet());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((androidx.camera.core.impl.a) it.next()).f1413f.getClass();
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                androidx.camera.core.impl.g gVar = (androidx.camera.core.impl.g) map.get((androidx.camera.core.impl.w1) it2.next());
                gVar.getClass();
                gVar.f1454d.getClass();
            }
            long[] jArr = (long[]) lVar.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
            if (jArr != null && jArr.length != 0) {
                HashSet hashSet = new HashSet();
                for (long j2 : jArr) {
                    hashSet.add(Long.valueOf(j2));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    androidx.camera.core.impl.a aVar = (androidx.camera.core.impl.a) it3.next();
                    androidx.camera.core.impl.e0 e0Var = aVar.f1413f;
                    androidx.camera.core.impl.c cVar = androidx.camera.camera2.impl.b.f903e;
                    if (e0Var.c(cVar) && ((Long) aVar.f1413f.e(cVar)).longValue() != 0) {
                        z2 = false;
                        z = true;
                    } else {
                        z = false;
                        z2 = true;
                    }
                } else {
                    z = false;
                    z2 = false;
                }
                for (androidx.camera.core.impl.w1 w1Var : arrayList2) {
                    androidx.camera.core.impl.c cVar2 = androidx.camera.camera2.impl.b.f903e;
                    if (w1Var.c(cVar2)) {
                        Long l2 = (Long) w1Var.e(cVar2);
                        if (l2.longValue() != 0) {
                            if (z2) {
                                com.google.gson.internal.c.t("Either all use cases must have non-default stream use case assigned or none should have it");
                                return false;
                            }
                            hashSet2.add(l2);
                            z = true;
                        } else if (z) {
                            com.google.gson.internal.c.t("Either all use cases must have non-default stream use case assigned or none should have it");
                            return false;
                        }
                    } else if (z) {
                        com.google.gson.internal.c.t("Either all use cases must have non-default stream use case assigned or none should have it");
                        return false;
                    }
                    z2 = true;
                }
                if (!z2) {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        if (!hashSet.contains((Long) it4.next())) {
                        }
                    }
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        androidx.camera.core.impl.a aVar2 = (androidx.camera.core.impl.a) it5.next();
                        androidx.camera.core.impl.e0 e0Var2 = aVar2.f1413f;
                        androidx.camera.camera2.impl.b bVarB = b(e0Var2, ((Long) e0Var2.e(androidx.camera.camera2.impl.b.f903e)).longValue());
                        if (bVarB != null) {
                            Size size = aVar2.f1410c;
                            Range range = androidx.camera.core.impl.g.f1451f;
                            if (size == null) {
                                com.google.gson.internal.c.s("Null resolution");
                                return false;
                            }
                            Range range2 = androidx.camera.core.impl.g.f1451f;
                            if (range2 == null) {
                                com.google.gson.internal.c.s("Null expectedFrameRateRange");
                                return false;
                            }
                            androidx.camera.core.w wVar = aVar2.f1411d;
                            if (wVar == null) {
                                com.google.gson.internal.c.s("Null dynamicRange");
                                return false;
                            }
                            Range range3 = aVar2.f1414g;
                            map2.put(aVar2, new androidx.camera.core.impl.g(size, wVar, range3 != null ? range3 : range2, bVarB, false));
                        }
                    }
                    for (androidx.camera.core.impl.w1 w1Var2 : arrayList2) {
                        androidx.camera.core.impl.g gVar2 = (androidx.camera.core.impl.g) map.get(w1Var2);
                        androidx.camera.core.impl.e0 e0Var3 = gVar2.f1454d;
                        androidx.camera.camera2.impl.b bVarB2 = b(e0Var3, ((Long) e0Var3.e(androidx.camera.camera2.impl.b.f903e)).longValue());
                        if (bVarB2 != null) {
                            androidx.camera.core.imagecapture.k kVarA = gVar2.a();
                            kVarA.b = bVarB2;
                            map.put(w1Var2, kVarA.j());
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
