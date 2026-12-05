package androidx.compose.ui.layout;

import androidx.compose.runtime.b3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f7627a = new f1(1);
    public static final Object b = new Object();

    public static final void a(final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(441837433);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            Object objU = i0Var.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = new x0();
                i0Var.t0(objU);
            }
            Object obj2 = (x0) objU;
            Object objU2 = i0Var.U();
            if (objU2 == obj) {
                objU2 = LookaheadScopeKt$LookaheadScope$1$1.b;
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            if (i0Var.S) {
                i0Var.b(Unit.f87273a, new b3(0, LookaheadScopeKt$LookaheadScope$2$1.b));
            }
            androidx.compose.runtime.j.r(i0Var, obj2, LookaheadScopeKt$LookaheadScope$2$2.b);
            fVar.invoke(obj2, i0Var, 48);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$4
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int iT = androidx.compose.runtime.j.t(7);
                    f0.a(this.b, (androidx.compose.runtime.m) obj3, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.q qVar, final Function2 function2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1298353104);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function2) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new a2(f1.b);
                i0Var.t0(objU);
            }
            c((a2) objU, qVar, function2, i0Var, (i4 << 3) & 1008);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int i6 = i3;
                    f0.b(qVar, function2, (androidx.compose.runtime.m) obj, iT, i6);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final a2 a2Var, final androidx.compose.ui.q qVar, final Function2 function2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-511989831);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(a2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function2) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.g0 g0VarV = androidx.compose.runtime.t.v(i0Var);
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.node.b0 b0Var = androidx.compose.ui.node.f0.S;
            Function0 function0C = androidx.compose.ui.node.c0.c();
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0C);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a2Var, a2Var.f7612c);
            androidx.compose.runtime.j.r(i0Var, g0VarV, a2Var.f7613d);
            androidx.compose.runtime.j.r(i0Var, function2, a2Var.f7614e);
            androidx.compose.ui.node.g.N0.getClass();
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            i0Var.s(true);
            if (i0Var.I()) {
                i0Var.j0(-1259187287);
                i0Var.s(false);
            } else {
                i0Var.j0(-1259245908);
                boolean zI = i0Var.i(a2Var);
                Object objU = i0Var.U();
                if (zI || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new Function0<Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Code duplicated, block: B:16:0x0058 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:17:0x005a A[LOOP:0: B:7:0x0024->B:17:0x005a, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:28:0x005d A[EDGE_INSN: B:28:0x005d->B:18:0x005d BREAK  A[LOOP:0: B:7:0x0024->B:17:0x005a], SYNTHETIC] */
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            t0 t0VarA = a2Var.a();
                            androidx.compose.ui.node.f0 f0Var = t0VarA.f7699a;
                            if (t0VarA.n != ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c) {
                                androidx.collection.p0 p0Var = t0VarA.f7703f;
                                Object[] objArr = p0Var.f2183c;
                                long[] jArr = p0Var.f2182a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j2 = jArr[i4];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i4 != length) {
                                                break;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((255 & j2) < 128) {
                                                    ((m0) objArr[(i4 << 3) + i6]).f7664d = true;
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i5 != 8) {
                                                break;
                                            }
                                            if (i4 != length) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                }
                                if (f0Var.f7809i != null) {
                                    if (!f0Var.H.f7822e) {
                                        androidx.compose.ui.node.f0.U(f0Var, false, 7);
                                    }
                                } else if (!f0Var.q()) {
                                    androidx.compose.ui.node.f0.W(f0Var, false, 7);
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.k((Function0) objU, i0Var);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    f0.c(a2Var, qVar, function2, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float d(s1 s1Var, boolean z, t[] tVarArr, float f2) {
        float f3 = Float.NaN;
        for (t tVar : tVarArr) {
            float fB = s1Var.b(tVar);
            if (Float.isNaN(f3)) {
                f3 = fB;
            } else if (z == (fB > f3)) {
                f3 = fB;
            }
        }
        return Float.isNaN(f3) ? f2 : f3;
    }

    public static final Object e(y0 y0Var) {
        Object objM = y0Var.m();
        h0 h0Var = objM instanceof h0 ? (h0) objM : null;
        if (h0Var != null) {
            return h0Var.a0();
        }
        return null;
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, kotlin.jvm.functions.c cVar) {
        return qVar.then(new d0(cVar));
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, String str) {
        return qVar.then(new e0(str));
    }

    public static final androidx.compose.ui.q h(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new l1(function1));
    }
}
