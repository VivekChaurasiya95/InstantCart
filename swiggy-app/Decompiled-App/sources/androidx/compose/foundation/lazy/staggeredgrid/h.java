package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.g0;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    /* JADX WARN: Code duplicated, block: B:145:0x021c  */
    public static final void a(w wVar, final Orientation orientation, final v vVar, final androidx.compose.ui.q qVar, final c2 c2Var, final c0 c0Var, final boolean z, final androidx.compose.foundation.e eVar, final float f2, final float f3, final Function1 function1, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        w wVar2;
        i0 i0Var;
        boolean z2;
        Object pVar;
        int i6;
        w wVar3;
        Orientation orientation2;
        androidx.compose.ui.q qVarL;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1904835166);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(wVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.e(orientation.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? i0Var2.g(vVar) : i0Var2.i(vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.g(c2Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= i0Var2.h(false) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.g(c0Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.h(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var2.g(eVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.d(f2) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.d(f3) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function1) ? 32 : 16;
        }
        if (i0Var2.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            int i8 = i7 & 14;
            int i9 = i8 | (i5 & 112);
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            int i10 = i5;
            boolean z3 = (((i9 & 14) ^ 6) > 4 && i0Var2.g(wVar)) || (i9 & 6) == 4;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z3 || objU == w0Var) {
                w0 w0Var2 = w0.f6821d;
                objU = new LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var2, new androidx.activity.compose.g(5, androidx.compose.runtime.t.g(w0Var2, new androidx.compose.foundation.lazy.o(2, h1VarW)), wVar)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                i0Var2.t0(objU);
            }
            kotlin.reflect.h hVar = (kotlin.reflect.h) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU2);
            }
            d0 d0Var = (d0) objU2;
            g0 g0Var = (g0) i0Var2.k(i1.f8065g);
            int i11 = i7 >> 6;
            int i12 = i7 >> 12;
            int i13 = (i11 & 7168) | i8 | (i11 & 896) | ((i7 << 9) & 57344) | (i12 & 458752) | ((i10 << 18) & 3670016) | ((i7 << 18) & 234881024);
            boolean zG = ((((i13 & 896) ^ 384) > 256 && i0Var2.g(c2Var)) || (i13 & 384) == 256) | ((((i13 & 14) ^ 6) > 4 && i0Var2.g(wVar)) || (i13 & 6) == 4) | i0Var2.g(hVar);
            if (((i13 & 7168) ^ 3072) > 2048 && i0Var2.h(false)) {
                z2 = true;
            } else if ((i13 & 3072) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zG2 = zG | z2 | ((((i13 & 57344) ^ 24576) > 16384 && i0Var2.e(orientation.ordinal())) || (i13 & 24576) == 16384) | ((((i13 & 458752) ^ 196608) > 131072 && i0Var2.d(f2)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && i0Var2.d(f3)) || (i13 & 1572864) == 1048576) | ((((i13 & 234881024) ^ 100663296) > 67108864 && i0Var2.g(vVar)) || (i13 & 100663296) == 67108864) | i0Var2.g(g0Var);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                i6 = 32;
                wVar3 = wVar;
                orientation2 = orientation;
                pVar = new p(wVar3, orientation2, vVar, hVar, c2Var, f2, d0Var, g0Var);
                i0Var2.t0(pVar);
            } else {
                wVar3 = wVar;
                pVar = objU3;
                i6 = 32;
                orientation2 = orientation;
            }
            s0 s0Var = (s0) pVar;
            int i14 = i8 | (i12 & 112);
            boolean z4 = ((((i14 & 112) ^ 48) > i6 && i0Var2.h(false)) || (i14 & 48) == i6) | ((((i14 & 14) ^ 6) > 4 && i0Var2.g(wVar3)) || (i14 & 6) == 4);
            Object objU4 = i0Var2.U();
            if (z4 || objU4 == w0Var) {
                objU4 = new u(wVar3);
                i0Var2.t0(objU4);
            }
            u uVar = (u) objU4;
            if (z) {
                i0Var2.j0(-1834596342);
                boolean z5 = ((i8 ^ 6) > 4 && i0Var2.g(wVar3)) || (i7 & 6) == 4;
                Object objU5 = i0Var2.U();
                if (z5 || objU5 == w0Var) {
                    objU5 = new a(wVar3);
                    i0Var2.t0(objU5);
                }
                qVarL = androidx.compose.foundation.lazy.layout.r.l((a) objU5, wVar3.f4253k, orientation2);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1834291488);
                i0Var2.s(false);
                qVarL = androidx.compose.ui.n.b;
            }
            androidx.compose.ui.q qVarF = androidx.compose.foundation.t.f(l0.f(qVar.then(wVar3.f4251i).then(wVar3.f4252j), hVar, uVar, orientation2, z).then(qVarL).then(wVar3.t.f4020k), wVar3, orientation2, eVar, z, c0Var, wVar3.r, null);
            wVar2 = wVar3;
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.layout.r.a(hVar, qVarF, wVar2.f4255m, s0Var, i0Var, 0);
        } else {
            wVar2 = wVar;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final w wVar4 = wVar2;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    h.a(wVar4, orientation, vVar, qVar, c2Var, c0Var, z, eVar, f2, f3, function1, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }
}
