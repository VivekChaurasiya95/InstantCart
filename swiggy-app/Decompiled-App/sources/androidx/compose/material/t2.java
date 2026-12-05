package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f5984a;

    static {
        new androidx.compose.animation.core.s(0.2f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.8f, 1.0f);
        new androidx.compose.animation.core.s(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
        new androidx.compose.animation.core.s(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.65f, 1.0f);
        new androidx.compose.animation.core.s(0.1f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.45f, 1.0f);
        f5984a = new androidx.compose.animation.core.s(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0241  */
    /* JADX WARN: Code duplicated, block: B:102:0x0243  */
    /* JADX WARN: Code duplicated, block: B:105:0x024e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x0263 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x026b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0292  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x019b  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0221  */
    public static final void a(androidx.compose.ui.q qVar, long j2, float f2, long j3, int i2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        androidx.compose.ui.q qVar2;
        int i5;
        long jD;
        float f3;
        int i6;
        int i7;
        int i8;
        boolean z;
        final androidx.compose.ui.q qVar3;
        final int i9;
        final long j4;
        final float f4;
        final long j5;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar4;
        long j6;
        int i10;
        long j7;
        float f5;
        final long j8;
        final androidx.compose.ui.graphics.drawscope.h hVar;
        float f6;
        final androidx.compose.animation.core.h0 h0VarC;
        final androidx.compose.animation.core.h0 h0VarB;
        Object objU;
        androidx.compose.runtime.w0 w0Var;
        final androidx.compose.animation.core.h0 h0VarB2;
        Object objU2;
        final androidx.compose.animation.core.h0 h0VarB3;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objU3;
        final float f7;
        final long j9;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1119119072);
        int i11 = i4 & 1;
        if (i11 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else if ((i3 & 6) == 0) {
            qVar2 = qVar;
            i5 = (i0Var.g(qVar2) ? 4 : 2) | i3;
        } else {
            qVar2 = qVar;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            jD = j2;
            i5 |= ((i4 & 2) == 0 && i0Var.f(jD)) ? 32 : 16;
        } else {
            jD = j2;
        }
        int i12 = i4 & 4;
        if (i12 == 0) {
            if ((i3 & 384) == 0) {
                f3 = f2;
                i5 |= i0Var.d(f3) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    if (i0Var.f(j3)) {
                        i7 = Barcode.FORMAT_PDF417;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        i8 = i2;
                        int i13 = i0Var.e(i8) ? 16384 : 8192;
                        i5 |= i13;
                    } else {
                        i8 = i2;
                    }
                    i5 |= i13;
                } else {
                    i8 = i2;
                }
                if ((i5 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i5 & 1, z)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0 || i0Var.F()) {
                        if (i11 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if ((i4 & 2) != 0) {
                            jD = ((c0) i0Var.k(d0.f5512a)).d();
                            i5 &= -113;
                        }
                        if (i12 != 0) {
                            f3 = 4.0f;
                        }
                        if (i6 != 0) {
                            j6 = androidx.compose.ui.graphics.a0.f7014j;
                        } else {
                            j6 = j3;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            i8 = 2;
                        }
                        i10 = i5;
                        j7 = jD;
                        f5 = f3;
                        j8 = j6;
                    } else {
                        i0Var.c0();
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        j8 = j3;
                        qVar4 = qVar2;
                        i10 = i5;
                        j7 = jD;
                        f5 = f3;
                    }
                    i0Var.t();
                    hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8, 0, null, 26);
                    androidx.compose.animation.core.i0 i0VarH = androidx.compose.animation.core.u1.h(null, i0Var, 1);
                    androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.f2489j;
                    androidx.compose.animation.core.z zVar = androidx.compose.animation.core.a0.f2464d;
                    f6 = f5;
                    h0VarC = androidx.compose.animation.core.u1.c(i0VarH, 0, 5, x1Var, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6660, 0, zVar, 2), null), null, i0Var, 33208, 16);
                    h0VarB = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 286.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, zVar, 2), null), null, i0Var, 4536, 8);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new u(3);
                        i0Var.t0(objU);
                    }
                    h0VarB2 = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU), null), null, i0Var, 4536, 8);
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new u(4);
                        i0Var.t0(objU2);
                    }
                    h0VarB3 = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU2), null), null, i0Var, 4536, 8);
                    i0Var = i0Var;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(androidx.compose.ui.semantics.r.b(qVar4, true, new androidx.activity.m0(10)), 40.0f);
                    if ((i10 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zI = i0Var.i(hVar) | z2 | i0Var.g(h0VarC) | i0Var.g(h0VarB2) | i0Var.g(h0VarB3) | i0Var.g(h0VarB);
                    if ((i10 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zI | z3 | ((((i10 & 112) ^ 48) <= 32 && i0Var.f(j7)) || (i10 & 48) == 32);
                    objU3 = i0Var.U();
                    if (!z4 || objU3 == w0Var) {
                        f7 = f6;
                        j9 = j7;
                        objU3 = new Function1() { // from class: androidx.compose.material.o2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                                long j10 = j8;
                                androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                                t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                                float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                                float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                                androidx.compose.runtime.y2 y2Var = h0VarB3;
                                t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU3);
                    } else {
                        f7 = f6;
                        j9 = j7;
                    }
                    androidx.compose.foundation.f2.c(qVarO, (Function1) objU3, i0Var, 0);
                    qVar3 = qVar4;
                    i9 = i8;
                    j5 = j8;
                    f4 = f7;
                    j4 = j9;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i9 = i8;
                    j4 = jD;
                    f4 = f3;
                    j5 = j3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.p2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t2.a(qVar3, j4, f4, j5, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 3072;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    i8 = i2;
                    if (i0Var.e(i8)) {
                    }
                    i5 |= i13;
                } else {
                    i8 = i2;
                }
                i5 |= i13;
            } else {
                i8 = i2;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i4 & 2) != 0) {
                        jD = ((c0) i0Var.k(d0.f5512a)).d();
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i6 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7014j;
                    } else {
                        j6 = j3;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        i8 = 2;
                    }
                    i10 = i5;
                    j7 = jD;
                    f5 = f3;
                    j8 = j6;
                } else {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i4 & 2) != 0) {
                        jD = ((c0) i0Var.k(d0.f5512a)).d();
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i6 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7014j;
                    } else {
                        j6 = j3;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        i8 = 2;
                    }
                    i10 = i5;
                    j7 = jD;
                    f5 = f3;
                    j8 = j6;
                }
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8, 0, null, 26);
                androidx.compose.animation.core.i0 i0VarH2 = androidx.compose.animation.core.u1.h(null, i0Var, 1);
                androidx.compose.animation.core.x1 x1Var2 = androidx.compose.animation.core.c.f2489j;
                androidx.compose.animation.core.z zVar2 = androidx.compose.animation.core.a0.f2464d;
                f6 = f5;
                h0VarC = androidx.compose.animation.core.u1.c(i0VarH2, 0, 5, x1Var2, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6660, 0, zVar2, 2), null), null, i0Var, 33208, 16);
                h0VarB = androidx.compose.animation.core.u1.b(i0VarH2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 286.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, zVar2, 2), null), null, i0Var, 4536, 8);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new u(3);
                    i0Var.t0(objU);
                }
                h0VarB2 = androidx.compose.animation.core.u1.b(i0VarH2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU), null), null, i0Var, 4536, 8);
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new u(4);
                    i0Var.t0(objU2);
                }
                h0VarB3 = androidx.compose.animation.core.u1.b(i0VarH2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU2), null), null, i0Var, 4536, 8);
                i0Var = i0Var;
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.n2.o(androidx.compose.ui.semantics.r.b(qVar4, true, new androidx.activity.m0(10)), 40.0f);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zI2 = i0Var.i(hVar) | z2 | i0Var.g(h0VarC) | i0Var.g(h0VarB2) | i0Var.g(h0VarB3) | i0Var.g(h0VarB);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI2 | z3 | ((((i10 & 112) ^ 48) <= 32 && i0Var.f(j7)) || (i10 & 48) == 32);
                objU3 = i0Var.U();
                if (z4) {
                    f7 = f6;
                    j9 = j7;
                    objU3 = new Function1() { // from class: androidx.compose.material.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                            long j10 = j8;
                            androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                            t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                            float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                            float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                            androidx.compose.runtime.y2 y2Var = h0VarB3;
                            t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU3);
                } else {
                    f7 = f6;
                    j9 = j7;
                    objU3 = new Function1() { // from class: androidx.compose.material.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                            long j10 = j8;
                            androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                            t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                            float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                            float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                            androidx.compose.runtime.y2 y2Var = h0VarB3;
                            t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU3);
                }
                androidx.compose.foundation.f2.c(qVarO2, (Function1) objU3, i0Var, 0);
                qVar3 = qVar4;
                i9 = i8;
                j5 = j8;
                f4 = f7;
                j4 = j9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i9 = i8;
                j4 = jD;
                f4 = f3;
                j5 = j3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.p2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t2.a(qVar3, j4, f4, j5, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 384;
        f3 = f2;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                if (i0Var.f(j3)) {
                    i7 = Barcode.FORMAT_PDF417;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    i8 = i2;
                    if (i0Var.e(i8)) {
                    }
                    i5 |= i13;
                } else {
                    i8 = i2;
                }
                i5 |= i13;
            } else {
                i8 = i2;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i4 & 2) != 0) {
                        jD = ((c0) i0Var.k(d0.f5512a)).d();
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i6 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7014j;
                    } else {
                        j6 = j3;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        i8 = 2;
                    }
                    i10 = i5;
                    j7 = jD;
                    f5 = f3;
                    j8 = j6;
                } else {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if ((i4 & 2) != 0) {
                        jD = ((c0) i0Var.k(d0.f5512a)).d();
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i6 != 0) {
                        j6 = androidx.compose.ui.graphics.a0.f7014j;
                    } else {
                        j6 = j3;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        i8 = 2;
                    }
                    i10 = i5;
                    j7 = jD;
                    f5 = f3;
                    j8 = j6;
                }
                i0Var.t();
                hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8, 0, null, 26);
                androidx.compose.animation.core.i0 i0VarH3 = androidx.compose.animation.core.u1.h(null, i0Var, 1);
                androidx.compose.animation.core.x1 x1Var3 = androidx.compose.animation.core.c.f2489j;
                androidx.compose.animation.core.z zVar3 = androidx.compose.animation.core.a0.f2464d;
                f6 = f5;
                h0VarC = androidx.compose.animation.core.u1.c(i0VarH3, 0, 5, x1Var3, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6660, 0, zVar3, 2), null), null, i0Var, 33208, 16);
                h0VarB = androidx.compose.animation.core.u1.b(i0VarH3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 286.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, zVar3, 2), null), null, i0Var, 4536, 8);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new u(3);
                    i0Var.t0(objU);
                }
                h0VarB2 = androidx.compose.animation.core.u1.b(i0VarH3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU), null), null, i0Var, 4536, 8);
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new u(4);
                    i0Var.t0(objU2);
                }
                h0VarB3 = androidx.compose.animation.core.u1.b(i0VarH3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU2), null), null, i0Var, 4536, 8);
                i0Var = i0Var;
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.n2.o(androidx.compose.ui.semantics.r.b(qVar4, true, new androidx.activity.m0(10)), 40.0f);
                if ((i10 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zI3 = i0Var.i(hVar) | z2 | i0Var.g(h0VarC) | i0Var.g(h0VarB2) | i0Var.g(h0VarB3) | i0Var.g(h0VarB);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI3 | z3 | ((((i10 & 112) ^ 48) <= 32 && i0Var.f(j7)) || (i10 & 48) == 32);
                objU3 = i0Var.U();
                if (z4) {
                    f7 = f6;
                    j9 = j7;
                    objU3 = new Function1() { // from class: androidx.compose.material.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                            long j10 = j8;
                            androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                            t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                            float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                            float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                            androidx.compose.runtime.y2 y2Var = h0VarB3;
                            t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU3);
                } else {
                    f7 = f6;
                    j9 = j7;
                    objU3 = new Function1() { // from class: androidx.compose.material.o2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                            long j10 = j8;
                            androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                            t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                            float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                            float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                            androidx.compose.runtime.y2 y2Var = h0VarB3;
                            t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU3);
                }
                androidx.compose.foundation.f2.c(qVarO3, (Function1) objU3, i0Var, 0);
                qVar3 = qVar4;
                i9 = i8;
                j5 = j8;
                f4 = f7;
                j4 = j9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i9 = i8;
                j4 = jD;
                f4 = f3;
                j5 = j3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.p2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t2.a(qVar3, j4, f4, j5, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 3072;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                i8 = i2;
                if (i0Var.e(i8)) {
                }
                i5 |= i13;
            } else {
                i8 = i2;
            }
            i5 |= i13;
        } else {
            i8 = i2;
        }
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            i0Var.e0();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if ((i4 & 2) != 0) {
                    jD = ((c0) i0Var.k(d0.f5512a)).d();
                    i5 &= -113;
                }
                if (i12 != 0) {
                    f3 = 4.0f;
                }
                if (i6 != 0) {
                    j6 = androidx.compose.ui.graphics.a0.f7014j;
                } else {
                    j6 = j3;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    i8 = 2;
                }
                i10 = i5;
                j7 = jD;
                f5 = f3;
                j8 = j6;
            } else {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if ((i4 & 2) != 0) {
                    jD = ((c0) i0Var.k(d0.f5512a)).d();
                    i5 &= -113;
                }
                if (i12 != 0) {
                    f3 = 4.0f;
                }
                if (i6 != 0) {
                    j6 = androidx.compose.ui.graphics.a0.f7014j;
                } else {
                    j6 = j3;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    i8 = 2;
                }
                i10 = i5;
                j7 = jD;
                f5 = f3;
                j8 = j6;
            }
            i0Var.t();
            hVar = new androidx.compose.ui.graphics.drawscope.h(((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(f5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i8, 0, null, 26);
            androidx.compose.animation.core.i0 i0VarH4 = androidx.compose.animation.core.u1.h(null, i0Var, 1);
            androidx.compose.animation.core.x1 x1Var4 = androidx.compose.animation.core.c.f2489j;
            androidx.compose.animation.core.z zVar4 = androidx.compose.animation.core.a0.f2464d;
            f6 = f5;
            h0VarC = androidx.compose.animation.core.u1.c(i0VarH4, 0, 5, x1Var4, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(6660, 0, zVar4, 2), null), null, i0Var, 33208, 16);
            h0VarB = androidx.compose.animation.core.u1.b(i0VarH4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 286.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, zVar4, 2), null), null, i0Var, 4536, 8);
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new u(3);
                i0Var.t0(objU);
            }
            h0VarB2 = androidx.compose.animation.core.u1.b(i0VarH4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU), null), null, i0Var, 4536, 8);
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new u(4);
                i0Var.t0(objU2);
            }
            h0VarB3 = androidx.compose.animation.core.u1.b(i0VarH4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 290.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.e((Function1) objU2), null), null, i0Var, 4536, 8);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.n2.o(androidx.compose.ui.semantics.r.b(qVar4, true, new androidx.activity.m0(10)), 40.0f);
            if ((i10 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zI4 = i0Var.i(hVar) | z2 | i0Var.g(h0VarC) | i0Var.g(h0VarB2) | i0Var.g(h0VarB3) | i0Var.g(h0VarB);
            if ((i10 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zI4 | z3 | ((((i10 & 112) ^ 48) <= 32 && i0Var.f(j7)) || (i10 & 48) == 32);
            objU3 = i0Var.U();
            if (z4) {
                f7 = f6;
                j9 = j7;
                objU3 = new Function1() { // from class: androidx.compose.material.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        long j10 = j8;
                        androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                        t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                        float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                        androidx.compose.runtime.y2 y2Var = h0VarB3;
                        t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU3);
            } else {
                f7 = f6;
                j9 = j7;
                objU3 = new Function1() { // from class: androidx.compose.material.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        long j10 = j8;
                        androidx.compose.ui.graphics.drawscope.h hVar2 = hVar;
                        t2.c(dVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, j10, hVar2);
                        float fIntValue = (((Number) h0VarC.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) h0VarB2.getValue()).floatValue();
                        androidx.compose.runtime.y2 y2Var = h0VarB3;
                        t2.c(dVar, ((Number) y2Var.getValue()).floatValue() + ((Number) h0VarB.getValue()).floatValue() + (fIntValue - 90.0f) + (hVar2.f7090c == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((f7 / 20.0f) * 57.29578f) / 2.0f), Math.max(Math.abs(fFloatValue - ((Number) y2Var.getValue()).floatValue()), 0.1f), j9, hVar2);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU3);
            }
            androidx.compose.foundation.f2.c(qVarO4, (Function1) objU3, i0Var, 0);
            qVar3 = qVar4;
            i9 = i8;
            j5 = j8;
            f4 = f7;
            j4 = j9;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            i9 = i8;
            j4 = jD;
            f4 = f3;
            j5 = j3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t2.a(qVar3, j4, f4, j5, i9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final float f2, final androidx.compose.ui.q qVar, final long j2, final long j3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-531984864);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.f(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.f(j3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        boolean z = true;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            int i5 = i3 & (-57345);
            i0Var.t();
            float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f3 = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f2;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 1, androidx.compose.ui.semantics.r.b(androidx.compose.ui.layout.f0.f(qVar, new i5(i4)), true, new u(5)));
            Float fValueOf = Float.valueOf(f3);
            if (Float.isNaN(f3)) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            }
            androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(androidx.compose.foundation.t.e(qVarM, fFloatValue), 240.0f, 4.0f);
            boolean zE = ((((i5 & 7168) ^ 3072) > 2048 && i0Var.f(j3)) || (i5 & 3072) == 2048) | i0Var.e(0) | i0Var.d(f3);
            if ((((i5 & 896) ^ 384) <= 256 || !i0Var.f(j2)) && (i5 & 384) != 256) {
                z = false;
            }
            boolean z2 = zE | z;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                final float f4 = f3;
                Function1 function1 = new Function1() { // from class: androidx.compose.material.q2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                        t2.d(dVar, 1.0f, j3, fIntBitsToFloat);
                        t2.d(dVar, f4, j2, fIntBitsToFloat);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function1);
                objU = function1;
            }
            androidx.compose.foundation.f2.c(qVarP, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t2.b(f2, qVar, j2, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.ui.graphics.drawscope.d dVar, float f2, float f3, long j2, androidx.compose.ui.graphics.drawscope.h hVar) {
        float f4 = hVar.f7089a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) - (2.0f * f4);
        androidx.compose.ui.graphics.drawscope.d.q0(dVar, j2, f2, f3, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
    }

    public static final void d(androidx.compose.ui.graphics.drawscope.d dVar, float f2, long j2, float f3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f;
        boolean z = dVar.getLayoutDirection() == LayoutDirection.Ltr;
        float f4 = (z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f - f2) * fIntBitsToFloat;
        dVar.w(j2, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits((z ? f2 : 1.0f) * fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (496 & 8) != 0 ? 0.0f : f3, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
    }
}
