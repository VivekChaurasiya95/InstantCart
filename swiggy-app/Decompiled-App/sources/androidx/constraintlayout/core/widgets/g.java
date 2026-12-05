package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9185a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f9187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f9188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f9189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9194k;
    public int q;
    public final /* synthetic */ h r;
    public e b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9186c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9195l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9196m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public g(h hVar, int i2, c cVar, c cVar2, c cVar3, c cVar4, int i3) {
        this.r = hVar;
        this.f9185a = i2;
        this.f9187d = cVar;
        this.f9188e = cVar2;
        this.f9189f = cVar3;
        this.f9190g = cVar4;
        this.f9191h = hVar.A0;
        this.f9192i = hVar.w0;
        this.f9193j = hVar.B0;
        this.f9194k = hVar.x0;
        this.q = i3;
    }

    public final void a(e eVar) {
        int i2 = this.f9185a;
        int i3 = this.q;
        h hVar = this.r;
        if (i2 == 0) {
            int iB0 = hVar.b0(eVar, i3);
            if (eVar.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.p++;
                iB0 = 0;
            }
            this.f9195l = iB0 + (eVar.i0 != 8 ? hVar.T0 : 0) + this.f9195l;
            int iA0 = hVar.a0(eVar, this.q);
            if (this.b == null || this.f9186c < iA0) {
                this.b = eVar;
                this.f9186c = iA0;
                this.f9196m = iA0;
            }
        } else {
            int iB1 = hVar.b0(eVar, i3);
            int iA1 = hVar.a0(eVar, this.q);
            if (eVar.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.p++;
                iA1 = 0;
            }
            this.f9196m = iA1 + (eVar.i0 != 8 ? hVar.U0 : 0) + this.f9196m;
            if (this.b == null || this.f9186c < iB1) {
                this.b = eVar;
                this.f9186c = iB1;
                this.f9195l = iB1;
            }
        }
        this.o++;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0105 A[PHI: r5 r9
  0x0105: PHI (r5v25 int) = (r5v23 int), (r5v26 int) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r9v24 float) = (r9v22 float), (r9v27 float) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(int i2, boolean z, boolean z2) {
        h hVar;
        int i3;
        int i4;
        e eVar;
        boolean z3;
        char c2;
        int i5;
        float f2;
        int i6;
        int i7 = this.o;
        int i8 = 0;
        while (true) {
            hVar = this.r;
            if (i8 >= i7 || (i6 = this.n + i8) >= hVar.f1) {
                break;
            }
            e eVar2 = hVar.e1[i6];
            if (eVar2 != null) {
                eVar2.F();
            }
            i8++;
        }
        if (i7 == 0 || this.b == null) {
            return;
        }
        boolean z4 = z2 && i2 == 0;
        int i9 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = this.n + (z ? (i7 - 1) - i11 : i11);
            if (i12 >= hVar.f1) {
                break;
            }
            e eVar3 = hVar.e1[i12];
            if (eVar3 != null && eVar3.i0 == 0) {
                if (i9 == -1) {
                    i9 = i11;
                }
                i10 = i11;
            }
        }
        int i13 = this.f9185a;
        e eVar4 = this.b;
        if (i13 == 0) {
            eVar4.m0 = hVar.I0;
            c cVar = eVar4.M;
            c cVar2 = eVar4.K;
            int i14 = this.f9192i;
            if (i2 > 0) {
                i14 += hVar.U0;
            }
            cVar2.a(this.f9188e, i14);
            if (z2) {
                cVar.a(this.f9190g, this.f9194k);
            }
            if (i2 > 0) {
                this.f9188e.f9166d.M.a(cVar2, 0);
            }
            if (hVar.W0 != 3 || eVar4.F) {
                eVar = eVar4;
                break;
            }
            int i15 = 0;
            while (true) {
                if (i15 < i7) {
                    int i16 = this.n + (z ? (i7 - 1) - i15 : i15);
                    if (i16 < hVar.f1) {
                        eVar = hVar.e1[i16];
                        if (eVar.F) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                eVar = eVar4;
                break;
            }
            int i17 = 0;
            e eVar5 = null;
            while (i17 < i7) {
                int i18 = z ? (i7 - 1) - i17 : i17;
                int i19 = this.n + i18;
                if (i19 >= hVar.f1) {
                    return;
                }
                e eVar6 = hVar.e1[i19];
                if (eVar6 == null) {
                    i7 = i7;
                    z3 = z4;
                    i10 = i10;
                    c2 = 3;
                } else {
                    c cVar3 = eVar6.K;
                    c cVar4 = eVar6.M;
                    c cVar5 = eVar6.J;
                    z3 = z4;
                    if (i17 == 0) {
                        eVar6.g(cVar5, this.f9187d, this.f9191h);
                    }
                    if (i18 == 0) {
                        int i20 = hVar.H0;
                        float f3 = hVar.N0;
                        if (z) {
                            f3 = 1.0f - f3;
                        }
                        if (this.n == 0 && (i5 = hVar.J0) != -1) {
                            f2 = hVar.P0;
                            if (z) {
                                f2 = 1.0f - f2;
                            }
                        } else if (!z2 || (i5 = hVar.L0) == -1) {
                            i5 = i20;
                            f2 = f3;
                        } else {
                            f2 = hVar.R0;
                            if (z) {
                                f2 = 1.0f - f2;
                            }
                        }
                        eVar6.l0 = i5;
                        eVar6.f0 = f2;
                    }
                    if (i17 == i7 - 1) {
                        eVar6.g(eVar6.L, this.f9189f, this.f9193j);
                    }
                    if (eVar5 != null) {
                        c cVar6 = eVar5.L;
                        cVar5.a(cVar6, hVar.T0);
                        if (i17 == i9) {
                            int i21 = this.f9191h;
                            if (cVar5.h()) {
                                cVar5.f9170h = i21;
                            }
                        }
                        cVar6.a(cVar5, 0);
                        if (i17 == i10 + 1) {
                            int i22 = this.f9193j;
                            if (cVar6.h()) {
                                cVar6.f9170h = i22;
                            }
                        }
                    }
                    if (eVar6 != eVar4) {
                        int i23 = hVar.W0;
                        c2 = 3;
                        if (i23 == 3 && eVar.F && eVar6 != eVar && eVar6.F) {
                            eVar6.N.a(eVar.N, 0);
                        } else if (i23 == 0) {
                            cVar3.a(cVar2, 0);
                        } else if (i23 == 1) {
                            cVar4.a(cVar, 0);
                        } else if (z3) {
                            cVar3.a(this.f9188e, this.f9192i);
                            cVar4.a(this.f9190g, this.f9194k);
                        } else {
                            cVar3.a(cVar2, 0);
                            cVar4.a(cVar, 0);
                        }
                    } else {
                        c2 = 3;
                    }
                    eVar5 = eVar6;
                }
                i17++;
                z4 = z3;
                i10 = i10;
                i7 = i7;
            }
            return;
        }
        int i24 = i7;
        boolean z5 = z4;
        int i25 = i10;
        eVar4.l0 = hVar.H0;
        c cVar7 = eVar4.J;
        c cVar8 = eVar4.L;
        int i26 = this.f9191h;
        if (i2 > 0) {
            i26 += hVar.T0;
        }
        if (z) {
            cVar8.a(this.f9189f, i26);
            if (z2) {
                cVar7.a(this.f9187d, this.f9193j);
            }
            if (i2 > 0) {
                this.f9189f.f9166d.J.a(cVar8, 0);
            }
        } else {
            cVar7.a(this.f9187d, i26);
            if (z2) {
                cVar8.a(this.f9189f, this.f9193j);
            }
            if (i2 > 0) {
                this.f9187d.f9166d.L.a(cVar7, 0);
            }
        }
        int i27 = 0;
        e eVar7 = null;
        while (true) {
            int i28 = i24;
            if (i27 >= i28 || (i3 = this.n + i27) >= hVar.f1) {
                return;
            }
            e eVar8 = hVar.e1[i3];
            if (eVar8 == null) {
                i24 = i28;
            } else {
                c cVar9 = eVar8.J;
                c cVar10 = eVar8.K;
                c cVar11 = eVar8.L;
                if (i27 == 0) {
                    eVar8.g(cVar10, this.f9188e, this.f9192i);
                    int i29 = hVar.I0;
                    float f4 = hVar.O0;
                    if (this.n == 0) {
                        int i30 = hVar.K0;
                        i24 = i28;
                        i4 = -1;
                        if (i30 != -1) {
                            f4 = hVar.Q0;
                        }
                        i29 = i30;
                        eVar8.m0 = i29;
                        eVar8.g0 = f4;
                    } else {
                        i24 = i28;
                        i4 = -1;
                    }
                    if (z2 && (i30 = hVar.M0) != i4) {
                        f4 = hVar.S0;
                        i29 = i30;
                    }
                    eVar8.m0 = i29;
                    eVar8.g0 = f4;
                } else {
                    i24 = i28;
                }
                if (i27 == i24 - 1) {
                    eVar8.g(eVar8.M, this.f9190g, this.f9194k);
                }
                if (eVar7 != null) {
                    c cVar12 = eVar7.M;
                    cVar10.a(cVar12, hVar.U0);
                    if (i27 == i9) {
                        int i31 = this.f9192i;
                        if (cVar10.h()) {
                            cVar10.f9170h = i31;
                        }
                    }
                    cVar12.a(cVar10, 0);
                    if (i27 == i25 + 1) {
                        int i32 = this.f9194k;
                        if (cVar12.h()) {
                            cVar12.f9170h = i32;
                        }
                    }
                }
                if (eVar8 != eVar4) {
                    int i33 = hVar.V0;
                    if (z) {
                        if (i33 == 0) {
                            cVar11.a(cVar8, 0);
                        } else if (i33 == 1) {
                            cVar9.a(cVar7, 0);
                        } else if (i33 == 2) {
                            cVar9.a(cVar7, 0);
                            cVar11.a(cVar8, 0);
                        }
                    } else if (i33 == 0) {
                        cVar9.a(cVar7, 0);
                    } else if (i33 == 1) {
                        cVar11.a(cVar8, 0);
                    } else if (i33 == 2) {
                        if (z5) {
                            cVar9.a(this.f9187d, this.f9191h);
                            cVar11.a(this.f9189f, this.f9193j);
                        } else {
                            cVar9.a(cVar7, 0);
                            cVar11.a(cVar8, 0);
                        }
                    }
                }
                eVar7 = eVar8;
            }
            i27++;
        }
    }

    public final int c() {
        int i2 = this.f9185a;
        int i3 = this.f9196m;
        return i2 == 1 ? i3 - this.r.U0 : i3;
    }

    public final int d() {
        int i2 = this.f9185a;
        int i3 = this.f9195l;
        return i2 == 0 ? i3 - this.r.T0 : i3;
    }

    public final void e(int i2) {
        h hVar;
        int i3;
        int i4 = this.p;
        if (i4 == 0) {
            return;
        }
        int i5 = this.o;
        int i6 = i2 / i4;
        int i7 = 0;
        while (true) {
            hVar = this.r;
            if (i7 >= i5 || (i3 = this.n + i7) >= hVar.f1) {
                break;
            }
            e eVar = hVar.e1[i3];
            if (this.f9185a == 0) {
                if (eVar != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
                    if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.s == 0) {
                        hVar.Z(eVar, ConstraintWidget$DimensionBehaviour.FIXED, i6, constraintWidget$DimensionBehaviourArr[1], eVar.m());
                    }
                }
            } else if (eVar != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = eVar.U;
                if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.t == 0) {
                    int i8 = i6;
                    hVar.Z(eVar, constraintWidget$DimensionBehaviourArr2[0], eVar.s(), ConstraintWidget$DimensionBehaviour.FIXED, i8);
                    i6 = i8;
                }
            }
            i7++;
        }
        this.f9195l = 0;
        this.f9196m = 0;
        this.b = null;
        this.f9186c = 0;
        int i9 = this.o;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.n + i10;
            if (i11 >= hVar.f1) {
                return;
            }
            e eVar2 = hVar.e1[i11];
            if (this.f9185a == 0) {
                int iS = eVar2.s();
                int i12 = hVar.T0;
                if (eVar2.i0 == 8) {
                    i12 = 0;
                }
                this.f9195l = iS + i12 + this.f9195l;
                int iA0 = hVar.a0(eVar2, this.q);
                if (this.b == null || this.f9186c < iA0) {
                    this.b = eVar2;
                    this.f9186c = iA0;
                    this.f9196m = iA0;
                }
            } else {
                int iB0 = hVar.b0(eVar2, this.q);
                int iA1 = hVar.a0(eVar2, this.q);
                int i13 = hVar.U0;
                if (eVar2.i0 == 8) {
                    i13 = 0;
                }
                this.f9196m = iA1 + i13 + this.f9196m;
                if (this.b == null || this.f9186c < iB0) {
                    this.b = eVar2;
                    this.f9186c = iB0;
                    this.f9195l = iB0;
                }
            }
        }
    }

    public final void f(int i2, c cVar, c cVar2, c cVar3, c cVar4, int i3, int i4, int i5, int i6, int i7) {
        this.f9185a = i2;
        this.f9187d = cVar;
        this.f9188e = cVar2;
        this.f9189f = cVar3;
        this.f9190g = cVar4;
        this.f9191h = i3;
        this.f9192i = i4;
        this.f9193j = i5;
        this.f9194k = i6;
        this.q = i7;
    }
}
