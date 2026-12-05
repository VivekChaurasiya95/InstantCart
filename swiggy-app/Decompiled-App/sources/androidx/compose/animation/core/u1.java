package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.activity.m0 f2685a = new androidx.activity.m0(4);

    public static final void a(q1 q1Var, n1 n1Var, Object obj, Object obj2, b0 b0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(867041821);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(q1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(n1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var.g(obj) : i0Var.i(obj) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var.g(obj2) : i0Var.i(obj2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? i0Var.g(b0Var) : i0Var.i(b0Var) ? 16384 : 8192;
        }
        if (!i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.c0();
        } else if (q1Var.g()) {
            n1Var.g(obj, obj2, b0Var);
        } else {
            n1Var.h(obj2, b0Var);
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(q1Var, n1Var, obj, obj2, b0Var, i2, 0);
        }
    }

    public static final h0 b(i0 i0Var, float f2, float f3, f0 f0Var, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 8) != 0) {
            str = "FloatAnimation";
        }
        return c(i0Var, Float.valueOf(f2), Float.valueOf(f3), c.f2488i, f0Var, str, mVar, (i2 & 1022) | MessageValidator.MAX_MESSAGE_LEN | ((i2 << 3) & 458752), 0);
    }

    public static final h0 c(i0 i0Var, Object obj, Object obj2, x1 x1Var, f0 f0Var, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        i0 i0Var2;
        Object obj3;
        Object obj4;
        f0 f0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var3.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            i0Var2 = i0Var;
            obj3 = obj;
            obj4 = obj2;
            f0Var2 = f0Var;
            h0 h0Var = new h0(i0Var2, obj3, obj4, x1Var, f0Var2);
            i0Var3.t0(h0Var);
            objU = h0Var;
        } else {
            i0Var2 = i0Var;
            obj3 = obj;
            obj4 = obj2;
            f0Var2 = f0Var;
        }
        h0 h0Var2 = (h0) objU;
        boolean z = true;
        boolean z2 = ((((i2 & 112) ^ 48) > 32 && i0Var3.i(obj3)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && i0Var3.i(obj4)) || (i2 & 384) == 256);
        if ((((57344 & i2) ^ 24576) <= 16384 || !i0Var3.i(f0Var2)) && (i2 & 24576) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objU2 = i0Var3.U();
        if (z3 || objU2 == w0Var) {
            objU2 = new j0(obj3, h0Var2, obj4, f0Var2);
            i0Var3.t0(objU2);
        }
        androidx.compose.runtime.j.k((Function0) objU2, i0Var3);
        boolean zI = i0Var3.i(i0Var2);
        Object objU3 = i0Var3.U();
        if (zI || objU3 == w0Var) {
            objU3 = new h1(2, i0Var2, h0Var2);
            i0Var3.t0(objU3);
        }
        androidx.compose.runtime.j.e(h0Var2, (Function1) objU3, i0Var3);
        return h0Var2;
    }

    public static long d(int i2) {
        return i2 * (-1);
    }

    public static final q1 e(q1 q1Var, Object obj, Object obj2, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3 = (i2 & 14) ^ 6;
        boolean z = true;
        boolean z2 = false;
        int i4 = 4;
        boolean z3 = (i3 > 4 && ((androidx.compose.runtime.i0) mVar).g(q1Var)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (z3 || objU == w0Var) {
            objU = new q1(new n0(obj), q1Var, defpackage.w.p(new StringBuilder(), q1Var.f2631c, " > ", str));
            i0Var.t0(objU);
        }
        q1 q1Var2 = (q1) objU;
        if ((i3 <= 4 || !i0Var.g(q1Var)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zG = i0Var.g(q1Var2) | z;
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new h1(q1Var, q1Var2, z2, i4);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(q1Var2, (Function1) objU2, i0Var);
        if (q1Var.g()) {
            q1Var2.k(obj, obj2);
            return q1Var2;
        }
        q1Var2.p(obj2);
        ((w2) q1Var2.f2639k).setValue(Boolean.FALSE);
        return q1Var2;
    }

    public static final k1 f(q1 q1Var, x1 x1Var, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        j1 j1Var;
        if ((i3 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zG = ((androidx.compose.runtime.i0) mVar).g(q1Var);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            objU = new k1(q1Var, x1Var, str);
            i0Var.t0(objU);
        }
        k1 k1Var = (k1) objU;
        boolean zG2 = i0Var.g(q1Var) | i0Var.i(k1Var);
        Object objU2 = i0Var.U();
        if (zG2 || objU2 == w0Var) {
            objU2 = new h1(q1Var, k1Var, false, 5);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(k1Var, (Function1) objU2, i0Var);
        if (q1Var.g() && (j1Var = (j1) ((w2) k1Var.b).getValue()) != null) {
            q1 q1Var2 = k1Var.f2588c;
            j1Var.f2580a.g(j1Var.f2581c.invoke(q1Var2.f().b()), j1Var.f2581c.invoke(q1Var2.f().a()), (b0) j1Var.b.invoke(q1Var2.f()));
        }
        return k1Var;
    }

    public static final n1 g(q1 q1Var, Object obj, Object obj2, b0 b0Var, x1 x1Var, androidx.compose.runtime.m mVar, int i2) {
        Object obj3;
        Object obj4;
        int i3 = i2 & 14;
        int i4 = i3 ^ 6;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = (i4 > 4 && ((androidx.compose.runtime.i0) mVar).g(q1Var)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (z3 || objU == w0Var) {
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                obj3 = obj2;
                o oVar = (o) x1Var.f2695a.invoke(obj3);
                oVar.d();
                obj4 = obj;
                n1 n1Var = new n1(q1Var, obj4, oVar, x1Var);
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                i0Var.t0(n1Var);
                objU = n1Var;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        } else {
            obj4 = obj;
            obj3 = obj2;
        }
        n1 n1Var2 = (n1) objU;
        int i5 = (i2 >> 3) & 8;
        int i6 = i2 << 3;
        a(q1Var, n1Var2, obj4, obj3, b0Var, i0Var, i3 | (i5 << 6) | (i6 & 896) | (i5 << 9) | (i6 & 7168) | (57344 & i6));
        if ((i4 <= 4 || !i0Var.g(q1Var)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean zG = i0Var.g(n1Var2) | z;
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new h1(q1Var, n1Var2, z2, 3);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(n1Var2, (Function1) objU2, i0Var);
        return n1Var2;
    }

    public static final i0 h(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new i0();
            i0Var.t0(objU);
        }
        i0 i0Var2 = (i0) objU;
        i0Var2.a(i0Var, 0);
        return i0Var2;
    }

    public static final q1 i(v1 v1Var, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        int i4 = 6;
        int i5 = (i2 & 14) ^ 6;
        int i6 = 1;
        boolean z = false;
        boolean z2 = (i5 > 4 && ((androidx.compose.runtime.i0) mVar).g(v1Var)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        Object obj = androidx.compose.runtime.l.f6605a;
        if (z2 || objU == obj) {
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                Object q1Var = new q1(v1Var, null, str);
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                i0Var.t0(q1Var);
                objU = q1Var;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        }
        q1 q1Var2 = (q1) objU;
        if (v1Var instanceof u0) {
            i0Var.j0(-1357590553);
            Object objU2 = i0Var.U();
            if (objU2 == obj) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU2);
            }
            Object obj2 = (kotlinx.coroutines.d0) objU2;
            boolean zI = i0Var.i(obj2) | ((i5 > 4 && i0Var.g(v1Var)) || (i2 & 6) == 4);
            Object objU3 = i0Var.U();
            if (zI || objU3 == obj) {
                objU3 = new h1(v1Var, obj2, z, i4);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(obj2, (Function1) objU3, i0Var);
            u0 u0Var = (u0) v1Var;
            Object value = ((w2) u0Var.f2675d).getValue();
            Object value2 = ((w2) u0Var.f2674c).getValue();
            boolean z3 = (i5 > 4 && i0Var.g(v1Var)) || (i2 & 6) == 4;
            Object objU4 = i0Var.U();
            if (z3 || objU4 == obj) {
                objU4 = new TransitionKt$rememberTransition$2$1(v1Var, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.i(value, value2, (Function2) objU4, i0Var);
            i0Var.s(false);
        } else {
            i0Var.j0(-1356604288);
            q1Var2.a(v1Var.j(), i0Var, 0);
            i0Var.s(false);
        }
        boolean zG = i0Var.g(q1Var2);
        Object objU5 = i0Var.U();
        if (zG || objU5 == obj) {
            objU5 = new s1(q1Var2, i6);
            i0Var.t0(objU5);
        }
        androidx.compose.runtime.j.e(q1Var2, (Function1) objU5, i0Var);
        return q1Var2;
    }

    public static final q1 j(Object obj, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new q1(new n0(obj), null, str);
            i0Var.t0(objU);
        }
        q1 q1Var = (q1) objU;
        q1Var.a(obj, i0Var, (i2 & 8) | 48 | (i2 & 14));
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new s1(q1Var, 0);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(q1Var, (Function1) objU2, i0Var);
        return q1Var;
    }
}
