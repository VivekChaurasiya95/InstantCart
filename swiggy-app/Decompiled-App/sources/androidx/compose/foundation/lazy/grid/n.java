package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.c0;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.foundation.lazy.layout.w1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.g0;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static final long a(int i2) {
        if (!(i2 > 0)) {
            androidx.compose.foundation.internal.a.a("The span value should be higher than 0");
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x026e  */
    public static final void b(androidx.compose.ui.q qVar, y yVar, c cVar, a2 a2Var, c0 c0Var, boolean z, androidx.compose.foundation.e eVar, androidx.compose.foundation.layout.j jVar, androidx.compose.foundation.layout.g gVar, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        int i5;
        y yVar2;
        i0 i0Var;
        boolean z2;
        Object mVar2;
        y yVar3;
        boolean z3;
        boolean z4;
        kotlin.reflect.h hVar;
        androidx.compose.ui.q qVarL;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(708740370);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? i0Var2.g(cVar) : i0Var2.i(cVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.g(a2Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.h(false) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= i0Var2.h(true) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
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
            i4 |= i0Var2.g(jVar) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.g(gVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function1) ? 32 : 16;
        }
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            int i6 = i4 >> 3;
            int i7 = i6 & 14;
            int i8 = i7 | (i5 & 112);
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            int i9 = i4;
            boolean z5 = (((i8 & 14) ^ 6) > 4 && i0Var2.g(yVar)) || (i8 & 6) == 4;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z5 || objU == w0Var) {
                w0 w0Var2 = w0.f6821d;
                objU = new LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var2, new androidx.activity.compose.g(3, androidx.compose.runtime.t.g(w0Var2, new androidx.compose.foundation.lazy.o(1, h1VarW)), yVar)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                i0Var2.t0(objU);
            }
            kotlin.reflect.h hVar2 = (kotlin.reflect.h) objU;
            int i10 = i7 | ((i9 >> 9) & 112);
            boolean z6 = ((((i10 & 112) ^ 48) > 32 && i0Var2.h(false)) || (i10 & 48) == 32) | ((((i10 & 14) ^ 6) > 4 && i0Var2.g(yVar)) || (i10 & 6) == 4);
            Object objU2 = i0Var2.U();
            if (z6 || objU2 == w0Var) {
                objU2 = new a0(yVar);
                i0Var2.t0(objU2);
            }
            a0 a0Var = (a0) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU3);
            }
            d0 d0Var = (d0) objU3;
            g0 g0Var = (g0) i0Var2.k(i1.f8065g);
            androidx.compose.foundation.lazy.layout.h hVar3 = !((Boolean) i0Var2.k(i1.w)).booleanValue() ? w1.f4085a : null;
            int i11 = (i9 & 524272) | ((i5 << 18) & 3670016) | ((i9 >> 6) & 29360128);
            boolean z7 = ((((i11 & 896) ^ 384) > 256 && i0Var2.g(cVar)) || (i11 & 384) == 256) | ((((i11 & 112) ^ 48) > 32 && i0Var2.g(yVar)) || (i11 & 48) == 32) | ((((i11 & 7168) ^ 3072) > 2048 && i0Var2.g(a2Var)) || (i11 & 3072) == 2048);
            if (((57344 & i11) ^ 24576) > 16384 && i0Var2.h(false)) {
                z2 = true;
            } else if ((i11 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zG = z7 | z2 | ((((458752 & i11) ^ 196608) > 131072 && i0Var2.h(true)) || (i11 & 196608) == 131072) | ((((i11 & 3670016) ^ 1572864) > 1048576 && i0Var2.g(gVar)) || (i11 & 1572864) == 1048576) | ((((i11 & 29360128) ^ 12582912) > 8388608 && i0Var2.g(jVar)) || (i11 & 12582912) == 8388608) | i0Var2.g(g0Var);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                yVar3 = yVar;
                z3 = false;
                z4 = true;
                mVar2 = new m(yVar3, a2Var, hVar2, cVar, jVar, gVar, d0Var, g0Var, hVar3);
                hVar = hVar2;
                i0Var2.t0(mVar2);
            } else {
                mVar2 = objU4;
                hVar = hVar2;
                z3 = false;
                z4 = true;
                yVar3 = yVar;
            }
            s0 s0Var = (s0) mVar2;
            Orientation orientation = Orientation.Vertical;
            if (z) {
                i0Var2.j0(27281635);
                if (((i7 ^ 6) <= 4 || !i0Var2.g(yVar3)) && (i6 & 6) != 4) {
                    z4 = z3;
                }
                Object objU5 = i0Var2.U();
                if (z4 || objU5 == w0Var) {
                    objU5 = new d(yVar3);
                    i0Var2.t0(objU5);
                }
                qVarL = androidx.compose.foundation.lazy.layout.r.l((d) objU5, yVar3.n, orientation);
                i0Var2.s(z3);
            } else {
                i0Var2.j0(27577840);
                i0Var2.s(z3);
                qVarL = androidx.compose.ui.n.b;
            }
            yVar2 = yVar3;
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.layout.r.a(hVar, androidx.compose.foundation.t.f(l0.f(qVar.then(yVar3.f3889k).then(yVar3.f3890l), hVar, a0Var, orientation, z).then(qVarL).then(yVar3.f3891m.f4020k), yVar3, orientation, eVar, z, c0Var, yVar3.f3884f, null), yVar2.o, s0Var, i0Var, 0);
        } else {
            yVar2 = yVar;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(qVar, yVar2, cVar, a2Var, c0Var, z, eVar, jVar, gVar, function1, i2, i3);
        }
    }
}
