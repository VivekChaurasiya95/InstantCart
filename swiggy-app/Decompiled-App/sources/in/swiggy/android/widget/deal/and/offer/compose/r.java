package in.swiggy.android.widget.deal.and.offer.compose;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.pager.f0;
import androidx.compose.foundation.pager.k0;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.material.e4;
import androidx.compose.material.l4;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import in.swiggy.android.widget.deal.and.offer.compose.kit.u;
import in.swiggy.android.widget.deal.and.offer.compose.kit.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f70196a = i0.b(218236428);
    public static final long b = i0.b(234881023);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f70197c = a0.j("#E6EFEF", "#F0FCF7");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f70198d = 16.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f70199e = 3.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f70200f = i0.c(4294967295L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f70201g = 8.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f70202h = 8.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f70203i = 39.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f70204j = 3.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f70205k = 3.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f70206l = 14.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f70207m = 6.0f;
    public static final float n = 20.0f;
    public static final float o = 15.0f;
    public static final float p = 14.0f;
    public static final long q = i0.b(436340236);
    public static final float r = 12.0f;
    public static final float s = 14.0f;
    public static final float t = 68.0f;
    public static final float u = 4.0f;
    public static final float v = 4.0f;
    public static final float w = 2.0f;
    public static final float x = 10.0f;
    public static final float y = 24.0f;
    public static final float z = 20.0f;
    public static final float A = 36.0f;
    public static final float B = 20.0f;
    public static final float C = 18.0f;
    public static final float D = 16.0f;
    public static final float E = 4.0f;
    public static final float F = 20.0f;
    public static final float G = 14.0f;
    public static final float H = 10.0f;
    public static final float I = 12.0f;
    public static final float J = 14.0f;
    public static final float K = 4.0f;
    public static final float L = 7.0f;
    public static final float M = 40.0f;
    public static final float N = 20.0f;
    public static final float O = 13.0f;
    public static final float P = 10.0f;
    public static final float Q = 3.0f;
    public static final float R = 1.0f;
    public static final long S = i0.b(436340236);
    public static final long T = i0.c(4294967295L);
    public static final float U = 16.0f;
    public static final float V = 8.0f;
    public static final float W = 16.0f;
    public static final float X = 3.75f;
    public static final long Y = i0.c(4278322700L);
    public static final float Z = 4.0f;
    public static final float a0 = 120.0f;
    public static final float b0 = 16.0f;
    public static final float c0 = 8.0f;
    public static final float d0 = 2.0f;
    public static final float e0 = 1.0f;
    public static final float f0 = 10.0f;
    public static final float g0 = 16.0f;
    public static final float h0 = 8.0f;
    public static final float i0 = 4.0f;
    public static final float j0 = 16.0f;
    public static final float k0 = 4.0f;
    public static final float l0 = 16.0f;
    public static final float m0 = 108.0f;
    public static final float n0 = 16.0f;
    public static final float o0 = 3.0f;
    public static final float p0 = 12.0f;
    public static final float q0 = 4.0f;
    public static final float r0 = 12.0f;
    public static final float s0 = 8.0f;
    public static final float t0 = 62.0f;
    public static final float u0 = 24.0f;
    public static final float v0 = 8.0f;
    public static final float w0 = 16.0f;
    public static final float x0 = 4.0f;
    public static final float y0 = 12.0f;
    public static final float z0 = 12.0f;
    public static final float A0 = 2.0f;
    public static final float B0 = 62.0f;
    public static final float C0 = 12.0f;
    public static final float D0 = 24.0f;
    public static final float E0 = 12.0f;
    public static final float F0 = 4.0f;
    public static final float G0 = 4.0f;
    public static final float H0 = 46.0f;
    public static final float I0 = 54.0f;
    public static final float J0 = 20.0f;
    public static final float K0 = 4.0f;
    public static final float L0 = 8.0f;
    public static final float M0 = 8.0f;
    public static final float N0 = 24.0f;
    public static final float O0 = 1.0f;
    public static final float P0 = 10.0f;
    public static final float Q0 = 8.0f;
    public static final float R0 = 4.0f;
    public static final long S0 = i0.b(872415231);

    public static final void a(in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar, boolean z2, final y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1817538075);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            final ArrayList arrayList = aVar.f70085a;
            in.swiggy.android.widget.deal.and.offer.compose.kit.o oVar = aVar.b;
            long j2 = aVar.f70086c;
            boolean zI = i0Var.i(arrayList);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new com.moengage.core.internal.data.reports.j(4, arrayList);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = k0.b(0, (Function0) objU, i0Var, 0, 3);
            androidx.camera.view.c cVar = cVarB.f4370d;
            boolean z6 = arrayList.size() > 1;
            boolean z7 = z6;
            boolean zG = ((i3 & 896) == 256) | i0Var.g(cVarB) | i0Var.i(arrayList);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new DealAndOfferRendererKt$AddonCarouselV3$1$1(cVarB, arrayList, yVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, cVarB, (Function2) objU2);
            if (j2 <= 0 || arrayList.size() <= 1) {
                z3 = false;
                i0Var.j0(324570365);
            } else {
                i0Var.j0(376721386);
                Long lValueOf = Long.valueOf(j2);
                Long lValueOf2 = Long.valueOf(aVar.f70087d);
                boolean zG2 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(aVar))) | i0Var.g(cVarB) | i0Var.i(arrayList);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new DealAndOfferRendererKt$AddonCarouselV3$2$1(aVar, cVarB, arrayList, null);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.h(cVarB, lValueOf, lValueOf2, (Function2) objU3, i0Var);
                z3 = false;
            }
            i0Var.s(z3);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(C0);
            androidx.compose.ui.q qVarI = n2.i(B0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = qVarI.then(z2 ? nVar : androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(nVar, fVarB), R, S, fVarB));
            if (z2) {
                i0Var.j0(378037491);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, true);
                float f2 = E0;
                final int i4 = 0;
                androidx.compose.foundation.pager.g.a(cVarB, androidx.compose.foundation.layout.k.k(r1VarH, f2), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(170959394, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.deal.and.offer.compose.j
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        int i5 = i4;
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        final y yVar2 = yVar;
                        final ArrayList arrayList2 = arrayList;
                        final int i6 = 0;
                        final int i7 = 1;
                        switch (i5) {
                            case 0:
                                final int iIntValue = ((Integer) obj2).intValue();
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((androidx.compose.foundation.pager.a0) obj).getClass();
                                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar2 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList2.get(iIntValue);
                                float f3 = r.D0;
                                float f4 = r.x0;
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                                int i8 = (i0Var2.g(yVar2) ? 1 : 0) | (i0Var2.i(arrayList2) ? 1 : 0);
                                if ((((iIntValue2 & 112) ^ 48) <= 32 || !i0Var2.e(iIntValue)) && (iIntValue2 & 48) != 32) {
                                    i7 = 0;
                                }
                                int i9 = i8 | i7;
                                Object objU4 = i0Var2.U();
                                if (i9 != 0 || objU4 == w0Var2) {
                                    objU4 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.k
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i10 = i6;
                                            int i11 = iIntValue;
                                            ArrayList arrayList3 = arrayList2;
                                            y yVar3 = yVar2;
                                            switch (i10) {
                                                case 0:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i11)).f70088a));
                                                    break;
                                                default:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i11)).f70088a));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(objU4);
                                }
                                r.b(cVar2, f3, false, f4, (Function0) objU4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var2, 3456, 480);
                                break;
                            default:
                                final int iIntValue3 = ((Integer) obj2).intValue();
                                int iIntValue4 = ((Integer) obj4).intValue();
                                ((androidx.compose.foundation.pager.a0) obj).getClass();
                                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar3 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList2.get(iIntValue3);
                                float f5 = r.D0;
                                float f6 = r.x0;
                                float f7 = r.v0;
                                float f8 = r.y0;
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                                int i10 = (i0Var3.g(yVar2) ? 1 : 0) | (i0Var3.i(arrayList2) ? 1 : 0) | (((((iIntValue4 & 112) ^ 48) > 32 && i0Var3.e(iIntValue3)) || (iIntValue4 & 48) == 32) ? 1 : 0);
                                Object objU5 = i0Var3.U();
                                if (i10 != 0 || objU5 == w0Var2) {
                                    objU5 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.k
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i7;
                                            int i12 = iIntValue3;
                                            ArrayList arrayList3 = arrayList2;
                                            y yVar3 = yVar2;
                                            switch (i11) {
                                                case 0:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i12)).f70088a));
                                                    break;
                                                default:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i12)).f70088a));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU5);
                                }
                                r.b(cVar3, f5, true, f6, (Function0) objU5, f7, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 115019136, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 0, 16380);
                i0Var = i0Var;
                i0Var.s(true);
                if (z7) {
                    i0Var.j0(-671731525);
                    if (oVar == null) {
                        i0Var.j0(651159206);
                    } else {
                        i0Var.j0(651159207);
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(w.f3660a.a(nVar, androidx.compose.ui.b.f6883f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode3 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                        androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                        l(oVar, cVar.d(), i0Var, 0);
                        i0Var.s(true);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.j0(596941509);
                }
                i0Var.s(false);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                final int i5 = 1;
                i0Var.j0(379110029);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                Function2 function7 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA, function7);
                Function2 function8 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                Function2 function9 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf2, function9);
                Function1 function10 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function10);
                Function2 function11 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD4, function11);
                androidx.compose.foundation.pager.g.a(cVarB, n2.e(nVar, 1.0f), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.b.f6887j, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(-395210249, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.deal.and.offer.compose.j
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        int i6 = i5;
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        final y yVar2 = yVar;
                        final ArrayList arrayList2 = arrayList;
                        final int i7 = 0;
                        final int i8 = 1;
                        switch (i6) {
                            case 0:
                                final int iIntValue = ((Integer) obj2).intValue();
                                int iIntValue2 = ((Integer) obj4).intValue();
                                ((androidx.compose.foundation.pager.a0) obj).getClass();
                                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar2 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList2.get(iIntValue);
                                float f3 = r.D0;
                                float f4 = r.x0;
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                                int i9 = (i0Var2.g(yVar2) ? 1 : 0) | (i0Var2.i(arrayList2) ? 1 : 0);
                                if ((((iIntValue2 & 112) ^ 48) <= 32 || !i0Var2.e(iIntValue)) && (iIntValue2 & 48) != 32) {
                                    i8 = 0;
                                }
                                int i10 = i9 | i8;
                                Object objU4 = i0Var2.U();
                                if (i10 != 0 || objU4 == w0Var2) {
                                    objU4 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.k
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i7;
                                            int i12 = iIntValue;
                                            ArrayList arrayList3 = arrayList2;
                                            y yVar3 = yVar2;
                                            switch (i11) {
                                                case 0:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i12)).f70088a));
                                                    break;
                                                default:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i12)).f70088a));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(objU4);
                                }
                                r.b(cVar2, f3, false, f4, (Function0) objU4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var2, 3456, 480);
                                break;
                            default:
                                final int iIntValue3 = ((Integer) obj2).intValue();
                                int iIntValue4 = ((Integer) obj4).intValue();
                                ((androidx.compose.foundation.pager.a0) obj).getClass();
                                in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar3 = (in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList2.get(iIntValue3);
                                float f5 = r.D0;
                                float f6 = r.x0;
                                float f7 = r.v0;
                                float f8 = r.y0;
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                                int i11 = (i0Var3.g(yVar2) ? 1 : 0) | (i0Var3.i(arrayList2) ? 1 : 0) | (((((iIntValue4 & 112) ^ 48) > 32 && i0Var3.e(iIntValue3)) || (iIntValue4 & 48) == 32) ? 1 : 0);
                                Object objU5 = i0Var3.U();
                                if (i11 != 0 || objU5 == w0Var2) {
                                    objU5 = new Function0() { // from class: in.swiggy.android.widget.deal.and.offer.compose.k
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i12 = i8;
                                            int i13 = iIntValue3;
                                            ArrayList arrayList3 = arrayList2;
                                            y yVar3 = yVar2;
                                            switch (i12) {
                                                case 0:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i13)).f70088a));
                                                    break;
                                                default:
                                                    yVar3.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.e(((in.swiggy.android.widget.deal.and.offer.compose.kit.c) arrayList3.get(i13)).f70088a));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU5);
                                }
                                r.b(cVar3, f5, true, f6, (Function0) objU5, f7, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 115019136, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 1572912, 16316);
                i0Var = i0Var;
                if (z7) {
                    i0Var.j0(-380851750);
                    if (oVar == null) {
                        i0Var.j0(1078497639);
                        z5 = false;
                        i0Var.s(false);
                        z4 = true;
                    } else {
                        i0Var.j0(1078497640);
                        androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, F0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode5 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                        androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function6);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, z0VarD3, function7);
                        androidx.compose.runtime.j.r(i0Var, kVarM5, function8);
                        androidx.activity.a.u(iHashCode5, i0Var, function9, i0Var, function10);
                        androidx.compose.runtime.j.r(i0Var, qVarD5, function11);
                        z5 = false;
                        l(oVar, cVar.d(), i0Var, 0);
                        z4 = true;
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                } else {
                    z4 = true;
                    z5 = false;
                    i0Var.j0(1022899884);
                }
                i0Var.s(z5);
                i0Var.s(z4);
                i0Var.s(z5);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(aVar, z2, yVar, qVar, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022d  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0168  */
    /* JADX WARN: Code duplicated, block: B:92:0x016b  */
    /* JADX WARN: Code duplicated, block: B:95:0x018f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x0229  */
    public static final void b(final in.swiggy.android.widget.deal.and.offer.compose.kit.c cVar, final float f2, final boolean z2, final float f3, final Function0 function0, float f4, float f5, float f6, float f7, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        float f8;
        int i4;
        float f9;
        int i5;
        int i6;
        int i7;
        int i8;
        float f10;
        int i9;
        int i10;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        final float f11;
        final float f12;
        final float f13;
        final float f14;
        y1 y1VarW;
        float f15;
        float f16;
        Context context;
        int iS;
        boolean zG;
        Object objU;
        androidx.compose.ui.f fVar;
        Function0 function1;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1009301568);
        int i11 = (i0Var2.g(cVar) ? 4 : 2) | i2 | (i0Var2.d(f2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i11 |= i0Var2.h(z2) ? 256 : 128;
        }
        int i12 = i11 | (i0Var2.i(function0) ? 16384 : 8192);
        int i13 = i3 & 32;
        if (i13 == 0) {
            if ((196608 & i2) == 0) {
                f8 = f4;
                i12 |= i0Var2.d(f8) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 = i3 & 64;
            if (i4 != 0) {
                if ((1572864 & i2) == 0) {
                    f9 = f5;
                    if (i0Var2.d(f9)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i12 |= i5;
                }
                i6 = i3 & 128;
                if (i6 != 0) {
                    if ((12582912 & i2) == 0) {
                        if (i0Var2.d(f6)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i12 |= i7;
                    }
                    i8 = i3 & 256;
                    if (i8 != 0) {
                        if ((100663296 & i2) == 0) {
                            f10 = f7;
                            if (i0Var2.d(f10)) {
                                i9 = 67108864;
                            } else {
                                i9 = 33554432;
                            }
                            i12 |= i9;
                        }
                        i10 = i12;
                        if ((i12 & 38347923) != 38347922) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i0Var2.Z(i10 & 1, z3)) {
                            if (i13 != 0) {
                                f8 = 0.0f;
                            }
                            if (i4 != 0) {
                                f15 = 0.0f;
                            } else {
                                f15 = f9;
                            }
                            if (i6 != 0) {
                                f16 = 2.0f;
                            } else {
                                f16 = f6;
                            }
                            float f17 = i8 == 0 ? f10 : 2.0f;
                            context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                            iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                            zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                            objU = i0Var2.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                coil.request.i iVar = new coil.request.i(context);
                                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                                iVar.d(true);
                                objU = iVar.b();
                                i0Var2.t0(objU);
                            }
                            coil.request.k kVar = (coil.request.k) objU;
                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                            float f18 = f15;
                            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                            if (z2) {
                                fVar = androidx.compose.ui.b.f6887j;
                            } else {
                                fVar = androidx.compose.ui.b.f6888k;
                            }
                            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                            int iHashCode = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
                            androidx.compose.ui.node.g.N0.getClass();
                            function1 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function1);
                            } else {
                                i0Var2.w0();
                            }
                            Function2 function2 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                            Function2 function3 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            Function2 function4 = androidx.compose.ui.node.f.f7800j;
                            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                            Function1 function5 = androidx.compose.ui.node.f.f7801k;
                            androidx.compose.runtime.j.q(i0Var2, function5);
                            Function2 function6 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                            float f19 = f8;
                            float f20 = f17;
                            coil.compose.l.a(kVar, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, f19, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                            n1.a(i0Var2, n2.s(nVar, f3));
                            float f21 = f16;
                            r1 r1Var = new r1(1.0f, true);
                            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                            int iHashCode2 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, r1Var);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function1);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                            x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f21, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                            x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f20, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                            i0Var = i0Var2;
                            i0Var.s(true);
                            i0Var.s(true);
                            f12 = f19;
                            f11 = f21;
                            f14 = f20;
                            f13 = f18;
                        } else {
                            i0Var = i0Var2;
                            i0Var.c0();
                            f11 = f6;
                            f12 = f8;
                            f13 = f9;
                            f14 = f10;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i12 |= 100663296;
                    f10 = f7;
                    i10 = i12;
                    if ((i12 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i10 & 1, z3)) {
                        if (i13 != 0) {
                            f8 = 0.0f;
                        }
                        if (i4 != 0) {
                            f15 = 0.0f;
                        } else {
                            f15 = f9;
                        }
                        if (i6 != 0) {
                            f16 = 2.0f;
                        } else {
                            f16 = f6;
                        }
                        if (i8 == 0) {
                        }
                        context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                        zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                        objU = i0Var2.U();
                        if (zG) {
                            coil.request.i iVar2 = new coil.request.i(context);
                            iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar2.d(true);
                            objU = iVar2.b();
                            i0Var2.t0(objU);
                        } else {
                            coil.request.i iVar3 = new coil.request.i(context);
                            iVar3.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar3.d(true);
                            objU = iVar3.b();
                            i0Var2.t0(objU);
                        }
                        coil.request.k kVar2 = (coil.request.k) objU;
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        float f110 = f15;
                        androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                        if (z2) {
                            fVar = androidx.compose.ui.b.f6887j;
                        } else {
                            fVar = androidx.compose.ui.b.f6888k;
                        }
                        i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                        int iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarK2);
                        androidx.compose.ui.node.g.N0.getClass();
                        function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function7 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA2, function7);
                        Function2 function8 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function8);
                        Integer numValueOf2 = Integer.valueOf(iHashCode3);
                        Function2 function9 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf2, function9);
                        Function1 function10 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function10);
                        Function2 function11 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function11);
                        float f111 = f8;
                        float f22 = f17;
                        coil.compose.l.a(kVar2, null, n2.o(androidx.compose.foundation.layout.k.o(nVar2, f111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                        n1.a(i0Var2, n2.s(nVar2, f3));
                        float f23 = f16;
                        r1 r1Var2 = new r1(1.0f, true);
                        androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, r1Var2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA2, function7);
                        androidx.compose.runtime.j.r(i0Var2, kVarM4, function8);
                        androidx.activity.a.u(iHashCode4, i0Var2, function9, i0Var2, function10);
                        androidx.compose.runtime.j.r(i0Var2, qVarD4, function11);
                        x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f23, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f22, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        i0Var = i0Var2;
                        i0Var.s(true);
                        i0Var.s(true);
                        f12 = f111;
                        f11 = f23;
                        f14 = f22;
                        f13 = f110;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        f11 = f6;
                        f12 = f8;
                        f13 = f9;
                        f14 = f10;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i12 |= 12582912;
                i8 = i3 & 256;
                if (i8 != 0) {
                    if ((100663296 & i2) == 0) {
                        f10 = f7;
                        if (i0Var2.d(f10)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i12 |= i9;
                    }
                    i10 = i12;
                    if ((i12 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i10 & 1, z3)) {
                        if (i13 != 0) {
                            f8 = 0.0f;
                        }
                        if (i4 != 0) {
                            f15 = 0.0f;
                        } else {
                            f15 = f9;
                        }
                        if (i6 != 0) {
                            f16 = 2.0f;
                        } else {
                            f16 = f6;
                        }
                        if (i8 == 0) {
                        }
                        context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                        zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                        objU = i0Var2.U();
                        if (zG) {
                            coil.request.i iVar4 = new coil.request.i(context);
                            iVar4.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar4.d(true);
                            objU = iVar4.b();
                            i0Var2.t0(objU);
                        } else {
                            coil.request.i iVar5 = new coil.request.i(context);
                            iVar5.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar5.d(true);
                            objU = iVar5.b();
                            i0Var2.t0(objU);
                        }
                        coil.request.k kVar3 = (coil.request.k) objU;
                        androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                        float f112 = f15;
                        androidx.compose.ui.q qVarK3 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                        if (z2) {
                            fVar = androidx.compose.ui.b.f6887j;
                        } else {
                            fVar = androidx.compose.ui.b.f6888k;
                        }
                        i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                        int iHashCode5 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                        androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarK3);
                        androidx.compose.ui.node.g.N0.getClass();
                        function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function12 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA3, function12);
                        Function2 function13 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM5, function13);
                        Integer numValueOf3 = Integer.valueOf(iHashCode5);
                        Function2 function14 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf3, function14);
                        Function1 function15 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function15);
                        Function2 function16 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD5, function16);
                        float f113 = f8;
                        float f24 = f17;
                        coil.compose.l.a(kVar3, null, n2.o(androidx.compose.foundation.layout.k.o(nVar3, f113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                        n1.a(i0Var2, n2.s(nVar3, f3));
                        float f25 = f16;
                        r1 r1Var3 = new r1(1.0f, true);
                        androidx.compose.foundation.layout.a0 a0VarA3 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode6 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, r1Var3);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA3, function12);
                        androidx.compose.runtime.j.r(i0Var2, kVarM6, function13);
                        androidx.activity.a.u(iHashCode6, i0Var2, function14, i0Var2, function15);
                        androidx.compose.runtime.j.r(i0Var2, qVarD6, function16);
                        x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f25, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f24, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        i0Var = i0Var2;
                        i0Var.s(true);
                        i0Var.s(true);
                        f12 = f113;
                        f11 = f25;
                        f14 = f24;
                        f13 = f112;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        f11 = f6;
                        f12 = f8;
                        f13 = f9;
                        f14 = f10;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i12 |= 100663296;
                f10 = f7;
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar6 = new coil.request.i(context);
                        iVar6.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar6.d(true);
                        objU = iVar6.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar7 = new coil.request.i(context);
                        iVar7.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar7.d(true);
                        objU = iVar7.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar4 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
                    float f114 = f15;
                    androidx.compose.ui.q qVarK4 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode7 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarK4);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function17 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA4, function17);
                    Function2 function18 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM7, function18);
                    Integer numValueOf4 = Integer.valueOf(iHashCode7);
                    Function2 function19 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf4, function19);
                    Function1 function110 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function110);
                    Function2 function111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD7, function111);
                    float f115 = f8;
                    float f26 = f17;
                    coil.compose.l.a(kVar4, null, n2.o(androidx.compose.foundation.layout.k.o(nVar4, f115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar4, f3));
                    float f27 = f16;
                    r1 r1Var4 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA4 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode8 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                    androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, r1Var4);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA4, function17);
                    androidx.compose.runtime.j.r(i0Var2, kVarM8, function18);
                    androidx.activity.a.u(iHashCode8, i0Var2, function19, i0Var2, function110);
                    androidx.compose.runtime.j.r(i0Var2, qVarD8, function111);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f27, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f26, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f115;
                    f11 = f27;
                    f14 = f26;
                    f13 = f114;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            f9 = f5;
            i6 = i3 & 128;
            if (i6 != 0) {
                if ((12582912 & i2) == 0) {
                    if (i0Var2.d(f6)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i12 |= i7;
                }
                i8 = i3 & 256;
                if (i8 != 0) {
                    if ((100663296 & i2) == 0) {
                        f10 = f7;
                        if (i0Var2.d(f10)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i12 |= i9;
                    }
                    i10 = i12;
                    if ((i12 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i10 & 1, z3)) {
                        if (i13 != 0) {
                            f8 = 0.0f;
                        }
                        if (i4 != 0) {
                            f15 = 0.0f;
                        } else {
                            f15 = f9;
                        }
                        if (i6 != 0) {
                            f16 = 2.0f;
                        } else {
                            f16 = f6;
                        }
                        if (i8 == 0) {
                        }
                        context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                        zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                        objU = i0Var2.U();
                        if (zG) {
                            coil.request.i iVar8 = new coil.request.i(context);
                            iVar8.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar8.d(true);
                            objU = iVar8.b();
                            i0Var2.t0(objU);
                        } else {
                            coil.request.i iVar9 = new coil.request.i(context);
                            iVar9.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar9.d(true);
                            objU = iVar9.b();
                            i0Var2.t0(objU);
                        }
                        coil.request.k kVar5 = (coil.request.k) objU;
                        androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
                        float f116 = f15;
                        androidx.compose.ui.q qVarK5 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                        if (z2) {
                            fVar = androidx.compose.ui.b.f6887j;
                        } else {
                            fVar = androidx.compose.ui.b.f6888k;
                        }
                        i2 i2VarA5 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                        int iHashCode9 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
                        androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarK5);
                        androidx.compose.ui.node.g.N0.getClass();
                        function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function112 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA5, function112);
                        Function2 function113 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM9, function113);
                        Integer numValueOf5 = Integer.valueOf(iHashCode9);
                        Function2 function114 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf5, function114);
                        Function1 function115 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function115);
                        Function2 function116 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD9, function116);
                        float f117 = f8;
                        float f28 = f17;
                        coil.compose.l.a(kVar5, null, n2.o(androidx.compose.foundation.layout.k.o(nVar5, f117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                        n1.a(i0Var2, n2.s(nVar5, f3));
                        float f29 = f16;
                        r1 r1Var5 = new r1(1.0f, true);
                        androidx.compose.foundation.layout.a0 a0VarA5 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode10 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM10 = i0Var2.m();
                        androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var2, r1Var5);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA5, function112);
                        androidx.compose.runtime.j.r(i0Var2, kVarM10, function113);
                        androidx.activity.a.u(iHashCode10, i0Var2, function114, i0Var2, function115);
                        androidx.compose.runtime.j.r(i0Var2, qVarD10, function116);
                        x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f29, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f28, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        i0Var = i0Var2;
                        i0Var.s(true);
                        i0Var.s(true);
                        f12 = f117;
                        f11 = f29;
                        f14 = f28;
                        f13 = f116;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        f11 = f6;
                        f12 = f8;
                        f13 = f9;
                        f14 = f10;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i12 |= 100663296;
                f10 = f7;
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar10 = new coil.request.i(context);
                        iVar10.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar10.d(true);
                        objU = iVar10.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar11 = new coil.request.i(context);
                        iVar11.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar11.d(true);
                        objU = iVar11.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar6 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar6 = androidx.compose.ui.n.b;
                    float f118 = f15;
                    androidx.compose.ui.q qVarK6 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA6 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode11 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
                    androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarK6);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function117 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA6, function117);
                    Function2 function118 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM11, function118);
                    Integer numValueOf6 = Integer.valueOf(iHashCode11);
                    Function2 function119 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf6, function119);
                    Function1 function1110 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1110);
                    Function2 function1111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD11, function1111);
                    float f119 = f8;
                    float f210 = f17;
                    coil.compose.l.a(kVar6, null, n2.o(androidx.compose.foundation.layout.k.o(nVar6, f119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar6, f3));
                    float f211 = f16;
                    r1 r1Var6 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA6 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode12 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM12 = i0Var2.m();
                    androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var2, r1Var6);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA6, function117);
                    androidx.compose.runtime.j.r(i0Var2, kVarM12, function118);
                    androidx.activity.a.u(iHashCode12, i0Var2, function119, i0Var2, function1110);
                    androidx.compose.runtime.j.r(i0Var2, qVarD12, function1111);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f211, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f210, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f119;
                    f11 = f211;
                    f14 = f210;
                    f13 = f118;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 12582912;
            i8 = i3 & 256;
            if (i8 != 0) {
                if ((100663296 & i2) == 0) {
                    f10 = f7;
                    if (i0Var2.d(f10)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i12 |= i9;
                }
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar12 = new coil.request.i(context);
                        iVar12.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar12.d(true);
                        objU = iVar12.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar13 = new coil.request.i(context);
                        iVar13.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar13.d(true);
                        objU = iVar13.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar7 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar7 = androidx.compose.ui.n.b;
                    float f1110 = f15;
                    androidx.compose.ui.q qVarK7 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar7, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA7 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode13 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM13 = i0Var2.m();
                    androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var2, qVarK7);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function1112 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA7, function1112);
                    Function2 function1113 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM13, function1113);
                    Integer numValueOf7 = Integer.valueOf(iHashCode13);
                    Function2 function1114 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf7, function1114);
                    Function1 function1115 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1115);
                    Function2 function1116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD13, function1116);
                    float f1111 = f8;
                    float f212 = f17;
                    coil.compose.l.a(kVar7, null, n2.o(androidx.compose.foundation.layout.k.o(nVar7, f1111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar7, f3));
                    float f213 = f16;
                    r1 r1Var7 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA7 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode14 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM14 = i0Var2.m();
                    androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, r1Var7);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA7, function1112);
                    androidx.compose.runtime.j.r(i0Var2, kVarM14, function1113);
                    androidx.activity.a.u(iHashCode14, i0Var2, function1114, i0Var2, function1115);
                    androidx.compose.runtime.j.r(i0Var2, qVarD14, function1116);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar7, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f213, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar7, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f212, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f1111;
                    f11 = f213;
                    f14 = f212;
                    f13 = f1110;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 100663296;
            f10 = f7;
            i10 = i12;
            if ((i12 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                if (i13 != 0) {
                    f8 = 0.0f;
                }
                if (i4 != 0) {
                    f15 = 0.0f;
                } else {
                    f15 = f9;
                }
                if (i6 != 0) {
                    f16 = 2.0f;
                } else {
                    f16 = f6;
                }
                if (i8 == 0) {
                }
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                objU = i0Var2.U();
                if (zG) {
                    coil.request.i iVar14 = new coil.request.i(context);
                    iVar14.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar14.d(true);
                    objU = iVar14.b();
                    i0Var2.t0(objU);
                } else {
                    coil.request.i iVar15 = new coil.request.i(context);
                    iVar15.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar15.d(true);
                    objU = iVar15.b();
                    i0Var2.t0(objU);
                }
                coil.request.k kVar8 = (coil.request.k) objU;
                androidx.compose.ui.n nVar8 = androidx.compose.ui.n.b;
                float f1112 = f15;
                androidx.compose.ui.q qVarK8 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar8, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                if (z2) {
                    fVar = androidx.compose.ui.b.f6887j;
                } else {
                    fVar = androidx.compose.ui.b.f6888k;
                }
                i2 i2VarA8 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                int iHashCode15 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM15 = i0Var2.m();
                androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var2, qVarK8);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                Function2 function1117 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA8, function1117);
                Function2 function1118 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM15, function1118);
                Integer numValueOf8 = Integer.valueOf(iHashCode15);
                Function2 function1119 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf8, function1119);
                Function1 function11110 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function11110);
                Function2 function11111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD15, function11111);
                float f1113 = f8;
                float f214 = f17;
                coil.compose.l.a(kVar8, null, n2.o(androidx.compose.foundation.layout.k.o(nVar8, f1113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                n1.a(i0Var2, n2.s(nVar8, f3));
                float f215 = f16;
                r1 r1Var8 = new r1(1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA8 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode16 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM16 = i0Var2.m();
                androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var2, r1Var8);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA8, function1117);
                androidx.compose.runtime.j.r(i0Var2, kVarM16, function1118);
                androidx.activity.a.u(iHashCode16, i0Var2, function1119, i0Var2, function11110);
                androidx.compose.runtime.j.r(i0Var2, qVarD16, function11111);
                x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar8, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f215, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar8, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f214, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(true);
                i0Var.s(true);
                f12 = f1113;
                f11 = f215;
                f14 = f214;
                f13 = f1112;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f11 = f6;
                f12 = f8;
                f13 = f9;
                f14 = f10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 196608;
        f8 = f4;
        i4 = i3 & 64;
        if (i4 != 0) {
            if ((1572864 & i2) == 0) {
                f9 = f5;
                if (i0Var2.d(f9)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i12 |= i5;
            }
            i6 = i3 & 128;
            if (i6 != 0) {
                if ((12582912 & i2) == 0) {
                    if (i0Var2.d(f6)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i12 |= i7;
                }
                i8 = i3 & 256;
                if (i8 != 0) {
                    if ((100663296 & i2) == 0) {
                        f10 = f7;
                        if (i0Var2.d(f10)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i12 |= i9;
                    }
                    i10 = i12;
                    if ((i12 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i10 & 1, z3)) {
                        if (i13 != 0) {
                            f8 = 0.0f;
                        }
                        if (i4 != 0) {
                            f15 = 0.0f;
                        } else {
                            f15 = f9;
                        }
                        if (i6 != 0) {
                            f16 = 2.0f;
                        } else {
                            f16 = f6;
                        }
                        if (i8 == 0) {
                        }
                        context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                        zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                        objU = i0Var2.U();
                        if (zG) {
                            coil.request.i iVar16 = new coil.request.i(context);
                            iVar16.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar16.d(true);
                            objU = iVar16.b();
                            i0Var2.t0(objU);
                        } else {
                            coil.request.i iVar17 = new coil.request.i(context);
                            iVar17.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                            iVar17.d(true);
                            objU = iVar17.b();
                            i0Var2.t0(objU);
                        }
                        coil.request.k kVar9 = (coil.request.k) objU;
                        androidx.compose.ui.n nVar9 = androidx.compose.ui.n.b;
                        float f1114 = f15;
                        androidx.compose.ui.q qVarK9 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar9, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                        if (z2) {
                            fVar = androidx.compose.ui.b.f6887j;
                        } else {
                            fVar = androidx.compose.ui.b.f6888k;
                        }
                        i2 i2VarA9 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                        int iHashCode17 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM17 = i0Var2.m();
                        androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var2, qVarK9);
                        androidx.compose.ui.node.g.N0.getClass();
                        function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function11112 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA9, function11112);
                        Function2 function11113 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM17, function11113);
                        Integer numValueOf9 = Integer.valueOf(iHashCode17);
                        Function2 function11114 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf9, function11114);
                        Function1 function11115 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function11115);
                        Function2 function11116 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD17, function11116);
                        float f1115 = f8;
                        float f216 = f17;
                        coil.compose.l.a(kVar9, null, n2.o(androidx.compose.foundation.layout.k.o(nVar9, f1115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                        n1.a(i0Var2, n2.s(nVar9, f3));
                        float f217 = f16;
                        r1 r1Var9 = new r1(1.0f, true);
                        androidx.compose.foundation.layout.a0 a0VarA9 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode18 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM18 = i0Var2.m();
                        androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var2, r1Var9);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA9, function11112);
                        androidx.compose.runtime.j.r(i0Var2, kVarM18, function11113);
                        androidx.activity.a.u(iHashCode18, i0Var2, function11114, i0Var2, function11115);
                        androidx.compose.runtime.j.r(i0Var2, qVarD18, function11116);
                        x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar9, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f217, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar9, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f216, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                        i0Var = i0Var2;
                        i0Var.s(true);
                        i0Var.s(true);
                        f12 = f1115;
                        f11 = f217;
                        f14 = f216;
                        f13 = f1114;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        f11 = f6;
                        f12 = f8;
                        f13 = f9;
                        f14 = f10;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i12 |= 100663296;
                f10 = f7;
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar18 = new coil.request.i(context);
                        iVar18.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar18.d(true);
                        objU = iVar18.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar19 = new coil.request.i(context);
                        iVar19.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar19.d(true);
                        objU = iVar19.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar10 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar10 = androidx.compose.ui.n.b;
                    float f1116 = f15;
                    androidx.compose.ui.q qVarK10 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar10, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA10 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode19 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM19 = i0Var2.m();
                    androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var2, qVarK10);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function11117 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA10, function11117);
                    Function2 function11118 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM19, function11118);
                    Integer numValueOf10 = Integer.valueOf(iHashCode19);
                    Function2 function11119 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf10, function11119);
                    Function1 function111110 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function111110);
                    Function2 function111111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD19, function111111);
                    float f1117 = f8;
                    float f218 = f17;
                    coil.compose.l.a(kVar10, null, n2.o(androidx.compose.foundation.layout.k.o(nVar10, f1117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar10, f3));
                    float f219 = f16;
                    r1 r1Var10 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA10 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode110 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM110 = i0Var2.m();
                    androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var2, r1Var10);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA10, function11117);
                    androidx.compose.runtime.j.r(i0Var2, kVarM110, function11118);
                    androidx.activity.a.u(iHashCode110, i0Var2, function11119, i0Var2, function111110);
                    androidx.compose.runtime.j.r(i0Var2, qVarD110, function111111);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar10, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f219, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar10, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f218, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f1117;
                    f11 = f219;
                    f14 = f218;
                    f13 = f1116;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 12582912;
            i8 = i3 & 256;
            if (i8 != 0) {
                if ((100663296 & i2) == 0) {
                    f10 = f7;
                    if (i0Var2.d(f10)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i12 |= i9;
                }
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar110 = new coil.request.i(context);
                        iVar110.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar110.d(true);
                        objU = iVar110.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar111 = new coil.request.i(context);
                        iVar111.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar111.d(true);
                        objU = iVar111.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar11 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar11 = androidx.compose.ui.n.b;
                    float f1118 = f15;
                    androidx.compose.ui.q qVarK11 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar11, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA11 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode111 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM111 = i0Var2.m();
                    androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var2, qVarK11);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function111112 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA11, function111112);
                    Function2 function111113 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM111, function111113);
                    Integer numValueOf11 = Integer.valueOf(iHashCode111);
                    Function2 function111114 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf11, function111114);
                    Function1 function111115 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function111115);
                    Function2 function111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD111, function111116);
                    float f1119 = f8;
                    float f2110 = f17;
                    coil.compose.l.a(kVar11, null, n2.o(androidx.compose.foundation.layout.k.o(nVar11, f1119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar11, f3));
                    float f2111 = f16;
                    r1 r1Var11 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA11 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode112 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM112 = i0Var2.m();
                    androidx.compose.ui.q qVarD112 = androidx.compose.ui.j.d(i0Var2, r1Var11);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA11, function111112);
                    androidx.compose.runtime.j.r(i0Var2, kVarM112, function111113);
                    androidx.activity.a.u(iHashCode112, i0Var2, function111114, i0Var2, function111115);
                    androidx.compose.runtime.j.r(i0Var2, qVarD112, function111116);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar11, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar11, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2110, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f1119;
                    f11 = f2111;
                    f14 = f2110;
                    f13 = f1118;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 100663296;
            f10 = f7;
            i10 = i12;
            if ((i12 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                if (i13 != 0) {
                    f8 = 0.0f;
                }
                if (i4 != 0) {
                    f15 = 0.0f;
                } else {
                    f15 = f9;
                }
                if (i6 != 0) {
                    f16 = 2.0f;
                } else {
                    f16 = f6;
                }
                if (i8 == 0) {
                }
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                objU = i0Var2.U();
                if (zG) {
                    coil.request.i iVar112 = new coil.request.i(context);
                    iVar112.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar112.d(true);
                    objU = iVar112.b();
                    i0Var2.t0(objU);
                } else {
                    coil.request.i iVar113 = new coil.request.i(context);
                    iVar113.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar113.d(true);
                    objU = iVar113.b();
                    i0Var2.t0(objU);
                }
                coil.request.k kVar12 = (coil.request.k) objU;
                androidx.compose.ui.n nVar12 = androidx.compose.ui.n.b;
                float f11110 = f15;
                androidx.compose.ui.q qVarK12 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar12, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                if (z2) {
                    fVar = androidx.compose.ui.b.f6887j;
                } else {
                    fVar = androidx.compose.ui.b.f6888k;
                }
                i2 i2VarA12 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                int iHashCode113 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM113 = i0Var2.m();
                androidx.compose.ui.q qVarD113 = androidx.compose.ui.j.d(i0Var2, qVarK12);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                Function2 function111117 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA12, function111117);
                Function2 function111118 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM113, function111118);
                Integer numValueOf12 = Integer.valueOf(iHashCode113);
                Function2 function111119 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf12, function111119);
                Function1 function1111110 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function1111110);
                Function2 function1111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD113, function1111111);
                float f11111 = f8;
                float f2112 = f17;
                coil.compose.l.a(kVar12, null, n2.o(androidx.compose.foundation.layout.k.o(nVar12, f11111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                n1.a(i0Var2, n2.s(nVar12, f3));
                float f2113 = f16;
                r1 r1Var12 = new r1(1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA12 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode114 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM114 = i0Var2.m();
                androidx.compose.ui.q qVarD114 = androidx.compose.ui.j.d(i0Var2, r1Var12);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA12, function111117);
                androidx.compose.runtime.j.r(i0Var2, kVarM114, function111118);
                androidx.activity.a.u(iHashCode114, i0Var2, function111119, i0Var2, function1111110);
                androidx.compose.runtime.j.r(i0Var2, qVarD114, function1111111);
                x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar12, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar12, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2112, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(true);
                i0Var.s(true);
                f12 = f11111;
                f11 = f2113;
                f14 = f2112;
                f13 = f11110;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f11 = f6;
                f12 = f8;
                f13 = f9;
                f14 = f10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 1572864;
        f9 = f5;
        i6 = i3 & 128;
        if (i6 != 0) {
            if ((12582912 & i2) == 0) {
                if (i0Var2.d(f6)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i12 |= i7;
            }
            i8 = i3 & 256;
            if (i8 != 0) {
                if ((100663296 & i2) == 0) {
                    f10 = f7;
                    if (i0Var2.d(f10)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i12 |= i9;
                }
                i10 = i12;
                if ((i12 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    if (i13 != 0) {
                        f8 = 0.0f;
                    }
                    if (i4 != 0) {
                        f15 = 0.0f;
                    } else {
                        f15 = f9;
                    }
                    if (i6 != 0) {
                        f16 = 2.0f;
                    } else {
                        f16 = f6;
                    }
                    if (i8 == 0) {
                    }
                    context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                    iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                    zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                    objU = i0Var2.U();
                    if (zG) {
                        coil.request.i iVar114 = new coil.request.i(context);
                        iVar114.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar114.d(true);
                        objU = iVar114.b();
                        i0Var2.t0(objU);
                    } else {
                        coil.request.i iVar115 = new coil.request.i(context);
                        iVar115.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                        iVar115.d(true);
                        objU = iVar115.b();
                        i0Var2.t0(objU);
                    }
                    coil.request.k kVar13 = (coil.request.k) objU;
                    androidx.compose.ui.n nVar13 = androidx.compose.ui.n.b;
                    float f11112 = f15;
                    androidx.compose.ui.q qVarK13 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar13, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                    if (z2) {
                        fVar = androidx.compose.ui.b.f6887j;
                    } else {
                        fVar = androidx.compose.ui.b.f6888k;
                    }
                    i2 i2VarA13 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                    int iHashCode115 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM115 = i0Var2.m();
                    androidx.compose.ui.q qVarD115 = androidx.compose.ui.j.d(i0Var2, qVarK13);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function1111112 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, i2VarA13, function1111112);
                    Function2 function1111113 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM115, function1111113);
                    Integer numValueOf13 = Integer.valueOf(iHashCode115);
                    Function2 function1111114 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf13, function1111114);
                    Function1 function1111115 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1111115);
                    Function2 function1111116 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD115, function1111116);
                    float f11113 = f8;
                    float f2114 = f17;
                    coil.compose.l.a(kVar13, null, n2.o(androidx.compose.foundation.layout.k.o(nVar13, f11113, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                    n1.a(i0Var2, n2.s(nVar13, f3));
                    float f2115 = f16;
                    r1 r1Var13 = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA13 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode116 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM116 = i0Var2.m();
                    androidx.compose.ui.q qVarD116 = androidx.compose.ui.j.d(i0Var2, r1Var13);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA13, function1111112);
                    androidx.compose.runtime.j.r(i0Var2, kVarM116, function1111113);
                    androidx.activity.a.u(iHashCode116, i0Var2, function1111114, i0Var2, function1111115);
                    androidx.compose.runtime.j.r(i0Var2, qVarD116, function1111116);
                    x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar13, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar13, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2114, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    i0Var.s(true);
                    f12 = f11113;
                    f11 = f2115;
                    f14 = f2114;
                    f13 = f11112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    f11 = f6;
                    f12 = f8;
                    f13 = f9;
                    f14 = f10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i12 |= 100663296;
            f10 = f7;
            i10 = i12;
            if ((i12 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                if (i13 != 0) {
                    f8 = 0.0f;
                }
                if (i4 != 0) {
                    f15 = 0.0f;
                } else {
                    f15 = f9;
                }
                if (i6 != 0) {
                    f16 = 2.0f;
                } else {
                    f16 = f6;
                }
                if (i8 == 0) {
                }
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                objU = i0Var2.U();
                if (zG) {
                    coil.request.i iVar116 = new coil.request.i(context);
                    iVar116.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar116.d(true);
                    objU = iVar116.b();
                    i0Var2.t0(objU);
                } else {
                    coil.request.i iVar117 = new coil.request.i(context);
                    iVar117.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar117.d(true);
                    objU = iVar117.b();
                    i0Var2.t0(objU);
                }
                coil.request.k kVar14 = (coil.request.k) objU;
                androidx.compose.ui.n nVar14 = androidx.compose.ui.n.b;
                float f11114 = f15;
                androidx.compose.ui.q qVarK14 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar14, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                if (z2) {
                    fVar = androidx.compose.ui.b.f6887j;
                } else {
                    fVar = androidx.compose.ui.b.f6888k;
                }
                i2 i2VarA14 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                int iHashCode117 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM117 = i0Var2.m();
                androidx.compose.ui.q qVarD117 = androidx.compose.ui.j.d(i0Var2, qVarK14);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                Function2 function1111117 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA14, function1111117);
                Function2 function1111118 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM117, function1111118);
                Integer numValueOf14 = Integer.valueOf(iHashCode117);
                Function2 function1111119 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf14, function1111119);
                Function1 function11111110 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function11111110);
                Function2 function11111111 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD117, function11111111);
                float f11115 = f8;
                float f2116 = f17;
                coil.compose.l.a(kVar14, null, n2.o(androidx.compose.foundation.layout.k.o(nVar14, f11115, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                n1.a(i0Var2, n2.s(nVar14, f3));
                float f2117 = f16;
                r1 r1Var14 = new r1(1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA14 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode118 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM118 = i0Var2.m();
                androidx.compose.ui.q qVarD118 = androidx.compose.ui.j.d(i0Var2, r1Var14);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA14, function1111117);
                androidx.compose.runtime.j.r(i0Var2, kVarM118, function1111118);
                androidx.activity.a.u(iHashCode118, i0Var2, function1111119, i0Var2, function11111110);
                androidx.compose.runtime.j.r(i0Var2, qVarD118, function11111111);
                x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar14, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar14, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2116, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(true);
                i0Var.s(true);
                f12 = f11115;
                f11 = f2117;
                f14 = f2116;
                f13 = f11114;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f11 = f6;
                f12 = f8;
                f13 = f9;
                f14 = f10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 12582912;
        i8 = i3 & 256;
        if (i8 != 0) {
            if ((100663296 & i2) == 0) {
                f10 = f7;
                if (i0Var2.d(f10)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i12 |= i9;
            }
            i10 = i12;
            if ((i12 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                if (i13 != 0) {
                    f8 = 0.0f;
                }
                if (i4 != 0) {
                    f15 = 0.0f;
                } else {
                    f15 = f9;
                }
                if (i6 != 0) {
                    f16 = 2.0f;
                } else {
                    f16 = f6;
                }
                if (i8 == 0) {
                }
                context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
                zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
                objU = i0Var2.U();
                if (zG) {
                    coil.request.i iVar118 = new coil.request.i(context);
                    iVar118.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar118.d(true);
                    objU = iVar118.b();
                    i0Var2.t0(objU);
                } else {
                    coil.request.i iVar119 = new coil.request.i(context);
                    iVar119.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                    iVar119.d(true);
                    objU = iVar119.b();
                    i0Var2.t0(objU);
                }
                coil.request.k kVar15 = (coil.request.k) objU;
                androidx.compose.ui.n nVar15 = androidx.compose.ui.n.b;
                float f11116 = f15;
                androidx.compose.ui.q qVarK15 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar15, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
                if (z2) {
                    fVar = androidx.compose.ui.b.f6887j;
                } else {
                    fVar = androidx.compose.ui.b.f6888k;
                }
                i2 i2VarA15 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
                int iHashCode119 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM119 = i0Var2.m();
                androidx.compose.ui.q qVarD119 = androidx.compose.ui.j.d(i0Var2, qVarK15);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                Function2 function11111112 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA15, function11111112);
                Function2 function11111113 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM119, function11111113);
                Integer numValueOf15 = Integer.valueOf(iHashCode119);
                Function2 function11111114 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf15, function11111114);
                Function1 function11111115 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function11111115);
                Function2 function11111116 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD119, function11111116);
                float f11117 = f8;
                float f2118 = f17;
                coil.compose.l.a(kVar15, null, n2.o(androidx.compose.foundation.layout.k.o(nVar15, f11117, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
                n1.a(i0Var2, n2.s(nVar15, f3));
                float f2119 = f16;
                r1 r1Var15 = new r1(1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA15 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode1110 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM1110 = i0Var2.m();
                androidx.compose.ui.q qVarD1110 = androidx.compose.ui.j.d(i0Var2, r1Var15);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA15, function11111112);
                androidx.compose.runtime.j.r(i0Var2, kVarM1110, function11111113);
                androidx.activity.a.u(iHashCode1110, i0Var2, function11111114, i0Var2, function11111115);
                androidx.compose.runtime.j.r(i0Var2, qVarD1110, function11111116);
                x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar15, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar15, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2118, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(true);
                i0Var.s(true);
                f12 = f11117;
                f11 = f2119;
                f14 = f2118;
                f13 = f11116;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f11 = f6;
                f12 = f8;
                f13 = f9;
                f14 = f10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 100663296;
        f10 = f7;
        i10 = i12;
        if ((i12 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i10 & 1, z3)) {
            if (i13 != 0) {
                f8 = 0.0f;
            }
            if (i4 != 0) {
                f15 = 0.0f;
            } else {
                f15 = f9;
            }
            if (i6 != 0) {
                f16 = 2.0f;
            } else {
                f16 = f6;
            }
            if (i8 == 0) {
            }
            context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(f2);
            zG = i0Var2.g(cVar.f70094h) | i0Var2.e(iS);
            objU = i0Var2.U();
            if (zG) {
                coil.request.i iVar1110 = new coil.request.i(context);
                iVar1110.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                iVar1110.d(true);
                objU = iVar1110.b();
                i0Var2.t0(objU);
            } else {
                coil.request.i iVar1111 = new coil.request.i(context);
                iVar1111.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, cVar.f70094h, false, false, false, false);
                iVar1111.d(true);
                objU = iVar1111.b();
                i0Var2.t0(objU);
            }
            coil.request.k kVar16 = (coil.request.k) objU;
            androidx.compose.ui.n nVar16 = androidx.compose.ui.n.b;
            float f11118 = f15;
            androidx.compose.ui.q qVarK16 = androidx.compose.foundation.p.k(androidx.compose.foundation.layout.k.o(n2.e(nVar16, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, null, null, null, function0, 15);
            if (z2) {
                fVar = androidx.compose.ui.b.f6887j;
            } else {
                fVar = androidx.compose.ui.b.f6888k;
            }
            i2 i2VarA16 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 0);
            int iHashCode1111 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM1111 = i0Var2.m();
            androidx.compose.ui.q qVarD1111 = androidx.compose.ui.j.d(i0Var2, qVarK16);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function11111117 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA16, function11111117);
            Function2 function11111118 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM1111, function11111118);
            Integer numValueOf16 = Integer.valueOf(iHashCode1111);
            Function2 function11111119 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf16, function11111119);
            Function1 function111111110 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function111111110);
            Function2 function111111111 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD1111, function111111111);
            float f11119 = f8;
            float f21110 = f17;
            coil.compose.l.a(kVar16, null, n2.o(androidx.compose.foundation.layout.k.o(nVar16, f11119, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var2, 1572912, 952);
            n1.a(i0Var2, n2.s(nVar16, f3));
            float f21111 = f16;
            r1 r1Var16 = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA16 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode1112 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM1112 = i0Var2.m();
            androidx.compose.ui.q qVarD1112 = androidx.compose.ui.j.d(i0Var2, r1Var16);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA16, function11111117);
            androidx.compose.runtime.j.r(i0Var2, kVarM1112, function11111118);
            androidx.activity.a.u(iHashCode1112, i0Var2, function11111119, i0Var2, function111111110);
            androidx.compose.runtime.j.r(i0Var2, qVarD1112, function111111111);
            x.g(cVar.b, cVar.f70090d, cVar.f70089c, androidx.compose.foundation.layout.k.o(n2.e(nVar16, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f21111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
            x.g(cVar.f70091e, cVar.f70093g, cVar.f70092f, androidx.compose.foundation.layout.k.o(n2.e(nVar16, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f21110, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
            f12 = f11119;
            f11 = f21111;
            f14 = f21110;
            f13 = f11118;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            f11 = f6;
            f12 = f8;
            f13 = f9;
            f14 = f10;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r.b(cVar, f2, z2, f3, function0, f12, f13, f11, f14, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, List list, y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(683596166);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zI = i0Var.i(list);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.pager.b(list, 5);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = k0.b(0, (Function0) objU, i0Var, 0, 3);
            boolean z2 = list.size() > 1;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
            androidx.compose.foundation.pager.g.a(cVarB, androidx.compose.foundation.layout.k.n(com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, true), 16.0f, 19.0f, z2 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 20.0f, 18.0f), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(-1510055871, new e(0, yVar, lVar, list), i0Var), i0Var, 0, 16380);
            i0Var = i0Var;
            if (z2) {
                i0Var.j0(-1729812853);
                p(cVarB, list.size(), androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 384);
            } else {
                i0Var.j0(-1744555616);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(i2, yVar, lVar, list);
        }
    }

    public static final void d(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, boolean z2, y yVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(204737611);
        int i3 = (i0Var2.g(lVar) ? 4 : 2) | i2 | (i0Var2.h(z2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            ArrayList arrayList = lVar.f70111k;
            boolean zI = i0Var2.i(arrayList);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new androidx.compose.foundation.pager.b(arrayList, 6);
                i0Var2.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = k0.b(0, (Function0) objU, i0Var2, 0, 3);
            boolean z3 = arrayList.size() > 1;
            boolean zG = ((i3 & 896) == 256) | i0Var2.g(cVarB) | i0Var2.i(arrayList);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new DealAndOfferRendererKt$AddonOfferRowV2$1$1(cVarB, arrayList, yVar, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, cVarB, (Function2) objU2);
            float f2 = z2 ? A : C;
            float f3 = z2 ? B : D;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.foundation.pager.g.a(cVarB, androidx.compose.foundation.layout.k.n(com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, true), z, f2, z3 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : F, f3), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(1339279280, new e(1, yVar, lVar, arrayList), i0Var2), i0Var2, 0, 16380);
            i0Var = i0Var2;
            if (z3) {
                i0Var.j0(338461502);
                p(cVarB, arrayList.size(), androidx.compose.foundation.layout.k.o(nVar, E, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, F, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 384);
            } else {
                i0Var.j0(307697939);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(lVar, z2, yVar, i2, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01a3  */
    public static final void e(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, boolean z2, androidx.compose.ui.graphics.w wVar, y yVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.shape.f fVarB;
        boolean z3;
        boolean z4;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1910531072);
        int i3 = i2 | (i0Var2.g(lVar) ? 4 : 2) | (i0Var2.h(z2) ? 32 : 16) | (i0Var2.g(wVar) ? 256 : 128) | (i0Var2.g(yVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            if (z2) {
                float f2 = M;
                fVarB = androidx.compose.foundation.shape.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f2);
            } else {
                fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            androidx.compose.ui.q qVarThen = androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), fVarB).then(wVar != null ? androidx.compose.foundation.p.c(nVar, wVar, null, 6) : nVar);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarThen);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            d(lVar, z2, yVar, i0Var2, (i3 & 126) | ((i3 >> 3) & 896));
            i0Var2.s(true);
            if (z2) {
                boolean z5 = lVar.f70110j;
                String str = lVar.f70109i;
                if (!z5 || StringsKt.T(str)) {
                    i0Var = i0Var2;
                    z3 = false;
                    z4 = true;
                    i0Var.j0(-1732603064);
                } else {
                    i0Var2.j0(-1704279697);
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -J, 1, w.f3660a.a(nVar, androidx.compose.ui.b.b)), androidx.compose.foundation.shape.g.b(I)), f70200f, i0.b), G, H);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarL);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD3, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                    String upperCase = str.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    z4 = true;
                    z3 = false;
                    x.g(upperCase, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                    i0Var = i0Var2;
                    i0Var.s(true);
                }
            } else {
                i0Var = i0Var2;
                z3 = false;
                z4 = true;
                i0Var.j0(-1732603064);
            }
            i0Var.s(z3);
            i0Var.s(z4);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(lVar, z2, wVar, yVar, i2, 17);
        }
    }

    public static final void f(final float f2, final NotchSide notchSide, final float f3, final long j2, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.internal.f fVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-757264690);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (i0Var.e(notchSide.ordinal()) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= i0Var.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            boolean z2 = (i4 & 112) == 32;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                NotchSide notchSide2 = NotchSide.None;
                float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f5 = notchSide == notchSide2 ? 0.0f : O;
                if (notchSide != notchSide2) {
                    f4 = P;
                }
                objU = new s(N, f5, f4, notchSide == NotchSide.Top);
                i0Var.t0(objU);
            }
            s sVar = (s) objU;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), sVar), T, i0.b), f3, j2, sVar);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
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
            fVar2 = fVar;
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1000163591, new s0(fVar2, 13), i0Var), i0Var, 54);
            i0Var.s(true);
        } else {
            fVar2 = fVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final androidx.compose.runtime.internal.f fVar3 = fVar2;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.deal.and.offer.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r.f(f2, notchSide, f3, j2, fVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.widget.deal.and.offer.compose.kit.n nVar, in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar, in.swiggy.android.widget.deal.and.offer.compose.kit.p pVar, y yVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar2;
        boolean z2;
        boolean z3;
        boolean z4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1958776772);
        int i3 = i2 | (i0Var.g(nVar) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | (i0Var.i(pVar) ? 256 : 128) | (i0Var.g(yVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z5 = (nVar != null) && (aVar != null && (aVar.f70085a.isEmpty() ^ true));
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, s0, 1, n2.e(nVar2, 1.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (nVar == null) {
                i0Var.j0(-732892215);
                z2 = false;
                i0Var.s(false);
            } else {
                i0Var.j0(-732892214);
                k(nVar, !z5, yVar, z5 ? j2.a(nVar2, 1.0f) : n2.e(nVar2, 1.0f), i0Var, (i3 >> 3) & 896);
                z2 = false;
                i0Var.s(false);
            }
            if (z5) {
                i0Var.j0(-732587050);
                androidx.compose.ui.q qVarG = n2.g(nVar2, t0);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z2);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                r(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var), n2.o(androidx.compose.foundation.layout.k.m(A0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), z0), i0Var, 48);
                i0Var.s(true);
                z2 = false;
            } else {
                i0Var.j0(-779170440);
            }
            i0Var.s(z2);
            aVar2 = aVar;
            in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar3 = (aVar == null || aVar2.f70085a.isEmpty()) ? null : aVar2;
            if (aVar3 == null) {
                i0Var.j0(-731845624);
                z3 = false;
                i0Var.s(false);
            } else {
                i0Var.j0(-731845623);
                a(aVar3, !z5, yVar, z5 ? j2.a(nVar2, 1.0f) : n2.e(nVar2, 1.0f), i0Var, 8 | ((i3 >> 3) & 896));
                z3 = false;
                i0Var.s(false);
            }
            i0Var.s(true);
            if (pVar == null) {
                i0Var.j0(1727302860);
                i0Var.s(z3);
                z4 = true;
            } else {
                i0Var.j0(1727302861);
                z4 = true;
                m(pVar, nVar != 0 ? nVar.f70118a : null, yVar, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -G0, 1, nVar2), i0Var, 3080 | ((i3 >> 3) & 896));
                i0Var.s(false);
            }
            i0Var.s(z4);
        } else {
            nVar = nVar;
            aVar2 = aVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 27, nVar, aVar2, pVar, yVar);
        }
    }

    public static final void h(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar2;
        androidx.compose.ui.q qVar2;
        int i3;
        m0 m0Var;
        ArrayList arrayList;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function2 function5;
        long j2;
        boolean z2;
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1368830009);
        int i4 = i2 | (i0Var2.g(lVar) ? 4 : 2) | (i0Var2.g(yVar) ? 32 : 16) | 384;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            List list = lVar.f70112l;
            ArrayList arrayList2 = lVar.f70111k;
            List list2 = list;
            if (list2.isEmpty()) {
                list2 = f70197c;
            }
            m0 m0VarW = w(lVar.f70113m, x(list2));
            long j3 = lVar.s == ThemeColorMode.Dark ? b : f70196a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            in.swiggy.android.widget.deal.and.offer.compose.kit.r rVar = lVar.n;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, rVar.f70147a, rVar.b, rVar.f70148c, rVar.f70149d);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function9);
            long j4 = j3;
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function10);
            if (lVar.f70105e) {
                i0Var2.j0(99588816);
                i3 = i4;
                arrayList = arrayList2;
                j2 = j4;
                function3 = function10;
                m0Var = m0VarW;
                qVar2 = nVar;
                function2 = function6;
                function4 = function7;
                function1 = function9;
                function5 = function8;
                z2 = false;
                x.g(lVar.f70104d, lVar.f70107g, lVar.f70106f, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVar.f70108h, 7), 0, null, 0, false, null, false, null, null, null, i0Var2, 0, 0, 8176);
                i0Var = i0Var2;
            } else {
                i3 = i4;
                m0Var = m0VarW;
                arrayList = arrayList2;
                function2 = function6;
                function3 = function10;
                function4 = function7;
                function1 = function9;
                function5 = function8;
                j2 = j4;
                z2 = false;
                i0Var = i0Var2;
                qVar2 = nVar;
                i0Var.j0(86907429);
            }
            i0Var.s(z2);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(n2.e(qVar2, 1.0f), androidx.compose.foundation.shape.g.b(20.0f)).then(m0Var != null ? androidx.compose.foundation.p.c(qVar2, m0Var, null, 6) : qVar2), 3.0f, j2, androidx.compose.foundation.shape.g.b(20.0f)), 1.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z2);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function3);
            if (arrayList.isEmpty()) {
                lVar2 = lVar;
                i0Var.j0(729975295);
            } else {
                i0Var.j0(743426257);
                lVar2 = lVar;
                c(lVar2, arrayList, yVar, i0Var, (i3 & 14) | ((i3 << 3) & 896));
            }
            i0Var.s(z2);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            lVar2 = lVar;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(lVar2, yVar, qVar2, i2, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:62:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static final void i(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, v vVar, y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var;
        ArrayList arrayList;
        Object obj;
        Function2 function2;
        ?? r2;
        androidx.compose.foundation.layout.d dVar;
        Function2 function3;
        Function1 function1;
        Function2 function4;
        androidx.compose.runtime.i0 i0Var2;
        vVar.getClass();
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-206624865);
        int i3 = i2 | (i0Var3.g(lVar) ? 4 : 2) | (i0Var3.i(vVar) ? 32 : 16) | (i0Var3.g(yVar) ? 256 : 128) | 3072;
        if (i0Var3.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z2 = (i3 & 112) == 32 || i0Var3.g(vVar);
            Object objU = i0Var3.U();
            if (z2) {
                ArrayList arrayList2 = vVar.f70170a;
                arrayList = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (!((t) obj2).f70156c.isEmpty()) {
                        arrayList.add(obj2);
                    }
                }
                i0Var3.t0(arrayList);
                obj = arrayList;
            } else {
                obj = objU;
                if (objU == androidx.compose.runtime.l.f6605a) {
                    ArrayList arrayList3 = vVar.f70170a;
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        if (!((t) obj2).f70156c.isEmpty()) {
                            arrayList.add(obj2);
                        }
                    }
                    i0Var3.t0(arrayList);
                    obj = arrayList;
                }
            }
            List list = (List) obj;
            boolean z3 = !list.isEmpty();
            boolean z4 = !lVar.f70111k.isEmpty();
            List list2 = lVar.f70112l;
            if (list2.isEmpty()) {
                list2 = f70197c;
            }
            m0 m0VarW = w(lVar.f70113m, x(list2));
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            in.swiggy.android.widget.deal.and.offer.compose.kit.r rVar = lVar.n;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, rVar.f70147a, rVar.b, rVar.f70148c, rVar.f70149d);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function9);
            if (lVar.f70105e) {
                i0Var3.j0(98818268);
                dVar = dVar2;
                function3 = function6;
                function1 = function8;
                function4 = function7;
                function2 = function9;
                r2 = 0;
                x.g(lVar.f70104d, lVar.f70107g, lVar.f70106f, n2.e(nVar, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var3, 3072, 0, 8176);
                i0Var2 = i0Var3;
            } else {
                function2 = function9;
                r2 = 0;
                dVar = dVar2;
                function3 = function6;
                function1 = function8;
                function4 = function7;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                i0Var4.j0(82612057);
                i0Var2 = i0Var4;
            }
            i0Var2.s(r2);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f70198d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), androidx.compose.foundation.shape.g.b(20.0f)), f70200f, i0.b), f70199e);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var2, r2);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarK);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function2);
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1660411042, new e4(z3, list, vVar, yVar, z4, lVar, m0VarW), i0Var2), i0Var2, 54);
            i0Var2.s(true);
            i0Var2.s(true);
            qVar2 = nVar;
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var5 = i0Var3;
            i0Var5.c0();
            qVar2 = qVar;
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(lVar, vVar, yVar, qVar2, i2, 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void j(in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, in.swiggy.android.widget.deal.and.offer.compose.kit.m mVar, y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar2, int i2) {
        in.swiggy.android.widget.deal.and.offer.compose.kit.m mVar3;
        androidx.compose.ui.q qVar2;
        ?? r10;
        ?? arrayList;
        ?? r5;
        androidx.compose.ui.n nVar;
        List list;
        boolean z2;
        int i3;
        Function2 function2;
        Function1 function1;
        Function2 function3;
        Function0 function0;
        Function2 function4;
        ?? r11;
        boolean z3;
        androidx.compose.ui.n nVar2;
        boolean z4;
        Function0 function5;
        mVar.getClass();
        yVar.getClass();
        ?? r12 = (androidx.compose.runtime.i0) mVar2;
        r12.l0(660862424);
        int i4 = i2 | (r12.g(lVar) ? 4 : 2) | (r12.i(mVar) ? 32 : 16) | (r12.g(yVar) ? 256 : 128) | 3072;
        if (r12.Z(i4 & 1, (i4 & 1171) != 1170)) {
            v vVar = mVar.f70114a;
            boolean zG = r12.g(vVar);
            Object objU = r12.U();
            if (zG) {
                if (vVar != null) {
                    ArrayList arrayList2 = vVar.f70170a;
                    arrayList = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (!((t) obj).f70156c.isEmpty()) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = EmptyList.f87280a;
                }
                r12.t0(arrayList);
                r5 = arrayList;
            } else {
                r5 = objU;
                if (objU == androidx.compose.runtime.l.f6605a) {
                    if (vVar != null) {
                        ArrayList arrayList3 = vVar.f70170a;
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (!((t) obj).f70156c.isEmpty()) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = 0;
                    }
                    if (arrayList == 0) {
                        arrayList = EmptyList.f87280a;
                    }
                    r12.t0(arrayList);
                    r5 = arrayList;
                }
            }
            List list2 = (List) r5;
            boolean zIsEmpty = list2.isEmpty();
            boolean z5 = mVar.f70115c != null;
            in.swiggy.android.widget.deal.and.offer.compose.kit.a aVar = mVar.b;
            boolean z6 = aVar != null && (aVar.f70085a.isEmpty() ^ true);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar3, 1.0f);
            in.swiggy.android.widget.deal.and.offer.compose.kit.r rVar = lVar.n;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, rVar.f70147a, rVar.b, rVar.f70148c, rVar.f70149d);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, r12, 0);
            int iHashCode = Long.hashCode(r12.T);
            androidx.compose.runtime.internal.k kVarM = r12.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r12, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            r12.n0();
            if (r12.S) {
                r12.l(function6);
            } else {
                r12.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(r12, a0VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(r12, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(r12, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(r12, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(r12, qVarD, function11);
            if (lVar.f70105e) {
                r12.j0(-588133933);
                i3 = -620287660;
                nVar = nVar3;
                function2 = function11;
                function1 = function10;
                function3 = function9;
                function0 = function6;
                function4 = function7;
                list = list2;
                z2 = false;
                x.g(lVar.f70104d, lVar.f70107g, lVar.f70106f, n2.e(nVar3, 1.0f), 0, null, 0, false, null, false, null, null, null, r12, 3072, 0, 8176);
                r11 = r12;
            } else {
                nVar = nVar3;
                list = list2;
                z2 = false;
                i3 = -620287660;
                function2 = function11;
                function1 = function10;
                function3 = function9;
                function0 = function6;
                function4 = function7;
                r12.j0(-620287660);
                r11 = r12;
            }
            r11.s(z2);
            boolean z7 = (z5 || z6) ? true : z2;
            boolean z8 = (zIsEmpty || !z7) ? z2 : true;
            boolean z9 = (z5 && z6) ? true : z2;
            if (zIsEmpty || vVar == 0) {
                r11.j0(i3);
            } else {
                r11.j0(-587312526);
                f(U, z8 ? NotchSide.Bottom : NotchSide.None, Q, T, androidx.compose.runtime.internal.g.d(921559091, new in.swiggy.android.feature.landing.service.b(11, list, vVar, yVar), r11), r11, 28038);
            }
            r11.s(z2);
            if (z8) {
                r11.j0(-586349945);
                nVar2 = nVar;
                androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.g(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), 1.0f);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, z2);
                int iHashCode2 = Long.hashCode(r11.T);
                androidx.compose.runtime.internal.k kVarM2 = r11.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(r11, qVarL);
                r11.n0();
                if (r11.S) {
                    function5 = function0;
                    r11.l(function5);
                } else {
                    function5 = function0;
                    r11.w0();
                }
                Function2 function12 = function4;
                androidx.compose.runtime.j.r(r11, z0VarD, function12);
                androidx.compose.runtime.j.r(r11, kVarM2, function8);
                Function2 function13 = function3;
                Function1 function14 = function1;
                androidx.activity.a.u(iHashCode2, r11, function13, r11, function14);
                Function2 function15 = function2;
                androidx.compose.runtime.j.r(r11, qVarD2, function15);
                androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -X, 1, nVar2);
                float f2 = W;
                z3 = z8;
                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.k(qVarH, f2), androidx.compose.foundation.shape.g.b(f2 / 2.0f)), Y, i0.b);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(r11.T);
                androidx.compose.runtime.internal.k kVarM3 = r11.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r11, qVarD3);
                r11.n0();
                if (r11.S) {
                    r11.l(function5);
                } else {
                    r11.w0();
                }
                androidx.compose.runtime.j.r(r11, z0VarD2, function12);
                androidx.compose.runtime.j.r(r11, kVarM3, function8);
                androidx.activity.a.u(iHashCode3, r11, function13, r11, function14);
                androidx.compose.runtime.j.r(r11, qVarD4, function15);
                r(androidx.compose.ui.graphics.a0.f7009e, androidx.compose.foundation.layout.k.k(n2.o(nVar2, f2), Z), r11, 54);
                a1.x(r11, true, true, false);
            } else {
                z3 = z8;
                nVar2 = nVar;
                r11.j0(i3);
                r11.s(z2);
            }
            if (z7) {
                r11.j0(-585330107);
                mVar3 = mVar;
                f(!zIsEmpty ? V : U, z3 ? NotchSide.Top : NotchSide.None, z9 ? Q : R, z9 ? T : S, androidx.compose.runtime.internal.g.d(953196213, new in.swiggy.android.instamartcommons.fragments.b(14, mVar3, yVar), r11), r11, 24576);
                z4 = false;
            } else {
                mVar3 = mVar;
                z4 = false;
                r11.j0(-620287660);
            }
            r11.s(z4);
            r11.s(true);
            qVar2 = nVar2;
            r10 = r11;
        } else {
            mVar3 = mVar;
            r12.c0();
            qVar2 = qVar;
            r10 = r12;
        }
        y1 y1VarW = r10.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(lVar, mVar3, yVar, qVar2, i2, 26);
        }
    }

    public static final void k(in.swiggy.android.widget.deal.and.offer.compose.kit.n nVar, boolean z2, y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function0;
        Function2 function2;
        int i4;
        Context context;
        androidx.compose.ui.n nVar2;
        String str;
        androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVarO;
        boolean z3;
        boolean z4;
        in.swiggy.android.widget.deal.and.offer.compose.kit.n nVar3 = nVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1300836392);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(nVar3) : i0Var.i(nVar3) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Context context2 = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            String str2 = nVar3.f70118a;
            String str3 = nVar3.f70121e;
            String str4 = nVar3.b;
            boolean z5 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(nVar3))) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            if (z5 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new DealAndOfferRendererKt$DineCashRow$1$1(yVar, nVar3, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, str2, (Function2) objU);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(C0);
            androidx.compose.ui.q qVarG = n2.g(qVar, t0);
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = qVarG.then(z2 ? nVar4 : androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(nVar4, fVarB), R, S, fVarB));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(z2 ? androidx.compose.ui.b.f6882e : androidx.compose.ui.b.b, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            String str5 = nVar3.f70125i;
            String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
            if (str6 == null) {
                i0Var.j0(-708905569);
                i0Var.s(false);
                i4 = 0;
                context = context2;
                nVar2 = nVar4;
                function2 = function7;
                str = str4;
                function0 = function1;
            } else {
                i0Var.j0(-708905568);
                coil.request.i iVar = new coil.request.i(context2);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, str6, false, false, false, false);
                iVar.d(true);
                function0 = function1;
                function2 = function7;
                i4 = 0;
                context = context2;
                nVar2 = nVar4;
                str = str4;
                coil.compose.l.a(iVar.b(), null, androidx.compose.ui.draw.n.a(w.f3660a.b(nVar4), fVarB), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            if (z2) {
                qVarO = nVar2;
                qVar2 = qVarO;
            } else {
                qVar2 = nVar2;
                qVarO = androidx.compose.foundation.layout.k.o(qVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, y0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            }
            androidx.compose.ui.q qVarThen2 = qVarE.then(qVarO);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, z2 ? androidx.compose.ui.b.f6888k : androidx.compose.ui.b.f6887j, i0Var, i4);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, r18);
            Function2 function8 = function2;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            float f2 = z2 ? w0 : v0;
            coil.request.i iVar2 = new coil.request.i(context);
            iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, nVar.f70124h, false, false, false, false);
            iVar2.d(true);
            coil.compose.l.a(iVar2.b(), null, n2.o(androidx.compose.foundation.layout.k.o(qVar2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), u0), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
            n1.a(i0Var, n2.s(qVar2, x0));
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            if (StringsKt.T(str)) {
                z3 = false;
                nVar3 = nVar;
                i0Var.j0(493587562);
            } else {
                i0Var.j0(544156033);
                nVar3 = nVar;
                x.g(str, nVar3.f70120d, nVar3.f70119c, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
                i0Var = i0Var;
                z3 = false;
            }
            i0Var.s(z3);
            if (StringsKt.T(str3)) {
                z4 = false;
                i0Var.j0(493587562);
            } else {
                i0Var.j0(544538511);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                x.g(str3, nVar3.f70123g, nVar3.f70122f, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8104);
                i0Var = i0Var2;
                z4 = false;
            }
            i0Var.s(z4);
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(nVar3, z2, yVar, qVar, i2, 8);
        }
    }

    public static final void l(in.swiggy.android.widget.deal.and.offer.compose.kit.o oVar, int i2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(971000642);
        int i4 = (i0Var.g(oVar) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = oVar.b;
            float f2 = oVar.f70131g;
            String str2 = oVar.f70127c;
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                androidx.compose.ui.graphics.a0 a0VarP = in.swiggy.android.listingkit.e.P(oVar.b);
                objU = com.google.android.gms.internal.ads.a.c(a0VarP != null ? a0VarP.f7017a : androidx.compose.ui.graphics.a0.f7014j, i0Var);
            }
            long j2 = ((androidx.compose.ui.graphics.a0) objU).f7017a;
            boolean zG2 = i0Var.g(str2) | i0Var.d(f2);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                androidx.compose.ui.graphics.a0 a0VarP2 = in.swiggy.android.listingkit.e.P(str2);
                objU2 = com.google.android.gms.internal.ads.a.c(androidx.compose.ui.graphics.a0.c(f2, a0VarP2 != null ? a0VarP2.f7017a : androidx.compose.ui.graphics.a0.f7014j, 14), i0Var);
            }
            long j3 = ((androidx.compose.ui.graphics.a0) objU2).f7017a;
            float f3 = oVar.f70130f;
            float f4 = oVar.f70128d;
            float f5 = oVar.f70129e;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-854938467);
            int i5 = oVar.f70126a;
            int i6 = 0;
            while (i6 < i5) {
                boolean z2 = i6 == i2;
                float f6 = z2 ? f4 : f5;
                long j4 = z2 ? j2 : j3;
                int i7 = i5;
                int i8 = i6;
                androidx.compose.ui.q qVarP = n2.p(androidx.compose.foundation.layout.k.m(f3 / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), f6, f4);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                float f7 = f5;
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarP);
                androidx.compose.ui.node.g.N0.getClass();
                float f8 = f4;
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.q qVarO = n2.o(nVar, f6);
                boolean zF = i0Var.f(j4);
                Object objU3 = i0Var.U();
                if (zF || objU3 == w0Var) {
                    objU3 = new androidx.compose.foundation.text.c(j4, 22);
                    i0Var.t0(objU3);
                }
                f2.c(qVarO, (Function1) objU3, i0Var, 0);
                i0Var.s(true);
                i6 = i8 + 1;
                i5 = i7;
                f5 = f7;
                f4 = f8;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(oVar, i2, i3, 16);
        }
    }

    public static final void m(in.swiggy.android.widget.deal.and.offer.compose.kit.p pVar, String str, y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        long j2;
        boolean z2;
        androidx.compose.ui.q qVarD;
        int i4;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var2;
        Context context;
        boolean z3;
        androidx.compose.ui.graphics.a0 a0VarP;
        String str2 = str;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-1839479349);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var3.g(pVar) : i0Var3.i(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var3.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Context context2 = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            String str3 = pVar.f70134d;
            boolean z4 = pVar.f70142l;
            androidx.compose.ui.graphics.a0 a0VarP2 = str3 != null ? in.swiggy.android.listingkit.e.P(str3) : null;
            ArrayList arrayListX = x(pVar.f70135e);
            if (!(arrayListX.size() >= 2)) {
                arrayListX = null;
            }
            float f2 = z4 ? H0 : I0;
            float f3 = J0;
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, 3);
            String str4 = pVar.f70141k;
            if (str4 == null || (a0VarP = in.swiggy.android.listingkit.e.P(str4)) == null) {
                i0Var = i0Var3;
                j2 = a0VarP2 != null ? a0VarP2.f7017a : androidx.compose.ui.graphics.a0.f7014j;
            } else {
                i0Var = i0Var3;
                j2 = a0VarP.f7017a;
            }
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            androidx.compose.runtime.i0 i0Var4 = i0Var;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            int i5 = i3;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4) {
                i0Var4.j0(-865479341);
                androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                long j3 = j2;
                int iHashCode2 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarE2);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD3, function5);
                androidx.compose.ui.q qVarP = n2.p(w.f3660a.a(nVar2, new androidx.compose.ui.g((pVar.n * 2.0f) - 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), N0, M0);
                boolean zF = i0Var4.f(j3);
                Object objU = i0Var4.U();
                if (zF || objU == w0Var) {
                    objU = new androidx.compose.foundation.text.c(j3, 21);
                    i0Var4.t0(objU);
                }
                z2 = false;
                f2.c(qVarP, (Function1) objU, i0Var4, 0);
                i0Var4.s(true);
            } else {
                z2 = false;
                i0Var4.j0(-922263219);
            }
            i0Var4.s(z2);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar2, 1.0f), f2), fVarD);
            if (arrayListX != 0) {
                qVarD = androidx.compose.foundation.p.c(nVar2, com.moengage.pushbase.a.z(arrayListX, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), fVarD, 4);
            } else {
                qVarD = a0VarP2 != 0 ? androidx.compose.foundation.p.d(nVar2, a0VarP2.f7017a, fVarD) : nVar2;
            }
            androidx.compose.ui.q qVarThen = qVarA.then(qVarD);
            int i6 = i5 & 896;
            boolean z5 = (i6 == 256) | ((i5 & 14) == 4 || ((i5 & 8) != 0 && i0Var4.i(pVar)));
            Object objU2 = i0Var4.U();
            if (z5 || objU2 == w0Var) {
                i4 = 2;
                objU2 = new in.swiggy.android.widget.cart.crouton.compose.p(2, yVar, pVar);
                i0Var4.t0(objU2);
            } else {
                i4 = 2;
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(K0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i4, androidx.compose.foundation.p.k(qVarThen, false, null, null, null, (Function0) objU2, 15));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var4, 54);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarM);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function5);
            String str5 = pVar.f70136f;
            String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
            androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.b;
            if (str6 == null) {
                i0Var4.j0(-1346370620);
                i0Var4.s(false);
                i0Var2 = i0Var4;
                nVar = nVar2;
                z3 = false;
                context = context2;
            } else {
                i0Var4.j0(-1346370619);
                coil.request.i iVar = new coil.request.i(context2);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, str6, false, false, false, false);
                iVar.d(true);
                nVar = nVar2;
                i0Var2 = i0Var4;
                context = context2;
                z3 = false;
                coil.compose.l.a(iVar.b(), null, n2.s(n2.g(nVar2, ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(1.0f, new androidx.compose.ui.unit.g(pVar.f70138h))).f8729a), ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(1.0f, new androidx.compose.ui.unit.g(pVar.f70137g))).f8729a), null, null, nVar3, null, i0Var2, 1572912, 952);
                i0Var2.s(false);
            }
            if (pVar.f70143m) {
                i0Var2.j0(-1345751053);
                n1.a(i0Var2, n2.s(nVar, Q0));
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(n2.s(nVar, O0), P0), S0, i0.b), i0Var2, 6);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, R0, i0Var2, z3);
            } else {
                i0Var2.j0(-1404715471);
                i0Var2.s(z3);
            }
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            x.g(pVar.f70132a, pVar.f70133c, pVar.b, null, 2, null, 2, false, null, false, null, null, null, i0Var5, 1597440, 0, 8104);
            i0Var3 = i0Var5;
            String str7 = pVar.f70139i;
            String str8 = (str7 == null || StringsKt.T(str7)) ? null : str7;
            if (str8 == null) {
                i0Var3.j0(-1345025189);
                i0Var3.s(z3);
                str2 = str;
            } else {
                i0Var3.j0(-1345025188);
                n1.a(i0Var3, n2.s(nVar, L0));
                coil.request.i iVar2 = new coil.request.i(context);
                iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, str8, false, false, false, false);
                iVar2.d(true);
                coil.request.k kVarB = iVar2.b();
                androidx.compose.ui.q qVarO = n2.o(nVar, pVar.f70140j);
                boolean z6 = (i6 == 256 ? true : z3) | ((i5 & 112) == 32 ? true : z3);
                Object objU3 = i0Var3.U();
                if (z6 || objU3 == w0Var) {
                    str2 = str;
                    objU3 = new i(str2, yVar);
                    i0Var3.t0(objU3);
                } else {
                    str2 = str;
                }
                coil.compose.l.a(kVarB, null, androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU3, 15), null, null, nVar3, null, i0Var3, 1572912, 952);
                i0Var3.s(z3);
            }
            i0Var3.s(true);
            i0Var3.s(true);
        } else {
            i0Var3.c0();
        }
        y1 y1VarW = i0Var3.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(pVar, str2, yVar, qVar, i2, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void n(u uVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        u uVar2;
        ?? r3;
        androidx.compose.runtime.i0 i0Var;
        boolean z2;
        w wVar;
        Context context;
        String str;
        Function2 function2;
        boolean z3;
        List list;
        androidx.compose.runtime.i0 i0Var2;
        int i3;
        androidx.compose.foundation.layout.e eVar;
        boolean z4;
        androidx.compose.ui.n nVar;
        int i4;
        androidx.compose.runtime.i0 i0Var3;
        boolean z5;
        androidx.compose.runtime.i0 i0Var4;
        boolean z6;
        char c2;
        char c3;
        androidx.compose.runtime.i0 i0Var5;
        androidx.compose.ui.n nVar2;
        boolean z7;
        androidx.compose.runtime.i0 i0Var6;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
        i0Var7.l0(550979188);
        int i5 = i2 | (i0Var7.i(uVar) ? 4 : 2) | (i0Var7.i(function0) ? 32 : 16);
        if (i0Var7.Z(i5 & 1, (i5 & 19) != 18)) {
            Context context2 = (Context) i0Var7.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(n2.g(n2.e(nVar3, 1.0f), a0), false, null, null, null, function0, 15);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var7.T);
            androidx.compose.runtime.internal.k kVarM = i0Var7.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var7, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var7.n0();
            if (i0Var7.S) {
                i0Var7.l(function1);
            } else {
                i0Var7.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var7, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var7, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var7, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var7, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var7, qVarD, function7);
            String str2 = uVar.f70169m;
            String str3 = uVar.f70162f;
            List list2 = uVar.f70168l;
            String str4 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            w wVar2 = w.f3660a;
            if (str4 == null) {
                i0Var7.j0(-1620743303);
                i0Var7.s(false);
                wVar = wVar2;
                z3 = false;
                context = context2;
                function2 = function7;
                str = str3;
                list = list2;
                z2 = false;
                i0Var2 = i0Var7;
            } else {
                i0Var7.j0(-1620743302);
                coil.request.i iVar = new coil.request.i(context2);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, str4, false, false, false, false);
                iVar.d(true);
                coil.request.k kVarB = iVar.b();
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
                androidx.compose.ui.q qVarE = n2.e(wVar2.a(nVar3, gVar), 1.0f);
                z2 = false;
                wVar = wVar2;
                context = context2;
                str = str3;
                function2 = function7;
                z3 = false;
                list = list2;
                coil.compose.l.a(kVarB, null, n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m0, 1, qVarE), null, gVar, androidx.compose.ui.layout.o.f7681d, null, i0Var7, 1769520, 920);
                androidx.compose.runtime.i0 i0Var8 = i0Var7;
                i0Var8.s(false);
                i0Var2 = i0Var8;
            }
            androidx.compose.ui.q qVarE2 = n2.e(wVar.a(nVar3, androidx.compose.ui.b.f6882e), 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function2);
            boolean zIsEmpty = list.isEmpty();
            androidx.compose.foundation.layout.e eVar2 = androidx.compose.foundation.layout.k.f3589e;
            if (zIsEmpty) {
                boolean z8 = z3;
                i3 = 54;
                eVar = eVar2;
                z4 = true;
                nVar = nVar3;
                i4 = 1966091466;
                i0Var2.j0(1966091466);
                i0Var2.s(z8);
                z5 = z8;
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(2008026685);
                i2 i2VarA = g2.a(eVar2, fVar, i0Var2, 54);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function2);
                i0Var2.j0(916994280);
                ?? r8 = z3;
                androidx.compose.runtime.i0 i0Var9 = i0Var2;
                for (Object obj : list) {
                    int i6 = r8 + 1;
                    if (r8 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.widget.deal.and.offer.compose.kit.q qVar = (in.swiggy.android.widget.deal.and.offer.compose.kit.q) obj;
                    String str5 = qVar.f70144a;
                    String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
                    if (str6 == null) {
                        i0Var9.j0(410229644);
                        i0Var9.s(z3);
                        context = context;
                        c3 = 11466;
                        z6 = true;
                        c2 = '6';
                        i0Var5 = i0Var9;
                    } else {
                        i0Var9.j0(410229645);
                        context = context;
                        coil.request.i iVar2 = new coil.request.i(context);
                        iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(0, 0, 240, BusinessLine.Dineout, str6, false, false, false, false);
                        z6 = true;
                        iVar2.d(true);
                        androidx.compose.runtime.i0 i0Var10 = i0Var9;
                        c2 = '6';
                        c3 = 11466;
                        coil.compose.l.a(iVar2.b(), null, n2.g(nVar3, b0), null, null, androidx.compose.ui.layout.o.b, null, i0Var10, 1573296, 952);
                        androidx.compose.runtime.i0 i0Var11 = i0Var10;
                        i0Var11.s(z3);
                        i0Var5 = i0Var11;
                    }
                    String str7 = qVar.b;
                    if (str7 == null || StringsKt.T(str7)) {
                        str7 = null;
                    }
                    if (str7 == null) {
                        i0Var5.j0(410877575);
                        i0Var5.s(z3);
                        boolean z9 = z3;
                        nVar2 = nVar3;
                        z7 = z9;
                        i0Var6 = i0Var5;
                    } else {
                        i0Var5.j0(410877576);
                        TextStyleV2 textStyleV2 = qVar.f70146d;
                        if (textStyleV2 == null) {
                            textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                        }
                        TextColor textColor = qVar.f70145c;
                        if (textColor == null) {
                            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        }
                        boolean z10 = z3;
                        nVar2 = nVar3;
                        androidx.compose.runtime.i0 i0Var12 = i0Var5;
                        z7 = z10;
                        x.g(str7, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar2, d0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var12, 1600512, 0, 8096);
                        androidx.compose.runtime.i0 i0Var13 = i0Var12;
                        i0Var13.s(z7);
                        i0Var6 = i0Var13;
                    }
                    if (r8 < a0.i(list)) {
                        i0Var6.j0(411491841);
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(n2.s(androidx.compose.foundation.layout.k.m(c0, z2, 2, nVar2), e0), f0), S, i0.b), i0Var6, 6);
                    } else {
                        i0Var6.j0(367928440);
                    }
                    i0Var6.s(z7);
                    nVar3 = nVar2;
                    z2 = z2;
                    z3 = z7;
                    r8 = i6;
                    eVar2 = eVar2;
                    i0Var9 = i0Var6;
                }
                boolean z11 = z3;
                eVar = eVar2;
                z4 = true;
                i3 = 54;
                nVar = nVar3;
                i4 = 1966091466;
                a1.x(i0Var9, z11, true, z11);
                z5 = z11;
                i0Var3 = i0Var9;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), g0, h0, j0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA2 = g2.a(eVar, fVar, i0Var3, i3);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function8);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD4, androidx.compose.ui.node.f.f7794d);
            uVar2 = uVar;
            androidx.compose.runtime.i0 i0Var14 = i0Var3;
            x.g(uVar2.b, uVar2.f70160d, uVar2.f70159c, new r1(1.0f, z5), 3, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var14, 1597440, 0, 8064);
            androidx.compose.runtime.i0 i0Var15 = i0Var14;
            n1.a(i0Var15, n2.s(nVar, i0));
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var15, 3120, 20);
            i0Var15.s(z4);
            if (StringsKt.T(str)) {
                i0Var15.j0(i4);
                i0Var4 = i0Var15;
            } else {
                i0Var15.j0(2011256203);
                TextStyleV2 textStyleV3 = uVar2.f70164h;
                TextColor textColor2 = uVar2.f70163g;
                androidx.compose.ui.q qVarE3 = n2.e(nVar, 1.0f);
                float f2 = l0;
                x.g(str, textStyleV3, textColor2, androidx.compose.foundation.layout.k.o(qVarE3, f2, k0, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var15, 1597440, 0, 8064);
                i0Var4 = i0Var15;
            }
            i0Var4.s(z5);
            i0Var4.s(z4);
            i0Var4.s(z4);
            r3 = z5;
            i0Var = i0Var4;
        } else {
            uVar2 = uVar;
            r3 = 0;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n(uVar2, function0, i2, r3);
        }
    }

    public static final void o(t tVar, y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Object dealAndOfferRendererKt$OfferPagerV3$1$1;
        androidx.compose.foundation.pager.c cVar;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1307521640);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? i0Var.g(tVar) : i0Var.i(tVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            ArrayList arrayList = tVar.f70156c;
            boolean zI = i0Var.i(arrayList);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new com.moengage.core.internal.data.reports.j(3, arrayList);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = k0.b(0, (Function0) objU, i0Var, 0, 3);
            String str = tVar.f70155a;
            boolean zG = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(tVar))) | ((i3 & 112) == 32) | i0Var.g(cVarB) | i0Var.i(arrayList);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                cVar = cVarB;
                dealAndOfferRendererKt$OfferPagerV3$1$1 = new DealAndOfferRendererKt$OfferPagerV3$1$1(cVar, arrayList, yVar, tVar, null);
                i0Var.t0(dealAndOfferRendererKt$OfferPagerV3$1$1);
            } else {
                dealAndOfferRendererKt$OfferPagerV3$1$1 = objU2;
                cVar = cVarB;
            }
            androidx.compose.runtime.j.i(str, cVar, (Function2) dealAndOfferRendererKt$OfferPagerV3$1$1, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.foundation.pager.c cVar2 = cVar;
            androidx.compose.foundation.pager.g.a(cVar2, n2.g(n2.e(nVar, 1.0f), a0), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.b.f6887j, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(528212593, new f(arrayList, yVar, tVar, 1), i0Var), i0Var, 1572912, 16316);
            i0Var = i0Var;
            in.swiggy.android.widget.deal.and.offer.compose.kit.o oVar = tVar.f70157d;
            if (oVar == null) {
                i0Var.j0(-66365884);
                i0Var.s(false);
                z2 = true;
            } else {
                i0Var.j0(-66365883);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, n0, 7);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                l(oVar, cVar2.f4370d.d(), i0Var, 0);
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(tVar, yVar, i2, 16);
        }
    }

    public static final void p(f0 f0Var, int i2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-20627398);
        int i4 = (i0Var2.g(f0Var) ? 4 : 2) | i3 | (i0Var2.e(i2) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var = i0Var2;
            x.g((f0Var.f4370d.d() + 1) + RemoteSettings.FORWARD_SLASH_STRING + i2, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, qVar, 1, null, 0, false, null, false, null, null, null, i0Var, 28080, 0, 8160);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(f0Var, i2, qVar, i3);
        }
    }

    public static final void q(List list, in.swiggy.android.widget.deal.and.offer.compose.kit.s sVar, float f2, int i2, Function1 function1, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1560810945);
        float f3 = f2;
        int i4 = i3 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.g(sVar) ? 32 : 16) | (i0Var2.d(f3) ? 256 : 128) | (i0Var2.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function1) ? 16384 : 8192);
        boolean z2 = true;
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(f3);
            long jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_SECONDARY, i0Var2);
            long jE2 = androidx.compose.ui.text.android.k.e(sVar.f70150a, i0Var2);
            long jE3 = androidx.compose.ui.text.android.k.e(sVar.b, i0Var2);
            float f4 = 1.0f;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(f70201g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(androidx.compose.ui.n.b, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f70202h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), f70203i), fVarB);
            u0 u0Var = i0.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f70204j, 1, androidx.compose.foundation.p.d(qVarA, jE, u0Var));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(-1139021462);
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    a0.p();
                    throw null;
                }
                t tVar = (t) obj;
                boolean z3 = i5 == i2 ? z2 : false;
                androidx.compose.ui.q qVarC = n2.c(new r1(f4, z2), f4);
                float f5 = f70205k;
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(qVarC, i5 == 0 ? f5 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i5 == a0.i(list) ? f5 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.foundation.shape.g.b(f3)), z3 ? jE2 : jE3, u0Var);
                boolean zH = i0Var2.h(z3) | ((57344 & i4) == 16384 ? z2 : false) | i0Var2.e(i5);
                Object objU = i0Var2.U();
                if (zH || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new h(i5, function1, z3);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(qVarD2, false, null, null, null, (Function0) objU, 15), f70206l, f70207m);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                x.g(tVar.b, z3 ? sVar.f70153e : sVar.f70154f, z3 ? sVar.f70151c : sVar.f70152d, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8104);
                i0Var3.s(true);
                f3 = f2;
                z2 = true;
                i0Var2 = i0Var3;
                i5 = i6;
                u0Var = u0Var;
                f4 = 1.0f;
            }
            i0Var = i0Var2;
            i0Var.s(false);
            i0Var.s(z2);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l4(list, sVar, f2, i2, function1, i3);
        }
    }

    public static final void r(long j2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(368791498);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(j2, 23);
                i0Var.t0(objU);
            }
            f2.c(qVar, (Function1) objU, i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(qVar, j2, i2, 0);
        }
    }

    public static final void s(u uVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        u uVar2;
        int i3;
        Function0 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        int i4;
        boolean z2;
        Function2 function5;
        androidx.compose.ui.n nVar;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(457595402);
        int i5 = i2 | (i0Var.i(uVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float f2 = t;
            int iS = dVar.S(f2);
            String str = uVar.f70165i;
            String str2 = uVar.f70162f;
            String str3 = uVar.f70161e;
            boolean zG = i0Var.g(str) | i0Var.e(iS);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, BusinessLine.Dineout, uVar.f70165i, false, false, false, false);
                iVar.d(true);
                objU = iVar.b();
                i0Var.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.k(n2.e(nVar2, 1.0f), false, null, null, null, function0, 15), r, s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            Function1 function12 = function10;
            coil.compose.l.a(kVar, null, n2.o(nVar2, f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            n1.a(i0Var2, n2.s(nVar2, 8.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function6);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var2, function9, i0Var2, function12);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function11);
            if (StringsKt.T(str3)) {
                function1 = function6;
                function2 = function7;
                function3 = function11;
                function4 = function8;
                i4 = -1180899554;
                z2 = false;
                function5 = function9;
                nVar = nVar2;
                i0Var2.j0(-1180899554);
            } else {
                i0Var2.j0(-1155360824);
                nVar = nVar2;
                function12 = function12;
                function1 = function6;
                function3 = function11;
                i4 = -1180899554;
                function5 = function9;
                function4 = function8;
                function2 = function7;
                x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, u, 7), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                i0Var2 = i0Var2;
                z2 = false;
            }
            i0Var2.s(z2);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function12);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function3);
            uVar2 = uVar;
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            x.g(uVar2.b, uVar2.f70160d, uVar2.f70159c, new r1(1.0f, false), 2, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8096);
            i0Var = i0Var3;
            n1.a(i0Var, n2.s(nVar, w));
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 20);
            i3 = 1;
            i0Var.s(true);
            if (StringsKt.T(str2)) {
                z3 = false;
                i0Var.j0(i4);
            } else {
                i0Var.j0(-1154101480);
                x.g(str2, uVar2.f70164h, uVar2.f70163g, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, v, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
                i0Var = i0Var;
                z3 = false;
            }
            i0Var.s(z3);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            uVar2 = uVar;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n(uVar2, function0, i2, i3);
        }
    }

    public static final void t(t tVar, float f2, y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        t tVar2;
        Object dealAndOfferRendererKt$TabOffersPager$1$1;
        ArrayList arrayList;
        androidx.compose.foundation.pager.c cVar;
        boolean z2;
        t tVar3 = tVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(924018067);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(tVar3) : i0Var.i(tVar3) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            ArrayList arrayList2 = tVar3.f70156c;
            boolean zI = i0Var.i(arrayList2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new com.moengage.core.internal.data.reports.j(2, arrayList2);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = k0.b(0, (Function0) objU, i0Var, 0, 3);
            String str = tVar3.f70155a;
            boolean zG = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(tVar3))) | ((i3 & 896) == 256) | i0Var.g(cVarB) | i0Var.i(arrayList2);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                arrayList = arrayList2;
                dealAndOfferRendererKt$TabOffersPager$1$1 = new DealAndOfferRendererKt$TabOffersPager$1$1(cVarB, arrayList, yVar, tVar, null);
                cVar = cVarB;
                tVar3 = tVar;
                i0Var.t0(dealAndOfferRendererKt$TabOffersPager$1$1);
            } else {
                dealAndOfferRendererKt$TabOffersPager$1$1 = objU2;
                cVar = cVarB;
                arrayList = arrayList2;
            }
            androidx.compose.runtime.j.i(str, cVar, (Function2) dealAndOfferRendererKt$TabOffersPager$1$1, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.foundation.pager.c cVar2 = cVar;
            androidx.compose.foundation.pager.g.a(cVar2, n2.w(n2.e(nVar, 1.0f), null, 3), null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.b.f6887j, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(178567178, new f(arrayList, yVar, tVar3, 0), i0Var), i0Var, 1572912, 16316);
            i0Var = i0Var;
            if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                i0Var.j0(513169911);
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), f2);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                tVar2 = tVar;
                in.swiggy.android.widget.deal.and.offer.compose.kit.o oVar = tVar2.f70157d;
                if (oVar == null) {
                    i0Var.j0(-1826097216);
                } else {
                    i0Var.j0(-1826097215);
                    l(oVar, cVar2.f4370d.d(), i0Var, 0);
                }
                i0Var.s(false);
                z2 = true;
                i0Var.s(true);
            } else {
                z2 = true;
                tVar2 = tVar;
                i0Var.j0(489065241);
            }
            i0Var.s(false);
            i0Var.s(z2);
        } else {
            tVar2 = tVar3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(tVar2, f2, yVar, i2, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v8, types: [int] */
    public static final void u(List list, in.swiggy.android.widget.deal.and.offer.compose.kit.s sVar, float f2, int i2, y yVar, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        boolean z2;
        w0 w0Var;
        ?? r11;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.unit.g gVar;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1759522181);
        int i4 = i3 | (i0Var3.i(list) ? 4 : 2) | (i0Var3.g(sVar) ? 32 : 16) | (i0Var3.d(f2) ? 256 : 128) | (i0Var3.e(i2) ? 2048 : 1024) | (i0Var3.g(yVar) ? 16384 : 8192);
        if (i0Var3.Z(i4 & 1, (i4 & 9363) != 9362)) {
            boolean zG = i0Var3.g(list);
            Object objU = i0Var3.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var2) {
                objU = CollectionsKt.b0(list, ",", null, null, new in.swiggy.android.viewmodels.g(26), 30);
                i0Var3.t0(objU);
            }
            Object[] objArr = {(String) objU};
            boolean z3 = (i4 & 7168) == 2048;
            Object objU2 = i0Var3.U();
            if (z3 || objU2 == w0Var2) {
                objU2 = new com.moengage.richnotification.internal.j(i2, 7);
                i0Var3.t0(objU2);
            }
            g1 g1Var = (g1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var3, 0);
            if (list.size() == 1) {
                i0Var3.j0(2144953096);
                String str = ((t) CollectionsKt.U(list)).b;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                float f3 = n;
                x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, f3, o, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), f3, p, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), q, i0.b), i0Var3, 0);
                i0Var3.s(false);
                w0Var = w0Var2;
                r11 = 0;
                i0Var2 = i0Var3;
            } else {
                i0Var3.j0(2145760057);
                int i5 = ((s2) g1Var).i();
                boolean zG2 = ((57344 & i4) == 16384) | i0Var3.g(g1Var) | i0Var3.i(list);
                Object objU3 = i0Var3.U();
                if (zG2 || objU3 == w0Var2) {
                    z2 = false;
                    objU3 = new c(yVar, list, g1Var, 0);
                    i0Var3.t0(objU3);
                } else {
                    z2 = false;
                }
                w0Var = w0Var2;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                boolean z4 = z2;
                q(list, sVar, f2, i5, (Function1) objU3, i0Var4, i4 & 1022);
                i0Var4.s(z4);
                i0Var2 = i0Var4;
                r11 = z4;
            }
            boolean zG3 = i0Var2.g(list);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.widget.deal.and.offer.compose.kit.o oVar = ((t) it.next()).f70157d;
                    if (oVar != null) {
                        arrayList.add(oVar);
                    }
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    float f4 = ((in.swiggy.android.widget.deal.and.offer.compose.kit.o) it2.next()).f70128d;
                    float f5 = x;
                    float f6 = y;
                    androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(f4 + f5 + f6);
                    while (it2.hasNext()) {
                        androidx.compose.ui.unit.g gVar3 = new androidx.compose.ui.unit.g(((in.swiggy.android.widget.deal.and.offer.compose.kit.o) it2.next()).f70128d + f5 + f6);
                        if (gVar2.compareTo(gVar3) < 0) {
                            gVar2 = gVar3;
                        }
                    }
                    gVar = gVar2;
                } else {
                    gVar = null;
                }
                objU4 = new androidx.compose.ui.unit.g(gVar != null ? gVar.f8729a : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU4);
            }
            t((t) list.get(kotlin.ranges.r.d(((s2) g1Var).i(), r11, list.size() - 1)), ((androidx.compose.ui.unit.g) objU4).f8729a, yVar, i0Var2, ((i4 >> 6) & 896) | 8);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(list, sVar, f2, i2, yVar, i3, 0);
        }
    }

    public static final void v(List list, in.swiggy.android.widget.deal.and.offer.compose.kit.s sVar, float f2, int i2, y yVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        int i5;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1184740194);
        int i7 = i3 | (i0Var.i(list) ? 4 : 2) | (i0Var.g(sVar) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.e(i2) ? 2048 : 1024) | (i0Var.g(yVar) ? 16384 : 8192);
        if (i0Var.Z(i7 & 1, (i7 & 9363) != 9362)) {
            boolean zG = i0Var.g(list);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = CollectionsKt.b0(list, ",", null, null, new in.swiggy.android.viewmodels.g(27), 30);
                i0Var.t0(objU);
            }
            Object[] objArr = {(String) objU};
            boolean z2 = (i7 & 7168) == 2048;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new com.moengage.richnotification.internal.j(i2, 8);
                i0Var.t0(objU2);
            }
            g1 g1Var = (g1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var, 0);
            if (list.size() == 1) {
                i0Var.j0(-1445571364);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, o0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                float f3 = r0;
                i4 = 8;
                x.g(((t) CollectionsKt.U(list)).b, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(nVar, androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_SECONDARY, i0Var), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, 3)), p0, q0), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var.s(true);
                i0Var.s(false);
                i6 = 0;
                i5 = 1;
                i0Var = i0Var;
            } else {
                i4 = 8;
                i0Var.j0(-1444565476);
                int i8 = ((s2) g1Var).i();
                boolean zG2 = ((57344 & i7) == 16384) | i0Var.g(g1Var) | i0Var.i(list);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new c(yVar, list, g1Var, 1);
                    i0Var.t0(objU3);
                }
                i5 = 1;
                i6 = 0;
                i0Var = i0Var;
                q(list, sVar, f2, i8, (Function1) objU3, i0Var, i7 & 1022);
                i0Var.s(false);
            }
            o((t) list.get(kotlin.ranges.r.d(((s2) g1Var).i(), i6, list.size() - i5)), yVar, i0Var, i4 | ((i7 >> 9) & 112));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(list, sVar, f2, i2, yVar, i3, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final m0 w(GradientDrawable.Orientation orientation, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        List listJ = arrayList;
        if (size == 1) {
            listJ = a0.j(arrayList.get(0), arrayList.get(0));
        }
        List list = listJ;
        switch (q.f70195a[orientation.ordinal()]) {
            case 1:
                return com.moengage.pushbase.a.W(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 2:
                return com.moengage.pushbase.a.W(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 3:
                return com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 4:
                return com.moengage.pushbase.a.z(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 5:
                return new m0(0, 0L, 9187343241974906880L, null, list);
            case 6:
                return new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list));
            case 7:
                return new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))), null, list);
            case 8:
                return new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY))), null, list);
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final ArrayList x(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.compose.ui.graphics.a0 a0VarP = in.swiggy.android.listingkit.e.P((String) it.next());
            if (a0VarP != null) {
                arrayList.add(a0VarP);
            }
        }
        return arrayList;
    }
}
