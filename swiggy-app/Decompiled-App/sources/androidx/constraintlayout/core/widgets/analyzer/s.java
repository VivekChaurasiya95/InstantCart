package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public abstract class s implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9143a;
    public androidx.constraintlayout.core.widgets.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f9144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget$DimensionBehaviour f9145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f9146e = new h(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9147f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9148g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f9149h = new g(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f9150i = new g(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WidgetRun$RunType f9151j = WidgetRun$RunType.NONE;

    public s(androidx.constraintlayout.core.widgets.e eVar) {
        this.b = eVar;
    }

    public static void b(g gVar, g gVar2, int i2) {
        gVar.f9128l.add(gVar2);
        gVar.f9122f = i2;
        gVar2.f9127k.add(gVar);
    }

    public static g h(androidx.constraintlayout.core.widgets.c cVar) {
        androidx.constraintlayout.core.widgets.c cVar2 = cVar.f9168f;
        if (cVar2 == null) {
            return null;
        }
        androidx.constraintlayout.core.widgets.e eVar = cVar2.f9166d;
        int i2 = r.f9142a[cVar2.f9167e.ordinal()];
        if (i2 == 1) {
            return eVar.f9175d.f9149h;
        }
        if (i2 == 2) {
            return eVar.f9175d.f9150i;
        }
        if (i2 == 3) {
            return eVar.f9176e.f9149h;
        }
        if (i2 == 4) {
            return eVar.f9176e.f9135k;
        }
        if (i2 != 5) {
            return null;
        }
        return eVar.f9176e.f9150i;
    }

    public static g i(androidx.constraintlayout.core.widgets.c cVar, int i2) {
        androidx.constraintlayout.core.widgets.c cVar2 = cVar.f9168f;
        if (cVar2 == null) {
            return null;
        }
        androidx.constraintlayout.core.widgets.e eVar = cVar2.f9166d;
        s sVar = i2 == 0 ? eVar.f9175d : eVar.f9176e;
        int i3 = r.f9142a[cVar2.f9167e.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        return null;
                    }
                }
            }
            return sVar.f9150i;
        }
        return sVar.f9149h;
    }

    public final void c(g gVar, g gVar2, int i2, h hVar) {
        gVar.f9128l.add(gVar2);
        gVar.f9128l.add(this.f9146e);
        gVar.f9124h = i2;
        gVar.f9125i = hVar;
        gVar2.f9127k.add(gVar);
        hVar.f9127k.add(gVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i2, int i3) {
        androidx.constraintlayout.core.widgets.e eVar = this.b;
        if (i3 == 0) {
            int i4 = eVar.w;
            int iMax = Math.max(eVar.v, i2);
            if (i4 > 0) {
                iMax = Math.min(i4, i2);
            }
            if (iMax != i2) {
                return iMax;
            }
        } else {
            int i5 = eVar.z;
            int iMax2 = Math.max(eVar.y, i2);
            if (i5 > 0) {
                iMax2 = Math.min(i5, i2);
            }
            if (iMax2 != i2) {
                return iMax2;
            }
        }
        return i2;
    }

    public long j() {
        h hVar = this.f9146e;
        if (hVar.f9126j) {
            return hVar.f9123g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(androidx.constraintlayout.core.widgets.c cVar, androidx.constraintlayout.core.widgets.c cVar2, int i2) {
        h hVar;
        float f2;
        int i3;
        int i4;
        g gVarH = h(cVar);
        g gVarH2 = h(cVar2);
        if (gVarH.f9126j && gVarH2.f9126j) {
            int iE = cVar.e() + gVarH.f9123g;
            int iE2 = gVarH2.f9123g - cVar2.e();
            int i5 = iE2 - iE;
            h hVar2 = this.f9146e;
            if (!hVar2.f9126j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f9145d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i6 = this.f9143a;
                    if (i6 == 0) {
                        hVar2.d(g(i5, i2));
                    } else if (i6 == 1) {
                        hVar2.d(Math.min(g(hVar2.f9129m, i2), i5));
                    } else if (i6 == 2) {
                        androidx.constraintlayout.core.widgets.e eVar = this.b;
                        androidx.constraintlayout.core.widgets.e eVar2 = eVar.V;
                        if (eVar2 != null) {
                            h hVar3 = (i2 == 0 ? eVar2.f9175d : eVar2.f9176e).f9146e;
                            if (hVar3.f9126j) {
                                hVar2.d(g((int) ((hVar3.f9123g * (i2 == 0 ? eVar.x : eVar.A)) + 0.5f), i2));
                            }
                        }
                    } else if (i6 == 3) {
                        androidx.constraintlayout.core.widgets.e eVar3 = this.b;
                        s sVar = eVar3.f9175d;
                        if (sVar.f9145d == constraintWidget$DimensionBehaviour2 && sVar.f9143a == 3) {
                            p pVar = eVar3.f9176e;
                            if (pVar.f9145d != constraintWidget$DimensionBehaviour2 || pVar.f9143a != 3) {
                                if (i2 == 0) {
                                    sVar = eVar3.f9176e;
                                }
                                hVar = sVar.f9146e;
                                if (hVar.f9126j) {
                                    f2 = eVar3.Y;
                                    i3 = hVar.f9123g;
                                    if (i2 == 1) {
                                        i4 = (int) ((i3 / f2) + 0.5f);
                                    } else {
                                        i4 = (int) ((f2 * i3) + 0.5f);
                                    }
                                    hVar2.d(i4);
                                }
                            }
                        } else {
                            if (i2 == 0) {
                                sVar = eVar3.f9176e;
                            }
                            hVar = sVar.f9146e;
                            if (hVar.f9126j) {
                                f2 = eVar3.Y;
                                i3 = hVar.f9123g;
                                if (i2 == 1) {
                                    i4 = (int) ((i3 / f2) + 0.5f);
                                } else {
                                    i4 = (int) ((f2 * i3) + 0.5f);
                                }
                                hVar2.d(i4);
                            }
                        }
                    }
                }
            }
            if (hVar2.f9126j) {
                int i7 = hVar2.f9123g;
                g gVar = this.f9150i;
                g gVar2 = this.f9149h;
                if (i7 == i5) {
                    gVar2.d(iE);
                    gVar.d(iE2);
                    return;
                }
                androidx.constraintlayout.core.widgets.e eVar4 = this.b;
                float f3 = i2 == 0 ? eVar4.f0 : eVar4.g0;
                if (gVarH == gVarH2) {
                    iE = gVarH.f9123g;
                    iE2 = gVarH2.f9123g;
                    f3 = 0.5f;
                }
                gVar2.d((int) ((((iE2 - iE) - i7) * f3) + iE + 0.5f));
                gVar.d(gVar2.f9123g + hVar2.f9123g);
            }
        }
    }
}
