package in.swiggy.android.compose.mrocart;

import android.content.res.Configuration;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.p0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import in.swiggy.dls.componentkit.basecrouton.models.k0;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s {
    public static final void a(final x xVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.animation.core.b bVar;
        androidx.compose.animation.core.b bVar2;
        xVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(204020164);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(xVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(xVar.f33828m, (LifecycleOwner) null, Lifecycle.State.RESUMED, (CoroutineContext) null, i0Var, 384, 5);
            z zVar = ((t) y2VarCollectAsStateWithLifecycle.getValue()).f33807c;
            if (zVar == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.compose.mrocart.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    s.a(xVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    s.a(xVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                boolean z = ((t) y2VarCollectAsStateWithLifecycle.getValue()).f33808d && !((t) y2VarCollectAsStateWithLifecycle.getValue()).f33809e;
                boolean zI = i0Var.i(xVar);
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zI || objU == w0Var) {
                    objU = new q(xVar, 0);
                    i0Var.t0(objU);
                }
                coil3.svg.internal.a.a(z, (Function0) objU, i0Var, 0, 0);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var.t0(objU2);
                }
                androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU2;
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var.t0(objU3);
                }
                androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU3;
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = androidx.compose.runtime.j.p(0);
                    i0Var.t0(objU4);
                }
                g1 g1Var = (g1) objU4;
                Object objU5 = i0Var.U();
                if (objU5 == w0Var) {
                    objU5 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU5);
                }
                h1 h1Var = (h1) objU5;
                Unit unit = Unit.f87273a;
                boolean zI2 = i0Var.i(bVar3) | i0Var.i(bVar4);
                Object objU6 = i0Var.U();
                if (zI2 || objU6 == w0Var) {
                    bVar = bVar3;
                    MroCartSheetKt$MroCartSheet$2$1 mroCartSheetKt$MroCartSheet$2$1 = new MroCartSheetKt$MroCartSheet$2$1(bVar, g1Var, h1Var, bVar4, null);
                    bVar2 = bVar4;
                    i0Var.t0(mroCartSheetKt$MroCartSheet$2$1);
                    objU6 = mroCartSheetKt$MroCartSheet$2$1;
                } else {
                    bVar2 = bVar4;
                    bVar = bVar3;
                }
                androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU6);
                a0 a0Var = zVar.f80179f;
                boolean zI3 = i0Var.i(a0Var) | i0Var.i(bVar2) | i0Var.i(bVar);
                Object objU7 = i0Var.U();
                if (zI3 || objU7 == w0Var) {
                    objU7 = new MroCartSheetKt$MroCartSheet$3$1(a0Var, bVar2, bVar, null);
                    i0Var.t0(objU7);
                }
                androidx.compose.runtime.j.g(i0Var, a0Var, (Function2) objU7);
                kotlin.ranges.r.c(zVar.f80180g.f80167f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                int i6 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp;
                com.facebook.appevents.internal.e.e(((t) y2VarCollectAsStateWithLifecycle.getValue()).f33810f, androidx.compose.runtime.internal.g.d(-1953512263, new com.swiggy.android.dw.renderer.compose.view.k(zVar, bVar, bVar2, h1Var, g1Var, 5), i0Var), i0Var, 48);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.compose.mrocart.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i7) {
                        case 0:
                            s.a(xVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            s.a(xVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(float f2, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        p pVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1293669551);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    pVar = new p(f2, i2, 0);
                }
            } else {
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jX1 = wVar.X1();
                float f3 = 16.0f * f2;
                float f4 = 2.0f * f2;
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.g(com.swiggy.gandalf.widgets.v2.h.l(nVar, f3, i0Var, nVar, 1.0f), f4), f2);
                boolean zF = i0Var.f(jX1);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new androidx.compose.foundation.text.c(jX1, 8);
                    i0Var.t0(objU);
                }
                f2.c(qVarJ, (Function1) objU, i0Var, 0);
                com.swiggy.gandalf.widgets.v2.h.D(nVar, f3, i0Var, true);
            }
            y1VarW.f6839d = pVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            pVar = new p(f2, i2, 1);
            y1VarW.f6839d = pVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    public static final void c(final o0 o0Var, final o0 o0Var2, final long j2, final TextStyleV2 textStyleV2, final TextColor textColor, TextColor textColor2, final androidx.compose.ui.q qVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        i0 i0Var;
        final TextColor textColor3;
        int i5;
        TextColor textColor4;
        Function0 function1;
        TextColor textColor5;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-410521624);
        int i6 = i2 | (i0Var2.g(o0Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= i0Var2.g(o0Var2) ? 32 : 16;
        }
        int i7 = i6 | (i0Var2.f(j2) ? 256 : 128) | (i0Var2.e(textStyleV2.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.e(textColor.ordinal()) ? 16384 : 8192);
        if ((i3 & 32) != 0) {
            i4 = Streams.DEFAULT_BUFFER_SIZE;
        } else {
            if (i0Var2.e(textColor2 == null ? -1 : textColor2.ordinal())) {
                i4 = 131072;
            } else {
                i4 = Streams.DEFAULT_BUFFER_SIZE;
            }
        }
        int i8 = i7 | i4 | (i0Var2.g(qVar) ? 1048576 : 524288) | (i0Var2.i(function0) ? 8388608 : 4194304);
        if (i0Var2.Z(i8 & 1, (4793491 & i8) != 4793490)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                if ((i3 & 32) != 0) {
                    i5 = i8 & (-458753);
                    textColor4 = textColor;
                }
                i0Var2.t();
                androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(qVar, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_54dp)), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp))), j2, androidx.compose.ui.graphics.i0.b), t1.a(), new e0(3, function0));
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                int i9 = i5 >> 6;
                com.facebook.internal.x.g(o0Var.f80107a, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var2, (i9 & 112) | 24576 | (i9 & 896), 0, 8168);
                i0Var = i0Var2;
                if (o0Var2 == null) {
                    i0Var.j0(-931639310);
                    i0Var.s(false);
                    textColor5 = textColor4;
                } else {
                    i0Var.j0(-931639309);
                    textColor5 = textColor4;
                    com.facebook.internal.x.g(o0Var2.f80107a, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor5, null, 1, null, 0, false, null, false, null, null, null, i0Var, ((i5 >> 9) & 896) | 24624, 0, 8168);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                i0Var.s(true);
                textColor3 = textColor5;
            } else {
                i0Var2.c0();
                if ((i3 & 32) != 0) {
                    i8 &= -458753;
                }
            }
            i5 = i8;
            textColor4 = textColor2;
            i0Var2.t();
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.j.a(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(qVar, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_54dp)), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp))), j2, androidx.compose.ui.graphics.i0.b), t1.a(), new e0(3, function0));
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            int i10 = i5 >> 6;
            com.facebook.internal.x.g(o0Var.f80107a, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var2, (i10 & 112) | 24576 | (i10 & 896), 0, 8168);
            i0Var = i0Var2;
            if (o0Var2 == null) {
                i0Var.j0(-931639310);
                i0Var.s(false);
                textColor5 = textColor4;
            } else {
                i0Var.j0(-931639309);
                textColor5 = textColor4;
                com.facebook.internal.x.g(o0Var2.f80107a, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor5, null, 1, null, 0, false, null, false, null, null, null, i0Var, ((i5 >> 9) & 896) | 24624, 0, 8168);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(true);
            textColor3 = textColor5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            textColor3 = textColor2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.mrocart.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s.c(o0Var, o0Var2, j2, textStyleV2, textColor, textColor3, qVar, function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v67 */
    public static final void d(z zVar, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, boolean z, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        ?? r6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(782572451);
        int i3 = i2 | (i0Var.i(zVar) ? 4 : 2) | (i0Var.i(bVar) ? 32 : 16) | (i0Var.i(bVar2) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            in.swiggy.dls.componentkit.basecrouton.models.y yVar = zVar.f80180g;
            in.swiggy.dls.componentkit.basecrouton.models.x xVar = zVar.b;
            in.swiggy.dls.componentkit.basecrouton.models.x xVar2 = zVar.f80176c;
            float fC = kotlin.ranges.r.c(yVar.f80167f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp;
            Object objU = i0Var.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var.t0(objU);
            }
            g1 g1Var = (g1) objU;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
            k0 k0Var = yVar.f80165d;
            Integer num = k0Var.f80067a;
            Integer num2 = k0Var.b;
            Integer num3 = k0Var.f80068c;
            Integer num4 = k0Var.f80069d;
            float fN0 = num != null ? dVar.n0(num.intValue()) : fJ;
            float fN1 = num2 != null ? dVar.n0(num2.intValue()) : fJ;
            if (num3 != null) {
                fJ = dVar.n0(num3.intValue());
            }
            c2 c2Var = new c2(fN0, fN1, fJ, num4 != null ? dVar.n0(num4.intValue()) : fJ);
            k0 k0Var2 = yVar.f80166e;
            Integer num5 = k0Var2.f80067a;
            Integer num6 = k0Var2.b;
            Integer num7 = k0Var2.f80068c;
            Integer num8 = k0Var2.f80069d;
            c2 c2Var2 = new c2(num5 != null ? dVar.n0(num5.intValue()) : fJ, num6 != null ? dVar.n0(num6.intValue()) : fJ, num7 != null ? dVar.n0(num7.intValue()) : fJ, num8 != null ? dVar.n0(num8.intValue()) : fJ);
            Object objU2 = i0Var.U();
            if (objU2 == obj) {
                objU2 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Function0 function0 = (Function0) h1Var.getValue();
            int i4 = i3 & 112;
            boolean z2 = (i4 == 32 || i0Var.i(bVar)) | ((i3 & 896) == 256 || i0Var.i(bVar2));
            Object objU3 = i0Var.U();
            if (z2 || objU3 == obj) {
                objU3 = new MroCartSheetKt$MroSheetContent$1$1(bVar2, bVar, h1Var, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, function0, (Function2) objU3);
            androidx.compose.foundation.layout.k0 k0Var3 = n2.f3607c;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var3);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(k0Var3, kotlin.ranges.r.c(((Number) bVar2.d()).floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            long jC = androidx.compose.ui.graphics.i0.c(2567046668L);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarJ, jC, u0Var);
            Object objU4 = i0Var.U();
            if (objU4 == obj) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            boolean z3 = (i3 & 14) == 4 || i0Var.i(zVar);
            Object objU5 = i0Var.U();
            if (z3 || objU5 == obj) {
                objU5 = new o(zVar, h1Var, 1);
                i0Var.t0(objU5);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarD2, lVar, null, true, null, null, (Function0) objU5, 24), i0Var, 0);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ2 = com.google.android.gms.ads.y.j(z2.k(n2.e(wVar.a(nVar, gVar2), 1.0f)), z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Object objU6 = i0Var.U();
            if (objU6 == obj) {
                objU6 = new p0(22, function1, g1Var);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarB = j1.b(qVarJ2, (Function1) objU6);
            boolean z4 = i4 == 32 || i0Var.i(bVar);
            Object objU7 = i0Var.U();
            if (z4 || objU7 == obj) {
                objU7 = new p0(23, bVar, g1Var);
                i0Var.t0(objU7);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU7);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            i0Var.j0(-463543213);
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1824984623, new in.swiggy.android.accounts.components.ui.header.s(24, zVar, h1Var), i0Var), i0Var, 54);
            i0Var.s(false);
            float f3 = f2 * fC;
            androidx.compose.ui.q qVarI = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, n2.e(nVar, 1.0f));
            float f4 = yVar.f80164c;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarI, androidx.compose.foundation.shape.g.d(f4, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(qVarA, wVar2.r0(), u0Var);
            Object objU8 = i0Var.U();
            if (objU8 == obj) {
                objU8 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU8;
            Object objU9 = i0Var.U();
            if (objU9 == obj) {
                objU9 = new in.swiggy.android.commonsui.view.illustration.g(25);
                i0Var.t0(objU9);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarD4, lVar2, null, false, null, null, (Function0) objU9, 28);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarI2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
            androidx.compose.ui.q qVarI3 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, n2.e(nVar, 1.0f));
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarI3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function7);
            androidx.compose.ui.q qVarJ3 = androidx.compose.foundation.layout.k.j(nVar, c2Var);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarJ3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function4);
            androidx.activity.a.u(iHashCode5, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD7, function7);
            e(zVar.f80175a, i0Var, 0);
            i0Var.s(true);
            i0Var.s(true);
            if (yVar.f80163a) {
                i0Var.j0(-200317926);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(n2.g(n2.e(nVar, 1.0f), 20.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(201326592))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 6);
                r6 = 0;
            } else {
                r6 = 0;
                i0Var.j0(-214117235);
            }
            i0Var.s(r6);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(r6);
            androidx.compose.ui.q qVarJ4 = androidx.compose.foundation.layout.k.j(androidx.compose.foundation.p.d(qVarE, wVar3.Q1(), u0Var), c2Var2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, r6);
            int iHashCode6 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarJ4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM6, function4);
            androidx.activity.a.u(iHashCode6, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD8, function7);
            o0 o0Var = xVar2.f80161a;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            c(o0Var, null, wVar4.l1(), yVar.n, yVar.f80174m, null, j2.a(nVar, 1.0f), xVar2.f80162c, i0Var, 48, 32);
            n1.a(i0Var, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp)));
            o0 o0Var2 = xVar.f80161a;
            o0 o0Var3 = xVar.b;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_rating_green);
            TextStyleV2 textStyleV2 = yVar.f80171j;
            in.swiggy.dls.componentkit.basecrouton.models.y yVar2 = zVar.f80180g;
            c(o0Var2, o0Var3, jN, textStyleV2, yVar2.f80170i, yVar2.f80172k, j2.a(nVar, 1.55f), xVar.f80162c, i0Var, 0, 0);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(zVar, bVar, bVar2, z, function1, i2, 4);
        }
    }

    public static final void e(List list, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(553967598);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_42dp);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                List<in.swiggy.dls.componentkit.basecrouton.models.i> list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                for (in.swiggy.dls.componentkit.basecrouton.models.i iVar : list2) {
                    arrayList.add(new y(f(iVar), iVar));
                }
                objU = androidx.compose.runtime.t.p(arrayList);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zI = i0Var.i(list);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new MroCartSheetKt$MroSheetItems$1$1(list, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, list, (Function2) objU2);
            int i4 = 0;
            for (Object obj : (List) h1Var.getValue()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                y yVar = (y) obj;
                if (i4 > 0) {
                    i0Var.j0(584468229);
                    b(Math.min(((Number) ((y) ((List) h1Var.getValue()).get(i4 - 1)).f33830c.d()).floatValue(), ((Number) yVar.f33830c.d()).floatValue()), i0Var, 0);
                } else {
                    i0Var.j0(565234806);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), ((Number) yVar.f33830c.d()).floatValue() * fJ));
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                in.swiggy.android.compose.cartcrouton.c.d(yVar.b, null, i0Var, 0);
                i0Var.s(true);
                i4 = i5;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n(i2, 0, list);
        }
    }

    public static final Object f(in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        String str = iVar.f80046l;
        return str == null ? Integer.valueOf(System.identityHashCode(iVar)) : str;
    }
}
