package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends n {
    public e[] e1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public int L0 = -1;
    public int M0 = -1;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public float R0 = 0.5f;
    public float S0 = 0.5f;
    public int T0 = 0;
    public int U0 = 0;
    public int V0 = 2;
    public int W0 = 2;
    public int X0 = 0;
    public int Y0 = -1;
    public int Z0 = 0;
    public final ArrayList a1 = new ArrayList();
    public e[] b1 = null;
    public e[] c1 = null;
    public int[] d1 = null;
    public int f1 = 0;

    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.constraintlayout.core.widgets.n
    public final void Y(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        g gVar;
        char c2;
        int i11;
        int i12;
        int i13;
        int iCeil;
        Object obj;
        e eVar;
        int i14;
        int i15;
        int i16;
        int i17;
        if (this.v0 > 0) {
            e eVar2 = this.V;
            androidx.constraintlayout.core.widgets.analyzer.c cVar = eVar2 != null ? ((f) eVar2).y0 : null;
            if (cVar == null) {
                this.D0 = 0;
                this.E0 = 0;
                this.C0 = false;
                return;
            }
            for (int i18 = 0; i18 < this.v0; i18++) {
                e eVar3 = this.u0[i18];
                if (eVar3 != null && !(eVar3 instanceof j)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL = eVar3.l(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL2 = eVar3.l(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourL != constraintWidget$DimensionBehaviour || eVar3.s == 1 || constraintWidget$DimensionBehaviourL2 != constraintWidget$DimensionBehaviour || eVar3.t == 1) {
                        if (constraintWidget$DimensionBehaviourL == constraintWidget$DimensionBehaviour) {
                            constraintWidget$DimensionBehaviourL = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }
                        if (constraintWidget$DimensionBehaviourL2 == constraintWidget$DimensionBehaviour) {
                            constraintWidget$DimensionBehaviourL2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }
                        androidx.constraintlayout.core.widgets.analyzer.b bVar = this.F0;
                        bVar.f9100a = constraintWidget$DimensionBehaviourL;
                        bVar.b = constraintWidget$DimensionBehaviourL2;
                        bVar.f9101c = eVar3.s();
                        bVar.f9102d = eVar3.m();
                        cVar.b(eVar3, bVar);
                        eVar3.S(bVar.f9103e);
                        eVar3.N(bVar.f9104f);
                        eVar3.K(bVar.f9105g);
                    }
                }
            }
        }
        int i19 = this.A0;
        int i20 = this.B0;
        int i21 = this.w0;
        int i22 = this.x0;
        int[] iArr2 = new int[2];
        int i23 = (i3 - i19) - i20;
        int i24 = this.Z0;
        if (i24 == 1) {
            i23 = (i5 - i21) - i22;
        }
        int i25 = i23;
        int i26 = this.H0;
        if (i24 == 0) {
            if (i26 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        } else {
            if (i26 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        }
        e[] eVarArr = this.u0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            i6 = this.v0;
            if (i27 >= i6) {
                break;
            }
            if (this.u0[i27].i0 == 8) {
                i28++;
            }
            i27++;
        }
        if (i28 > 0) {
            eVarArr = new e[i6 - i28];
            int i30 = 0;
            for (int i31 = 0; i31 < this.v0; i31++) {
                e eVar4 = this.u0[i31];
                if (eVar4.i0 != 8) {
                    eVarArr[i30] = eVar4;
                    i30++;
                }
            }
            i6 = i30;
        }
        e[] eVarArr2 = eVarArr;
        this.e1 = eVarArr2;
        this.f1 = i6;
        int i32 = this.X0;
        ArrayList arrayList = this.a1;
        if (i32 != 0) {
            c cVar2 = this.K;
            c cVar3 = this.J;
            i9 = i19;
            c cVar4 = this.L;
            c cVar5 = this.M;
            if (i32 == 1) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
                int i33 = this.Z0;
                if (i6 != 0) {
                    arrayList.clear();
                    g gVar2 = new g(this, i33, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(gVar2);
                    if (i33 == 0) {
                        i11 = 0;
                        int i34 = 0;
                        int i35 = 0;
                        while (i35 < i6) {
                            e eVar5 = eVarArr2[i35];
                            int iB0 = b0(eVar5, i25);
                            if (eVar5.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i11++;
                            }
                            int i36 = i11;
                            boolean z = (i34 == i25 || (this.T0 + i34) + iB0 > i25) && gVar2.b != null;
                            if (!z && i35 > 0 && (i13 = this.Y0) > 0 && i35 % i13 == 0) {
                                z = true;
                            }
                            if (z) {
                                gVar2 = new g(this, i33, this.J, this.K, this.L, this.M, i25);
                                gVar2.n = i35;
                                arrayList.add(gVar2);
                            } else {
                                if (i35 > 0) {
                                    i34 = this.T0 + iB0 + i34;
                                }
                                gVar2.a(eVar5);
                                i35++;
                                i11 = i36;
                            }
                            i34 = iB0;
                            gVar2.a(eVar5);
                            i35++;
                            i11 = i36;
                        }
                    } else {
                        i11 = 0;
                        int i37 = 0;
                        int i38 = 0;
                        while (i38 < i6) {
                            e eVar6 = eVarArr2[i38];
                            int iA0 = a0(eVar6, i25);
                            if (eVar6.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i11++;
                            }
                            int i39 = i11;
                            boolean z2 = (i37 == i25 || (this.U0 + i37) + iA0 > i25) && gVar2.b != null;
                            if (!z2 && i38 > 0 && (i12 = this.Y0) > 0 && i38 % i12 == 0) {
                                z2 = true;
                            }
                            if (z2) {
                                gVar2 = new g(this, i33, this.J, this.K, this.L, this.M, i25);
                                gVar2.n = i38;
                                arrayList.add(gVar2);
                            } else {
                                if (i38 > 0) {
                                    i37 = this.U0 + iA0 + i37;
                                }
                                gVar2.a(eVar6);
                                i38++;
                                i11 = i39;
                            }
                            i37 = iA0;
                            gVar2.a(eVar6);
                            i38++;
                            i11 = i39;
                        }
                    }
                    int size = arrayList.size();
                    int i40 = this.A0;
                    int i41 = this.w0;
                    int i42 = this.B0;
                    int i43 = this.x0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    boolean z3 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3;
                    if (i11 > 0 && z3) {
                        for (int i44 = 0; i44 < size; i44++) {
                            g gVar3 = (g) arrayList.get(i44);
                            if (i33 == 0) {
                                gVar3.e(i25 - gVar3.d());
                            } else {
                                gVar3.e(i25 - gVar3.c());
                            }
                        }
                    }
                    int i45 = i40;
                    int i46 = i41;
                    int i47 = i42;
                    int i48 = i43;
                    c cVar6 = cVar3;
                    c cVar7 = cVar2;
                    int iMax = 0;
                    int i49 = 0;
                    c cVar8 = cVar4;
                    c cVar9 = cVar5;
                    for (int i50 = 0; i50 < size; i50++) {
                        g gVar4 = (g) arrayList.get(i50);
                        if (i33 == 0) {
                            if (i50 < size - 1) {
                                cVar9 = ((g) arrayList.get(i50 + 1)).b.K;
                                i48 = 0;
                            } else {
                                i48 = this.x0;
                                cVar9 = cVar5;
                            }
                            c cVar10 = gVar4.b.M;
                            gVar4.f(i33, cVar6, cVar7, cVar8, cVar9, i45, i46, i47, i48, i25);
                            iMax = Math.max(iMax, gVar4.d());
                            int iC = gVar4.c() + i49;
                            if (i50 > 0) {
                                iC += this.U0;
                            }
                            i49 = iC;
                            cVar7 = cVar10;
                            i46 = 0;
                        } else {
                            if (i50 < size - 1) {
                                cVar8 = ((g) arrayList.get(i50 + 1)).b.J;
                                i47 = 0;
                            } else {
                                i47 = this.B0;
                                cVar8 = cVar4;
                            }
                            c cVar11 = gVar4.b.L;
                            gVar4.f(i33, cVar6, cVar7, cVar8, cVar9, i45, i46, i47, i48, i25);
                            int iD = gVar4.d() + iMax;
                            int iMax2 = Math.max(i49, gVar4.c());
                            if (i50 > 0) {
                                iD += this.T0;
                            }
                            i49 = iMax2;
                            iMax = iD;
                            cVar6 = cVar11;
                            i45 = 0;
                        }
                    }
                    iArr[0] = iMax;
                    iArr[1] = i49;
                }
            } else if (i32 == 2) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
                int i51 = this.Z0;
                int iCeil2 = this.Y0;
                if (i51 == 0) {
                    if (iCeil2 <= 0) {
                        int i52 = 0;
                        iCeil = 0;
                        for (int i53 = 0; i53 < i6; i53++) {
                            if (i53 > 0) {
                                i52 += this.T0;
                            }
                            e eVar7 = eVarArr2[i53];
                            if (eVar7 != null) {
                                int iB1 = b0(eVar7, i25) + i52;
                                if (iB1 > i25) {
                                    break;
                                }
                                iCeil++;
                                i52 = iB1;
                            }
                        }
                    } else {
                        iCeil = iCeil2;
                    }
                    iCeil2 = 0;
                } else {
                    if (iCeil2 <= 0) {
                        int i54 = 0;
                        int i55 = 0;
                        for (int i56 = 0; i56 < i6; i56++) {
                            if (i56 > 0) {
                                i54 += this.U0;
                            }
                            e eVar8 = eVarArr2[i56];
                            if (eVar8 != null) {
                                int iA1 = a0(eVar8, i25) + i54;
                                if (iA1 > i25) {
                                    break;
                                }
                                i55++;
                                i54 = iA1;
                            }
                        }
                        iCeil2 = i55;
                    }
                    iCeil = 0;
                }
                if (this.d1 == null) {
                    this.d1 = new int[2];
                }
                boolean z4 = (iCeil2 == 0 && i51 == 1) || (iCeil == 0 && i51 == 0);
                while (!z4) {
                    if (i51 == 0) {
                        iCeil2 = (int) Math.ceil(i6 / iCeil);
                    } else {
                        iCeil = (int) Math.ceil(i6 / iCeil2);
                    }
                    e[] eVarArr3 = this.c1;
                    if (eVarArr3 == null || eVarArr3.length < iCeil) {
                        obj = null;
                        this.c1 = new e[iCeil];
                    } else {
                        obj = null;
                        Arrays.fill(eVarArr3, (Object) null);
                    }
                    e[] eVarArr4 = this.b1;
                    if (eVarArr4 == null || eVarArr4.length < iCeil2) {
                        this.b1 = new e[iCeil2];
                    } else {
                        Arrays.fill(eVarArr4, obj);
                    }
                    for (int i57 = 0; i57 < iCeil; i57++) {
                        for (int i58 = 0; i58 < iCeil2; i58++) {
                            int i59 = (i58 * iCeil) + i57;
                            if (i51 == 1) {
                                i59 = (i57 * iCeil2) + i58;
                            }
                            if (i59 < eVarArr2.length && (eVar = eVarArr2[i59]) != null) {
                                int iB2 = b0(eVar, i25);
                                e eVar9 = this.c1[i57];
                                if (eVar9 == null || eVar9.s() < iB2) {
                                    this.c1[i57] = eVar;
                                }
                                int iA2 = a0(eVar, i25);
                                e eVar10 = this.b1[i58];
                                if (eVar10 == null || eVar10.m() < iA2) {
                                    this.b1[i58] = eVar;
                                }
                            }
                        }
                    }
                    int iB3 = 0;
                    for (int i60 = 0; i60 < iCeil; i60++) {
                        e eVar11 = this.c1[i60];
                        if (eVar11 != null) {
                            if (i60 > 0) {
                                iB3 += this.T0;
                            }
                            iB3 = b0(eVar11, i25) + iB3;
                        }
                    }
                    int iA3 = 0;
                    for (int i61 = 0; i61 < iCeil2; i61++) {
                        e eVar12 = this.b1[i61];
                        if (eVar12 != null) {
                            if (i61 > 0) {
                                iA3 += this.U0;
                            }
                            iA3 = a0(eVar12, i25) + iA3;
                        }
                    }
                    iArr[0] = iB3;
                    iArr[1] = iA3;
                    if (i51 == 0) {
                        if (iB3 <= i25 || iCeil <= 1) {
                            z4 = true;
                        } else {
                            iCeil--;
                        }
                    } else if (iA3 <= i25 || iCeil2 <= 1) {
                        z4 = true;
                    } else {
                        iCeil2--;
                    }
                }
                int[] iArr3 = this.d1;
                iArr3[0] = iCeil;
                iArr3[1] = iCeil2;
                c2 = 1;
            } else if (i32 != 3) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
            } else {
                int i62 = this.Z0;
                if (i6 == 0) {
                    i8 = i22;
                    iArr = iArr2;
                    i10 = i20;
                    i7 = i21;
                } else {
                    arrayList.clear();
                    iArr = iArr2;
                    i7 = i21;
                    i8 = i22;
                    g gVar5 = new g(this, i62, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(gVar5);
                    if (i62 == 0) {
                        int i63 = 0;
                        int i64 = 0;
                        i14 = 0;
                        int i65 = 0;
                        while (i63 < i6) {
                            i64++;
                            int i66 = i20;
                            e eVar13 = eVarArr2[i63];
                            int iB4 = b0(eVar13, i25);
                            int i67 = i62;
                            int i68 = i63;
                            if (eVar13.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i14++;
                            }
                            int i69 = i14;
                            boolean z5 = (i65 == i25 || (this.T0 + i65) + iB4 > i25) && gVar5.b != null;
                            if (!z5 && i68 > 0 && (i17 = this.Y0) > 0 && i64 > i17) {
                                z5 = true;
                            }
                            if (z5) {
                                i62 = i67;
                                i16 = i68;
                                gVar5 = new g(this, i62, this.J, this.K, this.L, this.M, i25);
                                gVar5.n = i16;
                                arrayList.add(gVar5);
                                i65 = iB4;
                                i64 = 1;
                            } else {
                                i62 = i67;
                                i16 = i68;
                                i65 = i16 > 0 ? this.T0 + iB4 + i65 : iB4;
                            }
                            gVar5.a(eVar13);
                            i63 = i16 + 1;
                            i14 = i69;
                            i20 = i66;
                        }
                        i10 = i20;
                    } else {
                        i10 = i20;
                        int i70 = 0;
                        int i71 = 0;
                        int i72 = 0;
                        int i73 = 0;
                        while (i73 < i6) {
                            i70++;
                            e eVar14 = eVarArr2[i73];
                            int iA4 = a0(eVar14, i25);
                            int i74 = i62;
                            if (eVar14.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i71++;
                            }
                            int i75 = i71;
                            boolean z6 = (i72 == i25 || (this.U0 + i72) + iA4 > i25) && gVar5.b != null;
                            if (!z6 && i73 > 0 && (i15 = this.Y0) > 0 && i70 > i15) {
                                z6 = true;
                            }
                            if (z6) {
                                i62 = i74;
                                gVar5 = new g(this, i62, this.J, this.K, this.L, this.M, i25);
                                gVar5.n = i73;
                                arrayList.add(gVar5);
                                i72 = iA4;
                                i70 = 1;
                            } else {
                                i62 = i74;
                                i72 = i73 > 0 ? this.U0 + iA4 + i72 : iA4;
                            }
                            gVar5.a(eVar14);
                            i73++;
                            i71 = i75;
                        }
                        i14 = i71;
                    }
                    int size2 = arrayList.size();
                    int i76 = this.A0;
                    int i77 = this.w0;
                    int i78 = this.B0;
                    int i79 = this.x0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr2[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    boolean z7 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour5;
                    if (i14 > 0 && z7) {
                        for (int i80 = 0; i80 < size2; i80++) {
                            g gVar6 = (g) arrayList.get(i80);
                            if (i62 == 0) {
                                gVar6.e(i25 - gVar6.d());
                            } else {
                                gVar6.e(i25 - gVar6.c());
                            }
                        }
                    }
                    int i81 = i76;
                    int i82 = i77;
                    int i83 = i78;
                    int i84 = i79;
                    c cVar12 = cVar3;
                    c cVar13 = cVar2;
                    int iMax3 = 0;
                    int i85 = 0;
                    c cVar14 = cVar4;
                    c cVar15 = cVar5;
                    for (int i86 = 0; i86 < size2; i86++) {
                        g gVar7 = (g) arrayList.get(i86);
                        if (i62 == 0) {
                            if (i86 < size2 - 1) {
                                cVar15 = ((g) arrayList.get(i86 + 1)).b.K;
                                i84 = 0;
                            } else {
                                i84 = this.x0;
                                cVar15 = cVar5;
                            }
                            c cVar16 = gVar7.b.M;
                            gVar7.f(i62, cVar12, cVar13, cVar14, cVar15, i81, i82, i83, i84, i25);
                            iMax3 = Math.max(iMax3, gVar7.d());
                            int iC2 = gVar7.c() + i85;
                            if (i86 > 0) {
                                iC2 += this.U0;
                            }
                            i85 = iC2;
                            cVar13 = cVar16;
                            i82 = 0;
                        } else {
                            if (i86 < size2 - 1) {
                                cVar14 = ((g) arrayList.get(i86 + 1)).b.J;
                                i83 = 0;
                            } else {
                                i83 = this.B0;
                                cVar14 = cVar4;
                            }
                            c cVar17 = gVar7.b.L;
                            gVar7.f(i62, cVar12, cVar13, cVar14, cVar15, i81, i82, i83, i84, i25);
                            int iD2 = gVar7.d() + iMax3;
                            int iMax4 = Math.max(i85, gVar7.c());
                            if (i86 > 0) {
                                iD2 += this.T0;
                            }
                            i85 = iMax4;
                            iMax3 = iD2;
                            cVar12 = cVar17;
                            i81 = 0;
                        }
                    }
                    iArr[0] = iMax3;
                    iArr[1] = i85;
                }
            }
            c2 = 1;
        } else {
            i7 = i21;
            i8 = i22;
            iArr = iArr2;
            i9 = i19;
            i10 = i20;
            int i87 = this.Z0;
            if (i6 == 0) {
                c2 = 1;
            } else {
                if (arrayList.size() == 0) {
                    gVar = new g(this, i87, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(gVar);
                } else {
                    g gVar8 = (g) arrayList.get(0);
                    gVar8.f9186c = 0;
                    gVar8.b = null;
                    gVar8.f9195l = 0;
                    gVar8.f9196m = 0;
                    gVar8.n = 0;
                    gVar8.o = 0;
                    gVar8.p = 0;
                    gVar8.f(i87, this.J, this.K, this.L, this.M, this.A0, this.w0, this.B0, this.x0, i25);
                    gVar = gVar8;
                }
                for (int i88 = 0; i88 < i6; i88++) {
                    gVar.a(eVarArr2[i88]);
                }
                i29 = 0;
                iArr[0] = gVar.d();
                c2 = 1;
                iArr[1] = gVar.c();
            }
        }
        int iMin = iArr[i29] + i9 + i10;
        int iMin2 = iArr[c2] + i7 + i8;
        if (i2 == 1073741824) {
            iMin = i3;
        } else if (i2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i3);
        } else if (i2 != 0) {
            iMin = i29;
        }
        if (i4 == 1073741824) {
            iMin2 = i5;
        } else if (i4 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i5);
        } else if (i4 != 0) {
            iMin2 = i29;
        }
        this.D0 = iMin;
        this.E0 = iMin2;
        S(iMin);
        N(iMin2);
        this.C0 = this.v0 > 0 ? c2 : i29;
    }

    public final int a0(e eVar, int i2) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = eVar.t;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (eVar.A * i2);
                if (i4 != eVar.m()) {
                    eVar.f9178g = true;
                    Z(eVar, eVar.U[0], eVar.s(), ConstraintWidget$DimensionBehaviour.FIXED, i4);
                }
                return i4;
            }
            eVar2 = eVar;
            if (i3 == 1) {
                return eVar2.m();
            }
            if (i3 == 3) {
                return (int) ((eVar2.s() * eVar2.Y) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.m();
    }

    public final int b0(e eVar, int i2) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = eVar.s;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (eVar.x * i2);
                if (i4 != eVar.s()) {
                    eVar.f9178g = true;
                    Z(eVar, ConstraintWidget$DimensionBehaviour.FIXED, i4, eVar.U[1], eVar.m());
                }
                return i4;
            }
            eVar2 = eVar;
            if (i3 == 1) {
                return eVar2.s();
            }
            if (i3 == 3) {
                return (int) ((eVar2.m() * eVar2.Y) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.s();
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void c(androidx.constraintlayout.core.c cVar, boolean z) {
        e eVar;
        float f2;
        int i2;
        super.c(cVar, z);
        e eVar2 = this.V;
        boolean z2 = eVar2 != null && ((f) eVar2).z0;
        int i3 = this.X0;
        ArrayList arrayList = this.a1;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    ((g) arrayList.get(i4)).b(i4, z2, i4 == size + (-1));
                    i4++;
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        ((g) arrayList.get(i5)).b(i5, z2, i5 == size2 + (-1));
                        i5++;
                    }
                }
            } else if (this.d1 != null && this.c1 != null && this.b1 != null) {
                for (int i6 = 0; i6 < this.f1; i6++) {
                    this.e1[i6].F();
                }
                int[] iArr = this.d1;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f3 = this.N0;
                e eVar3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z2) {
                        i2 = (i7 - i9) - 1;
                        f2 = 1.0f - this.N0;
                    } else {
                        f2 = f3;
                        i2 = i9;
                    }
                    e eVar4 = this.c1[i2];
                    if (eVar4 != null) {
                        c cVar2 = eVar4.J;
                        if (eVar4.i0 != 8) {
                            if (i9 == 0) {
                                eVar4.g(cVar2, this.J, this.A0);
                                eVar4.l0 = this.H0;
                                eVar4.f0 = f2;
                            }
                            if (i9 == i7 - 1) {
                                eVar4.g(eVar4.L, this.L, this.B0);
                            }
                            if (i9 > 0 && eVar3 != null) {
                                c cVar3 = eVar3.L;
                                eVar4.g(cVar2, cVar3, this.T0);
                                eVar3.g(cVar3, cVar2, 0);
                            }
                            eVar3 = eVar4;
                        }
                    }
                    i9++;
                    f3 = f2;
                }
                for (int i10 = 0; i10 < i8; i10++) {
                    e eVar5 = this.b1[i10];
                    if (eVar5 != null) {
                        c cVar4 = eVar5.K;
                        if (eVar5.i0 != 8) {
                            if (i10 == 0) {
                                eVar5.g(cVar4, this.K, this.w0);
                                eVar5.m0 = this.I0;
                                eVar5.g0 = this.O0;
                            }
                            if (i10 == i8 - 1) {
                                eVar5.g(eVar5.M, this.M, this.x0);
                            }
                            if (i10 > 0 && eVar3 != null) {
                                c cVar5 = eVar3.M;
                                eVar5.g(cVar4, cVar5, this.U0);
                                eVar3.g(cVar5, cVar4, 0);
                            }
                            eVar3 = eVar5;
                        }
                    }
                }
                for (int i11 = 0; i11 < i7; i11++) {
                    for (int i12 = 0; i12 < i8; i12++) {
                        int i13 = (i12 * i7) + i11;
                        if (this.Z0 == 1) {
                            i13 = (i11 * i8) + i12;
                        }
                        e[] eVarArr = this.e1;
                        if (i13 < eVarArr.length && (eVar = eVarArr[i13]) != null && eVar.i0 != 8) {
                            e eVar6 = this.c1[i11];
                            e eVar7 = this.b1[i12];
                            if (eVar != eVar6) {
                                eVar.g(eVar.J, eVar6.J, 0);
                                eVar.g(eVar.L, eVar6.L, 0);
                            }
                            if (eVar != eVar7) {
                                eVar.g(eVar.K, eVar7.K, 0);
                                eVar.g(eVar.M, eVar7.M, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((g) arrayList.get(0)).b(0, z2, true);
        }
        this.C0 = false;
    }

    @Override // androidx.constraintlayout.core.widgets.k, androidx.constraintlayout.core.widgets.e
    public final void h(e eVar, HashMap map) {
        super.h(eVar, map);
        h hVar = (h) eVar;
        this.H0 = hVar.H0;
        this.I0 = hVar.I0;
        this.J0 = hVar.J0;
        this.K0 = hVar.K0;
        this.L0 = hVar.L0;
        this.M0 = hVar.M0;
        this.N0 = hVar.N0;
        this.O0 = hVar.O0;
        this.P0 = hVar.P0;
        this.Q0 = hVar.Q0;
        this.R0 = hVar.R0;
        this.S0 = hVar.S0;
        this.T0 = hVar.T0;
        this.U0 = hVar.U0;
        this.V0 = hVar.V0;
        this.W0 = hVar.W0;
        this.X0 = hVar.X0;
        this.Y0 = hVar.Y0;
        this.Z0 = hVar.Z0;
    }
}
