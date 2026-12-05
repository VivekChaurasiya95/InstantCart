package in.swiggy.android.compose.cartcrouton;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.layout.v0;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.airbnb.lottie.compose.r;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.basecrouton.models.CroutonBannerCreativeType;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageCornerSize;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeIconDirection;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeVariant;
import in.swiggy.dls.componentkit.basecrouton.models.d0;
import in.swiggy.dls.componentkit.basecrouton.models.e0;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import in.swiggy.dls.componentkit.basecrouton.models.g0;
import in.swiggy.dls.componentkit.basecrouton.models.h;
import in.swiggy.dls.componentkit.basecrouton.models.h0;
import in.swiggy.dls.componentkit.basecrouton.models.i;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.models.q0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.s0;
import in.swiggy.dls.componentkit.basecrouton.models.u;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import in.swiggy.dls.componentkit.basecrouton.models.v;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final void a(final h hVar, m mVar, final int i2) {
        Function2 function2;
        y1 y1VarW;
        CroutonBannerCreativeType croutonBannerCreativeType;
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1110981826);
        int i3 = (i0Var.g(hVar) ? 4 : 2) | i2;
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            if (StringsKt.T(hVar.b) || !((croutonBannerCreativeType = hVar.f80026a) == CroutonBannerCreativeType.IMAGE || croutonBannerCreativeType == CroutonBannerCreativeType.LOTTIE)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(hVar, i2, i5) { // from class: in.swiggy.android.compose.cartcrouton.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f33120a;
                        public final /* synthetic */ h b;

                        {
                            this.f33120a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f33120a;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    c.a(this.b, mVar2, j.t(1));
                                    break;
                                default:
                                    c.a(this.b, mVar2, j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.g0(1793332759, hVar);
                Object objU = i0Var.U();
                w0 w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = t.p(Boolean.FALSE);
                    i0Var.t0(objU);
                }
                final h1 h1Var = (h1) objU;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = t.p(Boolean.FALSE);
                    i0Var.t0(objU2);
                }
                final h1 h1Var2 = (h1) objU2;
                int i6 = i3 & 14;
                boolean z = i6 == 4;
                Object objU3 = i0Var.U();
                if (z || objU3 == w0Var) {
                    objU3 = new CartCroutonBannerKt$CartCroutonBanner$2$1(hVar, h1Var, null);
                    i0Var.t0(objU3);
                }
                j.g(i0Var, hVar, (Function2) objU3);
                Boolean bool = (Boolean) h1Var2.getValue();
                bool.getClass();
                Boolean bool2 = (Boolean) h1Var.getValue();
                bool2.getClass();
                boolean z2 = i6 == 4;
                Object objU4 = i0Var.U();
                if (z2 || objU4 == w0Var) {
                    objU4 = new CartCroutonBannerKt$CartCroutonBanner$3$1(hVar, h1Var2, h1Var, null);
                    i0Var.t0(objU4);
                }
                j.i(bool, bool2, (Function2) objU4, i0Var);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var.j0(-243005020);
                } else {
                    i0Var.j0(-240818404);
                    float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_1_5dp);
                    q qVarJ = in.swiggy.android.widget.compose.kit.e.j(k.o(n2.e(n.b, 1.0f), fJ, fJ, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), "croutonBanner");
                    boolean z3 = i6 == 4;
                    Object objU5 = i0Var.U();
                    if (z3 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.accounts.components.ui.header.c(hVar, 28);
                        i0Var.t0(objU5);
                    }
                    z2.a(in.swiggy.android.widget.compose.kit.e.c(qVarJ, (Function0) objU5), null, false, androidx.compose.runtime.internal.g.d(-882036516, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.cartcrouton.b
                        /* JADX WARN: Code duplicated, block: B:22:0x0058  */
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            q qVarA;
                            y yVar = (y) obj;
                            m mVar2 = (m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            int i7 = 1;
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                h hVar2 = hVar;
                                Float f2 = hVar2.f80028d;
                                String str = hVar2.b;
                                if (f2 != null) {
                                    float fFloatValue = f2.floatValue();
                                    if (fFloatValue <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Math.abs(fFloatValue) > Float.MAX_VALUE) {
                                        f2 = null;
                                    }
                                } else {
                                    f2 = null;
                                }
                                q qVarA2 = n.b;
                                q qVarE = n2.e(qVarA2, 1.0f);
                                if (f2 == null || (qVarA = androidx.compose.foundation.layout.c.a(f2.floatValue(), qVarA2, false)) == null) {
                                    qVarA = qVarA2;
                                }
                                q qVarThen = qVarE.then(qVarA);
                                CroutonBannerCreativeType croutonBannerCreativeType2 = hVar2.f80026a;
                                CroutonBannerCreativeType croutonBannerCreativeType3 = CroutonBannerCreativeType.IMAGE;
                                h1 h1Var3 = h1Var2;
                                h1 h1Var4 = h1Var;
                                w0 w0Var2 = l.f6605a;
                                androidx.compose.ui.layout.n nVar = o.b;
                                if (croutonBannerCreativeType2 == croutonBannerCreativeType3) {
                                    i0Var2.j0(-139586227);
                                    int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(yVar.d());
                                    if (iS < 1) {
                                        iS = 1;
                                    }
                                    in.swiggy.android.dls.imageloading.h hVar3 = hVar2.f80027c.f45171a;
                                    if (f2 != null) {
                                        int iFloatValue = (int) (iS / f2.floatValue());
                                        if (iFloatValue >= 1) {
                                            i7 = iFloatValue;
                                        }
                                    } else {
                                        i7 = iS / 2;
                                    }
                                    String strB = hVar3.b(i7, iS, str);
                                    q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(qVarThen, "croutonBannerImage");
                                    Object objU6 = i0Var2.U();
                                    if (objU6 == w0Var2) {
                                        objU6 = new androidx.compose.foundation.text.n(9, h1Var3);
                                        i0Var2.t0(objU6);
                                    }
                                    Function1 function1 = (Function1) objU6;
                                    Object objU7 = i0Var2.U();
                                    if (objU7 == w0Var2) {
                                        objU7 = new androidx.compose.foundation.text.n(10, h1Var4);
                                        i0Var2.t0(objU7);
                                    }
                                    coil.compose.l.b(strB, null, qVarJ2, null, null, null, function1, (Function1) objU7, null, nVar, null, i0Var2, 113246256, 6, 14968);
                                    i0Var2.s(false);
                                } else {
                                    i0Var2.j0(-138755551);
                                    com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new r(str), null, i0Var2, 0, 62);
                                    com.airbnb.lottie.j value = lVarG.getValue();
                                    Boolean boolValueOf = Boolean.valueOf(lVarG.d());
                                    boolean zG = i0Var2.g(lVarG);
                                    Object objU8 = i0Var2.U();
                                    if (zG || objU8 == w0Var2) {
                                        objU8 = new CartCroutonBannerKt$CartCroutonBanner$5$3$1(lVarG, h1Var4, h1Var3, null);
                                        i0Var2.t0(objU8);
                                    }
                                    j.i(value, boolValueOf, (Function2) objU8, i0Var2);
                                    com.airbnb.lottie.j value2 = lVarG.getValue();
                                    if (value2 == null) {
                                        i0Var2.j0(-138409189);
                                    } else {
                                        i0Var2.j0(-138409188);
                                        float fWidth = value2.f14299k.width();
                                        int iHeight = value2.f14299k.height();
                                        float f3 = fWidth / (iHeight >= 1 ? iHeight : 1);
                                        if (f2 == null && f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            qVarA2 = androidx.compose.foundation.layout.c.a(f3, qVarA2, false);
                                        }
                                        com.airbnb.lottie.compose.c.b(value2, in.swiggy.android.widget.compose.kit.e.j(qVarThen.then(qVarA2), "croutonBannerLottie"), false, null, 0, false, nVar, false, i0Var2, 0, 1572864, 4128764);
                                    }
                                    i0Var2.s(false);
                                    i0Var2.s(false);
                                }
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 3072, 6);
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(hVar, i2, i4) { // from class: in.swiggy.android.compose.cartcrouton.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f33120a;
                public final /* synthetic */ h b;

                {
                    this.f33120a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f33120a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            c.a(this.b, mVar2, j.t(1));
                            break;
                        default:
                            c.a(this.b, mVar2, j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(e0 e0Var, Function0 function0, m mVar, int i2) {
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(374836390);
        int i3 = (i0Var.g(e0Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, e0Var.b.getDimen());
            float f2 = e0Var.f80017c;
            List listW0 = CollectionsKt.w0(e0Var.f80016a, 3);
            int size = listW0.size() - 1;
            if (size < 0) {
                size = 0;
            }
            i0Var.j0(1866375751);
            b0 b0Var = (b0) i0Var.k(c0.f44682a);
            i0Var.s(false);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
            i0Var.j0(-163534158);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
            i0Var.s(false);
            n nVar = n.b;
            q qVarG = n2.g(in.swiggy.android.widget.compose.kit.e.j(n2.s(nVar, (size * f2) + fJ), "leadingImageStack"), fJ);
            boolean z = function0 != null;
            boolean z2 = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(6, function0);
                i0Var.t0(objU);
            }
            q qVarD = in.swiggy.android.widget.compose.kit.e.d(qVarG, (Function0) objU, z);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            float f3 = f2;
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1803769041);
            int i4 = 0;
            for (Object obj : listW0) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                f0 f0Var = (f0) obj;
                q qVarO = n2.o(n1.h(f3 * i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), fJ);
                androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
                q qVarA = androidx.compose.ui.draw.n.a(qVarO, fVar);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                q qVarK = k.k(p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), fJ2);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                androidx.compose.ui.g gVar2 = gVar;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                coil.compose.l.b(f0Var.f80021a, null, androidx.compose.ui.draw.n.a(n2.f3607c, fVar), cVar, cVar, null, null, null, null, o.f7679a, null, i0Var, 36912, 6, 15328);
                i0Var.s(true);
                fJ = fJ;
                cVarA0 = cVar;
                i4 = i5;
                gVar = gVar2;
                nVar = nVar;
                fJ2 = fJ2;
                f3 = f3;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(e0Var, function0, i2, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    public static final void c(g0 g0Var, Function0 function0, m mVar, int i2) {
        int dimen;
        Integer numValueOf;
        androidx.compose.ui.unit.g gVar;
        float f2;
        float fJ;
        int iIntValue;
        int iIntValue2;
        g0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1019627460);
        int i3 = i2 | (i0Var.g(g0Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = g0Var instanceof d0;
            if (z) {
                dimen = ((d0) g0Var).b.getDimen();
            } else if (g0Var instanceof f0) {
                dimen = ((f0) g0Var).f80022c.getDimen();
            } else if (g0Var instanceof in.swiggy.dls.componentkit.basecrouton.models.c0) {
                dimen = ((in.swiggy.dls.componentkit.basecrouton.models.c0) g0Var).f80000c.getDimen();
            } else {
                if (!(g0Var instanceof e0)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                dimen = ((e0) g0Var).b.getDimen();
            }
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, dimen);
            androidx.compose.ui.graphics.q qVar = null;
            if (z) {
                LeadingImageCornerSize leadingImageCornerSize = ((d0) g0Var).f80007c;
                if (leadingImageCornerSize != null) {
                    numValueOf = Integer.valueOf(leadingImageCornerSize.getDimen());
                } else {
                    numValueOf = null;
                }
            } else if (g0Var instanceof f0) {
                LeadingImageCornerSize leadingImageCornerSize2 = ((f0) g0Var).f80023d;
                if (leadingImageCornerSize2 != null) {
                    numValueOf = Integer.valueOf(leadingImageCornerSize2.getDimen());
                } else {
                    numValueOf = null;
                }
            } else if (g0Var instanceof in.swiggy.dls.componentkit.basecrouton.models.c0) {
                LeadingImageCornerSize leadingImageCornerSize3 = ((in.swiggy.dls.componentkit.basecrouton.models.c0) g0Var).f80001d;
                if (leadingImageCornerSize3 != null) {
                    numValueOf = Integer.valueOf(leadingImageCornerSize3.getDimen());
                } else {
                    numValueOf = null;
                }
            } else {
                if (!(g0Var instanceof e0)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                LeadingImageCornerSize leadingImageCornerSize4 = ((e0) g0Var).f80018d;
                if (leadingImageCornerSize4 != null) {
                    numValueOf = Integer.valueOf(leadingImageCornerSize4.getDimen());
                } else {
                    numValueOf = null;
                }
            }
            if (numValueOf == null) {
                i0Var.j0(1713618016);
                i0Var.s(false);
                gVar = null;
            } else {
                i0Var.j0(1713618017);
                float fJ3 = kotlin.jvm.internal.m.j(i0Var, numValueOf.intValue());
                i0Var.s(false);
                gVar = new androidx.compose.ui.unit.g(fJ3);
            }
            if (gVar == null) {
                i0Var.j0(609469164);
                i0Var.j0(49132942);
                x xVar = (x) i0Var.k(in.swiggy.android.dls.compose.theme.y.f44895a);
                i0Var.s(false);
                xVar.getClass();
                i0Var.s(false);
                f2 = 2.0f;
            } else {
                i0Var.j0(609458779);
                i0Var.s(false);
                f2 = gVar.f8729a;
            }
            boolean z2 = z && ((d0) g0Var).f80008d;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(f2);
            q qVarK = n.b;
            q qVarO = n2.o(in.swiggy.android.widget.compose.kit.e.j(qVarK, "leadingImage"), fJ2);
            if (z2) {
                i0Var.j0(1713976036);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
                i0Var.s(false);
            } else {
                i0Var.j0(1714069594);
                i0Var.s(false);
                fJ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            q qVarE = androidx.compose.ui.draw.n.e(qVarO, fJ, fVarB, false, 0L, 0L, 24);
            if (z2) {
                i0Var.j0(1714231321);
                float fJ4 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                qVarK = k.k(p.f(qVarK, fJ4, wVar.Q1(), fVarB), kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
                i0Var.s(false);
            } else {
                i0Var.j0(1714581590);
                i0Var.s(false);
            }
            q qVarA = androidx.compose.ui.draw.n.a(qVarE.then(qVarK), fVarB);
            boolean z3 = function0 != null;
            boolean z4 = (i3 & 112) == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z4 || objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.screen.d(5, function0);
                i0Var.t0(objU);
            }
            q qVarD = in.swiggy.android.widget.compose.kit.e.d(qVarA, (Function0) objU, z3);
            androidx.compose.ui.layout.n nVar = o.b;
            if (z) {
                i0Var.j0(1714806371);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(fJ2);
                d0 d0Var = (d0) g0Var;
                in.swiggy.android.dls.imageloading.e eVar = d0Var.f80006a;
                boolean zG = i0Var.g(eVar.f45173a) | i0Var.e(iS);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    objU2 = eVar.b.b(iS, iS, eVar.f45173a);
                    i0Var.t0(objU2);
                }
                String str = (String) objU2;
                Integer num = d0Var.f80009e;
                if (num == null) {
                    i0Var.j0(609516703);
                    i0Var.j0(1866375751);
                    b0 b0Var = (b0) i0Var.k(c0.f44682a);
                    i0Var.s(false);
                    iIntValue2 = b0Var.f44669a;
                    i0Var.s(false);
                } else {
                    i0Var.j0(609514998);
                    i0Var.s(false);
                    iIntValue2 = num.intValue();
                }
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(iIntValue2, i0Var, 0);
                coil.compose.l.b(str, null, qVarD, cVarA0, cVarA0, null, null, null, null, nVar, null, i0Var, 36912, 6, 15328);
                i0Var.s(false);
            } else if (g0Var instanceof f0) {
                i0Var.j0(1715528082);
                f0 f0Var = (f0) g0Var;
                Integer num2 = f0Var.f80024e;
                if (num2 == null) {
                    i0Var.j0(609532351);
                    i0Var.j0(1866375751);
                    b0 b0Var2 = (b0) i0Var.k(c0.f44682a);
                    i0Var.s(false);
                    iIntValue = b0Var2.f44669a;
                    i0Var.s(false);
                } else {
                    i0Var.j0(609530646);
                    i0Var.s(false);
                    iIntValue = num2.intValue();
                }
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0);
                coil.compose.l.b(f0Var.f80021a, null, qVarD, cVarA1, cVarA1, null, null, null, null, nVar, null, i0Var, 36912, 6, 15328);
                i0Var.s(false);
            } else if (g0Var instanceof in.swiggy.dls.componentkit.basecrouton.models.c0) {
                i0Var.j0(1716017355);
                in.swiggy.dls.componentkit.basecrouton.models.c0 c0Var = (in.swiggy.dls.componentkit.basecrouton.models.c0) g0Var;
                androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(c0Var.f79999a, i0Var, 0);
                Integer num3 = c0Var.b;
                if (num3 == null) {
                    i0Var.j0(1716147058);
                } else {
                    i0Var.j0(1716147059);
                    qVar = new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, num3.intValue()), 5);
                }
                i0Var.s(false);
                p.a(cVarA2, null, qVarD, null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var, 24632, 40);
                i0Var.s(false);
            } else {
                if (!(g0Var instanceof e0)) {
                    throw defpackage.w.y(609504940, i0Var, false);
                }
                i0Var.j0(609554534);
                b((e0) g0Var, function0, i0Var, i3 & 126);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(g0Var, function0, i2, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    public static final void d(i iVar, q qVar, m mVar, int i2) {
        int i3;
        i iVar2;
        q qVar2;
        float f2;
        boolean z;
        q qVarA;
        ?? r0;
        Function1 function1;
        androidx.compose.foundation.layout.d dVar;
        boolean z2;
        q qVarI;
        q qVarG;
        Integer num;
        Integer num2;
        iVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1971787174);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? i0Var.g(iVar) : i0Var.i(iVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            h0 h0Var = iVar.f80043i;
            boolean z3 = (h0Var == null || h0Var.b) ? false : true;
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            androidx.compose.ui.unit.g gVar = (h0Var == null || (num2 = h0Var.f80034c) == null) ? null : new androidx.compose.ui.unit.g(dVar2.n0(num2.intValue()));
            float f3 = 12.0f;
            if (gVar == null) {
                i0Var.j0(806913867);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                f2 = 12.0f;
            } else {
                i0Var.j0(806910674);
                i0Var.s(false);
                f2 = gVar.f8729a;
            }
            androidx.compose.ui.unit.g gVar2 = (h0Var == null || (num = h0Var.f80035d) == null) ? null : new androidx.compose.ui.unit.g(dVar2.n0(num.intValue()));
            if (gVar2 == null) {
                i0Var.j0(806918699);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            } else {
                i0Var.j0(806915289);
                i0Var.s(false);
                f3 = gVar2.f8729a;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp));
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            boolean zG = i0Var.g(context) | i0Var.f(jQ1);
            Object objU = i0Var.U();
            Object obj = l.f6605a;
            if (zG || objU == obj) {
                objU = new in.swiggy.dls.componentkit.basecrouton.ui.d(context, androidx.compose.ui.graphics.i0.l(jQ1) < 0.5f ? "#434548" : "#787A8040", Integer.valueOf(androidx.compose.ui.graphics.i0.o(jQ1)));
                i0Var.t0(objU);
            }
            in.swiggy.dls.componentkit.basecrouton.ui.d dVar3 = (in.swiggy.dls.componentkit.basecrouton.ui.d) objU;
            qVar2 = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.input.pointer.f0.a(n2.e(qVar2, 1.0f), Unit.f87273a, g.f33129a)), "crouton_card_container");
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar4 = k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar4, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            float f4 = f3;
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function6);
            in.swiggy.dls.componentkit.basecrouton.models.d dVar5 = iVar.f80042h;
            Function0 function7 = dVar5 != null ? dVar5.f80004c : null;
            boolean z4 = z3;
            q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(qVar2, "crouton_root_layout"), 1.0f);
            if (z4) {
                z = false;
                i0Var.j0(-1531957554);
                i0Var.s(false);
                qVarA = qVar2;
            } else {
                i0Var.j0(-1532321773);
                boolean zI = i0Var.i(dVar3);
                Object objU2 = i0Var.U();
                if (zI || objU2 == obj) {
                    objU2 = new in.swiggy.android.commonsui.ui.arch.c(dVar3, 5);
                    i0Var.t0(objU2);
                }
                qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.h.a(qVar2, (Function1) objU2), fVarB);
                z = false;
                i0Var.s(false);
            }
            q qVarThen = qVarE.then(qVarA);
            if (function7 != null) {
                r0 = z;
                function1 = function5;
                dVar = dVar4;
                z2 = true;
                qVarI = p.i(qVar2, null, null, true, null, null, function7, 24);
            } else {
                r0 = z;
                function1 = function5;
                dVar = dVar4;
                z2 = true;
                qVarI = qVar2;
            }
            q qVarThen2 = qVarThen.then(qVarI);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, r0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA2, function2);
            j.r(i0Var, kVarM2, function3);
            Function1 function8 = function1;
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function8);
            j.r(i0Var, qVarD2, function6);
            iVar2 = iVar;
            h hVar = iVar2.f80047m;
            if (hVar == null) {
                i0Var.j0(1706972296);
            } else {
                i0Var.j0(1706972297);
                a(hVar, i0Var, r0);
            }
            i0Var.s(r0);
            in.swiggy.dls.componentkit.basecrouton.models.i0 i0Var2 = iVar2.f80040f;
            if (i0Var2 == null) {
                i0Var.j0(1707074193);
            } else {
                i0Var.j0(1707074194);
                l(i0Var2, i0Var, r0);
            }
            i0Var.s(r0);
            q qVarM = k.m(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(qVar2, 1.0f));
            in.swiggy.android.discovery.viewmodels.l lVar = h0Var != 0 ? h0Var.f80033a : null;
            if (lVar == null || (lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.f)) {
                i0Var.j0(-1468941611);
                qVarG = n2.g(qVarM, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp));
                i0Var.s(r0);
            } else if (lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.g) {
                i0Var.j0(-1468937468);
                qVarG = n2.i(kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_86dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarM);
                i0Var.s(r0);
            } else {
                if (!(lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.e)) {
                    throw defpackage.w.y(-1468945783, i0Var, r0);
                }
                i0Var.j0(-1468932033);
                qVarG = n2.g(qVarM, kotlin.jvm.internal.m.j(i0Var, ((in.swiggy.dls.componentkit.basecrouton.models.e) lVar).f80015c));
                i0Var.s(r0);
            }
            q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(qVarG, "content_container");
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(r23);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, function2);
            j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function8);
            j.r(i0Var, qVarD3, function6);
            e(iVar2, i0Var, ((i4 << 3) & 112) | 6);
            i0Var.s(z2);
            i0Var.s(z2);
            i0Var.s(z2);
        } else {
            iVar2 = iVar;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(iVar2, qVar2, i2, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:69:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141  */
    /* JADX WARN: Code duplicated, block: B:79:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    public static final void e(i iVar, m mVar, int i2) {
        int i3;
        i iVar2;
        i0 i0Var;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        TextColor textColor2;
        boolean z;
        androidx.compose.ui.text.style.k kVar;
        Function0 function0;
        boolean z2;
        boolean z3;
        Object objU;
        n nVar;
        boolean z4;
        i0 i0Var2;
        TextStyleV2 textStyleV3;
        TextColor textColor3;
        ?? r1;
        TextStyleV2 textStyleV4;
        TextColor textColor4;
        n nVar2;
        i0 i0Var3;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(1816172472);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var4.g(k2.f3597a) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var4.g(iVar) : i0Var4.i(iVar) ? 32 : 16;
        }
        if (i0Var4.Z(i3 & 1, (i3 & 19) != 18)) {
            g0 g0Var = iVar.f80037c;
            in.swiggy.dls.componentkit.basecrouton.models.d dVar = iVar.f80042h;
            n nVar3 = n.b;
            if (g0Var == null) {
                i0Var4.j0(1891177959);
            } else {
                i0Var4.j0(1891177960);
                c(g0Var, dVar != null ? dVar.f80005d : null, i0Var4, 0);
                i0Var4.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var4.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var4.s(false);
                d0Var.getClass();
                n1.a(i0Var4, n2.s(nVar3, 8.0f));
            }
            i0Var4.s(false);
            Object objU2 = i0Var4.U();
            Object obj = l.f6605a;
            if (objU2 == obj) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            q qVarA = j2.a(nVar3, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            q qVarD = androidx.compose.ui.j.d(i0Var4, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function1);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var4, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var4, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var4, qVarD, function6);
            h(iVar.f80036a, i0Var4, 0);
            o0 o0Var = iVar.b;
            if (o0Var == null) {
                i0Var4.j0(239240606);
                i0Var4.s(false);
                z4 = false;
                i0Var2 = i0Var4;
                nVar = nVar3;
            } else {
                i0Var4.j0(239240607);
                int i4 = i3;
                String str = o0Var.f80107a;
                p0 p0Var = o0Var.b;
                if (p0Var == null || (textStyleV2 = p0Var.b) == null) {
                    textStyleV2 = in.swiggy.dls.componentkit.basecrouton.models.j.f80057c;
                }
                if (p0Var == null || (textColor = p0Var.f80117a) == null) {
                    textColor = in.swiggy.dls.componentkit.basecrouton.models.j.f80058d;
                }
                if (p0Var != null) {
                    textColor2 = textColor;
                    z = p0Var.f80118c;
                    if (z) {
                        kVar = androidx.compose.ui.text.style.k.f8660c;
                    } else {
                        kVar = androidx.compose.ui.text.style.k.b;
                    }
                    if (dVar != null) {
                        function0 = dVar.b;
                    } else {
                        function0 = null;
                    }
                    if (function0 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i4 & 112) != 32 || ((i4 & 64) != 0 && i0Var4.i(iVar))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU = i0Var4.U();
                    if (z3 || objU == obj) {
                        objU = new f(iVar, 1);
                        i0Var4.t0(objU);
                    }
                    nVar = nVar3;
                    i0 i0Var5 = i0Var4;
                    f(str, textStyleV2, textColor2, kVar, p.i(nVar3, lVar, null, z2, null, null, (Function0) objU, 24), i0Var5, 0);
                    z4 = false;
                    i0Var5.s(false);
                    i0Var2 = i0Var5;
                } else {
                    textColor2 = textColor;
                }
                if (z) {
                    kVar = androidx.compose.ui.text.style.k.f8660c;
                } else {
                    kVar = androidx.compose.ui.text.style.k.b;
                }
                if (dVar != null) {
                    function0 = dVar.b;
                } else {
                    function0 = null;
                }
                if (function0 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 112) != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                objU = i0Var4.U();
                if (z3) {
                    objU = new f(iVar, 1);
                    i0Var4.t0(objU);
                } else {
                    objU = new f(iVar, 1);
                    i0Var4.t0(objU);
                }
                nVar = nVar3;
                i0 i0Var6 = i0Var4;
                f(str, textStyleV2, textColor2, kVar, p.i(nVar3, lVar, null, z2, null, null, (Function0) objU, 24), i0Var6, 0);
                z4 = false;
                i0Var6.s(false);
                i0Var2 = i0Var6;
            }
            i0Var2.s(true);
            in.swiggy.dls.componentkit.basecrouton.models.a aVar = iVar.f80039e;
            if (aVar == null) {
                i0Var2.j0(1892440713);
                i0Var2.s(z4);
                r1 = z4;
                i0Var3 = i0Var2;
                iVar2 = iVar;
                nVar2 = nVar;
            } else {
                o0 o0Var2 = aVar.f79981a;
                i0Var2.j0(1892440714);
                i0Var2.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var2.s(z4);
                d0Var2.getClass();
                n1.a(i0Var2, n2.s(nVar, 8.0f));
                q qVarK = k.k(in.swiggy.android.widget.compose.kit.e.c(in.swiggy.android.widget.compose.kit.e.j(p.d(androidx.compose.ui.draw.n.a(n2.i(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.u(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_100dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar)), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp))), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.dls.componentkit.d.dls_ck_rating_green), androidx.compose.ui.graphics.i0.b), "croutonButton"), aVar.f79982c), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp));
                androidx.compose.foundation.layout.a0 a0VarA2 = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarK);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                j.r(i0Var2, a0VarA2, function2);
                j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                j.r(i0Var2, qVarD2, function6);
                String str2 = o0Var2.f80107a;
                q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "croutonButtonTitle");
                p0 p0Var2 = o0Var2.b;
                if (p0Var2 == null || (textStyleV3 = p0Var2.b) == null) {
                    textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
                if (p0Var2 == null || (textColor3 = p0Var2.f80117a) == null) {
                    textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                i0 i0Var7 = i0Var2;
                n nVar4 = nVar;
                TextColor textColor5 = textColor3;
                r1 = 0;
                com.facebook.internal.x.g(str2, textStyleV3, textColor5, qVarJ, 1, null, 2, false, null, false, null, null, null, i0Var7, 1597440, 0, 8096);
                o0 o0Var3 = aVar.b;
                if (o0Var3 == null) {
                    i0Var7.j0(103198537);
                    i0Var7.s(false);
                    nVar2 = nVar4;
                } else {
                    i0Var7.j0(103198538);
                    String str3 = o0Var3.f80107a;
                    q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar4, "croutonButtonSubtitle");
                    p0 p0Var3 = o0Var3.b;
                    if (p0Var3 == null || (textStyleV4 = p0Var3.b) == null) {
                        textStyleV4 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    if (p0Var3 == null || (textColor4 = p0Var3.f80117a) == null) {
                        textColor4 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                    TextColor textColor6 = textColor4;
                    nVar2 = nVar4;
                    com.facebook.internal.x.g(str3, textStyleV4, textColor6, qVarJ2, 1, null, 2, false, null, false, null, null, null, i0Var7, 1597440, 0, 8096);
                    i0Var7.s(false);
                }
                i0Var7.s(true);
                i0Var7.s(false);
                iVar2 = iVar;
                i0Var3 = i0Var7;
            }
            u0 u0Var = iVar2.f80038d;
            if (u0Var == null) {
                i0Var3.j0(1894566569);
            } else {
                i0Var3.j0(1894566570);
                i0Var3.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var3.s(r1);
                d0Var3.getClass();
                n1.a(i0Var3, n2.s(nVar2, 8.0f));
                i(u0Var, i0Var3, r1);
            }
            i0Var3.s(r1);
            i0Var = i0Var3;
        } else {
            iVar2 = iVar;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(iVar2, i2, 6);
        }
    }

    public static final void f(String str, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.text.style.k kVar, q qVar, m mVar, int i2) {
        i0 i0Var;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-456598335);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.e(textStyleV2.ordinal()) ? 32 : 16) | (i0Var2.e(textColor.ordinal()) ? 256 : 128) | (i0Var2.g(kVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var = i0Var2;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.foundation.t.b(in.swiggy.android.widget.compose.kit.e.j(qVar, "subtitle_text_view")), 1, null, 1, false, null, false, null, null, kVar, i0Var, (i3 & 14) | 1597440 | (i3 & 112) | (i3 & 896), (i3 >> 3) & 896, 4000);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(str, textStyleV2, textColor, kVar, qVar, i2, 2);
        }
    }

    public static final void g(o0 o0Var, q qVar, m mVar, int i2, int i3) {
        q qVar2;
        int i4;
        i0 i0Var;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        Integer num;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1117491713);
        int i5 = (i0Var2.g(o0Var) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i5 | (i0Var2.g(qVar2) ? 32 : 16);
        }
        int iIntValue = 1;
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            if (i6 != 0) {
                qVar2 = n.b;
            }
            i0Var = i0Var2;
            String str = o0Var.f80107a;
            p0 p0Var = o0Var.b;
            if (p0Var == null || (textStyleV2 = p0Var.b) == null) {
                textStyleV2 = in.swiggy.dls.componentkit.basecrouton.models.j.f80056a;
            }
            if (p0Var == null || (textColor = p0Var.f80117a) == null) {
                textColor = in.swiggy.dls.componentkit.basecrouton.models.j.b;
            }
            androidx.compose.ui.text.style.k kVar = (p0Var == null || !p0Var.f80118c) ? androidx.compose.ui.text.style.k.b : androidx.compose.ui.text.style.k.f8660c;
            if (p0Var != null && (num = p0Var.f80119d) != null) {
                iIntValue = num.intValue();
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, qVar2, iIntValue, null, 2, false, null, false, null, null, kVar, i0Var, ((i4 << 6) & 7168) | 1572864, 0, 4000);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(o0Var, qVar2, i2, i3);
        }
    }

    public static final void h(s0 s0Var, m mVar, int i2) {
        s0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1432467760);
        int i3 = (i0Var.g(s0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean z = s0Var instanceof r0;
            n nVar = n.b;
            if (z) {
                i0Var.j0(2082987773);
                g(((r0) s0Var).f80139a, in.swiggy.android.widget.compose.kit.e.j(nVar, "title_text_view"), i0Var, 0, 0);
                i0Var.s(false);
            } else {
                if (!(s0Var instanceof q0)) {
                    throw defpackage.w.y(2082986338, i0Var, false);
                }
                i0Var.j0(2082991478);
                q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "title_text_view");
                i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(1416489184);
                Iterator it = ((q0) s0Var).f80130a.iterator();
                while (it.hasNext()) {
                    g((o0) it.next(), null, i0Var, 0, 2);
                }
                a1.x(i0Var, false, true, false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(s0Var, i2, 1);
        }
    }

    public static final void i(u0 u0Var, m mVar, int i2) {
        in.swiggy.android.dls.icon.compose.b bVar;
        u0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1040007216);
        int i3 = (i0Var.g(u0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarA = androidx.compose.ui.draw.n.a(n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "trailingIconContainer"), kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_28dp)), androidx.compose.foundation.shape.g.f4514a);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarA, wVar.S(), androidx.compose.ui.graphics.i0.b);
            Function0 function0 = u0Var.b;
            v0 v0Var = u0Var.f80157a;
            boolean z = function0 != null;
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.header.c(u0Var, 29);
                i0Var.t0(objU);
            }
            q qVarD2 = in.swiggy.android.widget.compose.kit.e.d(qVarD, (Function0) objU, z);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
            if (Intrinsics.e(v0Var, v.f80159c)) {
                bVar = in.swiggy.android.accounts.utils.b.b;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                    in.swiggy.android.accounts.utils.b.b = bVar;
                }
            } else if (Intrinsics.e(v0Var, in.swiggy.dls.componentkit.basecrouton.models.t.f80151c)) {
                bVar = androidx.transition.h.f12101d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar;
                }
            } else if (Intrinsics.e(v0Var, u.f80156c)) {
                bVar = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f74714a;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_up_12dp);
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f74714a = bVar;
                }
            } else {
                if (!Intrinsics.e(v0Var, in.swiggy.dls.componentkit.basecrouton.models.w.f80160c)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                bVar = in.swiggy.android.dish.dishviewmodels.h0.f43565c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_delete_16dp);
                    in.swiggy.android.dish.dishviewmodels.h0.f43565c = bVar;
                }
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "trailingIcon"), kotlin.jvm.internal.m.j(i0Var, Intrinsics.e(v0Var, in.swiggy.dls.componentkit.basecrouton.models.w.f80160c) ? in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp)), IconColor.TEXT_COLOR_LOW_EMPHASIS, false, i0Var, 3120, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(u0Var, i2, 2);
        }
    }

    public static final void j(final i iVar, final String str, q qVar, m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        iVar.getClass();
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1783385971);
        int i5 = i2 | (i0Var.g(iVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (i0Var.g(qVar) ? 256 : 128);
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            q qVar3 = i6 != 0 ? n.b : qVar;
            final String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.cart.crouton.b.cart_crouton_accessibility_action);
            boolean z = (i4 & 112) == 32;
            int i7 = i4 & 14;
            boolean zG = (i7 == 4) | z | i0Var.g(strA);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new Function1() { // from class: in.swiggy.android.compose.cartcrouton.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        b0Var.getClass();
                        androidx.compose.ui.semantics.y.h(b0Var, str);
                        in.swiggy.dls.componentkit.basecrouton.models.a aVar = iVar.f80039e;
                        if (aVar != null) {
                            androidx.compose.ui.semantics.y.i(b0Var, kotlin.collections.z.c(new androidx.compose.ui.semantics.f(strA, new f(aVar, 0))));
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVar3, false, (Function1) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            d(iVar, null, i0Var, i7);
            i0Var.s(true);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(iVar, str, qVar2, i2, i3, 23);
        }
    }

    public static final void k(final Integer num, final Integer num2, final Integer num3, m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-398597129);
        int i3 = (i0Var.g(num) ? 4 : 2) | i2 | (i0Var.g(num2) ? 32 : 16) | (i0Var.g(num3) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else {
            if (num == null || num2 == null || num3 == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(num, num2, num3, i2, i4) { // from class: in.swiggy.android.compose.cartcrouton.d

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f33123a;
                        public final /* synthetic */ Integer b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Integer f33124c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Integer f33125d;

                        {
                            this.f33123a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f33123a;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    c.k(this.b, this.f33124c, this.f33125d, mVar2, j.t(1));
                                    break;
                                default:
                                    c.k(this.b, this.f33124c, this.f33125d, mVar2, j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, i3 & 14), null, n2.g(n2.s(n.b, num2.intValue()), num3.intValue()), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(num, num2, num3, i2, i5) { // from class: in.swiggy.android.compose.cartcrouton.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f33123a;
                public final /* synthetic */ Integer b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Integer f33124c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Integer f33125d;

                {
                    this.f33123a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f33123a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            c.k(this.b, this.f33124c, this.f33125d, mVar2, j.t(1));
                            break;
                        default:
                            c.k(this.b, this.f33124c, this.f33125d, mVar2, j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void l(in.swiggy.dls.componentkit.basecrouton.models.i0 i0Var, m mVar, int i2) {
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1535449814);
        int i3 = (i0Var2.g(i0Var) ? 4 : 2) | i2;
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarO = k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "croutonNudge"), 1.0f), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_1_5dp), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_1_5dp), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_1_5dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            NudgeVariant nudgeVariant = i0Var.f80048a;
            q qVarC = androidx.compose.ui.draw.n.c(qVarO, com.google.android.play.core.appupdate.b.A0(nudgeVariant.getBackgroundRes(), i0Var2, 0), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54);
            i0Var2.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            q qVarN = k.n(qVarC, 12.0f, 4.0f, 12.0f, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
            i2 i2VarA = g2.a(k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            if (nudgeVariant.getIconDirection() == NudgeIconDirection.START) {
                i0Var2.j0(-1103774266);
                k(nudgeVariant.getIconRes(), nudgeVariant.getIconWidthPx(), nudgeVariant.getIconHeightPx(), i0Var2, 0);
                n1.a(i0Var2, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6)));
            } else {
                i0Var2.j0(-1117735116);
            }
            i0Var2.s(false);
            com.facebook.internal.x.g(i0Var.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, nudgeVariant.getTextColor(), null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8104);
            if (nudgeVariant.getIconDirection() == NudgeIconDirection.END) {
                i0Var2.j0(-1103265370);
                n1.a(i0Var2, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6)));
                z = false;
                k(nudgeVariant.getIconRes(), nudgeVariant.getIconWidthPx(), nudgeVariant.getIconHeightPx(), i0Var2, 0);
            } else {
                z = false;
                i0Var2.j0(-1117735116);
            }
            i0Var2.s(z);
            i0Var2.s(true);
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(i0Var, i2, 3);
        }
    }
}
