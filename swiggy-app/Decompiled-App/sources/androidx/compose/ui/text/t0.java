package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f8674a = com.google.android.gms.dynamite.f.o0(14);
    public static final long b = com.google.android.gms.dynamite.f.o0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8675c = androidx.compose.ui.graphics.a0.f7014j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.ui.text.style.n f8676d;

    static {
        long j2 = androidx.compose.ui.graphics.a0.b;
        f8676d = j2 != 16 ? new androidx.compose.ui.text.style.c(j2) : androidx.compose.ui.text.style.m.f8664a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0172  */
    /* JADX WARN: Code duplicated, block: B:103:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x0187  */
    /* JADX WARN: Code duplicated, block: B:112:0x018c  */
    /* JADX WARN: Code duplicated, block: B:113:0x018f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0193  */
    /* JADX WARN: Code duplicated, block: B:116:0x0196  */
    /* JADX WARN: Code duplicated, block: B:118:0x019a  */
    /* JADX WARN: Code duplicated, block: B:119:0x019d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:133:0x01be  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01db  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:86:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:93:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x0154  */
    /* JADX WARN: Code duplicated, block: B:99:0x0170 A[DONT_INVERT] */
    public static final s0 a(s0 s0Var, long j2, androidx.compose.ui.graphics.w wVar, float f2, long j3, androidx.compose.ui.text.font.t tVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.i iVar, String str, long j4, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.o oVar, androidx.compose.ui.text.intl.b bVar, long j5, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.y0 y0Var, g0 g0Var, androidx.compose.ui.graphics.drawscope.e eVar) {
        androidx.compose.ui.text.style.a aVar2;
        g0 g0Var2;
        androidx.compose.ui.graphics.drawscope.e eVar2;
        androidx.compose.ui.text.style.m mVar;
        androidx.compose.ui.text.style.n cVar;
        androidx.compose.ui.text.style.n nVar;
        boolean z;
        long j6;
        androidx.compose.ui.text.font.t tVar2;
        androidx.compose.ui.text.font.p pVar2;
        androidx.compose.ui.text.style.o oVar2;
        androidx.compose.ui.text.intl.b bVar2;
        long j7;
        androidx.compose.ui.text.style.k kVar2;
        androidx.compose.ui.graphics.y0 y0Var2;
        g0 g0Var3;
        long jZ;
        androidx.compose.ui.text.font.q qVar2 = qVar;
        androidx.compose.ui.text.font.i iVar2 = iVar;
        String str2 = str;
        long j8 = j4;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        long j9 = j3 & 1095216660480L;
        if ((j9 == 0 || androidx.compose.ui.unit.o.a(j3, s0Var.b)) && ((wVar != null || j2 == 16 || androidx.compose.ui.graphics.a0.d(j2, s0Var.f8633a.b())) && ((pVar == null || pVar.equals(s0Var.f8635d)) && ((tVar == null || tVar.equals(s0Var.f8634c)) && ((iVar2 == null || iVar2 == s0Var.f8637f) && (((j8 & 1095216660480L) == 0 || androidx.compose.ui.unit.o.a(j8, s0Var.f8639h)) && ((kVar == null || kVar.equals(s0Var.f8644m)) && Intrinsics.e(wVar, s0Var.f8633a.c()) && ((wVar == null || f2 == s0Var.f8633a.a()) && ((qVar2 == null || qVar2.equals(s0Var.f8636e)) && (str2 == null || str2.equals(s0Var.f8638g))))))))))) {
            if (aVar != null) {
                aVar2 = aVar;
                if (aVar2.equals(s0Var.f8640i)) {
                }
                mVar = androidx.compose.ui.text.style.m.f8664a;
                if (wVar != null) {
                    if (wVar instanceof androidx.compose.ui.graphics.b1) {
                        jZ = in.swiggy.android.widget.grid.meals.view.di.a.z(((androidx.compose.ui.graphics.b1) wVar).f7023a, f2);
                        if (jZ != 16) {
                            cVar = new androidx.compose.ui.text.style.c(jZ);
                        } else {
                            cVar = mVar;
                        }
                    } else {
                        if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        cVar = new androidx.compose.ui.text.style.b((androidx.compose.ui.graphics.x0) wVar, f2);
                    }
                } else if (j2 != 16) {
                    cVar = new androidx.compose.ui.text.style.c(j2);
                } else {
                    cVar = mVar;
                }
                nVar = s0Var.f8633a;
                nVar.getClass();
                z = cVar instanceof androidx.compose.ui.text.style.b;
                if (!z && (nVar instanceof androidx.compose.ui.text.style.b)) {
                    androidx.compose.ui.text.style.b bVar3 = (androidx.compose.ui.text.style.b) cVar;
                    cVar = new androidx.compose.ui.text.style.b(bVar3.f8646a, in.swiggy.android.widget.grid.meals.view.di.a.g(bVar3.b, new androidx.compose.foundation.relocation.b(nVar, 11)));
                } else if ((z || (nVar instanceof androidx.compose.ui.text.style.b)) && ((!z && (nVar instanceof androidx.compose.ui.text.style.b)) || cVar.equals(mVar))) {
                }
                if (iVar2 == null) {
                    iVar2 = s0Var.f8637f;
                }
                if (j9 == 0) {
                    j6 = s0Var.b;
                } else {
                    j6 = j3;
                }
                if (tVar == null) {
                    tVar2 = s0Var.f8634c;
                } else {
                    tVar2 = tVar;
                }
                if (pVar == null) {
                    pVar2 = s0Var.f8635d;
                } else {
                    pVar2 = pVar;
                }
                if (qVar2 == null) {
                    qVar2 = s0Var.f8636e;
                }
                if (str2 == null) {
                    str2 = s0Var.f8638g;
                }
                if ((j8 & 1095216660480L) == 0) {
                    j8 = s0Var.f8639h;
                }
                if (aVar2 == null) {
                    aVar2 = s0Var.f8640i;
                }
                if (oVar == null) {
                    oVar2 = s0Var.f8641j;
                } else {
                    oVar2 = oVar;
                }
                if (bVar == null) {
                    bVar2 = s0Var.f8642k;
                } else {
                    bVar2 = bVar;
                }
                if (j5 != 16) {
                    j7 = j5;
                } else {
                    j7 = s0Var.f8643l;
                }
                long j10 = j7;
                if (kVar == null) {
                    kVar2 = s0Var.f8644m;
                } else {
                    kVar2 = kVar;
                }
                if (y0Var == null) {
                    y0Var2 = s0Var.n;
                } else {
                    y0Var2 = y0Var;
                }
                androidx.compose.ui.text.style.k kVar3 = kVar2;
                g0Var3 = s0Var.o;
                if (g0Var3 == null) {
                    g0Var3 = g0Var2;
                }
                if (eVar2 == null) {
                    eVar2 = s0Var.p;
                }
                return new s0(cVar, j6, tVar2, pVar2, qVar2, iVar2, str2, j8, aVar2, oVar2, bVar2, j10, kVar3, y0Var2, g0Var3, eVar2);
            }
            aVar2 = aVar;
            if (oVar == null || oVar.equals(s0Var.f8641j)) {
                if (bVar == null || bVar.equals(s0Var.f8642k)) {
                    if (j5 == 16 || androidx.compose.ui.graphics.a0.d(j5, s0Var.f8643l)) {
                        if (y0Var == null || y0Var.equals(s0Var.n)) {
                            g0Var2 = g0Var;
                            if (g0Var2 == null || g0Var2.equals(s0Var.o)) {
                                eVar2 = eVar;
                                if (eVar2 == null || eVar2.equals(s0Var.p)) {
                                    return s0Var;
                                }
                            }
                        }
                        eVar2 = eVar;
                    }
                    g0Var2 = g0Var;
                    eVar2 = eVar;
                }
            }
            mVar = androidx.compose.ui.text.style.m.f8664a;
            if (wVar != null) {
                if (wVar instanceof androidx.compose.ui.graphics.b1) {
                    jZ = in.swiggy.android.widget.grid.meals.view.di.a.z(((androidx.compose.ui.graphics.b1) wVar).f7023a, f2);
                    if (jZ != 16) {
                        cVar = new androidx.compose.ui.text.style.c(jZ);
                    } else {
                        cVar = mVar;
                    }
                } else {
                    if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    cVar = new androidx.compose.ui.text.style.b((androidx.compose.ui.graphics.x0) wVar, f2);
                }
            } else if (j2 != 16) {
                cVar = new androidx.compose.ui.text.style.c(j2);
            } else {
                cVar = mVar;
            }
            nVar = s0Var.f8633a;
            nVar.getClass();
            z = cVar instanceof androidx.compose.ui.text.style.b;
            if (!z) {
                cVar = z ? nVar : nVar;
            } else if (z) {
            }
            if (iVar2 == null) {
                iVar2 = s0Var.f8637f;
            }
            if (j9 == 0) {
                j6 = s0Var.b;
            } else {
                j6 = j3;
            }
            if (tVar == null) {
                tVar2 = s0Var.f8634c;
            } else {
                tVar2 = tVar;
            }
            if (pVar == null) {
                pVar2 = s0Var.f8635d;
            } else {
                pVar2 = pVar;
            }
            if (qVar2 == null) {
                qVar2 = s0Var.f8636e;
            }
            if (str2 == null) {
                str2 = s0Var.f8638g;
            }
            if ((j8 & 1095216660480L) == 0) {
                j8 = s0Var.f8639h;
            }
            if (aVar2 == null) {
                aVar2 = s0Var.f8640i;
            }
            if (oVar == null) {
                oVar2 = s0Var.f8641j;
            } else {
                oVar2 = oVar;
            }
            if (bVar == null) {
                bVar2 = s0Var.f8642k;
            } else {
                bVar2 = bVar;
            }
            if (j5 != 16) {
                j7 = j5;
            } else {
                j7 = s0Var.f8643l;
            }
            long j11 = j7;
            if (kVar == null) {
                kVar2 = s0Var.f8644m;
            } else {
                kVar2 = kVar;
            }
            if (y0Var == null) {
                y0Var2 = s0Var.n;
            } else {
                y0Var2 = y0Var;
            }
            androidx.compose.ui.text.style.k kVar4 = kVar2;
            g0Var3 = s0Var.o;
            if (g0Var3 == null) {
                g0Var3 = g0Var2;
            }
            if (eVar2 == null) {
                eVar2 = s0Var.p;
            }
            return new s0(cVar, j6, tVar2, pVar2, qVar2, iVar2, str2, j8, aVar2, oVar2, bVar2, j11, kVar4, y0Var2, g0Var3, eVar2);
        }
        aVar2 = aVar;
        g0Var2 = g0Var;
        eVar2 = eVar;
        mVar = androidx.compose.ui.text.style.m.f8664a;
        if (wVar != null) {
            if (wVar instanceof androidx.compose.ui.graphics.b1) {
                jZ = in.swiggy.android.widget.grid.meals.view.di.a.z(((androidx.compose.ui.graphics.b1) wVar).f7023a, f2);
                if (jZ != 16) {
                    cVar = new androidx.compose.ui.text.style.c(jZ);
                } else {
                    cVar = mVar;
                }
            } else {
                if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                cVar = new androidx.compose.ui.text.style.b((androidx.compose.ui.graphics.x0) wVar, f2);
            }
        } else if (j2 != 16) {
            cVar = new androidx.compose.ui.text.style.c(j2);
        } else {
            cVar = mVar;
        }
        nVar = s0Var.f8633a;
        nVar.getClass();
        z = cVar instanceof androidx.compose.ui.text.style.b;
        if (!z) {
            if (z) {
            }
        } else if (z) {
        }
        if (iVar2 == null) {
            iVar2 = s0Var.f8637f;
        }
        if (j9 == 0) {
            j6 = s0Var.b;
        } else {
            j6 = j3;
        }
        if (tVar == null) {
            tVar2 = s0Var.f8634c;
        } else {
            tVar2 = tVar;
        }
        if (pVar == null) {
            pVar2 = s0Var.f8635d;
        } else {
            pVar2 = pVar;
        }
        if (qVar2 == null) {
            qVar2 = s0Var.f8636e;
        }
        if (str2 == null) {
            str2 = s0Var.f8638g;
        }
        if ((j8 & 1095216660480L) == 0) {
            j8 = s0Var.f8639h;
        }
        if (aVar2 == null) {
            aVar2 = s0Var.f8640i;
        }
        if (oVar == null) {
            oVar2 = s0Var.f8641j;
        } else {
            oVar2 = oVar;
        }
        if (bVar == null) {
            bVar2 = s0Var.f8642k;
        } else {
            bVar2 = bVar;
        }
        if (j5 != 16) {
            j7 = j5;
        } else {
            j7 = s0Var.f8643l;
        }
        long j12 = j7;
        if (kVar == null) {
            kVar2 = s0Var.f8644m;
        } else {
            kVar2 = kVar;
        }
        if (y0Var == null) {
            y0Var2 = s0Var.n;
        } else {
            y0Var2 = y0Var;
        }
        androidx.compose.ui.text.style.k kVar5 = kVar2;
        g0Var3 = s0Var.o;
        if (g0Var3 == null) {
            g0Var3 = g0Var2;
        }
        if (eVar2 == null) {
            eVar2 = s0Var.p;
        }
        return new s0(cVar, j6, tVar2, pVar2, qVar2, iVar2, str2, j8, aVar2, oVar2, bVar2, j12, kVar5, y0Var2, g0Var3, eVar2);
    }

    public static final Object b(float f2, Object obj, Object obj2) {
        return ((double) f2) < 0.5d ? obj : obj2;
    }

    public static final long c(float f2, long j2, long j3) {
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        long j4 = j2 & 1095216660480L;
        if (j4 != 0) {
            long j5 = 1095216660480L & j3;
            if (j5 != 0) {
                if (j4 == 0 || j5 == 0) {
                    androidx.compose.ui.unit.j.a("Cannot perform operation for Unspecified type.");
                }
                if (!androidx.compose.ui.unit.p.a(androidx.compose.ui.unit.o.b(j2), androidx.compose.ui.unit.o.b(j3))) {
                    androidx.compose.ui.unit.j.a("Cannot perform operation for " + ((Object) androidx.compose.ui.unit.p.b(androidx.compose.ui.unit.o.b(j2))) + " and " + ((Object) androidx.compose.ui.unit.p.b(androidx.compose.ui.unit.o.b(j3))));
                }
                return com.google.android.gms.dynamite.f.F0(j4, in.swiggy.android.widget.list.expandable.cta.di.a.H(androidx.compose.ui.unit.o.c(j2), androidx.compose.ui.unit.o.c(j3), f2));
            }
        }
        return ((androidx.compose.ui.unit.o) b(f2, new androidx.compose.ui.unit.o(j2), new androidx.compose.ui.unit.o(j3))).f8740a;
    }
}
