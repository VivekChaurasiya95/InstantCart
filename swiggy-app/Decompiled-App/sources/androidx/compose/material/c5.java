package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c5 implements kotlin.jvm.functions.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f5500a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f5502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f5503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.z0 f5504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextFieldType f5505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f5506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.a2 f5507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f5508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function2 f5509k;

    public c5(Function2 function2, Function2 function3, String str, r0 r0Var, boolean z, androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.graphics.z0 z0Var, TextFieldType textFieldType, Function2 function4, androidx.compose.foundation.layout.a2 a2Var, boolean z2, Function2 function5) {
        this.f5500a = function2;
        this.b = function3;
        this.f5501c = str;
        this.f5502d = r0Var;
        this.f5503e = z;
        this.f5504f = z0Var;
        this.f5505g = textFieldType;
        this.f5506h = function4;
        this.f5507i = a2Var;
        this.f5508j = z2;
        this.f5509k = function5;
    }

    @Override // kotlin.jvm.functions.f
    public final Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i2;
        androidx.compose.runtime.i0 i0Var;
        final float f2;
        androidx.compose.runtime.internal.f fVar;
        androidx.compose.runtime.internal.f fVarD;
        float fFloatValue = ((Number) obj).floatValue();
        final long j2 = ((androidx.compose.ui.graphics.a0) obj2).f7017a;
        final long j3 = ((androidx.compose.ui.graphics.a0) obj3).f7017a;
        final float fFloatValue2 = ((Number) obj4).floatValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj5;
        int iIntValue = ((Number) obj6).intValue();
        int i3 = 2;
        if ((iIntValue & 6) == 0) {
            i2 = (((androidx.compose.runtime.i0) mVar).d(fFloatValue) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= ((androidx.compose.runtime.i0) mVar).f(j2) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= ((androidx.compose.runtime.i0) mVar).f(j3) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i2 |= ((androidx.compose.runtime.i0) mVar).d(fFloatValue2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            final Function2 function2 = this.f5500a;
            if (function2 == null) {
                i0Var2.j0(986681709);
                i0Var2.s(false);
                i0Var = i0Var2;
                f2 = fFloatValue;
                fVar = null;
            } else {
                i0Var2.j0(986681710);
                i0Var = i0Var2;
                f2 = fFloatValue;
                final boolean z = this.f5508j;
                androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(723429411, new Function2() { // from class: androidx.compose.material.z4
                    /* JADX WARN: Code duplicated, block: B:71:0x01d4 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
                    /* JADX WARN: Code duplicated, block: B:76:0x0232  */
                    /* JADX WARN: Code duplicated, block: B:79:0x0238  */
                    /* JADX WARN: Code duplicated, block: B:84:0x025e  */
                    /* JADX WARN: Code duplicated, block: B:86:0x0262  */
                    /* JADX WARN: Code duplicated, block: B:87:0x0264  */
                    /* JADX WARN: Code duplicated, block: B:90:0x0269  */
                    /* JADX WARN: Code duplicated, block: B:93:0x026e  */
                    /* JADX WARN: Code duplicated, block: B:94:0x0271  */
                    /* JADX WARN: Code duplicated, block: B:97:0x02f4  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj7, Object obj8) {
                        androidx.compose.ui.text.b1 b1Var;
                        androidx.compose.ui.graphics.y0 y0VarU;
                        androidx.compose.ui.graphics.y0 y0VarU2;
                        androidx.compose.ui.text.g0 g0Var;
                        androidx.compose.ui.text.g0 g0Var2;
                        androidx.compose.ui.text.style.p pVar;
                        androidx.compose.ui.text.style.p pVar2;
                        androidx.compose.ui.text.f0 f0Var;
                        androidx.compose.ui.text.f0 f0Var2;
                        androidx.compose.ui.text.f0 f0Var3;
                        androidx.compose.ui.text.f0 f0Var4;
                        boolean z2;
                        boolean z3;
                        androidx.compose.ui.text.f0 f0Var5;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj7;
                        int iIntValue2 = ((Integer) obj8).intValue();
                        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                            androidx.compose.runtime.z2 z2Var = s5.b;
                            androidx.compose.ui.text.b1 b1Var2 = ((r5) i0Var3.k(z2Var)).f5930g;
                            androidx.compose.ui.text.b1 b1Var3 = ((r5) i0Var3.k(z2Var)).f5935l;
                            androidx.compose.ui.text.s0 s0Var = b1Var2.f8379a;
                            androidx.compose.ui.text.s0 s0Var2 = b1Var3.f8379a;
                            androidx.compose.ui.text.style.n nVar = androidx.compose.ui.text.t0.f8676d;
                            androidx.compose.ui.text.style.n nVar2 = s0Var.f8633a;
                            androidx.compose.ui.text.style.n nVar3 = s0Var2.f8633a;
                            boolean z4 = nVar2 instanceof androidx.compose.ui.text.style.b;
                            float f3 = f2;
                            androidx.compose.ui.text.style.n bVar = androidx.compose.ui.text.style.m.f8664a;
                            if (!z4 && !(nVar3 instanceof androidx.compose.ui.text.style.b)) {
                                long jK = androidx.compose.ui.graphics.i0.k(f3, nVar2.b(), nVar3.b());
                                if (jK != 16) {
                                    bVar = new androidx.compose.ui.text.style.c(jK);
                                }
                            } else if (z4 && (nVar3 instanceof androidx.compose.ui.text.style.b)) {
                                androidx.compose.ui.text.style.b bVar2 = (androidx.compose.ui.text.style.b) nVar2;
                                androidx.compose.ui.text.style.b bVar3 = (androidx.compose.ui.text.style.b) nVar3;
                                androidx.compose.ui.graphics.w wVar = (androidx.compose.ui.graphics.w) androidx.compose.ui.text.t0.b(f3, bVar2.f8646a, bVar3.f8646a);
                                float fH = in.swiggy.android.widget.list.expandable.cta.di.a.H(bVar2.b, bVar3.b, f3);
                                if (wVar != null) {
                                    if (wVar instanceof androidx.compose.ui.graphics.b1) {
                                        long jZ = in.swiggy.android.widget.grid.meals.view.di.a.z(((androidx.compose.ui.graphics.b1) wVar).f7023a, fH);
                                        if (jZ != 16) {
                                            bVar = new androidx.compose.ui.text.style.c(jZ);
                                        }
                                    } else {
                                        if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        bVar = new androidx.compose.ui.text.style.b((androidx.compose.ui.graphics.x0) wVar, fH);
                                    }
                                }
                            } else {
                                bVar = (androidx.compose.ui.text.style.n) androidx.compose.ui.text.t0.b(f3, nVar2, nVar3);
                            }
                            androidx.compose.ui.text.style.n nVar4 = bVar;
                            androidx.compose.ui.text.font.i iVar = (androidx.compose.ui.text.font.i) androidx.compose.ui.text.t0.b(f3, s0Var.f8637f, s0Var2.f8637f);
                            long jC = androidx.compose.ui.text.t0.c(f3, s0Var.b, s0Var2.b);
                            androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
                            if (tVar == null) {
                                tVar = androidx.compose.ui.text.font.t.f8453g;
                            }
                            androidx.compose.ui.text.font.t tVar2 = s0Var2.f8634c;
                            if (tVar2 == null) {
                                tVar2 = androidx.compose.ui.text.font.t.f8453g;
                            }
                            androidx.compose.ui.text.font.t tVar3 = new androidx.compose.ui.text.font.t(kotlin.ranges.r.d(in.swiggy.android.widget.list.expandable.cta.di.a.I(f3, tVar.f8460a, tVar2.f8460a), 1, 1000));
                            androidx.compose.ui.text.font.p pVar3 = (androidx.compose.ui.text.font.p) androidx.compose.ui.text.t0.b(f3, s0Var.f8635d, s0Var2.f8635d);
                            androidx.compose.ui.text.font.q qVar = (androidx.compose.ui.text.font.q) androidx.compose.ui.text.t0.b(f3, s0Var.f8636e, s0Var2.f8636e);
                            String str = (String) androidx.compose.ui.text.t0.b(f3, s0Var.f8638g, s0Var2.f8638g);
                            long jC2 = androidx.compose.ui.text.t0.c(f3, s0Var.f8639h, s0Var2.f8639h);
                            androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
                            float f4 = aVar != null ? aVar.f8645a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            androidx.compose.ui.text.style.a aVar2 = s0Var2.f8640i;
                            float fH2 = in.swiggy.android.widget.list.expandable.cta.di.a.H(f4, aVar2 != null ? aVar2.f8645a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
                            androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
                            androidx.compose.ui.text.style.o oVar2 = androidx.compose.ui.text.style.o.f8665c;
                            if (oVar == null) {
                                oVar = oVar2;
                            }
                            androidx.compose.ui.text.style.o oVar3 = s0Var2.f8641j;
                            if (oVar3 != null) {
                                oVar2 = oVar3;
                            }
                            androidx.compose.ui.text.style.o oVar4 = new androidx.compose.ui.text.style.o(in.swiggy.android.widget.list.expandable.cta.di.a.H(oVar.f8666a, oVar2.f8666a, f3), in.swiggy.android.widget.list.expandable.cta.di.a.H(oVar.b, oVar2.b, f3));
                            androidx.compose.ui.text.intl.b bVar4 = (androidx.compose.ui.text.intl.b) androidx.compose.ui.text.t0.b(f3, s0Var.f8642k, s0Var2.f8642k);
                            long jK2 = androidx.compose.ui.graphics.i0.k(f3, s0Var.f8643l, s0Var2.f8643l);
                            androidx.compose.ui.text.style.k kVar = (androidx.compose.ui.text.style.k) androidx.compose.ui.text.t0.b(f3, s0Var.f8644m, s0Var2.f8644m);
                            androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
                            androidx.compose.ui.graphics.y0 y0Var2 = s0Var2.n;
                            if (y0Var == null && y0Var2 == null) {
                                y0VarU2 = null;
                            } else {
                                if (y0Var == null) {
                                    y0Var2.getClass();
                                    y0VarU2 = in.swiggy.android.dish.dishviewmodels.h0.U(new androidx.compose.ui.graphics.y0(y0Var2.f7447c, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, y0Var2.f7446a, 14), y0Var2.b), y0Var2, f3);
                                } else {
                                    tVar3 = tVar3;
                                    if (y0Var2 == null) {
                                        y0VarU = in.swiggy.android.dish.dishviewmodels.h0.U(y0Var, new androidx.compose.ui.graphics.y0(y0Var.f7447c, androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, y0Var.f7446a, 14), y0Var.b), f3);
                                    } else {
                                        y0VarU = in.swiggy.android.dish.dishviewmodels.h0.U(y0Var, y0Var2, f3);
                                    }
                                    y0VarU2 = y0VarU;
                                }
                                g0Var = s0Var.o;
                                androidx.compose.ui.text.g0 g0Var3 = s0Var2.o;
                                if (g0Var == null || g0Var3 != null) {
                                    if (g0Var == null) {
                                        g0Var = androidx.compose.ui.text.g0.f8467a;
                                    }
                                    g0Var2 = g0Var;
                                } else {
                                    g0Var2 = null;
                                }
                                androidx.compose.ui.text.s0 s0Var3 = new androidx.compose.ui.text.s0(nVar4, jC, tVar3, pVar3, qVar, iVar, str, jC2, new androidx.compose.ui.text.style.a(fH2), oVar4, bVar4, jK2, kVar, y0VarU2, g0Var2, (androidx.compose.ui.graphics.drawscope.e) androidx.compose.ui.text.t0.b(f3, s0Var.p, s0Var2.p));
                                androidx.compose.ui.text.c0 c0Var = b1Var2.b;
                                androidx.compose.ui.text.c0 c0Var2 = b1Var3.b;
                                int i5 = androidx.compose.ui.text.d0.b;
                                int i6 = ((androidx.compose.ui.text.style.j) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.j(c0Var.f8384a), new androidx.compose.ui.text.style.j(c0Var2.f8384a))).f8659a;
                                int i7 = ((androidx.compose.ui.text.style.l) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.l(c0Var.b), new androidx.compose.ui.text.style.l(c0Var2.b))).f8663a;
                                long jC3 = androidx.compose.ui.text.t0.c(f3, c0Var.f8385c, c0Var2.f8385c);
                                pVar = c0Var.f8386d;
                                if (pVar == null) {
                                    pVar = androidx.compose.ui.text.style.p.f8667c;
                                }
                                pVar2 = c0Var2.f8386d;
                                if (pVar2 == null) {
                                    pVar2 = androidx.compose.ui.text.style.p.f8667c;
                                }
                                androidx.compose.ui.text.style.p pVar4 = new androidx.compose.ui.text.style.p(androidx.compose.ui.text.t0.c(f3, pVar.f8668a, pVar2.f8668a), androidx.compose.ui.text.t0.c(f3, pVar.b, pVar2.b));
                                f0Var = c0Var.f8387e;
                                f0Var2 = c0Var2.f8387e;
                                if (f0Var == null || f0Var2 != null) {
                                    f0Var3 = androidx.compose.ui.text.f0.f8403c;
                                    if (f0Var == null) {
                                        f0Var4 = f0Var3;
                                    } else {
                                        f0Var4 = f0Var;
                                    }
                                    z2 = f0Var4.f8404a;
                                    if (f0Var2 == null) {
                                        f0Var2 = f0Var3;
                                    }
                                    z3 = f0Var2.f8404a;
                                    if (z2 == z3) {
                                        f0Var5 = f0Var4;
                                    } else {
                                        f0Var5 = new androidx.compose.ui.text.f0(((androidx.compose.ui.text.p) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.p(f0Var4.b), new androidx.compose.ui.text.p(f0Var2.b))).f8565a, ((Boolean) androidx.compose.ui.text.t0.b(f3, Boolean.valueOf(z2), Boolean.valueOf(z3))).booleanValue());
                                    }
                                } else {
                                    f0Var5 = null;
                                }
                                b1Var = new androidx.compose.ui.text.b1(s0Var3, new androidx.compose.ui.text.c0(i6, i7, jC3, pVar4, f0Var5, (androidx.compose.ui.text.style.i) androidx.compose.ui.text.t0.b(f3, c0Var.f8388f, c0Var2.f8388f), ((androidx.compose.ui.text.style.e) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.e(c0Var.f8389g), new androidx.compose.ui.text.style.e(c0Var2.f8389g))).f8650a, ((androidx.compose.ui.text.style.d) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.d(c0Var.f8390h), new androidx.compose.ui.text.style.d(c0Var2.f8390h))).f8648a, (androidx.compose.ui.text.style.r) androidx.compose.ui.text.t0.b(f3, c0Var.f8391i, c0Var2.f8391i)));
                                if (z) {
                                    b1Var = androidx.compose.ui.text.b1.b(b1Var, j2, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                                }
                                l.c(j3, b1Var, function2, i0Var3, 384, 0);
                            }
                            oVar4 = oVar4;
                            g0Var = s0Var.o;
                            androidx.compose.ui.text.g0 g0Var4 = s0Var2.o;
                            if (g0Var == null) {
                                if (g0Var == null) {
                                    g0Var = androidx.compose.ui.text.g0.f8467a;
                                }
                                g0Var2 = g0Var;
                            } else {
                                if (g0Var == null) {
                                    g0Var = androidx.compose.ui.text.g0.f8467a;
                                }
                                g0Var2 = g0Var;
                            }
                            androidx.compose.ui.text.s0 s0Var4 = new androidx.compose.ui.text.s0(nVar4, jC, tVar3, pVar3, qVar, iVar, str, jC2, new androidx.compose.ui.text.style.a(fH2), oVar4, bVar4, jK2, kVar, y0VarU2, g0Var2, (androidx.compose.ui.graphics.drawscope.e) androidx.compose.ui.text.t0.b(f3, s0Var.p, s0Var2.p));
                            androidx.compose.ui.text.c0 c0Var3 = b1Var2.b;
                            androidx.compose.ui.text.c0 c0Var4 = b1Var3.b;
                            int i8 = androidx.compose.ui.text.d0.b;
                            int i9 = ((androidx.compose.ui.text.style.j) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.j(c0Var3.f8384a), new androidx.compose.ui.text.style.j(c0Var4.f8384a))).f8659a;
                            int i10 = ((androidx.compose.ui.text.style.l) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.l(c0Var3.b), new androidx.compose.ui.text.style.l(c0Var4.b))).f8663a;
                            long jC4 = androidx.compose.ui.text.t0.c(f3, c0Var3.f8385c, c0Var4.f8385c);
                            pVar = c0Var3.f8386d;
                            if (pVar == null) {
                                pVar = androidx.compose.ui.text.style.p.f8667c;
                            }
                            pVar2 = c0Var4.f8386d;
                            if (pVar2 == null) {
                                pVar2 = androidx.compose.ui.text.style.p.f8667c;
                            }
                            androidx.compose.ui.text.style.p pVar5 = new androidx.compose.ui.text.style.p(androidx.compose.ui.text.t0.c(f3, pVar.f8668a, pVar2.f8668a), androidx.compose.ui.text.t0.c(f3, pVar.b, pVar2.b));
                            f0Var = c0Var3.f8387e;
                            f0Var2 = c0Var4.f8387e;
                            if (f0Var == null) {
                                f0Var3 = androidx.compose.ui.text.f0.f8403c;
                                if (f0Var == null) {
                                    f0Var4 = f0Var3;
                                } else {
                                    f0Var4 = f0Var;
                                }
                                z2 = f0Var4.f8404a;
                                if (f0Var2 == null) {
                                    f0Var2 = f0Var3;
                                }
                                z3 = f0Var2.f8404a;
                                if (z2 == z3) {
                                    f0Var5 = f0Var4;
                                } else {
                                    f0Var5 = new androidx.compose.ui.text.f0(((androidx.compose.ui.text.p) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.p(f0Var4.b), new androidx.compose.ui.text.p(f0Var2.b))).f8565a, ((Boolean) androidx.compose.ui.text.t0.b(f3, Boolean.valueOf(z2), Boolean.valueOf(z3))).booleanValue());
                                }
                            } else {
                                f0Var3 = androidx.compose.ui.text.f0.f8403c;
                                if (f0Var == null) {
                                    f0Var4 = f0Var3;
                                } else {
                                    f0Var4 = f0Var;
                                }
                                z2 = f0Var4.f8404a;
                                if (f0Var2 == null) {
                                    f0Var2 = f0Var3;
                                }
                                z3 = f0Var2.f8404a;
                                if (z2 == z3) {
                                    f0Var5 = f0Var4;
                                } else {
                                    f0Var5 = new androidx.compose.ui.text.f0(((androidx.compose.ui.text.p) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.p(f0Var4.b), new androidx.compose.ui.text.p(f0Var2.b))).f8565a, ((Boolean) androidx.compose.ui.text.t0.b(f3, Boolean.valueOf(z2), Boolean.valueOf(z3))).booleanValue());
                                }
                            }
                            b1Var = new androidx.compose.ui.text.b1(s0Var4, new androidx.compose.ui.text.c0(i9, i10, jC4, pVar5, f0Var5, (androidx.compose.ui.text.style.i) androidx.compose.ui.text.t0.b(f3, c0Var3.f8388f, c0Var4.f8388f), ((androidx.compose.ui.text.style.e) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.e(c0Var3.f8389g), new androidx.compose.ui.text.style.e(c0Var4.f8389g))).f8650a, ((androidx.compose.ui.text.style.d) androidx.compose.ui.text.t0.b(f3, new androidx.compose.ui.text.style.d(c0Var3.f8390h), new androidx.compose.ui.text.style.d(c0Var4.f8390h))).f8648a, (androidx.compose.ui.text.style.r) androidx.compose.ui.text.t0.b(f3, c0Var3.f8391i, c0Var4.f8391i)));
                            if (z) {
                                b1Var = androidx.compose.ui.text.b1.b(b1Var, j2, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            }
                            l.c(j3, b1Var, function2, i0Var3, 384, 0);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var);
                i0Var.s(false);
                fVar = fVarD2;
            }
            final Function2 function3 = this.b;
            final boolean z2 = this.f5503e;
            final r0 r0Var = this.f5502d;
            if (function3 == null || this.f5501c.length() != 0 || fFloatValue2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(988093542);
                i0Var.s(false);
                fVarD = null;
            } else {
                i0Var.j0(987666549);
                fVarD = androidx.compose.runtime.internal.g.d(-426706263, new kotlin.jvm.functions.c() { // from class: androidx.compose.material.a5
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj7;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj8;
                        int iIntValue2 = ((Integer) obj9).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(qVar) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(qVar, fFloatValue2);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iJ = androidx.compose.runtime.t.j(i0Var3);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarJ);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function0);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                            Function2 function4 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iJ))) {
                                defpackage.w.A(iJ, i0Var3, iJ, function4);
                            }
                            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                            i0Var3.j0(264799724);
                            r0 r0Var2 = r0Var;
                            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(z2 ? r0Var2.t : r0Var2.u), i0Var3);
                            i0Var3.s(false);
                            l.c(((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a, ((r5) i0Var3.k(s5.b)).f5930g, function3, i0Var3, 0, 4);
                            i0Var3.s(true);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var);
                i0Var.s(false);
            }
            i0Var.j0(-1519634405);
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(!z2 ? r0Var.f5905j : r0Var.f5904i), i0Var);
            i0Var.s(false);
            long j4 = ((androidx.compose.ui.graphics.a0) h1VarW.getValue()).f7017a;
            i0Var.j0(988282301);
            i0Var.s(false);
            i0Var.j0(1383318157);
            androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(!z2 ? r0Var.f5908m : r0Var.f5907l), i0Var);
            i0Var.s(false);
            long j5 = ((androidx.compose.ui.graphics.a0) h1VarW2.getValue()).f7017a;
            i0Var.j0(988575964);
            i0Var.s(false);
            i0Var.j0(-1423938813);
            androidx.compose.runtime.h1 h1VarW3 = androidx.compose.runtime.t.w(new androidx.compose.ui.graphics.a0(r0Var.o), i0Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.n.b, ((androidx.compose.ui.graphics.a0) h1VarW3.getValue()).f7017a, this.f5504f);
            int i5 = b5.f5473a[this.f5505g.ordinal()];
            if (i5 == 1) {
                i0Var.j0(988856360);
                f0.n(qVarD, this.f5506h, fVar, fVarD, null, null, f2, this.f5507i, i0Var, (i4 << 21) & 29360128);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(1971561250, i0Var, false);
                }
                i0Var.j0(989436742);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(new androidx.compose.ui.geometry.e(0L));
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
                androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(-1107746014, new a(h1Var, this.f5507i, this.f5509k), i0Var);
                boolean z3 = (i4 & 14) == 4;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new androidx.compose.animation.core.o1(f2, h1Var, i3);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.internal.f fVar2 = fVar;
                m2.b(qVarD, this.f5506h, fVarD, fVar2, null, null, f2, (Function1) objU2, fVarD3, this.f5507i, i0Var, ((i4 << 21) & 29360128) | 805306368);
                i0Var.s(false);
            }
        } else {
            i0Var2.c0();
        }
        return Unit.f87273a;
    }
}
