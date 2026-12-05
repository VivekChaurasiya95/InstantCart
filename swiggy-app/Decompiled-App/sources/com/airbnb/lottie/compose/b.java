package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final f a(com.airbnb.lottie.j jVar, boolean z, boolean z2, boolean z3, k kVar, float f2, int i2, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(683659508);
        boolean z4 = (i3 & 2) != 0 ? true : z;
        boolean z5 = (i3 & 4) != 0 ? true : z2;
        boolean z6 = (i3 & 8) != 0 ? false : z3;
        k kVar2 = (i3 & 16) != 0 ? null : kVar;
        float fD = (i3 & 32) != 0 ? 1.0f : f2;
        int i4 = (i3 & 64) != 0 ? 1 : i2;
        LottieCancellationBehavior lottieCancellationBehavior = LottieCancellationBehavior.Immediately;
        boolean z7 = (i3 & 256) == 0;
        if (i4 <= 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i4, "Iterations must be a positive number (", ")."));
            return null;
        }
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            kotlinx.io.a.q(a1.j("Speed must be a finite number. It is ", fD, CLConstants.DOT_SALT_DELIMETER));
            return null;
        }
        f fVarB = b(i0Var);
        i0Var.k0(-180606964);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = a.c(z4, i0Var);
        }
        h1 h1Var = (h1) objU;
        i0Var.s(false);
        i0Var.k0(-180606834);
        if (!z7) {
            fD /= com.airbnb.lottie.utils.k.d((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
        }
        float f3 = fD;
        i0Var.s(false);
        androidx.compose.runtime.j.j(new Object[]{jVar, Boolean.valueOf(z4), kVar2, Float.valueOf(f3), Integer.valueOf(i4)}, new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3(z4, z5, fVarB, jVar, i4, z6, f3, kVar2, lottieCancellationBehavior, h1Var, null), i0Var);
        i0Var.s(false);
        return fVarB;
    }

    public static final f b(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(2024497114);
        i0Var.k0(-610207850);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new f();
            i0Var.t0(objU);
        }
        f fVar = (f) objU;
        i0Var.s(false);
        i0Var.s(false);
        return fVar;
    }

    public static final t c(u[] uVarArr, androidx.compose.runtime.m mVar) {
        uVarArr.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(-395574495);
        int iHashCode = Arrays.hashCode(uVarArr);
        i0Var.k0(34468001);
        boolean zE = i0Var.e(iHashCode);
        Object objU = i0Var.U();
        if (zE || objU == androidx.compose.runtime.l.f6605a) {
            objU = new t(x.S(uVarArr));
            i0Var.t0(objU);
        }
        t tVar = (t) objU;
        i0Var.s(false);
        i0Var.s(false);
        return tVar;
    }

    public static final u d(Object obj, Object obj2, String[] strArr, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(-1788530187);
        i0Var.k0(1613443961);
        boolean zG = i0Var.g(strArr);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            objU = new com.airbnb.lottie.model.e((String[]) Arrays.copyOf(strArr, strArr.length));
            i0Var.t0(objU);
        }
        com.airbnb.lottie.model.e eVar = (com.airbnb.lottie.model.e) objU;
        i0Var.s(false);
        i0Var.k0(1613444012);
        boolean zG2 = ((((i2 & 112) ^ 48) > 32 && i0Var.g(obj2)) || (i2 & 48) == 32) | i0Var.g(eVar);
        Object objU2 = i0Var.U();
        if (zG2 || objU2 == w0Var) {
            objU2 = new u(obj, eVar, obj2);
            i0Var.t0(objU2);
        }
        u uVar = (u) objU2;
        i0Var.s(false);
        i0Var.s(false);
        return uVar;
    }

    public static final u e(String str, String[] strArr, Function1 function1, androidx.compose.runtime.m mVar) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(1331897370);
        int iHashCode = Arrays.hashCode(strArr);
        i0Var.k0(1613445061);
        boolean zE = i0Var.e(iHashCode);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zE || objU == w0Var) {
            objU = new com.airbnb.lottie.model.e((String[]) Arrays.copyOf(strArr, strArr.length));
            i0Var.t0(objU);
        }
        com.airbnb.lottie.model.e eVar = (com.airbnb.lottie.model.e) objU;
        i0Var.s(false);
        final h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var);
        i0Var.k0(1613445186);
        boolean zG = i0Var.g(eVar);
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new u((Object) str, eVar, (Function1) new Function1<com.airbnb.lottie.value.b, Object>() { // from class: com.airbnb.lottie.compose.LottieDynamicPropertiesKt$rememberLottieDynamicProperty$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    com.airbnb.lottie.value.b bVar = (com.airbnb.lottie.value.b) obj;
                    bVar.getClass();
                    return ((Function1) h1VarW.getValue()).invoke(bVar);
                }
            });
            i0Var.t0(objU2);
        }
        u uVar = (u) objU2;
        i0Var.s(false);
        i0Var.s(false);
        return uVar;
    }
}
