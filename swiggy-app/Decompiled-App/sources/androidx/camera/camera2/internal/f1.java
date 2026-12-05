package androidx.camera.camera2.internal;

import android.content.Context;
import android.util.ArrayMap;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements androidx.camera.core.impl.y1 {
    public final s1 b;

    public f1(Context context) {
        this.b = s1.b(context);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x003e  */
    @Override // androidx.camera.core.impl.y1
    public final androidx.camera.core.impl.e0 a(UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType, int i2) {
        int i3;
        androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        androidx.camera.core.impl.v0 v0VarJ2 = androidx.camera.core.impl.v0.j();
        ArrayList arrayList = new ArrayList();
        ArrayMap arrayMap = androidx.camera.core.impl.x0.a().f1534a;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int[] iArr = n2.f1152a;
        int i4 = iArr[useCaseConfigFactory$CaptureType.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                i3 = 1;
            } else {
                i3 = 3;
            }
        } else if (i2 == 2) {
            i3 = 5;
        } else {
            i3 = 1;
        }
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.w1.v0;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b(v0VarJ2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        androidx.camera.core.impl.s1 s1Var = androidx.camera.core.impl.s1.b;
        ArrayMap arrayMap2 = new ArrayMap();
        for (String str : arrayMap.keySet()) {
            arrayMap2.put(str, arrayMap.get(str));
        }
        v0VarJ.r(cVar, new androidx.camera.core.impl.o1(arrayList5, arrayList6, arrayList7, arrayList8, new androidx.camera.core.impl.c0(arrayList9, a1VarB, i3, false, arrayList10, false, new androidx.camera.core.impl.s1(arrayMap2), null), null, null, null));
        v0VarJ.r(androidx.camera.core.impl.w1.x0, e1.f1059a);
        HashSet hashSet2 = new HashSet();
        androidx.camera.core.impl.v0 v0VarJ3 = androidx.camera.core.impl.v0.j();
        ArrayList arrayList11 = new ArrayList();
        ArrayMap arrayMap3 = androidx.camera.core.impl.x0.a().f1534a;
        int i5 = iArr[useCaseConfigFactory$CaptureType.ordinal()];
        int i6 = i5 != 1 ? i5 != 2 ? 1 : 3 : i2 == 2 ? 5 : 2;
        androidx.camera.core.impl.c cVar2 = androidx.camera.core.impl.w1.w0;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        androidx.camera.core.impl.a1 a1VarB2 = androidx.camera.core.impl.a1.b(v0VarJ3);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        androidx.camera.core.impl.s1 s1Var2 = androidx.camera.core.impl.s1.b;
        ArrayMap arrayMap4 = new ArrayMap();
        for (String str2 : arrayMap3.keySet()) {
            arrayMap4.put(str2, arrayMap3.get(str2));
        }
        v0VarJ.r(cVar2, new androidx.camera.core.impl.c0(arrayList12, a1VarB2, i6, false, arrayList13, false, new androidx.camera.core.impl.s1(arrayMap4), null));
        v0VarJ.r(androidx.camera.core.impl.w1.y0, useCaseConfigFactory$CaptureType == UseCaseConfigFactory$CaptureType.IMAGE_CAPTURE ? b2.b : m0.f1134a);
        UseCaseConfigFactory$CaptureType useCaseConfigFactory$CaptureType2 = UseCaseConfigFactory$CaptureType.PREVIEW;
        s1 s1Var3 = this.b;
        if (useCaseConfigFactory$CaptureType == useCaseConfigFactory$CaptureType2) {
            v0VarJ.r(androidx.camera.core.impl.p0.r0, s1Var3.e());
        }
        v0VarJ.r(androidx.camera.core.impl.p0.l0, Integer.valueOf(s1Var3.c(true).getRotation()));
        if (useCaseConfigFactory$CaptureType == UseCaseConfigFactory$CaptureType.VIDEO_CAPTURE || useCaseConfigFactory$CaptureType == UseCaseConfigFactory$CaptureType.STREAM_SHARING) {
            v0VarJ.r(androidx.camera.core.impl.w1.D0, Boolean.TRUE);
        }
        return androidx.camera.core.impl.a1.b(v0VarJ);
    }
}
