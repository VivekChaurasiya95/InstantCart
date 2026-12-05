package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.i1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static final void a(final h0 h0Var, final Map map, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        g0 g0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-446179233);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(map) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            h0Var.getClass();
            g0 g0Var2 = new g0(h0Var);
            while (g0Var2.hasNext()) {
                j0 j0Var = (j0) g0Var2.next();
                boolean z = j0Var instanceof n0;
                q0 q0Var = q0.f7398a;
                if (z) {
                    i0Var.j0(798455915);
                    n0 n0Var = (n0) j0Var;
                    String str = n0Var.f7371a;
                    f0 l0Var = (f0) map.get(str);
                    if (l0Var == null) {
                        l0Var = new l0();
                    }
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    g0Var = g0Var2;
                    e0.b((List) l0Var.a(q0Var, n0Var.b), n0Var.f7372c, str, (androidx.compose.ui.graphics.w) l0Var.a(o0.f7387a, n0Var.f7373d), ((Number) l0Var.a(p0.f7390a, Float.valueOf(n0Var.f7374e))).floatValue(), (androidx.compose.ui.graphics.w) l0Var.a(w0.f7423a, n0Var.f7375f), ((Number) l0Var.a(x0.f7426a, Float.valueOf(n0Var.f7376g))).floatValue(), ((Number) l0Var.a(y0.f7428a, Float.valueOf(n0Var.f7377h))).floatValue(), n0Var.f7378i, n0Var.f7379j, n0Var.f7380k, ((Number) l0Var.a(d1.f7297a, Float.valueOf(n0Var.f7381l))).floatValue(), ((Number) l0Var.a(b1.f7259a, Float.valueOf(n0Var.f7382m))).floatValue(), ((Number) l0Var.a(c1.f7271a, Float.valueOf(n0Var.n))).floatValue(), i0Var2, 0);
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    g0Var = g0Var2;
                    if (j0Var instanceof h0) {
                        i0Var.j0(799870476);
                        final h0 h0Var2 = (h0) j0Var;
                        f0 l0Var2 = (f0) map.get(h0Var2.f7338a);
                        if (l0Var2 == null) {
                            l0Var2 = new l0();
                        }
                        e0.a(h0Var2.f7338a, ((Number) l0Var2.a(t0.f7410a, Float.valueOf(h0Var2.b))).floatValue(), ((Number) l0Var2.a(r0.f7405a, Float.valueOf(h0Var2.f7339c))).floatValue(), ((Number) l0Var2.a(s0.f7407a, Float.valueOf(h0Var2.f7340d))).floatValue(), ((Number) l0Var2.a(u0.f7413a, Float.valueOf(h0Var2.f7341e))).floatValue(), ((Number) l0Var2.a(v0.f7418a, Float.valueOf(h0Var2.f7342f))).floatValue(), ((Number) l0Var2.a(z0.f7430a, Float.valueOf(h0Var2.f7343g))).floatValue(), ((Number) l0Var2.a(a1.f7256a, Float.valueOf(h0Var2.f7344h))).floatValue(), (List) l0Var2.a(q0Var, h0Var2.f7345i), androidx.compose.runtime.internal.g.d(1450046638, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                int iIntValue = ((Number) obj2).intValue();
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    m0.a(h0Var2, map, i0Var3, 0);
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, 805306368);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(800876643);
                        i0Var.s(false);
                    }
                }
                g0Var2 = g0Var;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    m0.a(h0Var, map, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(k0 k0Var, long j2, long j3, String str, androidx.compose.ui.graphics.b0 b0Var, boolean z) {
        ((w2) k0Var.f7356f).setValue(new androidx.compose.ui.geometry.e(j2));
        ((w2) k0Var.f7357g).setValue(Boolean.valueOf(z));
        d0 d0Var = k0Var.f7358h;
        ((w2) d0Var.f7290g).setValue(b0Var);
        ((w2) d0Var.f7292i).setValue(new androidx.compose.ui.geometry.e(j3));
        d0Var.f7286c = str;
    }

    public static final void c(c cVar, h0 h0Var) {
        List list = h0Var.f7346j;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            j0 j0Var = (j0) list.get(i2);
            if (j0Var instanceof n0) {
                g gVar = new g();
                n0 n0Var = (n0) j0Var;
                gVar.f7320d = n0Var.b;
                gVar.n = true;
                gVar.c();
                gVar.s.m(n0Var.f7372c);
                gVar.c();
                gVar.c();
                gVar.b = n0Var.f7373d;
                gVar.c();
                gVar.f7319c = n0Var.f7374e;
                gVar.c();
                gVar.f7323g = n0Var.f7375f;
                gVar.c();
                gVar.f7321e = n0Var.f7376g;
                gVar.c();
                gVar.f7322f = n0Var.f7377h;
                gVar.o = true;
                gVar.c();
                gVar.f7324h = n0Var.f7378i;
                gVar.o = true;
                gVar.c();
                gVar.f7325i = n0Var.f7379j;
                gVar.o = true;
                gVar.c();
                gVar.f7326j = n0Var.f7380k;
                gVar.o = true;
                gVar.c();
                gVar.f7327k = n0Var.f7381l;
                gVar.p = true;
                gVar.c();
                gVar.f7328l = n0Var.f7382m;
                gVar.p = true;
                gVar.c();
                gVar.f7329m = n0Var.n;
                gVar.p = true;
                gVar.c();
                cVar.e(i2, gVar);
            } else if (j0Var instanceof h0) {
                c cVar2 = new c();
                h0 h0Var2 = (h0) j0Var;
                cVar2.f7268k = h0Var2.f7338a;
                cVar2.c();
                cVar2.f7269l = h0Var2.b;
                cVar2.s = true;
                cVar2.c();
                cVar2.o = h0Var2.f7341e;
                cVar2.s = true;
                cVar2.c();
                cVar2.p = h0Var2.f7342f;
                cVar2.s = true;
                cVar2.c();
                cVar2.q = h0Var2.f7343g;
                cVar2.s = true;
                cVar2.c();
                cVar2.r = h0Var2.f7344h;
                cVar2.s = true;
                cVar2.c();
                cVar2.f7270m = h0Var2.f7339c;
                cVar2.s = true;
                cVar2.c();
                cVar2.n = h0Var2.f7340d;
                cVar2.s = true;
                cVar2.c();
                cVar2.f7263f = h0Var2.f7345i;
                cVar2.f7264g = true;
                cVar2.c();
                c(cVar2, h0Var2);
                cVar.e(i2, cVar2);
            }
        }
    }

    public static final void d(androidx.compose.ui.graphics.l lVar, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = d6;
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d3 * dSin) + (d2 * dCos)) / d11;
        double d14 = ((d3 * dCos) + ((-d2) * dSin)) / d7;
        double d15 = ((d5 * dSin) + (d4 * dCos)) / d11;
        double d16 = ((d5 * dCos) + ((-d4) * dSin)) / d7;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d14 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            d(lVar, d2, d3, d4, d5, d11 * dSqrt, d7 * dSqrt, d8, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d22);
        double d23 = d17 * dSqrt2;
        double d24 = dSqrt2 * d18;
        if (z == z2) {
            d9 = d19 - d24;
            d10 = d20 + d23;
        } else {
            d9 = d19 + d24;
            d10 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d14 - d10, d13 - d9);
        double dAtan3 = Math.atan2(d16 - d10, d15 - d9) - dAtan2;
        if (z2 != (dAtan3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            dAtan3 = dAtan3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d25 = d9 * d11;
        double d26 = d10 * d7;
        double d27 = (d25 * dCos) - (d26 * dSin);
        double d28 = (d26 * dCos) + (d25 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d12);
        double dSin2 = Math.sin(d12);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d29 = -d11;
        double d30 = d29 * dCos2;
        double d31 = d7 * dSin2;
        double d32 = (d30 * dSin3) - (d31 * dCos3);
        double d33 = d29 * dSin2;
        double d34 = d7 * dCos2;
        double d35 = (dCos3 * d34) + (dSin3 * d33);
        double d36 = dAtan3 / ((double) iCeil);
        double d37 = dAtan2;
        double d38 = d32;
        int i2 = 0;
        double d39 = d35;
        double d40 = d3;
        while (i2 < iCeil) {
            double d41 = d37 + d36;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            int i3 = iCeil;
            double d42 = (((d11 * dCos2) * dCos4) + d27) - (d31 * dSin4);
            double d43 = (d34 * dSin4) + (d11 * dSin2 * dCos4) + d28;
            double d44 = (d30 * dSin4) - (d31 * dCos4);
            double d45 = (dCos4 * d34) + (dSin4 * d33);
            double d46 = d41 - d37;
            double dTan = Math.tan(d46 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            lVar.f((float) ((d38 * dSqrt3) + d2), (float) ((d39 * dSqrt3) + d40), (float) (d42 - (dSqrt3 * d44)), (float) (d43 - (dSqrt3 * d45)), (float) d42, (float) d43);
            d36 = d36;
            d2 = d42;
            i2++;
            d33 = d33;
            dSin2 = dSin2;
            d27 = d27;
            d37 = d41;
            d39 = d45;
            d38 = d44;
            iCeil = i3;
            d40 = d43;
            d11 = d6;
        }
    }

    public static final long e(float f2, float f3, long j2) {
        if (Float.isNaN(f2)) {
            f2 = Float.intBitsToFloat((int) (j2 >> 32));
        }
        if (Float.isNaN(f3)) {
            f3 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final k0 f(f fVar, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        boolean zF = i0Var.f((((long) Float.floatToRawIntBits(dVar.l0())) & 4294967295L) | (((long) Float.floatToRawIntBits(fVar.f7318j)) << 32));
        Object objU = i0Var.U();
        if (zF || objU == androidx.compose.runtime.l.f6605a) {
            c cVar = new c();
            c(cVar, fVar.f7314f);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dVar.v0(fVar.b))) << 32) | (((long) Float.floatToRawIntBits(dVar.v0(fVar.f7311c))) & 4294967295L);
            long jE = e(fVar.f7312d, fVar.f7313e, jFloatToRawIntBits);
            k0 k0Var = new k0(cVar);
            String str = fVar.f7310a;
            long j2 = fVar.f7315g;
            b(k0Var, jFloatToRawIntBits, jE, str, j2 != 16 ? new androidx.compose.ui.graphics.q(j2, fVar.f7316h) : null, fVar.f7317i);
            i0Var.t0(k0Var);
            objU = k0Var;
        }
        return (k0) objU;
    }

    public static final k0 g(float f2, float f3, float f4, float f5, String str, long j2, int i2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dVar.v0(f2))) << 32) | (((long) Float.floatToRawIntBits(dVar.v0(f3))) & 4294967295L);
        final long jE = e(f4, f5, jFloatToRawIntBits);
        boolean zF = i0Var.f(j2) | i0Var.e(i2);
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zF || objU == w0Var) {
            objU = j2 != 16 ? new androidx.compose.ui.graphics.q(j2, i2) : null;
            i0Var.t0(objU);
        }
        androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
        i0Var.j0(789579543);
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new k0(new c());
            i0Var.t0(objU2);
        }
        k0 k0Var = (k0) objU2;
        b(k0Var, jFloatToRawIntBits, jE, str, b0Var, true);
        androidx.compose.runtime.g0 g0VarV = androidx.compose.runtime.t.v(i0Var);
        boolean zD = i0Var.d(f4) | i0Var.d(f5);
        Object objU3 = i0Var.U();
        Object obj = objU3;
        if (zD || objU3 == w0Var) {
            androidx.compose.runtime.p pVar = k0Var.f7359i;
            androidx.compose.runtime.p sVar = (pVar == null || pVar.isDisposed()) ? new androidx.compose.runtime.s(g0VarV, new c0(k0Var.f7358h.b)) : pVar;
            sVar.b(new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$rememberVectorPainter$2$composition$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        long j3 = jE;
                        fVar.invoke(Float.valueOf(Float.intBitsToFloat((int) (j3 >> 32))), Float.valueOf(Float.intBitsToFloat((int) (j3 & 4294967295L))), i0Var2, 0);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, true, 1749374910));
            i0Var.t0(sVar);
            obj = sVar;
        }
        final androidx.compose.runtime.p pVar2 = (androidx.compose.runtime.p) obj;
        k0Var.f7359i = pVar2;
        boolean zI = i0Var.i(pVar2);
        Object objU4 = i0Var.U();
        if (zI || objU4 == w0Var) {
            objU4 = new Function1<androidx.compose.runtime.d0, androidx.compose.runtime.c0>() { // from class: androidx.compose.ui.graphics.vector.VectorPainterKt$rememberVectorPainter$2$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return new androidx.activity.compose.e(pVar2, 5);
                }
            };
            i0Var.t0(objU4);
        }
        androidx.compose.runtime.j.e(k0Var, (Function1) objU4, i0Var);
        i0Var.s(false);
        return k0Var;
    }

    public static final androidx.compose.ui.graphics.l h(List list, androidx.compose.ui.graphics.l lVar) {
        float f2;
        float f3;
        float fA;
        float fC;
        float fA2;
        float fC2;
        float fB;
        float fD;
        float f4;
        float f5;
        List list2 = list;
        androidx.compose.ui.graphics.l lVar2 = lVar;
        Path path = lVar2.f7125a;
        Path path2 = lVar2.f7125a;
        int i2 = path.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        path2.rewind();
        lVar2.m(i2);
        a0 a0Var = list2.isEmpty() ? i.f7347c : (a0) list2.get(0);
        int size = list2.size();
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        float fA3 = 0.0f;
        float fB2 = 0.0f;
        float fB3 = 0.0f;
        float fB4 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        while (i3 < size) {
            a0 a0Var2 = (a0) list2.get(i3);
            if (a0Var2 instanceof i) {
                lVar2.e();
                path2 = path2;
                f6 = f6;
                a0Var2 = a0Var2;
                fA3 = f7;
                fB3 = fA3;
                fB2 = f8;
            } else {
                if (a0Var2 instanceof u) {
                    u uVar = (u) a0Var2;
                    float f9 = uVar.f7411c;
                    fB3 += f9;
                    float f10 = uVar.f7412d;
                    fB4 += f10;
                    path2.rMoveTo(f9, f10);
                    path2 = path2;
                    f7 = fB3;
                    f8 = fB4;
                } else if (a0Var2 instanceof m) {
                    m mVar = (m) a0Var2;
                    float f11 = mVar.f7365c;
                    float f12 = mVar.f7366d;
                    lVar2.i(f11, f12);
                    fB4 = f12;
                    f8 = fB4;
                    fB3 = f11;
                    f7 = fB3;
                } else if (a0Var2 instanceof t) {
                    t tVar = (t) a0Var2;
                    float f13 = tVar.f7409d;
                    float f14 = tVar.f7408c;
                    path2.rLineTo(f14, f13);
                    fB3 += f14;
                    fB4 += f13;
                } else {
                    if (a0Var2 instanceof l) {
                        l lVar3 = (l) a0Var2;
                        float f15 = lVar3.f7364d;
                        float f16 = lVar3.f7363c;
                        lVar2.h(f16, f15);
                        fB3 = f16;
                        fB4 = f15;
                    } else if (a0Var2 instanceof s) {
                        float f17 = ((s) a0Var2).f7406c;
                        path2.rLineTo(f17, f6);
                        fB3 += f17;
                    } else if (a0Var2 instanceof k) {
                        float f18 = ((k) a0Var2).f7355c;
                        lVar2.h(f18, fB4);
                        fB3 = f18;
                    } else if (a0Var2 instanceof y) {
                        float f19 = ((y) a0Var2).f7427c;
                        path2.rLineTo(f6, f19);
                        fB4 += f19;
                    } else if (a0Var2 instanceof z) {
                        float f20 = ((z) a0Var2).f7429c;
                        lVar2.h(fB3, f20);
                        fB4 = f20;
                    } else {
                        if (a0Var2 instanceof r) {
                            r rVar = (r) a0Var2;
                            path2.rCubicTo(rVar.f7399c, rVar.f7400d, rVar.f7401e, rVar.f7402f, rVar.f7403g, rVar.f7404h);
                            Path path3 = path2;
                            fA2 = rVar.f7401e + fB3;
                            float f21 = rVar.f7402f + fB4;
                            fB3 += rVar.f7403g;
                            fB4 += rVar.f7404h;
                            fB2 = f21;
                            path2 = path3;
                        } else {
                            Path path4 = path2;
                            if (a0Var2 instanceof j) {
                                j jVar = (j) a0Var2;
                                lVar2.f(jVar.f7349c, jVar.f7350d, jVar.f7351e, jVar.f7352f, jVar.f7353g, jVar.f7354h);
                                float f22 = jVar.f7351e;
                                fB2 = jVar.f7352f;
                                fB3 = jVar.f7353g;
                                fB4 = jVar.f7354h;
                                path2 = path4;
                                size = size;
                                f6 = f6;
                                i3 = i3;
                                a0Var2 = a0Var2;
                                fA3 = f22;
                            } else if (a0Var2 instanceof w) {
                                if (a0Var.f7255a) {
                                    f4 = fB3 - fA3;
                                    f5 = fB4 - fB2;
                                } else {
                                    f4 = f6;
                                    f5 = f4;
                                }
                                w wVar = (w) a0Var2;
                                path4.rCubicTo(f4, f5, wVar.a(), wVar.c(), wVar.b(), wVar.d());
                                float fA4 = wVar.a() + fB3;
                                float fC3 = wVar.c() + fB4;
                                float fB5 = wVar.b() + fB3;
                                fB4 = wVar.d() + fB4;
                                fB2 = fC3;
                                fB3 = fB5;
                                path2 = path4;
                                size = size;
                                f6 = f6;
                                i3 = i3;
                                a0Var2 = a0Var2;
                                fA3 = fA4;
                            } else {
                                if (a0Var2 instanceof o) {
                                    if (a0Var.f7255a) {
                                        fB3 = (fB3 * 2.0f) - fA3;
                                        fB4 = (2.0f * fB4) - fB2;
                                    }
                                    o oVar = (o) a0Var2;
                                    lVar.f(fB3, fB4, oVar.a(), oVar.c(), oVar.b(), oVar.d());
                                    fA = oVar.a();
                                    fC = oVar.c();
                                    fB3 = oVar.b();
                                    fB4 = oVar.d();
                                } else {
                                    if (a0Var2 instanceof v) {
                                        v vVar = (v) a0Var2;
                                        path4.rQuadTo(vVar.a(), vVar.c(), vVar.b(), vVar.d());
                                        fA2 = vVar.a() + fB3;
                                        fC2 = vVar.c() + fB4;
                                        fB = vVar.b() + fB3;
                                        fD = vVar.d() + fB4;
                                    } else if (a0Var2 instanceof n) {
                                        n nVar = (n) a0Var2;
                                        lVar.k(nVar.a(), nVar.c(), nVar.b(), nVar.d());
                                        fA2 = nVar.a();
                                        fC2 = nVar.c();
                                        fB = nVar.b();
                                        fD = nVar.d();
                                    } else if (a0Var2 instanceof x) {
                                        if (a0Var.b) {
                                            f2 = fB3 - fA3;
                                            f3 = fB4 - fB2;
                                        } else {
                                            f2 = f6;
                                            f3 = f2;
                                        }
                                        x xVar = (x) a0Var2;
                                        path4.rQuadTo(f2, f3, xVar.a(), xVar.b());
                                        fA = f2 + fB3;
                                        fC = f3 + fB4;
                                        float fA5 = xVar.a() + fB3;
                                        fB4 = xVar.b() + fB4;
                                        fB3 = fA5;
                                    } else if (a0Var2 instanceof p) {
                                        if (a0Var.b) {
                                            fB3 = (fB3 * 2.0f) - fA3;
                                            fB4 = (2.0f * fB4) - fB2;
                                        }
                                        p pVar = (p) a0Var2;
                                        lVar.k(fB3, fB4, pVar.a(), pVar.b());
                                        float fA6 = pVar.a();
                                        path2 = path4;
                                        size = size;
                                        f6 = f6;
                                        i3 = i3;
                                        fA3 = fB3;
                                        fB2 = fB4;
                                        a0Var2 = a0Var2;
                                        fB4 = pVar.b();
                                        fB3 = fA6;
                                    } else if (a0Var2 instanceof q) {
                                        q qVar = (q) a0Var2;
                                        float fA7 = qVar.a() + fB3;
                                        float fB6 = qVar.b() + fB4;
                                        double dC = qVar.c();
                                        double dE = qVar.e();
                                        double d2 = qVar.d();
                                        boolean zF = qVar.f();
                                        boolean zG = qVar.g();
                                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                        a0Var2 = a0Var2;
                                        path2 = path4;
                                        d(lVar, fB3, fB4, fA7, fB6, dC, dE, d2, zF, zG);
                                        fA3 = fA7;
                                        fB3 = fA3;
                                        fB2 = fB6;
                                    } else {
                                        path2 = path4;
                                        f6 = f6;
                                        a0Var2 = a0Var2;
                                        if (!(a0Var2 instanceof h)) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        h hVar = (h) a0Var2;
                                        d(lVar, fB3, fB4, hVar.a(), hVar.b(), hVar.c(), hVar.e(), hVar.d(), hVar.f(), hVar.g());
                                        fA3 = hVar.a();
                                        fB3 = fA3;
                                        fB2 = hVar.b();
                                    }
                                    fB4 = fD;
                                    fB3 = fB;
                                    path2 = path4;
                                    fB2 = fC2;
                                }
                                path2 = path4;
                                size = size;
                                f6 = f6;
                                i3 = i3;
                                a0Var2 = a0Var2;
                                fA3 = fA;
                                fB2 = fC;
                            }
                        }
                        fA3 = fA2;
                    }
                    i3++;
                    lVar2 = lVar;
                    a0Var = a0Var2;
                    size = size;
                    path2 = path2;
                    f6 = f6;
                    list2 = list;
                }
                a0Var2 = a0Var2;
                i3++;
                lVar2 = lVar;
                a0Var = a0Var2;
                size = size;
                path2 = path2;
                f6 = f6;
                list2 = list;
            }
            fB4 = fB2;
            i3++;
            lVar2 = lVar;
            a0Var = a0Var2;
            size = size;
            path2 = path2;
            f6 = f6;
            list2 = list;
        }
        return lVar;
    }
}
