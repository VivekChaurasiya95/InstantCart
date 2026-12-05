package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    public static final void a(final androidx.compose.animation.core.q1 q1Var, final Function1 function1, final androidx.compose.ui.q qVar, final f0 f0Var, final g0 g0Var, final Function2 function2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1912839215);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(q1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(f0Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(g0Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i2) == 0) {
            i4 |= i0Var2.i(fVar) ? 8388608 : 4194304;
        }
        int i5 = i4;
        if (i0Var2.Z(i5 & 1, (i5 & 4793491) != 4793490)) {
            androidx.compose.runtime.h1 h1Var = q1Var.f2632d;
            androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
            if (((Boolean) function1.invoke(((w2) h1Var).getValue())).booleanValue() || ((Boolean) function1.invoke(v1Var.h())).booleanValue() || q1Var.g() || q1Var.d()) {
                i0Var2.j0(-232386135);
                int i6 = i5 & 14;
                int i7 = i6 | 48;
                int i8 = i7 & 14;
                boolean z2 = ((i8 ^ 6) > 4 && i0Var2.g(q1Var)) || (i7 & 6) == 4;
                Object objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z2 || objU == w0Var) {
                    objU = v1Var.h();
                    i0Var2.t0(objU);
                }
                if (q1Var.g()) {
                    objU = v1Var.h();
                }
                i0Var2.j0(1844425648);
                EnterExitState enterExitStateL = l(q1Var, function1, objU, i0Var2);
                i0Var2.s(false);
                Object value = ((w2) q1Var.f2632d).getValue();
                i0Var2.j0(1844425648);
                EnterExitState enterExitStateL2 = l(q1Var, function1, value, i0Var2);
                i0Var2.s(false);
                androidx.compose.animation.core.q1 q1VarE = androidx.compose.animation.core.u1.e(q1Var, enterExitStateL, enterExitStateL2, "EnterExitTransition", i0Var2, i8 | 3072);
                f0 f0VarU = c0.u(q1VarE, f0Var, i0Var2, (i5 >> 6) & 112);
                androidx.compose.runtime.h1 h1Var2 = q1VarE.f2632d;
                androidx.compose.animation.core.v1 v1Var2 = q1VarE.f2630a;
                g0 g0VarV = c0.v(q1VarE, g0Var, i0Var2, (i5 >> 9) & 112);
                androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var2);
                Object objInvoke = function2.invoke(v1Var2.h(), ((w2) h1Var2).getValue());
                boolean zG = i0Var2.g(q1VarE) | i0Var2.g(h1VarW);
                Object objU2 = i0Var2.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1(q1VarE, h1VarW, null);
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.h1 h1VarQ = androidx.compose.runtime.t.q(i0Var2, objInvoke, (Function2) objU2);
                Object objH = v1Var2.h();
                EnterExitState enterExitState = EnterExitState.PostExit;
                if (objH == enterExitState && ((w2) h1Var2).getValue() == enterExitState && ((Boolean) h1VarQ.getValue()).booleanValue()) {
                    i0Var2.j0(-229368781);
                    z = false;
                    i0Var2.s(false);
                    i0Var = i0Var2;
                } else {
                    i0Var2.j0(-230699766);
                    boolean z3 = i6 == 4;
                    Object objU3 = i0Var2.U();
                    if (z3 || objU3 == w0Var) {
                        objU3 = new q(q1VarE);
                        i0Var2.t0(objU3);
                    }
                    q qVar2 = (q) objU3;
                    androidx.compose.ui.q qVarA = c0.a(q1VarE, f0VarU, g0VarV, null, "Built-in", i0Var2, 199680, 8);
                    i0Var = i0Var2;
                    i0Var.j0(-7404393);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarThen = qVar.then(qVarA.then(androidx.compose.ui.n.b));
                    Object objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        objU4 = new m(qVar2);
                        i0Var.t0(objU4);
                    }
                    m mVar2 = (m) objU4;
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, mVar2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.n(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(qVar2, i0Var, Integer.valueOf((i5 >> 18) & 112));
                    i0Var.s(true);
                    z = false;
                    i0Var.s(false);
                }
                i0Var.s(z);
            } else {
                i0Var2.j0(-229362829);
                i0Var2.s(false);
                i0Var = i0Var2;
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.a(q1Var, function1, qVar, f0Var, g0Var, function2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void b(final androidx.compose.animation.core.n0 n0Var, androidx.compose.ui.q qVar, final f0 f0Var, final g0 g0Var, String str, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        boolean z;
        final String str2;
        final androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        Object objU;
        int i6;
        int i7;
        int i8;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(657024243);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(n0Var) : i0Var.i(n0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var.g(f0Var)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i4 |= i8;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.g(g0Var)) {
                    i7 = Barcode.FORMAT_PDF417;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i5 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i6;
            }
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i9 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                androidx.compose.animation.core.q1 q1VarI = androidx.compose.animation.core.u1.i(n0Var, "AnimatedVisibility", i0Var, (i5 & 14) | ((i5 >> 9) & 112), 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$7$1.b;
                    i0Var.t0(objU);
                }
                Function1 function1 = (Function1) objU;
                int i10 = i5 << 3;
                g(q1VarI, function1, qVar4, f0Var, g0Var, fVar, i0Var, (i10 & 57344) | (i10 & 896) | 48 | (i10 & 7168) | (i5 & 458752));
                str2 = "AnimatedVisibility";
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                str2 = str;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.b(n0Var, qVar3, f0Var, g0Var, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i2 & 384) == 0) {
            if (i0Var.g(f0Var)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i4 |= i8;
        }
        if ((i2 & 3072) == 0) {
            if (i0Var.g(g0Var)) {
                i7 = Barcode.FORMAT_PDF417;
            } else {
                i7 = 1024;
            }
            i4 |= i7;
        }
        i5 = i4 | 24576;
        if ((196608 & i2) == 0) {
            if (i0Var.i(fVar)) {
                i6 = 131072;
            } else {
                i6 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i6;
        }
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i9 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            androidx.compose.animation.core.q1 q1VarI2 = androidx.compose.animation.core.u1.i(n0Var, "AnimatedVisibility", i0Var, (i5 & 14) | ((i5 >> 9) & 112), 0);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = AnimatedVisibilityKt$AnimatedVisibility$7$1.b;
                i0Var.t0(objU);
            }
            Function1 function2 = (Function1) objU;
            int i11 = i5 << 3;
            g(q1VarI2, function2, qVar4, f0Var, g0Var, fVar, i0Var, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168) | (i5 & 458752));
            str2 = "AnimatedVisibility";
            qVar3 = qVar4;
        } else {
            i0Var.c0();
            str2 = str;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.b(n0Var, qVar3, f0Var, g0Var, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.animation.core.q1 q1Var, Function1 function1, androidx.compose.ui.q qVar, f0 f0Var, g0 g0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.runtime.internal.f fVar2;
        final g0 g0Var2;
        final f0 f0Var2;
        final androidx.compose.ui.q qVar2;
        final Function1 function2;
        final androidx.compose.animation.core.q1 q1Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1699747442);
        int i3 = (i0Var.g(q1Var) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            g(q1Var, function1, qVar, f0Var, g0Var, fVar, i0Var, i3 & 524286);
            q1Var2 = q1Var;
            function2 = function1;
            qVar2 = qVar;
            f0Var2 = f0Var;
            g0Var2 = g0Var;
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            g0Var2 = g0Var;
            f0Var2 = f0Var;
            qVar2 = qVar;
            function2 = function1;
            q1Var2 = q1Var;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(function2, qVar2, f0Var2, g0Var2, fVar2, i2) { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f2268c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f2269d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ f0 f2270e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ g0 f2271f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f2272g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(224305);
                    o.c(this.b, this.f2268c, this.f2269d, this.f2270e, this.f2271f, this.f2272g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void d(final boolean z, androidx.compose.ui.q qVar, f0 f0Var, g0 g0Var, String str, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        f0 f0Var2;
        int i6;
        int i7;
        g0 g0Var2;
        int i8;
        int i9;
        boolean z2;
        final androidx.compose.ui.q qVar3;
        final f0 f0Var3;
        final g0 g0Var3;
        final String str2;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        f0 f0VarA;
        g0 g0VarA;
        Object objU;
        int i10;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1448730565);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    f0Var2 = f0Var;
                    if (i0Var.g(f0Var2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        g0Var2 = g0Var;
                        if (i0Var.g(g0Var2)) {
                            i8 = Barcode.FORMAT_PDF417;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i4 | 24576;
                    if ((196608 & i2) == 0) {
                        if (i0Var.i(fVar)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i9 |= i10;
                    }
                    if ((74899 & i9) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i9 & 1, z2)) {
                        if (i11 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            f0 f0VarE = c0.e(null, 3);
                            androidx.compose.ui.geometry.c cVar = k2.f2589a;
                            f0VarA = f0VarE.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                        } else {
                            f0VarA = f0Var2;
                        }
                        if (i7 != 0) {
                            g0VarA = c0.m().a(c0.f(null, 3));
                        } else {
                            g0VarA = g0Var2;
                        }
                        str2 = "AnimatedVisibility";
                        androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                        objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                            i0Var.t0(objU);
                        }
                        Function1 function1 = (Function1) objU;
                        int i12 = i9 << 3;
                        f0 f0Var4 = f0VarA;
                        g(q1VarJ, function1, qVar4, f0Var4, g0VarA, fVar, i0Var, (i12 & 57344) | (i12 & 896) | 48 | (i12 & 7168) | (i9 & 458752));
                        qVar3 = qVar4;
                        f0Var3 = f0Var4;
                        g0Var3 = g0VarA;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        f0Var3 = f0Var2;
                        g0Var3 = g0Var2;
                        str2 = str;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 3072;
                g0Var2 = g0Var;
                i9 = i4 | 24576;
                if ((196608 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i10;
                }
                if ((74899 & i9) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i9 & 1, z2)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        f0 f0VarE2 = c0.e(null, 3);
                        androidx.compose.ui.geometry.c cVar2 = k2.f2589a;
                        f0VarA = f0VarE2.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                    } else {
                        f0VarA = f0Var2;
                    }
                    if (i7 != 0) {
                        g0VarA = c0.m().a(c0.f(null, 3));
                    } else {
                        g0VarA = g0Var2;
                    }
                    str2 = "AnimatedVisibility";
                    androidx.compose.animation.core.q1 q1VarJ2 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function2 = (Function1) objU;
                    int i13 = i9 << 3;
                    f0 f0Var5 = f0VarA;
                    g(q1VarJ2, function2, qVar4, f0Var5, g0VarA, fVar, i0Var, (i13 & 57344) | (i13 & 896) | 48 | (i13 & 7168) | (i9 & 458752));
                    qVar3 = qVar4;
                    f0Var3 = f0Var5;
                    g0Var3 = g0VarA;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    f0Var3 = f0Var2;
                    g0Var3 = g0Var2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 384;
            f0Var2 = f0Var;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    g0Var2 = g0Var;
                    if (i0Var.g(g0Var2)) {
                        i8 = Barcode.FORMAT_PDF417;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i4 | 24576;
                if ((196608 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i10;
                }
                if ((74899 & i9) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i9 & 1, z2)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        f0 f0VarE3 = c0.e(null, 3);
                        androidx.compose.ui.geometry.c cVar3 = k2.f2589a;
                        f0VarA = f0VarE3.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                    } else {
                        f0VarA = f0Var2;
                    }
                    if (i7 != 0) {
                        g0VarA = c0.m().a(c0.f(null, 3));
                    } else {
                        g0VarA = g0Var2;
                    }
                    str2 = "AnimatedVisibility";
                    androidx.compose.animation.core.q1 q1VarJ3 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function3 = (Function1) objU;
                    int i14 = i9 << 3;
                    f0 f0Var6 = f0VarA;
                    g(q1VarJ3, function3, qVar4, f0Var6, g0VarA, fVar, i0Var, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i9 & 458752));
                    qVar3 = qVar4;
                    f0Var3 = f0Var6;
                    g0Var3 = g0VarA;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    f0Var3 = f0Var2;
                    g0Var3 = g0Var2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            g0Var2 = g0Var;
            i9 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i9 |= i10;
            }
            if ((74899 & i9) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i9 & 1, z2)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    f0 f0VarE4 = c0.e(null, 3);
                    androidx.compose.ui.geometry.c cVar4 = k2.f2589a;
                    f0VarA = f0VarE4.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                } else {
                    f0VarA = f0Var2;
                }
                if (i7 != 0) {
                    g0VarA = c0.m().a(c0.f(null, 3));
                } else {
                    g0VarA = g0Var2;
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ4 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                    i0Var.t0(objU);
                }
                Function1 function4 = (Function1) objU;
                int i15 = i9 << 3;
                f0 f0Var7 = f0VarA;
                g(q1VarJ4, function4, qVar4, f0Var7, g0VarA, fVar, i0Var, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | (i9 & 458752));
                qVar3 = qVar4;
                f0Var3 = f0Var7;
                g0Var3 = g0VarA;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                f0Var3 = f0Var2;
                g0Var3 = g0Var2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                f0Var2 = f0Var;
                if (i0Var.g(f0Var2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    g0Var2 = g0Var;
                    if (i0Var.g(g0Var2)) {
                        i8 = Barcode.FORMAT_PDF417;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i4 | 24576;
                if ((196608 & i2) == 0) {
                    if (i0Var.i(fVar)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i9 |= i10;
                }
                if ((74899 & i9) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i9 & 1, z2)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        f0 f0VarE5 = c0.e(null, 3);
                        androidx.compose.ui.geometry.c cVar5 = k2.f2589a;
                        f0VarA = f0VarE5.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                    } else {
                        f0VarA = f0Var2;
                    }
                    if (i7 != 0) {
                        g0VarA = c0.m().a(c0.f(null, 3));
                    } else {
                        g0VarA = g0Var2;
                    }
                    str2 = "AnimatedVisibility";
                    androidx.compose.animation.core.q1 q1VarJ5 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                        i0Var.t0(objU);
                    }
                    Function1 function5 = (Function1) objU;
                    int i16 = i9 << 3;
                    f0 f0Var8 = f0VarA;
                    g(q1VarJ5, function5, qVar4, f0Var8, g0VarA, fVar, i0Var, (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i9 & 458752));
                    qVar3 = qVar4;
                    f0Var3 = f0Var8;
                    g0Var3 = g0VarA;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    f0Var3 = f0Var2;
                    g0Var3 = g0Var2;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            g0Var2 = g0Var;
            i9 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i9 |= i10;
            }
            if ((74899 & i9) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i9 & 1, z2)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    f0 f0VarE6 = c0.e(null, 3);
                    androidx.compose.ui.geometry.c cVar6 = k2.f2589a;
                    f0VarA = f0VarE6.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                } else {
                    f0VarA = f0Var2;
                }
                if (i7 != 0) {
                    g0VarA = c0.m().a(c0.f(null, 3));
                } else {
                    g0VarA = g0Var2;
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ6 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                    i0Var.t0(objU);
                }
                Function1 function6 = (Function1) objU;
                int i17 = i9 << 3;
                f0 f0Var9 = f0VarA;
                g(q1VarJ6, function6, qVar4, f0Var9, g0VarA, fVar, i0Var, (i17 & 57344) | (i17 & 896) | 48 | (i17 & 7168) | (i9 & 458752));
                qVar3 = qVar4;
                f0Var3 = f0Var9;
                g0Var3 = g0VarA;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                f0Var3 = f0Var2;
                g0Var3 = g0Var2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        f0Var2 = f0Var;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                g0Var2 = g0Var;
                if (i0Var.g(g0Var2)) {
                    i8 = Barcode.FORMAT_PDF417;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i4 | 24576;
            if ((196608 & i2) == 0) {
                if (i0Var.i(fVar)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i9 |= i10;
            }
            if ((74899 & i9) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i9 & 1, z2)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    f0 f0VarE7 = c0.e(null, 3);
                    androidx.compose.ui.geometry.c cVar7 = k2.f2589a;
                    f0VarA = f0VarE7.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
                } else {
                    f0VarA = f0Var2;
                }
                if (i7 != 0) {
                    g0VarA = c0.m().a(c0.f(null, 3));
                } else {
                    g0VarA = g0Var2;
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ7 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                    i0Var.t0(objU);
                }
                Function1 function7 = (Function1) objU;
                int i18 = i9 << 3;
                f0 f0Var10 = f0VarA;
                g(q1VarJ7, function7, qVar4, f0Var10, g0VarA, fVar, i0Var, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i9 & 458752));
                qVar3 = qVar4;
                f0Var3 = f0Var10;
                g0Var3 = g0VarA;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                f0Var3 = f0Var2;
                g0Var3 = g0Var2;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        g0Var2 = g0Var;
        i9 = i4 | 24576;
        if ((196608 & i2) == 0) {
            if (i0Var.i(fVar)) {
                i10 = 131072;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i9 |= i10;
        }
        if ((74899 & i9) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i9 & 1, z2)) {
            if (i11 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i5 != 0) {
                f0 f0VarE8 = c0.e(null, 3);
                androidx.compose.ui.geometry.c cVar8 = k2.f2589a;
                f0VarA = f0VarE8.a(c0.c(androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1), androidx.compose.ui.b.f6886i, EnterExitTransitionKt$expandIn$1.b));
            } else {
                f0VarA = f0Var2;
            }
            if (i7 != 0) {
                g0VarA = c0.m().a(c0.f(null, 3));
            } else {
                g0VarA = g0Var2;
            }
            str2 = "AnimatedVisibility";
            androidx.compose.animation.core.q1 q1VarJ8 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, (i9 & 14) | ((i9 >> 9) & 112), 0);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = AnimatedVisibilityKt$AnimatedVisibility$1$1.b;
                i0Var.t0(objU);
            }
            Function1 function8 = (Function1) objU;
            int i19 = i9 << 3;
            f0 f0Var11 = f0VarA;
            g(q1VarJ8, function8, qVar4, f0Var11, g0VarA, fVar, i0Var, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i9 & 458752));
            qVar3 = qVar4;
            f0Var3 = f0Var11;
            g0Var3 = g0VarA;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            f0Var3 = f0Var2;
            g0Var3 = g0Var2;
            str2 = str;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.d(z, qVar3, f0Var3, g0Var3, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void e(final boolean z, androidx.compose.ui.q qVar, final f0 f0Var, final g0 g0Var, String str, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        boolean z2;
        final String str2;
        final androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        Object objU;
        int i5;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(234057107);
        int i7 = (i0Var.h(z) ? 32 : 16) | i2;
        int i8 = i3 & 2;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i7 |= i0Var.g(qVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.g(f0Var)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i7 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (i0Var.g(g0Var)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i7 |= i5;
            }
            i4 = i7 | 196608;
            if ((599185 & i4) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i4 & 1, z2)) {
                if (i8 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i4 >> 3) & 14) | 48, 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$3$1.b;
                    i0Var.t0(objU);
                }
                g(q1VarJ, (Function1) objU, qVar4, f0Var, g0Var, fVar, i0Var, (i4 & 57344) | (i4 & 896) | 48 | (i4 & 7168) | 196608);
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                str2 = str;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.e(z, qVar3, f0Var, g0Var, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 384;
        qVar2 = qVar;
        if ((i2 & 3072) == 0) {
            if (i0Var.g(f0Var)) {
                i6 = Barcode.FORMAT_PDF417;
            } else {
                i6 = 1024;
            }
            i7 |= i6;
        }
        if ((i2 & 24576) == 0) {
            if (i0Var.g(g0Var)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i7 |= i5;
        }
        i4 = i7 | 196608;
        if ((599185 & i4) != 599184) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i4 & 1, z2)) {
            if (i8 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            str2 = "AnimatedVisibility";
            androidx.compose.animation.core.q1 q1VarJ2 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i4 >> 3) & 14) | 48, 0);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = AnimatedVisibilityKt$AnimatedVisibility$3$1.b;
                i0Var.t0(objU);
            }
            g(q1VarJ2, (Function1) objU, qVar4, f0Var, g0Var, fVar, i0Var, (i4 & 57344) | (i4 & 896) | 48 | (i4 & 7168) | 196608);
            qVar3 = qVar4;
        } else {
            i0Var.c0();
            str2 = str;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.e(z, qVar3, f0Var, g0Var, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void f(final boolean z, androidx.compose.ui.q qVar, f0 f0Var, g0 g0Var, String str, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        f0 f0Var2;
        int i5;
        g0 g0VarA;
        int i6;
        int i7;
        boolean z2;
        final androidx.compose.ui.q qVar3;
        final f0 f0Var3;
        final g0 g0Var2;
        final String str2;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        f0 f0VarA;
        Object objU;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1799879339);
        int i8 = (i0Var.h(z) ? 32 : 16) | i2;
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 = i8 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i8 | (i0Var.g(qVar2) ? 256 : 128);
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                f0Var2 = f0Var;
                i4 |= i0Var.g(f0Var2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    g0VarA = g0Var;
                    if (i0Var.g(g0VarA)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 196608;
                if ((599185 & i7) != 599184) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i7 & 1, z2)) {
                    if (i9 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i10 != 0) {
                        f0VarA = c0.e(null, 3).a(c0.d(null, 15));
                    } else {
                        f0VarA = f0Var2;
                    }
                    if (i5 != 0) {
                        g0VarA = c0.f(null, 3).a(c0.n(null, 15));
                    }
                    str2 = "AnimatedVisibility";
                    androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i7 >> 3) & 14) | 48, 0);
                    objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = AnimatedVisibilityKt$AnimatedVisibility$5$1.b;
                        i0Var.t0(objU);
                    }
                    f0 f0Var4 = f0VarA;
                    g0 g0Var3 = g0VarA;
                    g(q1VarJ, (Function1) objU, qVar4, f0Var4, g0Var3, fVar, i0Var, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | 196608);
                    qVar3 = qVar4;
                    f0Var3 = f0Var4;
                    g0Var2 = g0Var3;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    f0Var3 = f0Var2;
                    g0Var2 = g0VarA;
                    str2 = str;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            o.f(z, qVar3, f0Var3, g0Var2, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            g0VarA = g0Var;
            i7 = i4 | 196608;
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i7 & 1, z2)) {
                if (i9 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i10 != 0) {
                    f0VarA = c0.e(null, 3).a(c0.d(null, 15));
                } else {
                    f0VarA = f0Var2;
                }
                if (i5 != 0) {
                    g0VarA = c0.f(null, 3).a(c0.n(null, 15));
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ2 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i7 >> 3) & 14) | 48, 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$5$1.b;
                    i0Var.t0(objU);
                }
                f0 f0Var5 = f0VarA;
                g0 g0Var4 = g0VarA;
                g(q1VarJ2, (Function1) objU, qVar4, f0Var5, g0Var4, fVar, i0Var, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | 196608);
                qVar3 = qVar4;
                f0Var3 = f0Var5;
                g0Var2 = g0Var4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                f0Var3 = f0Var2;
                g0Var2 = g0VarA;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.f(z, qVar3, f0Var3, g0Var2, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        f0Var2 = f0Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                g0VarA = g0Var;
                if (i0Var.g(g0VarA)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i4 | 196608;
            if ((599185 & i7) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i7 & 1, z2)) {
                if (i9 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i10 != 0) {
                    f0VarA = c0.e(null, 3).a(c0.d(null, 15));
                } else {
                    f0VarA = f0Var2;
                }
                if (i5 != 0) {
                    g0VarA = c0.f(null, 3).a(c0.n(null, 15));
                }
                str2 = "AnimatedVisibility";
                androidx.compose.animation.core.q1 q1VarJ3 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i7 >> 3) & 14) | 48, 0);
                objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = AnimatedVisibilityKt$AnimatedVisibility$5$1.b;
                    i0Var.t0(objU);
                }
                f0 f0Var6 = f0VarA;
                g0 g0Var5 = g0VarA;
                g(q1VarJ3, (Function1) objU, qVar4, f0Var6, g0Var5, fVar, i0Var, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | 196608);
                qVar3 = qVar4;
                f0Var3 = f0Var6;
                g0Var2 = g0Var5;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                f0Var3 = f0Var2;
                g0Var2 = g0VarA;
                str2 = str;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        o.f(z, qVar3, f0Var3, g0Var2, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        g0VarA = g0Var;
        i7 = i4 | 196608;
        if ((599185 & i7) != 599184) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i7 & 1, z2)) {
            if (i9 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i10 != 0) {
                f0VarA = c0.e(null, 3).a(c0.d(null, 15));
            } else {
                f0VarA = f0Var2;
            }
            if (i5 != 0) {
                g0VarA = c0.f(null, 3).a(c0.n(null, 15));
            }
            str2 = "AnimatedVisibility";
            androidx.compose.animation.core.q1 q1VarJ4 = androidx.compose.animation.core.u1.j(Boolean.valueOf(z), "AnimatedVisibility", i0Var, ((i7 >> 3) & 14) | 48, 0);
            objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = AnimatedVisibilityKt$AnimatedVisibility$5$1.b;
                i0Var.t0(objU);
            }
            f0 f0Var7 = f0VarA;
            g0 g0Var6 = g0VarA;
            g(q1VarJ4, (Function1) objU, qVar4, f0Var7, g0Var6, fVar, i0Var, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | 196608);
            qVar3 = qVar4;
            f0Var3 = f0Var7;
            g0Var2 = g0Var6;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            f0Var3 = f0Var2;
            g0Var2 = g0VarA;
            str2 = str;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.f(z, qVar3, f0Var3, g0Var2, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(final androidx.compose.animation.core.q1 q1Var, final Function1 function1, final androidx.compose.ui.q qVar, final f0 f0Var, final g0 g0Var, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        f0 f0Var2;
        g0 g0Var2;
        androidx.compose.runtime.internal.f fVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1706321816);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(q1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f0Var2 = f0Var;
            i3 |= i0Var.g(f0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            f0Var2 = f0Var;
        }
        if ((i2 & 24576) == 0) {
            g0Var2 = g0Var;
            i3 |= i0Var.g(g0Var2) ? 16384 : 8192;
        } else {
            g0Var2 = g0Var;
        }
        if ((i2 & 196608) == 0) {
            fVar2 = fVar;
            i3 |= i0Var.i(fVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            fVar2 = fVar;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        long j2;
                        androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj;
                        final androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) obj2).R(((androidx.compose.ui.unit.b) obj3).f8722a);
                        if (b1Var.M()) {
                            if (((Boolean) function1.invoke(((w2) q1Var.f2632d).getValue())).booleanValue()) {
                                j2 = (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L);
                            } else {
                                j2 = 0;
                            }
                        } else {
                            j2 = (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L);
                        }
                        return b1Var.c0((int) (j2 >> 32), (int) (4294967295L & j2), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                ((androidx.compose.ui.layout.s1) obj4).f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                return Unit.f87273a;
                            }
                        });
                    }
                };
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarF = androidx.compose.ui.layout.f0.f(qVar, (kotlin.jvm.functions.c) objU);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = AnimatedVisibilityKt$AnimatedVisibilityImpl$2$1.b;
                i0Var.t0(objU2);
            }
            a(q1Var, function1, qVarF, f0Var2, g0Var2, (Function2) objU2, fVar2, i0Var, 196608 | i5 | i4 | (i3 & 7168) | (57344 & i3) | ((i3 << 6) & 29360128));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.g(q1Var, function1, qVar, f0Var, g0Var, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(final androidx.compose.animation.core.q1 q1Var, final androidx.compose.ui.q qVar, final androidx.compose.animation.core.w1 w1Var, Function1 function1, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        Function1 function2;
        androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1877370462);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(q1Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(w1Var) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.i(fVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = CrossfadeKt$Crossfade$3$1.b;
                i0Var.t0(objU);
            }
            function2 = (Function1) objU;
            Object objU2 = i0Var.U();
            Object obj = objU2;
            if (objU2 == w0Var) {
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.add(v1Var.h());
                i0Var.t0(snapshotStateList);
                obj = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                long[] jArr = androidx.collection.w0.f2204a;
                objU3 = new androidx.collection.p0();
                i0Var.t0(objU3);
            }
            androidx.collection.p0 p0Var = (androidx.collection.p0) objU3;
            w2 w2Var = (w2) q1Var.f2632d;
            if (Intrinsics.e(v1Var.h(), w2Var.getValue())) {
                i0Var.j0(321145192);
                if (snapshotStateList2.size() == 1 && Intrinsics.e(snapshotStateList2.get(0), w2Var.getValue())) {
                    i0Var.j0(321469824);
                    i0Var.s(false);
                } else {
                    i0Var.j0(321279546);
                    boolean z = (i4 & 14) == 4;
                    Object objU4 = i0Var.U();
                    if (z || objU4 == w0Var) {
                        objU4 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(!Intrinsics.e(obj2, ((w2) q1Var.f2632d).getValue()));
                            }
                        };
                        i0Var.t0(objU4);
                    }
                    kotlin.collections.f0.A(snapshotStateList2, (Function1) objU4);
                    p0Var.a();
                    i0Var.s(false);
                }
                i0Var.s(false);
            } else {
                i0Var.j0(321475776);
                i0Var.s(false);
            }
            if (p0Var.b(w2Var.getValue())) {
                i0Var.j0(322279296);
                i0Var.s(false);
            } else {
                i0Var.j0(321536443);
                ListIterator listIterator = snapshotStateList2.listIterator();
                int i5 = 0;
                while (true) {
                    androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                    if (!yVar.hasNext()) {
                        i5 = -1;
                        break;
                    } else if (Intrinsics.e(function2.invoke(yVar.next()), function2.invoke(w2Var.getValue()))) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 == -1) {
                    snapshotStateList2.add(w2Var.getValue());
                } else {
                    snapshotStateList2.set(i5, w2Var.getValue());
                }
                p0Var.a();
                int size = snapshotStateList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    final Object obj2 = snapshotStateList2.get(i6);
                    p0Var.m(obj2, androidx.compose.runtime.internal.g.d(-934471669, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            Object objH;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                            int iIntValue = ((Number) obj4).intValue();
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final androidx.compose.animation.core.w1 w1Var2 = w1Var;
                                kotlin.jvm.functions.c cVar = new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                        ((Number) obj7).intValue();
                                        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj6);
                                        i0Var3.j0(955869654);
                                        i0Var3.s(false);
                                        return w1Var2;
                                    }
                                };
                                androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.f2488i;
                                androidx.compose.animation.core.q1 q1Var2 = q1Var;
                                boolean zG = q1Var2.g();
                                androidx.compose.animation.core.v1 v1Var2 = q1Var2.f2630a;
                                androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                if (zG) {
                                    i0Var2.j0(1666827533);
                                    i0Var2.s(false);
                                    objH = v1Var2.h();
                                } else {
                                    i0Var2.j0(1666573488);
                                    boolean zG2 = i0Var2.g(q1Var2);
                                    objH = i0Var2.U();
                                    if (zG2 || objH == w0Var2) {
                                        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                                        Function1 function1E = fVarD != null ? fVarD.e() : null;
                                        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                                        try {
                                            Object objH2 = v1Var2.h();
                                            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                                            i0Var2.t0(objH2);
                                            objH = objH2;
                                        } catch (Throwable th) {
                                            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                                            throw th;
                                        }
                                    }
                                    i0Var2.s(false);
                                }
                                i0Var2.j0(1378811975);
                                Object obj5 = obj2;
                                boolean zE = Intrinsics.e(objH, obj5);
                                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                float f3 = zE ? 1.0f : 0.0f;
                                i0Var2.s(false);
                                Float fValueOf = Float.valueOf(f3);
                                boolean zG3 = i0Var2.g(q1Var2);
                                Object objU5 = i0Var2.U();
                                if (zG3 || objU5 == w0Var2) {
                                    objU5 = androidx.compose.runtime.t.h(new w(q1Var2, 0));
                                    i0Var2.t0(objU5);
                                }
                                Object value = ((y2) objU5).getValue();
                                i0Var2.j0(1378811975);
                                if (Intrinsics.e(value, obj5)) {
                                    f2 = 1.0f;
                                }
                                i0Var2.s(false);
                                Float fValueOf2 = Float.valueOf(f2);
                                boolean zG4 = i0Var2.g(q1Var2);
                                Object objU6 = i0Var2.U();
                                if (zG4 || objU6 == w0Var2) {
                                    objU6 = androidx.compose.runtime.t.h(new w(q1Var2, 1));
                                    i0Var2.t0(objU6);
                                }
                                final androidx.compose.animation.core.n1 n1VarG = androidx.compose.animation.core.u1.g(q1Var2, fValueOf, fValueOf2, (androidx.compose.animation.core.b0) cVar.invoke(((y2) objU6).getValue(), i0Var2, 0), x1Var, i0Var2, 0);
                                boolean zG5 = i0Var2.g(n1VarG);
                                Object objU7 = i0Var2.U();
                                if (zG5 || objU7 == w0Var2) {
                                    objU7 = new Function1<androidx.compose.ui.graphics.w0, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj6) {
                                            ((androidx.compose.ui.graphics.w0) obj6).b(((Number) n1VarG.getValue()).floatValue());
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(objU7);
                                }
                                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, (Function1) objU7);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iHashCode = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarH);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function0 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.n(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                fVar.invoke(obj5, i0Var2, 0);
                                i0Var2.s(true);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var));
                }
                i0Var.s(false);
            }
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.n(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1312707512);
            int size2 = snapshotStateList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Object obj3 = snapshotStateList2.get(i7);
                i0Var.g0(1171574969, function2.invoke(obj3));
                Function2 function3 = (Function2) p0Var.g(obj3);
                if (function3 == null) {
                    i0Var.j0(1959122128);
                } else {
                    i0Var.j0(1171576145);
                    function3.invoke(i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
            function2 = function1;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Function1 function4 = function2;
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    o.h(q1Var, qVar, w1Var, function4, fVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(final Boolean bool, androidx.compose.ui.q qVar, final androidx.compose.animation.core.w1 w1Var, String str, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final androidx.compose.ui.q qVar2;
        final String str2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-513216493);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(bool) : i0Var.i(bool) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(w1Var) ? 256 : 128;
        }
        int i5 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= i0Var.i(fVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            h(androidx.compose.animation.core.u1.j(bool, "Crossfade", i0Var, (i5 & 14) | ((i5 >> 6) & 112), 0), nVar, w1Var, null, fVar, i0Var, i5 & 58352);
            str2 = "Crossfade";
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            str2 = str;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    o.i(bool, qVar2, w1Var, str2, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static androidx.compose.ui.q j(androidx.compose.ui.q qVar, androidx.compose.animation.core.w1 w1Var, int i2) {
        androidx.compose.animation.core.b0 b0VarH = w1Var;
        if ((i2 & 1) != 0) {
            androidx.compose.ui.geometry.c cVar = k2.f2589a;
            b0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
        }
        return androidx.compose.ui.draw.n.b(qVar).then(new p1(b0VarH));
    }

    public static final boolean k(long j2) {
        return !androidx.compose.ui.unit.m.b(j2, -9223372034707292160L);
    }

    public static final EnterExitState l(androidx.compose.animation.core.q1 q1Var, Function1 function1, Object obj, androidx.compose.runtime.m mVar) {
        EnterExitState enterExitState;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.g0(-422486745, q1Var);
        boolean zG = q1Var.g();
        androidx.compose.animation.core.v1 v1Var = q1Var.f2630a;
        if (zG) {
            i0Var.j0(-212166497);
            i0Var.s(false);
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else {
                enterExitState = ((Boolean) function1.invoke(v1Var.h())).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
        } else {
            i0Var.j0(-211892364);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            if (((Boolean) function1.invoke(v1Var.h())).booleanValue()) {
                h1Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else {
                enterExitState = ((Boolean) h1Var.getValue()).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
            i0Var.s(false);
        }
        i0Var.s(false);
        return enterExitState;
    }
}
