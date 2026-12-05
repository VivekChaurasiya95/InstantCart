package androidx.compose.foundation;

import android.view.KeyEvent;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:101:0x011b  */
    /* JADX WARN: Code duplicated, block: B:102:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0126  */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0182  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x010f  */
    public static final void a(final androidx.compose.ui.graphics.painter.c cVar, final String str, androidx.compose.ui.q qVar, androidx.compose.ui.c cVar2, androidx.compose.ui.layout.p pVar, float f2, androidx.compose.ui.graphics.b0 b0Var, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        int i6;
        int i7;
        androidx.compose.ui.layout.p pVar2;
        int i8;
        int i9;
        float f3;
        int i10;
        int i11;
        androidx.compose.ui.graphics.b0 b0Var2;
        int i12;
        int i13;
        int i14;
        boolean z;
        final androidx.compose.ui.q qVar3;
        final androidx.compose.ui.layout.p pVar3;
        final float f4;
        final androidx.compose.ui.graphics.b0 b0Var3;
        final androidx.compose.ui.c cVar3;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVarB;
        androidx.compose.ui.q qVar4;
        androidx.compose.ui.c cVar4;
        androidx.compose.ui.layout.p pVar4;
        float f5;
        androidx.compose.ui.graphics.b0 b0Var4;
        androidx.compose.runtime.w0 w0Var;
        Object objU;
        Function0 function0;
        boolean z2;
        Object objU2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1142754848);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        int i15 = i3 & 4;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    if (i0Var.g(cVar2)) {
                        i6 = Barcode.FORMAT_PDF417;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        pVar2 = pVar;
                        if (i0Var.g(pVar2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            f3 = f2;
                            if (i0Var.d(f3)) {
                                i10 = 131072;
                            } else {
                                i10 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 64;
                        if (i11 != 0) {
                            if ((1572864 & i2) == 0) {
                                b0Var2 = b0Var;
                                if (i0Var.g(b0Var2)) {
                                    i12 = 1048576;
                                } else {
                                    i12 = 524288;
                                }
                                i4 |= i12;
                            }
                            i13 = i4;
                            i14 = 1;
                            if ((i4 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i0Var.Z(i13 & 1, z)) {
                                qVarB = androidx.compose.ui.n.b;
                                if (i15 != 0) {
                                    qVar4 = qVarB;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i5 != 0) {
                                    cVar4 = androidx.compose.ui.b.f6882e;
                                } else {
                                    cVar4 = cVar2;
                                }
                                if (i7 != 0) {
                                    pVar4 = androidx.compose.ui.layout.o.b;
                                } else {
                                    pVar4 = pVar2;
                                }
                                if (i9 != 0) {
                                    f5 = 1.0f;
                                } else {
                                    f5 = f3;
                                }
                                if (i11 != 0) {
                                    b0Var4 = null;
                                } else {
                                    b0Var4 = b0Var2;
                                }
                                w0Var = androidx.compose.runtime.l.f6605a;
                                if (str != null) {
                                    i0Var.j0(1899222916);
                                    if ((i13 & 112) == 32) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    objU2 = i0Var.U();
                                    if (z2 || objU2 == w0Var) {
                                        objU2 = new w(str, i14);
                                        i0Var.t0(objU2);
                                    }
                                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                    i0Var.s(false);
                                } else {
                                    i0Var.j0(1899381698);
                                    i0Var.s(false);
                                }
                                androidx.compose.ui.c cVar5 = cVar4;
                                androidx.compose.ui.q qVar5 = qVar4;
                                androidx.compose.ui.q qVarC = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar5, pVar4, f5, b0Var4, 2);
                                objU = i0Var.U();
                                if (objU == w0Var) {
                                    objU = d1.f3021a;
                                    i0Var.t0(objU);
                                }
                                androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
                                int iHashCode = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
                                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(true);
                                f4 = f5;
                                b0Var3 = b0Var4;
                                cVar3 = cVar5;
                                pVar3 = pVar4;
                                qVar3 = qVar5;
                            } else {
                                i0Var.c0();
                                qVar3 = qVar2;
                                pVar3 = pVar2;
                                f4 = f3;
                                b0Var3 = b0Var2;
                                cVar3 = cVar2;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i4 |= 1572864;
                        b0Var2 = b0Var;
                        i13 = i4;
                        i14 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i13 & 1, z)) {
                            qVarB = androidx.compose.ui.n.b;
                            if (i15 != 0) {
                                qVar4 = qVarB;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6882e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                pVar4 = androidx.compose.ui.layout.o.b;
                            } else {
                                pVar4 = pVar2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (str != null) {
                                i0Var.j0(1899222916);
                                if ((i13 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objU2 = i0Var.U();
                                if (z2) {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                } else {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                }
                                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(1899381698);
                                i0Var.s(false);
                            }
                            androidx.compose.ui.c cVar6 = cVar4;
                            androidx.compose.ui.q qVar6 = qVar4;
                            androidx.compose.ui.q qVarC2 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar6, pVar4, f5, b0Var4, 2);
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = d1.f3021a;
                                i0Var.t0(objU);
                            }
                            androidx.compose.ui.layout.z0 z0Var2 = (androidx.compose.ui.layout.z0) objU;
                            int iHashCode2 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC2);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0Var2, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(true);
                            f4 = f5;
                            b0Var3 = b0Var4;
                            cVar3 = cVar6;
                            pVar3 = pVar4;
                            qVar3 = qVar6;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            pVar3 = pVar2;
                            f4 = f3;
                            b0Var3 = b0Var2;
                            cVar3 = cVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 196608;
                    f3 = f2;
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            b0Var2 = b0Var;
                            if (i0Var.g(b0Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        i14 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i13 & 1, z)) {
                            qVarB = androidx.compose.ui.n.b;
                            if (i15 != 0) {
                                qVar4 = qVarB;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6882e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                pVar4 = androidx.compose.ui.layout.o.b;
                            } else {
                                pVar4 = pVar2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (str != null) {
                                i0Var.j0(1899222916);
                                if ((i13 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objU2 = i0Var.U();
                                if (z2) {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                } else {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                }
                                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(1899381698);
                                i0Var.s(false);
                            }
                            androidx.compose.ui.c cVar7 = cVar4;
                            androidx.compose.ui.q qVar7 = qVar4;
                            androidx.compose.ui.q qVarC3 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar7, pVar4, f5, b0Var4, 2);
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = d1.f3021a;
                                i0Var.t0(objU);
                            }
                            androidx.compose.ui.layout.z0 z0Var3 = (androidx.compose.ui.layout.z0) objU;
                            int iHashCode3 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC3);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0Var3, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(true);
                            f4 = f5;
                            b0Var3 = b0Var4;
                            cVar3 = cVar7;
                            pVar3 = pVar4;
                            qVar3 = qVar7;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            pVar3 = pVar2;
                            f4 = f3;
                            b0Var3 = b0Var2;
                            cVar3 = cVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    b0Var2 = b0Var;
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar8 = cVar4;
                        androidx.compose.ui.q qVar8 = qVar4;
                        androidx.compose.ui.q qVarC4 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar8, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var4 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode4 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC4);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var4, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar8;
                        pVar3 = pVar4;
                        qVar3 = qVar8;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                pVar2 = pVar;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (i0Var.d(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            b0Var2 = b0Var;
                            if (i0Var.g(b0Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        i14 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i13 & 1, z)) {
                            qVarB = androidx.compose.ui.n.b;
                            if (i15 != 0) {
                                qVar4 = qVarB;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6882e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                pVar4 = androidx.compose.ui.layout.o.b;
                            } else {
                                pVar4 = pVar2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (str != null) {
                                i0Var.j0(1899222916);
                                if ((i13 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objU2 = i0Var.U();
                                if (z2) {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                } else {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                }
                                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(1899381698);
                                i0Var.s(false);
                            }
                            androidx.compose.ui.c cVar9 = cVar4;
                            androidx.compose.ui.q qVar9 = qVar4;
                            androidx.compose.ui.q qVarC5 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar9, pVar4, f5, b0Var4, 2);
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = d1.f3021a;
                                i0Var.t0(objU);
                            }
                            androidx.compose.ui.layout.z0 z0Var5 = (androidx.compose.ui.layout.z0) objU;
                            int iHashCode5 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarC5);
                            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0Var5, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(true);
                            f4 = f5;
                            b0Var3 = b0Var4;
                            cVar3 = cVar9;
                            pVar3 = pVar4;
                            qVar3 = qVar9;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            pVar3 = pVar2;
                            f4 = f3;
                            b0Var3 = b0Var2;
                            cVar3 = cVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    b0Var2 = b0Var;
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar10 = cVar4;
                        androidx.compose.ui.q qVar10 = qVar4;
                        androidx.compose.ui.q qVarC6 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar10, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var6 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode6 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarC6);
                        androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var6, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM6, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD6, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar10;
                        pVar3 = pVar4;
                        qVar3 = qVar10;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar11 = cVar4;
                        androidx.compose.ui.q qVar11 = qVar4;
                        androidx.compose.ui.q qVarC7 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar11, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var7 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode7 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarC7);
                        androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var7, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM7, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar11;
                        pVar3 = pVar4;
                        qVar3 = qVar11;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar12 = cVar4;
                    androidx.compose.ui.q qVar12 = qVar4;
                    androidx.compose.ui.q qVarC8 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar12, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var8 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode8 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarC8);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var8, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM8, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar12;
                    pVar3 = pVar4;
                    qVar3 = qVar12;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    pVar2 = pVar;
                    if (i0Var.g(pVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (i0Var.d(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            b0Var2 = b0Var;
                            if (i0Var.g(b0Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        i14 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i13 & 1, z)) {
                            qVarB = androidx.compose.ui.n.b;
                            if (i15 != 0) {
                                qVar4 = qVarB;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6882e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                pVar4 = androidx.compose.ui.layout.o.b;
                            } else {
                                pVar4 = pVar2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (str != null) {
                                i0Var.j0(1899222916);
                                if ((i13 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objU2 = i0Var.U();
                                if (z2) {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                } else {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                }
                                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(1899381698);
                                i0Var.s(false);
                            }
                            androidx.compose.ui.c cVar13 = cVar4;
                            androidx.compose.ui.q qVar13 = qVar4;
                            androidx.compose.ui.q qVarC9 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar13, pVar4, f5, b0Var4, 2);
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = d1.f3021a;
                                i0Var.t0(objU);
                            }
                            androidx.compose.ui.layout.z0 z0Var9 = (androidx.compose.ui.layout.z0) objU;
                            int iHashCode9 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarC9);
                            androidx.compose.runtime.internal.k kVarM9 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0Var9, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM9, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD9, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode9), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(true);
                            f4 = f5;
                            b0Var3 = b0Var4;
                            cVar3 = cVar13;
                            pVar3 = pVar4;
                            qVar3 = qVar13;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            pVar3 = pVar2;
                            f4 = f3;
                            b0Var3 = b0Var2;
                            cVar3 = cVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    b0Var2 = b0Var;
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar14 = cVar4;
                        androidx.compose.ui.q qVar14 = qVar4;
                        androidx.compose.ui.q qVarC10 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar14, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var10 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode10 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarC10);
                        androidx.compose.runtime.internal.k kVarM10 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var10, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM10, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD10, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode10), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar14;
                        pVar3 = pVar4;
                        qVar3 = qVar14;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar15 = cVar4;
                        androidx.compose.ui.q qVar15 = qVar4;
                        androidx.compose.ui.q qVarC11 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar15, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var11 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode11 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var, qVarC11);
                        androidx.compose.runtime.internal.k kVarM11 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var11, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM11, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD11, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar15;
                        pVar3 = pVar4;
                        qVar3 = qVar15;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar16 = cVar4;
                    androidx.compose.ui.q qVar16 = qVar4;
                    androidx.compose.ui.q qVarC12 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar16, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var12 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode12 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var, qVarC12);
                    androidx.compose.runtime.internal.k kVarM12 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var12, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM12, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD12, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode12), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar16;
                    pVar3 = pVar4;
                    qVar3 = qVar16;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            pVar2 = pVar;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (i0Var.d(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar17 = cVar4;
                        androidx.compose.ui.q qVar17 = qVar4;
                        androidx.compose.ui.q qVarC13 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar17, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var13 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode13 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var, qVarC13);
                        androidx.compose.runtime.internal.k kVarM13 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var13, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM13, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD13, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode13), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar17;
                        pVar3 = pVar4;
                        qVar3 = qVar17;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar18 = cVar4;
                    androidx.compose.ui.q qVar18 = qVar4;
                    androidx.compose.ui.q qVarC14 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar18, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var14 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode14 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var, qVarC14);
                    androidx.compose.runtime.internal.k kVarM14 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var14, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM14, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD14, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode14), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar18;
                    pVar3 = pVar4;
                    qVar3 = qVar18;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    b0Var2 = b0Var;
                    if (i0Var.g(b0Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar19 = cVar4;
                    androidx.compose.ui.q qVar19 = qVar4;
                    androidx.compose.ui.q qVarC15 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar19, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var15 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode15 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var, qVarC15);
                    androidx.compose.runtime.internal.k kVarM15 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var15, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM15, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD15, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode15), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar19;
                    pVar3 = pVar4;
                    qVar3 = qVar19;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            b0Var2 = b0Var;
            i13 = i4;
            i14 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i13 & 1, z)) {
                qVarB = androidx.compose.ui.n.b;
                if (i15 != 0) {
                    qVar4 = qVarB;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6882e;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                } else {
                    pVar4 = pVar2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(1899222916);
                    if ((i13 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU2 = i0Var.U();
                    if (z2) {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1899381698);
                    i0Var.s(false);
                }
                androidx.compose.ui.c cVar110 = cVar4;
                androidx.compose.ui.q qVar110 = qVar4;
                androidx.compose.ui.q qVarC16 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar110, pVar4, f5, b0Var4, 2);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = d1.f3021a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var16 = (androidx.compose.ui.layout.z0) objU;
                int iHashCode16 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var, qVarC16);
                androidx.compose.runtime.internal.k kVarM16 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var16, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM16, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD16, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode16), androidx.compose.ui.node.f.f7800j);
                i0Var.s(true);
                f4 = f5;
                b0Var3 = b0Var4;
                cVar3 = cVar110;
                pVar3 = pVar4;
                qVar3 = qVar110;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                pVar3 = pVar2;
                f4 = f3;
                b0Var3 = b0Var2;
                cVar3 = cVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        qVar2 = qVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                if (i0Var.g(cVar2)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    pVar2 = pVar;
                    if (i0Var.g(pVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (i0Var.d(f3)) {
                            i10 = 131072;
                        } else {
                            i10 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        if ((1572864 & i2) == 0) {
                            b0Var2 = b0Var;
                            if (i0Var.g(b0Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i4 |= i12;
                        }
                        i13 = i4;
                        i14 = 1;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i13 & 1, z)) {
                            qVarB = androidx.compose.ui.n.b;
                            if (i15 != 0) {
                                qVar4 = qVarB;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6882e;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                pVar4 = androidx.compose.ui.layout.o.b;
                            } else {
                                pVar4 = pVar2;
                            }
                            if (i9 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i11 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            w0Var = androidx.compose.runtime.l.f6605a;
                            if (str != null) {
                                i0Var.j0(1899222916);
                                if ((i13 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objU2 = i0Var.U();
                                if (z2) {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                } else {
                                    objU2 = new w(str, i14);
                                    i0Var.t0(objU2);
                                }
                                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(1899381698);
                                i0Var.s(false);
                            }
                            androidx.compose.ui.c cVar111 = cVar4;
                            androidx.compose.ui.q qVar111 = qVar4;
                            androidx.compose.ui.q qVarC17 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar111, pVar4, f5, b0Var4, 2);
                            objU = i0Var.U();
                            if (objU == w0Var) {
                                objU = d1.f3021a;
                                i0Var.t0(objU);
                            }
                            androidx.compose.ui.layout.z0 z0Var17 = (androidx.compose.ui.layout.z0) objU;
                            int iHashCode17 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var, qVarC17);
                            androidx.compose.runtime.internal.k kVarM17 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, z0Var17, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM17, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD17, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode17), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(true);
                            f4 = f5;
                            b0Var3 = b0Var4;
                            cVar3 = cVar111;
                            pVar3 = pVar4;
                            qVar3 = qVar111;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            pVar3 = pVar2;
                            f4 = f3;
                            b0Var3 = b0Var2;
                            cVar3 = cVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    b0Var2 = b0Var;
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar112 = cVar4;
                        androidx.compose.ui.q qVar112 = qVar4;
                        androidx.compose.ui.q qVarC18 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar112, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var18 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode18 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarC18);
                        androidx.compose.runtime.internal.k kVarM18 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var18, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM18, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD18, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode18), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar112;
                        pVar3 = pVar4;
                        qVar3 = qVar112;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar113 = cVar4;
                        androidx.compose.ui.q qVar113 = qVar4;
                        androidx.compose.ui.q qVarC19 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar113, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var19 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode19 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var, qVarC19);
                        androidx.compose.runtime.internal.k kVarM19 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var19, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM19, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD19, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode19), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar113;
                        pVar3 = pVar4;
                        qVar3 = qVar113;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar114 = cVar4;
                    androidx.compose.ui.q qVar114 = qVar4;
                    androidx.compose.ui.q qVarC110 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar114, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var110 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode110 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var, qVarC110);
                    androidx.compose.runtime.internal.k kVarM110 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var110, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM110, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD110, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode110), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar114;
                    pVar3 = pVar4;
                    qVar3 = qVar114;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            pVar2 = pVar;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (i0Var.d(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar115 = cVar4;
                        androidx.compose.ui.q qVar115 = qVar4;
                        androidx.compose.ui.q qVarC111 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar115, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var111 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode111 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var, qVarC111);
                        androidx.compose.runtime.internal.k kVarM111 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var111, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM111, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD111, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar115;
                        pVar3 = pVar4;
                        qVar3 = qVar115;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar116 = cVar4;
                    androidx.compose.ui.q qVar116 = qVar4;
                    androidx.compose.ui.q qVarC112 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar116, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var112 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode112 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD112 = androidx.compose.ui.j.d(i0Var, qVarC112);
                    androidx.compose.runtime.internal.k kVarM112 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var112, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM112, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD112, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode112), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar116;
                    pVar3 = pVar4;
                    qVar3 = qVar116;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    b0Var2 = b0Var;
                    if (i0Var.g(b0Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar117 = cVar4;
                    androidx.compose.ui.q qVar117 = qVar4;
                    androidx.compose.ui.q qVarC113 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar117, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var113 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode113 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD113 = androidx.compose.ui.j.d(i0Var, qVarC113);
                    androidx.compose.runtime.internal.k kVarM113 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var113, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM113, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD113, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode113), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar117;
                    pVar3 = pVar4;
                    qVar3 = qVar117;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            b0Var2 = b0Var;
            i13 = i4;
            i14 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i13 & 1, z)) {
                qVarB = androidx.compose.ui.n.b;
                if (i15 != 0) {
                    qVar4 = qVarB;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6882e;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                } else {
                    pVar4 = pVar2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(1899222916);
                    if ((i13 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU2 = i0Var.U();
                    if (z2) {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1899381698);
                    i0Var.s(false);
                }
                androidx.compose.ui.c cVar118 = cVar4;
                androidx.compose.ui.q qVar118 = qVar4;
                androidx.compose.ui.q qVarC114 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar118, pVar4, f5, b0Var4, 2);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = d1.f3021a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var114 = (androidx.compose.ui.layout.z0) objU;
                int iHashCode114 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD114 = androidx.compose.ui.j.d(i0Var, qVarC114);
                androidx.compose.runtime.internal.k kVarM114 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var114, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM114, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD114, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode114), androidx.compose.ui.node.f.f7800j);
                i0Var.s(true);
                f4 = f5;
                b0Var3 = b0Var4;
                cVar3 = cVar118;
                pVar3 = pVar4;
                qVar3 = qVar118;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                pVar3 = pVar2;
                f4 = f3;
                b0Var3 = b0Var2;
                cVar3 = cVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                pVar2 = pVar;
                if (i0Var.g(pVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (i0Var.d(f3)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    if ((1572864 & i2) == 0) {
                        b0Var2 = b0Var;
                        if (i0Var.g(b0Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    i13 = i4;
                    i14 = 1;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i13 & 1, z)) {
                        qVarB = androidx.compose.ui.n.b;
                        if (i15 != 0) {
                            qVar4 = qVarB;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6882e;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            pVar4 = androidx.compose.ui.layout.o.b;
                        } else {
                            pVar4 = pVar2;
                        }
                        if (i9 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i11 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (str != null) {
                            i0Var.j0(1899222916);
                            if ((i13 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objU2 = i0Var.U();
                            if (z2) {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            } else {
                                objU2 = new w(str, i14);
                                i0Var.t0(objU2);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(1899381698);
                            i0Var.s(false);
                        }
                        androidx.compose.ui.c cVar119 = cVar4;
                        androidx.compose.ui.q qVar119 = qVar4;
                        androidx.compose.ui.q qVarC115 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar119, pVar4, f5, b0Var4, 2);
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = d1.f3021a;
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.layout.z0 z0Var115 = (androidx.compose.ui.layout.z0) objU;
                        int iHashCode115 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD115 = androidx.compose.ui.j.d(i0Var, qVarC115);
                        androidx.compose.runtime.internal.k kVarM115 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0Var115, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM115, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD115, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode115), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(true);
                        f4 = f5;
                        b0Var3 = b0Var4;
                        cVar3 = cVar119;
                        pVar3 = pVar4;
                        qVar3 = qVar119;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        pVar3 = pVar2;
                        f4 = f3;
                        b0Var3 = b0Var2;
                        cVar3 = cVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                b0Var2 = b0Var;
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar1110 = cVar4;
                    androidx.compose.ui.q qVar1110 = qVar4;
                    androidx.compose.ui.q qVarC116 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1110, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var116 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode116 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD116 = androidx.compose.ui.j.d(i0Var, qVarC116);
                    androidx.compose.runtime.internal.k kVarM116 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var116, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM116, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD116, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode116), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar1110;
                    pVar3 = pVar4;
                    qVar3 = qVar1110;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f3 = f2;
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    b0Var2 = b0Var;
                    if (i0Var.g(b0Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar1111 = cVar4;
                    androidx.compose.ui.q qVar1111 = qVar4;
                    androidx.compose.ui.q qVarC117 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1111, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var117 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode117 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD117 = androidx.compose.ui.j.d(i0Var, qVarC117);
                    androidx.compose.runtime.internal.k kVarM117 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var117, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM117, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD117, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode117), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar1111;
                    pVar3 = pVar4;
                    qVar3 = qVar1111;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            b0Var2 = b0Var;
            i13 = i4;
            i14 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i13 & 1, z)) {
                qVarB = androidx.compose.ui.n.b;
                if (i15 != 0) {
                    qVar4 = qVarB;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6882e;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                } else {
                    pVar4 = pVar2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(1899222916);
                    if ((i13 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU2 = i0Var.U();
                    if (z2) {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1899381698);
                    i0Var.s(false);
                }
                androidx.compose.ui.c cVar1112 = cVar4;
                androidx.compose.ui.q qVar1112 = qVar4;
                androidx.compose.ui.q qVarC118 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1112, pVar4, f5, b0Var4, 2);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = d1.f3021a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var118 = (androidx.compose.ui.layout.z0) objU;
                int iHashCode118 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD118 = androidx.compose.ui.j.d(i0Var, qVarC118);
                androidx.compose.runtime.internal.k kVarM118 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var118, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM118, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD118, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode118), androidx.compose.ui.node.f.f7800j);
                i0Var.s(true);
                f4 = f5;
                b0Var3 = b0Var4;
                cVar3 = cVar1112;
                pVar3 = pVar4;
                qVar3 = qVar1112;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                pVar3 = pVar2;
                f4 = f3;
                b0Var3 = b0Var2;
                cVar3 = cVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        pVar2 = pVar;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f2;
                if (i0Var.d(f3)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i10;
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                if ((1572864 & i2) == 0) {
                    b0Var2 = b0Var;
                    if (i0Var.g(b0Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                i13 = i4;
                i14 = 1;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i13 & 1, z)) {
                    qVarB = androidx.compose.ui.n.b;
                    if (i15 != 0) {
                        qVar4 = qVarB;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6882e;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        pVar4 = androidx.compose.ui.layout.o.b;
                    } else {
                        pVar4 = pVar2;
                    }
                    if (i9 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i11 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (str != null) {
                        i0Var.j0(1899222916);
                        if ((i13 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objU2 = i0Var.U();
                        if (z2) {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        } else {
                            objU2 = new w(str, i14);
                            i0Var.t0(objU2);
                        }
                        qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1899381698);
                        i0Var.s(false);
                    }
                    androidx.compose.ui.c cVar1113 = cVar4;
                    androidx.compose.ui.q qVar1113 = qVar4;
                    androidx.compose.ui.q qVarC119 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1113, pVar4, f5, b0Var4, 2);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = d1.f3021a;
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.z0 z0Var119 = (androidx.compose.ui.layout.z0) objU;
                    int iHashCode119 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD119 = androidx.compose.ui.j.d(i0Var, qVarC119);
                    androidx.compose.runtime.internal.k kVarM119 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0Var119, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM119, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD119, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode119), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(true);
                    f4 = f5;
                    b0Var3 = b0Var4;
                    cVar3 = cVar1113;
                    pVar3 = pVar4;
                    qVar3 = qVar1113;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    pVar3 = pVar2;
                    f4 = f3;
                    b0Var3 = b0Var2;
                    cVar3 = cVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            b0Var2 = b0Var;
            i13 = i4;
            i14 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i13 & 1, z)) {
                qVarB = androidx.compose.ui.n.b;
                if (i15 != 0) {
                    qVar4 = qVarB;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6882e;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                } else {
                    pVar4 = pVar2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(1899222916);
                    if ((i13 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU2 = i0Var.U();
                    if (z2) {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1899381698);
                    i0Var.s(false);
                }
                androidx.compose.ui.c cVar1114 = cVar4;
                androidx.compose.ui.q qVar1114 = qVar4;
                androidx.compose.ui.q qVarC1110 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1114, pVar4, f5, b0Var4, 2);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = d1.f3021a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var1110 = (androidx.compose.ui.layout.z0) objU;
                int iHashCode1110 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1110 = androidx.compose.ui.j.d(i0Var, qVarC1110);
                androidx.compose.runtime.internal.k kVarM1110 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var1110, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1110, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1110, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1110), androidx.compose.ui.node.f.f7800j);
                i0Var.s(true);
                f4 = f5;
                b0Var3 = b0Var4;
                cVar3 = cVar1114;
                pVar3 = pVar4;
                qVar3 = qVar1114;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                pVar3 = pVar2;
                f4 = f3;
                b0Var3 = b0Var2;
                cVar3 = cVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 196608;
        f3 = f2;
        i11 = i3 & 64;
        if (i11 != 0) {
            if ((1572864 & i2) == 0) {
                b0Var2 = b0Var;
                if (i0Var.g(b0Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            i13 = i4;
            i14 = 1;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i13 & 1, z)) {
                qVarB = androidx.compose.ui.n.b;
                if (i15 != 0) {
                    qVar4 = qVarB;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6882e;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    pVar4 = androidx.compose.ui.layout.o.b;
                } else {
                    pVar4 = pVar2;
                }
                if (i9 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i11 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (str != null) {
                    i0Var.j0(1899222916);
                    if ((i13 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU2 = i0Var.U();
                    if (z2) {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new w(str, i14);
                        i0Var.t0(objU2);
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1899381698);
                    i0Var.s(false);
                }
                androidx.compose.ui.c cVar1115 = cVar4;
                androidx.compose.ui.q qVar1115 = qVar4;
                androidx.compose.ui.q qVarC1111 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1115, pVar4, f5, b0Var4, 2);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = d1.f3021a;
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.z0 z0Var1111 = (androidx.compose.ui.layout.z0) objU;
                int iHashCode1111 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1111 = androidx.compose.ui.j.d(i0Var, qVarC1111);
                androidx.compose.runtime.internal.k kVarM1111 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0Var1111, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1111, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1111, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111), androidx.compose.ui.node.f.f7800j);
                i0Var.s(true);
                f4 = f5;
                b0Var3 = b0Var4;
                cVar3 = cVar1115;
                pVar3 = pVar4;
                qVar3 = qVar1115;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                pVar3 = pVar2;
                f4 = f3;
                b0Var3 = b0Var2;
                cVar3 = cVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 1572864;
        b0Var2 = b0Var;
        i13 = i4;
        i14 = 1;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i13 & 1, z)) {
            qVarB = androidx.compose.ui.n.b;
            if (i15 != 0) {
                qVar4 = qVarB;
            } else {
                qVar4 = qVar2;
            }
            if (i5 != 0) {
                cVar4 = androidx.compose.ui.b.f6882e;
            } else {
                cVar4 = cVar2;
            }
            if (i7 != 0) {
                pVar4 = androidx.compose.ui.layout.o.b;
            } else {
                pVar4 = pVar2;
            }
            if (i9 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f3;
            }
            if (i11 != 0) {
                b0Var4 = null;
            } else {
                b0Var4 = b0Var2;
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (str != null) {
                i0Var.j0(1899222916);
                if ((i13 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU2 = i0Var.U();
                if (z2) {
                    objU2 = new w(str, i14);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new w(str, i14);
                    i0Var.t0(objU2);
                }
                qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU2);
                i0Var.s(false);
            } else {
                i0Var.j0(1899381698);
                i0Var.s(false);
            }
            androidx.compose.ui.c cVar1116 = cVar4;
            androidx.compose.ui.q qVar1116 = qVar4;
            androidx.compose.ui.q qVarC1112 = androidx.compose.ui.draw.n.c(androidx.compose.ui.draw.n.b(qVar4.then(qVarB)), cVar, cVar1116, pVar4, f5, b0Var4, 2);
            objU = i0Var.U();
            if (objU == w0Var) {
                objU = d1.f3021a;
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var1112 = (androidx.compose.ui.layout.z0) objU;
            int iHashCode1112 = Long.hashCode(i0Var.T);
            androidx.compose.ui.q qVarD1112 = androidx.compose.ui.j.d(i0Var, qVarC1112);
            androidx.compose.runtime.internal.k kVarM1112 = i0Var.m();
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var1112, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM1112, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD1112, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1112), androidx.compose.ui.node.f.f7800j);
            i0Var.s(true);
            f4 = f5;
            b0Var3 = b0Var4;
            cVar3 = cVar1116;
            pVar3 = pVar4;
            qVar3 = qVar1116;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            pVar3 = pVar2;
            f4 = f3;
            b0Var3 = b0Var2;
            cVar3 = cVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    p.a(cVar, str, qVar3, cVar3, pVar3, f4, b0Var3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(androidx.compose.ui.graphics.i iVar, String str, androidx.compose.ui.q qVar, androidx.compose.ui.layout.p pVar, androidx.compose.ui.graphics.q qVar2, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        if ((i3 & 16) != 0) {
            pVar = androidx.compose.ui.layout.o.b;
        }
        androidx.compose.ui.layout.p pVar2 = pVar;
        if ((i3 & 64) != 0) {
            qVar2 = null;
        }
        androidx.compose.ui.graphics.q qVar3 = qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        boolean zG = i0Var.g(iVar);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = in.swiggy.android.widget.list.label.di.a.b(iVar, 1);
            i0Var.t0(objU);
        }
        a((androidx.compose.ui.graphics.painter.a) objU, str, qVar, gVar, pVar2, 1.0f, qVar3, i0Var, (i2 & 112) | 8 | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2), 0);
    }

    public static androidx.compose.ui.q c(androidx.compose.ui.q qVar, androidx.compose.ui.graphics.w wVar, androidx.compose.ui.graphics.z0 z0Var, int i2) {
        if ((i2 & 2) != 0) {
            z0Var = androidx.compose.ui.graphics.i0.b;
        }
        return qVar.then(new o(0L, wVar, z0Var, androidx.compose.ui.platform.t1.a(), 1));
    }

    public static final androidx.compose.ui.q d(androidx.compose.ui.q qVar, long j2, androidx.compose.ui.graphics.z0 z0Var) {
        return qVar.then(new o(j2, null, z0Var, androidx.compose.ui.platform.t1.a(), 2));
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, float f2, long j2, androidx.compose.ui.graphics.z0 z0Var) {
        return g(qVar, f2, new androidx.compose.ui.graphics.b1(j2), z0Var);
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, float f2, androidx.compose.ui.graphics.w wVar, androidx.compose.ui.graphics.z0 z0Var) {
        return qVar.then(new b0(f2, wVar, z0Var));
    }

    public static final androidx.compose.ui.q h(androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, String str, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        androidx.compose.ui.q qVarA;
        if (h1Var != null) {
            qVarA = new d0(lVar, h1Var, false, z, str, kVar, function0);
        } else if (h1Var == null) {
            qVarA = new d0(lVar, null, false, z, str, kVar, function0);
        } else if (lVar != null) {
            qVarA = e1.b(lVar, h1Var).then(new d0(lVar, null, false, z, str, kVar, function0));
        } else {
            qVarA = androidx.compose.ui.j.a(androidx.compose.ui.n.b, androidx.compose.ui.platform.t1.a(), new f0(h1Var, z, str, kVar, function0));
        }
        return qVar.then(qVarA);
    }

    public static /* synthetic */ androidx.compose.ui.q i(androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, String str, androidx.compose.ui.semantics.k kVar, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return h(qVar, lVar, h1Var, z, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : kVar, function0);
    }

    public static androidx.compose.ui.q k(androidx.compose.ui.q qVar, boolean z, String str, androidx.compose.ui.semantics.k kVar, androidx.compose.foundation.interaction.l lVar, Function0 function0, int i2) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return qVar.then(new d0((i2 & 8) != 0 ? null : lVar, null, true, z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : kVar, function0));
    }

    public static androidx.compose.ui.q l(androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar, Function0 function0) {
        return qVar.then(new i0(lVar, function0));
    }

    public static final androidx.compose.ui.q m(androidx.compose.ui.q qVar, boolean z, androidx.compose.foundation.interaction.l lVar) {
        return qVar.then(z ? new r0(lVar) : androidx.compose.ui.n.b);
    }

    public static /* synthetic */ androidx.compose.ui.q n(androidx.compose.ui.q qVar, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return m(qVar, z, null);
    }

    public static final boolean o(KeyEvent keyEvent) {
        long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
        int i2 = androidx.compose.ui.input.key.a.O;
        return androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.F()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.L()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.S()) || androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.V());
    }

    public static final long p(long j2, float f2) {
        float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (j2 >> 32)) - f2);
        float fMax2 = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (j2 & 4294967295L)) - f2);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}
