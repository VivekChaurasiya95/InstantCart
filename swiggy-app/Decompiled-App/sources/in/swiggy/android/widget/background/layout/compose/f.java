package in.swiggy.android.widget.background.layout.compose;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.errors.RiveException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.renderer.compose.view.u;
import in.swiggy.android.accounts.components.ui.screen.i;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.widget.background.layout.compose.kit.BackgroundLayoutLoadingState;
import in.swiggy.android.widget.background.layout.compose.kit.k;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f68962a;
    public final in.swiggy.android.dogallery.ui.gallery.tab.a b;

    public f(Function0 function0, in.swiggy.android.dogallery.ui.gallery.tab.a aVar) {
        this.f68962a = function0;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        q qVarM;
        q qVarF;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(146403895);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            in.swiggy.android.widget.background.layout.compose.kit.m mVar2 = (in.swiggy.android.widget.background.layout.compose.kit.m) c2Var;
            BackgroundLayoutLoadingState backgroundLayoutLoadingState = mVar2.f69042g;
            boolean z = mVar2.f69046k;
            boolean z2 = mVar2.f69047l;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = mVar2.n;
            BackgroundLayoutLoadingState backgroundLayoutLoadingState2 = BackgroundLayoutLoadingState.Ready;
            n nVar = n.b;
            l2 l2Var = l2.b;
            if (backgroundLayoutLoadingState != backgroundLayoutLoadingState2 && Intrinsics.e(aVar, l2Var)) {
                i0Var.j0(-1039766777);
                i0Var.s(false);
                qVarM = n2.g(n2.e(nVar, 1.0f), z ? 625.0f : 1.0f);
            } else if (Intrinsics.e(aVar, l2Var)) {
                i0Var.j0(-1039762715);
                i0Var.s(false);
                qVarM = n2.e(nVar, 1.0f);
            } else {
                i0Var.j0(-1039761544);
                qVarM = in.swiggy.android.widget.compose.kit.e.m(mVar2.f69048m, aVar, i0Var);
                i0Var.s(false);
            }
            k kVar = mVar2.f69044i;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(kVar.f69032a, kVar.b, kVar.f69034d, kVar.f69033c);
            boolean zG = i0Var.g(mVar2.f69038c);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(z2 ? 0.0f : 1.0f);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i5 = i4 & 14;
            boolean zI = (i5 == 4) | i0Var.i(bVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new BackgroundLayoutRenderer$Render$1$1(mVar2, bVar, null);
                i0Var.t0(objU2);
            }
            j.i(backgroundLayoutLoadingState, boolValueOf, (Function2) objU2, i0Var);
            if (z2) {
                float fFloatValue = ((Number) bVar.d()).floatValue();
                qVarF = f0.f(androidx.compose.ui.graphics.i0.h(nVar, new u(fFloatValue, 5)), new g(fFloatValue, 0));
            } else {
                qVarF = nVar;
            }
            in.swiggy.android.widget.background.layout.compose.kit.l lVar = mVar2.f69043h;
            q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.n(nVar, lVar.f69035a, lVar.b, lVar.f69036c, lVar.f69037d).then(qVarF).then(qVarM), fVarC);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            if (backgroundLayoutLoadingState == backgroundLayoutLoadingState2) {
                i0Var.j0(101716689);
                int i6 = i4 >> 3;
                b(mVar2, yVar, w.f3660a.b(nVar), i0Var, i5 | (i6 & 112) | (i4 & 7168));
                f(mVar2, k0Var, i0Var, (i4 & 126) | (i6 & 896));
                i0Var.s(false);
            } else {
                if (z) {
                    i0Var.j0(101870945);
                    g(i0Var, (i4 >> 9) & 14);
                } else {
                    i0Var.j0(95432369);
                }
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 2, this, c2Var, k0Var, yVar);
        }
    }

    public final void b(final in.swiggy.android.widget.background.layout.compose.kit.m mVar, final y yVar, q qVar, m mVar2, int i2) {
        int i3;
        final f fVar;
        a0 a0VarJ;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(-1080202018);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            fVar = this;
            i3 |= i0Var.g(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            fVar = this;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = mVar.f69041f;
            long j2 = (str == null || (a0VarJ = in.swiggy.android.widget.list.label.di.a.J(str)) == null) ? a0.f7014j : a0VarJ.f7017a;
            final long j3 = j2;
            z2.a(p.d(qVar, j2, androidx.compose.ui.graphics.i0.b), null, false, androidx.compose.runtime.internal.g.d(991186740, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.background.layout.compose.c
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) throws RiveException, IOException {
                    Pair pair;
                    androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                    m mVar3 = (m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar3).g(yVar2) ? 4 : 2;
                    }
                    i0 i0Var2 = (i0) mVar3;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                        float fV0 = dVar.v0(yVar2.d());
                        float fV1 = dVar.v0(yVar2.c());
                        in.swiggy.android.widget.background.layout.compose.kit.g gVar = mVar.f69040e;
                        if (Intrinsics.e(gVar, in.swiggy.android.widget.background.layout.compose.kit.d.f69015a)) {
                            i0Var2.j0(-952273736);
                            i0Var2.s(false);
                        } else {
                            boolean z = gVar instanceof in.swiggy.android.widget.background.layout.compose.kit.a;
                            f fVar2 = fVar;
                            if (z) {
                                i0Var2.j0(-952271785);
                                fVar2.c(((in.swiggy.android.widget.background.layout.compose.kit.a) gVar).f69012a, i0Var2, 0);
                                i0Var2.s(false);
                            } else if (gVar instanceof in.swiggy.android.widget.background.layout.compose.kit.f) {
                                i0Var2.j0(-952268623);
                                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                                a0 a0VarJ2 = in.swiggy.android.widget.list.label.di.a.J(((in.swiggy.android.widget.background.layout.compose.kit.f) gVar).f69028a);
                                r.a(p.d(k0Var, a0VarJ2 != null ? a0VarJ2.f7017a : j3, androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                                i0Var2.s(false);
                            } else if (gVar instanceof in.swiggy.android.widget.background.layout.compose.kit.b) {
                                i0Var2.j0(-952262555);
                                androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                                in.swiggy.android.widget.background.layout.compose.kit.b bVar = (in.swiggy.android.widget.background.layout.compose.kit.b) gVar;
                                ArrayList arrayList = bVar.f69013a;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    a0 a0VarJ3 = in.swiggy.android.widget.list.label.di.a.J((String) it.next());
                                    if (a0VarJ3 != null) {
                                        arrayList2.add(a0VarJ3);
                                    }
                                }
                                boolean zIsEmpty = arrayList2.isEmpty();
                                List listJ = arrayList2;
                                if (zIsEmpty) {
                                    long j4 = a0.f7014j;
                                    listJ = kotlin.collections.a0.j(new a0(j4), new a0(j4));
                                }
                                List list = listJ;
                                if (fV0 < 1.0f) {
                                    fV0 = 1.0f;
                                }
                                if (fV1 < 1.0f) {
                                    fV1 = 1.0f;
                                }
                                switch (h.f69011a[bVar.b.ordinal()]) {
                                    case 1:
                                        float f2 = fV1 / 2.0f;
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)));
                                        break;
                                    case 2:
                                        float f3 = fV1 / 2.0f;
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)));
                                        break;
                                    case 3:
                                        float f4 = fV0 / 2.0f;
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)));
                                        break;
                                    case 4:
                                        float f5 = fV0 / 2.0f;
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                                        break;
                                    case 5:
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                                        break;
                                    case 6:
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)));
                                        break;
                                    case 7:
                                        pair = new Pair(new androidx.compose.ui.geometry.b(0L), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)));
                                        break;
                                    case 8:
                                        pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)), new androidx.compose.ui.geometry.b(0L));
                                        break;
                                    default:
                                        androidx.work.impl.model.p.j();
                                        return null;
                                }
                                r.a(p.c(k0Var2, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, list), null, 6), i0Var2, 0);
                                i0Var2.s(false);
                            } else if (gVar instanceof in.swiggy.android.widget.background.layout.compose.kit.c) {
                                i0Var2.j0(-952257196);
                                fVar2.d(((in.swiggy.android.widget.background.layout.compose.kit.c) gVar).f69014a, i0Var2, 0);
                                i0Var2.s(false);
                            } else {
                                if (!(gVar instanceof in.swiggy.android.widget.background.layout.compose.kit.e)) {
                                    throw defpackage.w.y(-952275972, i0Var2, false);
                                }
                                i0Var2.j0(-952254410);
                                fVar2.e((in.swiggy.android.widget.background.layout.compose.kit.e) gVar, yVar, i0Var2, 0);
                                i0Var2.s(false);
                            }
                        }
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(this, mVar, yVar, qVar, i2, 3);
        }
    }

    public final void c(String str, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1413136286);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(this) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z2.a(n2.f3607c, null, false, androidx.compose.runtime.internal.g.d(-1374236468, new i(8, (Context) i0Var.k(AndroidCompositionLocals_androidKt.b), this, str), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(this, str, i2, 0);
        }
    }

    public final void d(String str, m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1383108134);
        int i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            str.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 958);
            com.airbnb.lottie.j value = lVarG.getValue();
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            boolean zG = i0Var2.g(fVarA);
            Object objU = i0Var2.U();
            if (zG || objU == l.f6605a) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 8);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(value, (Function0) objU, k0Var, false, false, false, false, null, false, null, null, o.f7679a, false, false, null, null, false, i0Var, 384, 48, 129016);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(this, str, i2, 1);
        }
    }

    public final void e(final in.swiggy.android.widget.background.layout.compose.kit.e eVar, final y yVar, m mVar, final int i2) throws RiveException, IOException {
        y yVar2;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        RiveFileController.RiveEventListener riveEventListener;
        RiveAnimationView riveAnimationView;
        RiveFileController.RiveEventListener riveEventListener2;
        RiveAnimationView riveAnimationView2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-110109932);
        int i3 = i2 | (i0Var2.g(eVar) ? 4 : 2) | (i0Var2.g(yVar) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            byte[] bArr = eVar.b;
            String str = eVar.f69021g;
            if (bArr == null) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 1;
                function2 = new Function2(this, eVar, yVar, i2, i4) { // from class: in.swiggy.android.widget.background.layout.compose.a

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f68952a;
                    public final /* synthetic */ f b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.background.layout.compose.kit.e f68953c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ y f68954d;

                    {
                        this.f68952a = i4;
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) throws RiveException, IOException {
                        int i5 = this.f68952a;
                        y yVar3 = this.f68954d;
                        in.swiggy.android.widget.background.layout.compose.kit.e eVar2 = this.f68953c;
                        f fVar = this.b;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                fVar.e(eVar2, yVar3, mVar2, j.t(1));
                                break;
                            default:
                                fVar.e(eVar2, yVar3, mVar2, j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                yVar2 = yVar;
                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                Object objU = i0Var2.U();
                w0 w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = j.l(EmptyCoroutineContext.f87364a, i0Var2);
                    i0Var2.t0(objU);
                }
                d0 d0Var = (d0) objU;
                boolean zG = ((i3 & 112) == 32) | i0Var2.g(eVar.f69022h);
                Object objU2 = i0Var2.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new d(eVar, yVar2);
                    i0Var2.t0(objU2);
                }
                d dVar = (d) objU2;
                in.swiggy.android.rive.j jVar = eVar.f69026l;
                if (jVar == null || (riveEventListener = jVar.f62925e) == null) {
                    riveEventListener = dVar;
                }
                boolean zG2 = i0Var2.g(eVar.f69016a);
                Object objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    RiveAnimationView riveAnimationView3 = new RiveAnimationView(context, null, 2, null);
                    File file = eVar.f69023i;
                    String str2 = eVar.f69017c;
                    String str3 = eVar.f69018d;
                    if (file != null) {
                        RiveAnimationView.setRiveFile$default(riveAnimationView3, file, str2, str3, eVar.f69019e, true, eVar.f69020f, null, null, in.swiggy.android.widget.list.label.di.a.k(str), 192, null);
                        riveAnimationView = riveAnimationView3;
                    } else {
                        riveAnimationView = riveAnimationView3;
                        RiveAnimationView.setRiveBytes$default(riveAnimationView, bArr, str2, str3, eVar.f69019e, true, eVar.f69020f, null, null, in.swiggy.android.widget.list.label.di.a.k(str), 192, null);
                    }
                    riveAnimationView.addEventListener(riveEventListener);
                    i0Var2.t0(riveAnimationView);
                    objU3 = riveAnimationView;
                } else {
                    d0Var = d0Var;
                    w0Var = w0Var;
                }
                RiveAnimationView riveAnimationView4 = (RiveAnimationView) objU3;
                boolean zI = ((i3 & 14) == 4) | i0Var2.i(riveAnimationView4) | i0Var2.i(d0Var) | i0Var2.i(context) | i0Var2.i(riveEventListener);
                Object objU4 = i0Var2.U();
                if (zI || objU4 == w0Var) {
                    d0 d0Var2 = d0Var;
                    riveEventListener2 = riveEventListener;
                    riveAnimationView2 = riveAnimationView4;
                    androidx.activity.compose.c cVar = new androidx.activity.compose.c(eVar, riveAnimationView2, d0Var2, context, riveEventListener2, 14);
                    i0Var2.t0(cVar);
                    objU4 = cVar;
                } else {
                    riveEventListener2 = riveEventListener;
                    riveAnimationView2 = riveAnimationView4;
                }
                RiveAnimationView.Companion companion = RiveAnimationView.INSTANCE;
                j.d(riveAnimationView2, riveEventListener2, (Function1) objU4, i0Var2);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                boolean zI2 = i0Var2.i(riveAnimationView2);
                Object objU5 = i0Var2.U();
                if (zI2 || objU5 == w0Var) {
                    objU5 = new in.swiggy.android.swiggylynx.webchromeclient.a(riveAnimationView2, 19);
                    i0Var2.t0(objU5);
                }
                Function1 function1 = (Function1) objU5;
                Object objU6 = i0Var2.U();
                if (objU6 == w0Var) {
                    objU6 = new in.swiggy.android.viewmodels.g(5);
                    i0Var2.t0(objU6);
                }
                i0Var = i0Var2;
                androidx.compose.ui.viewinterop.g.a(function1, k0Var, (Function1) objU6, i0Var, 432, 0);
            }
            y1VarW.f6839d = function2;
        }
        yVar2 = yVar;
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 0;
            final y yVar3 = yVar2;
            function2 = new Function2(this, eVar, yVar3, i2, i5) { // from class: in.swiggy.android.widget.background.layout.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f68952a;
                public final /* synthetic */ f b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.background.layout.compose.kit.e f68953c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ y f68954d;

                {
                    this.f68952a = i5;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws RiveException, IOException {
                    int i6 = this.f68952a;
                    y yVar4 = this.f68954d;
                    in.swiggy.android.widget.background.layout.compose.kit.e eVar2 = this.f68953c;
                    f fVar = this.b;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            fVar.e(eVar2, yVar4, mVar2, j.t(1));
                            break;
                        default:
                            fVar.e(eVar2, yVar4, mVar2, j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public final void f(in.swiggy.android.widget.background.layout.compose.kit.m mVar, k0 k0Var, m mVar2, int i2) {
        androidx.compose.ui.g gVar;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(-1037807642);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(mVar) ? 4 : 2) | i2 : i2;
        k0 k0Var2 = k0Var;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(k0Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(this) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = e.f68961a[mVar.f69045j.ordinal()];
            if (i4 == 1) {
                gVar = androidx.compose.ui.b.b;
            } else {
                if (i4 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                gVar = androidx.compose.ui.b.f6885h;
            }
            boolean zE = Intrinsics.e(mVar.n, l2.b);
            n nVar = n.b;
            q qVarE = zE ? n2.e(nVar, 1.0f) : n2.f3607c;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function5);
            q qVarE2 = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            int i5 = i3;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, function2);
            j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            j.r(i0Var, qVarD2, function5);
            i0Var.j0(879204112);
            for (h0 h0Var : mVar.f69039d) {
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                boolean zG = i0Var.g(h0Var);
                Object objU = i0Var.U();
                if (zG || objU == l.f6605a) {
                    objU = new y(h0Var.t, null, null, 14);
                    i0Var.t0(objU);
                }
                y yVar = (y) objU;
                q qVarA = in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, null, 7);
                z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarA);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                ((in.swiggy.android.widget.compose.factory.a) this.f68962a.invoke()).b((c2) y2VarCollectAsStateWithLifecycle.getValue()).a((c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var2, yVar, i0Var, i5 & 112);
                i0Var.s(true);
                k0Var2 = k0Var;
            }
            a1.x(i0Var, false, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(this, mVar, k0Var, i2, 13);
        }
    }

    public final void g(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1625303811);
        int i3 = i2 & 1;
        if (i0Var.Z(i3, i3 != 0)) {
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("background-layout-shimmer", i0Var, 0), 0.35f, 0.8f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(700, 0, null, 6), RepeatMode.Reverse), "background-layout-shimmer-alpha", i0Var, 29112, 0);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            r.a(p.d(k0Var, a0.c(((Number) h0VarB.getValue()).floatValue(), wVar.r0(), 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(this, i2, 13);
        }
    }
}
