package in.swiggy.android.widget.tooltip.compose;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.work.impl.model.z;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.widget.dish.compose.v;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f78932a;
    public static final float b;

    static {
        int i2 = a0.f7016l;
        f78932a = a0.f7009e;
        b = 12.0f;
    }

    public static final void a(boolean z, Function0 function0, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(410400149);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(114.0f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(12.0f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(fVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z2 = (i3 & 112) == 32;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = androidx.compose.foundation.shape.g.b(12.0f);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.shape.f fVar2 = (androidx.compose.foundation.shape.f) objU;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(androidx.compose.ui.n.b, 114.0f), fVar2), f78932a, fVar2);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z3 = ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new l(z, function0, 0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA = f0.a(qVarD, boolValueOf, (PointerInputEventHandler) objU2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            w.B((i3 >> 12) & 14, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(z, function0, fVar, i2, 9);
        }
    }

    public static final void b(final float f2, final float f3, final boolean z, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1356597853);
        int i3 = (i0Var.d(17.0f) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f3) ? 256 : 128;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.f(j2) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 17.0f);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32) | ((i3 & 57344) == 16384);
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.tooltip.compose.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                        dVar.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L));
                        boolean z3 = z;
                        float f4 = z3 ? fIntBitsToFloat : 0.0f;
                        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                        float f5 = f3;
                        float f6 = f2;
                        lVarA.i(in.swiggy.android.accounts.utils.b.e(f5, f6, 14.9133f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 7.13609f, z3));
                        lVarA.f(in.swiggy.android.accounts.utils.b.e(f5, f6, 17.7407f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 3.82125f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 19.1544f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 2.16384f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 21.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 2.16384f, z3));
                        lVarA.f(in.swiggy.android.accounts.utils.b.e(f5, f6, 22.8456f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 2.16384f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 24.2593f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 3.82126f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 27.0867f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 7.1361f, z3));
                        lVarA.h(in.swiggy.android.accounts.utils.b.e(f5, f6, 35.5f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA.h(in.swiggy.android.accounts.utils.b.e(f5, f6, 6.5f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA.e();
                        androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
                        lVarA2.i(in.swiggy.android.accounts.utils.b.e(f5, f6, 29.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA2.h(in.swiggy.android.accounts.utils.b.e(f5, f6, 42.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA2.f(in.swiggy.android.accounts.utils.b.e(f5, f6, 37.1882f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 32.7478f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 14.5868f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 30.5f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 11.0f, z3));
                        lVarA2.h(in.swiggy.android.accounts.utils.b.e(f5, f6, 29.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 11.0f, z3));
                        lVarA2.e();
                        androidx.compose.ui.graphics.l lVarA3 = androidx.compose.ui.graphics.p.a();
                        lVarA3.i(in.swiggy.android.accounts.utils.b.e(f5, f6, 13.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA3.h(in.swiggy.android.accounts.utils.b.e(f5, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3));
                        lVarA3.f(in.swiggy.android.accounts.utils.b.e(f5, f6, 4.81184f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 17.0f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 9.25224f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 14.5868f, z3), in.swiggy.android.accounts.utils.b.e(f5, f6, 11.5f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 11.0f, z3));
                        lVarA3.h(in.swiggy.android.accounts.utils.b.e(f5, f6, 13.0f), in.swiggy.android.accounts.utils.b.f(f4, fIntBitsToFloat, 11.0f, z3));
                        lVarA3.e();
                        androidx.compose.ui.graphics.l lVarA4 = androidx.compose.ui.graphics.p.a();
                        lVarA4.j(lVarA, lVarA3, 2);
                        androidx.compose.ui.graphics.l lVarA5 = androidx.compose.ui.graphics.p.a();
                        lVarA5.j(lVarA4, lVarA2, 2);
                        return dVar.a(new in.swiggy.android.food.pathways.c(lVarA5, j2, 1));
                    }
                };
                i0Var.t0(function1);
                objU = function1;
            }
            r.a(androidx.compose.ui.draw.h.b(qVarG, (Function1) objU), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    n.b(f2, f3, z, j2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(in.swiggy.android.widget.tooltip.compose.kit.e eVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        y1 y1VarW;
        Function2 kVar;
        androidx.compose.animation.core.b bVar;
        Object spotlightOverlayKt$SpotlightOverlay$5$1;
        h1 h1Var;
        w0 w0Var;
        kotlin.coroutines.d dVar;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1086937127);
        int i3 = i2 | (i0Var.g(eVar) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 74899) != 74898)) {
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (objU == w0Var2) {
                h1 h1VarP = t.p(eVar);
                i0Var.t0(h1VarP);
                obj = h1VarP;
            }
            h1 h1Var2 = (h1) obj;
            Object objU2 = i0Var.U();
            Object obj2 = objU2;
            if (objU2 == w0Var2) {
                h1 h1VarP2 = t.p(null);
                i0Var.t0(h1VarP2);
                obj2 = h1VarP2;
            }
            h1 h1Var3 = (h1) obj2;
            Object objU3 = i0Var.U();
            Object obj3 = objU3;
            if (objU3 == w0Var2) {
                androidx.compose.animation.core.b bVarA = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(bVarA);
                obj3 = bVarA;
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) obj3;
            Object objU4 = i0Var.U();
            Object obj4 = objU4;
            if (objU4 == w0Var2) {
                h1 h1VarP3 = t.p(new androidx.compose.ui.geometry.b(0L));
                i0Var.t0(h1VarP3);
                obj4 = h1VarP3;
            }
            boolean zI = ((i3 & 14) == 4) | i0Var.i(bVar2);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var2) {
                bVar = bVar2;
                SpotlightOverlayKt$SpotlightOverlay$4$1 spotlightOverlayKt$SpotlightOverlay$4$1 = new SpotlightOverlayKt$SpotlightOverlay$4$1(eVar, bVar, h1Var3, h1Var2, null);
                i0Var.t0(spotlightOverlayKt$SpotlightOverlay$4$1);
                objU5 = spotlightOverlayKt$SpotlightOverlay$4$1;
            } else {
                bVar = bVar2;
            }
            androidx.compose.runtime.j.g(i0Var, eVar, (Function2) objU5);
            SpotlightDismissReason spotlightDismissReason = (SpotlightDismissReason) h1Var3.getValue();
            boolean zI2 = i0Var.i(bVar) | ((i3 & 57344) == 16384);
            Object objU6 = i0Var.U();
            if (zI2 || objU6 == w0Var2) {
                h1Var = h1Var3;
                w0Var = w0Var2;
                dVar = null;
                z = false;
                spotlightOverlayKt$SpotlightOverlay$5$1 = new SpotlightOverlayKt$SpotlightOverlay$5$1(bVar, function2, h1Var, h1Var2, null);
                i0Var.t0(spotlightOverlayKt$SpotlightOverlay$5$1);
            } else {
                h1Var = h1Var3;
                w0Var = w0Var2;
                spotlightOverlayKt$SpotlightOverlay$5$1 = objU6;
                dVar = null;
                z = false;
            }
            androidx.compose.runtime.j.g(i0Var, spotlightDismissReason, (Function2) spotlightOverlayKt$SpotlightOverlay$5$1);
            in.swiggy.android.widget.tooltip.compose.kit.e eVar2 = (in.swiggy.android.widget.tooltip.compose.kit.e) h1Var2.getValue();
            if (eVar2 == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    kVar = new v(i2, 11, eVar, function0, function1, function2);
                }
            } else {
                SpotlightDismissReason spotlightDismissReason2 = (SpotlightDismissReason) h1Var.getValue();
                boolean zG = i0Var.g(eVar2);
                Object objU7 = i0Var.U();
                Object obj5 = objU7;
                if (zG || objU7 == w0Var) {
                    SpotlightOverlayKt$SpotlightOverlay$6$1 spotlightOverlayKt$SpotlightOverlay$6$1 = new SpotlightOverlayKt$SpotlightOverlay$6$1(eVar2, h1Var, dVar);
                    i0Var.t0(spotlightOverlayKt$SpotlightOverlay$6$1);
                    obj5 = spotlightOverlayKt$SpotlightOverlay$6$1;
                }
                androidx.compose.runtime.j.i(eVar2, spotlightDismissReason2, (Function2) obj5, i0Var);
                boolean z2 = ((SpotlightDismissReason) h1Var.getValue()) == null ? true : z ? 1 : 0;
                Object objU8 = i0Var.U();
                Object obj6 = objU8;
                if (objU8 == w0Var) {
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.a aVar = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(11, h1Var);
                    i0Var.t0(aVar);
                    obj6 = aVar;
                }
                coil3.svg.internal.a.a(z2, (Function0) obj6, i0Var, 48, z ? 1 : 0);
                float fFloatValue = ((Number) bVar.d()).floatValue();
                if (((SpotlightDismissReason) h1Var.getValue()) == null) {
                    z = true;
                }
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                d(eVar2, fFloatValue, z, nVar, function0, function1, i0Var, ((i3 << 6) & 523264) | 1572864);
                qVar2 = nVar;
            }
            y1VarW.f6839d = kVar;
        }
        i0Var.c0();
        qVar2 = qVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            kVar = new com.swiggy.android.dw.renderer.compose.view.k(eVar, qVar2, function0, function1, function2, i2);
            y1VarW.f6839d = kVar;
        }
    }

    public static final void d(final in.swiggy.android.widget.tooltip.compose.kit.e eVar, final float f2, final boolean z, final androidx.compose.ui.q qVar, final Function0 function0, final Function0 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        i0 i0Var;
        boolean z2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1799133784);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.i(d0.f53652a) ? 1048576 : 524288;
        }
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(new androidx.compose.ui.geometry.b(0L));
                i0Var2.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            final androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            final in.swiggy.android.widget.tooltip.compose.kit.d dVar2 = eVar.f78928h;
            in.swiggy.android.widget.tooltip.compose.kit.c cVar = dVar2 instanceof in.swiggy.android.widget.tooltip.compose.kit.c ? (in.swiggy.android.widget.tooltip.compose.kit.c) dVar2 : null;
            final float fV0 = dVar.v0(cVar != null ? 29.0f : 30.0f);
            final float fV1 = dVar.v0(cVar != null ? 17.0f : b);
            final float fV2 = dVar.v0(cVar != null ? 12.0f : 16.0f);
            final float fV3 = dVar.v0(16.0f);
            final float fV4 = dVar.v0(10.0f);
            androidx.compose.ui.q qVarThen = qVar.then(n2.f3607c);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(13, h1Var);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarB = j1.b(qVarThen, (Function1) objU2);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i3 & 896;
            int i5 = i3;
            boolean z3 = (i4 == 256) | ((i5 & 57344) == 16384);
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                z2 = true;
                objU3 = new l(z, function0, 1);
                i0Var2.t0(objU3);
            } else {
                z2 = true;
            }
            androidx.compose.ui.q qVarA = f0.a(qVarB, boolValueOf, (PointerInputEventHandler) objU3);
            boolean zG = ((i5 & 3670016) == 1048576) | ((i5 & 14) == 4 ? z2 : false) | i0Var2.g(dVar) | i0Var2.d(fV0) | i0Var2.d(fV1) | i0Var2.d(fV2) | i0Var2.g(dVar2) | i0Var2.d(fV3) | i0Var2.g(cVar) | ((i5 & 112) == 32) | (i4 == 256) | ((i5 & 458752) == 131072) | i0Var2.d(fV4);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                i0Var = i0Var2;
                final in.swiggy.android.widget.tooltip.compose.kit.c cVar2 = cVar;
                Function2 function2 = new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.g
                    /* JADX WARN: Code duplicated, block: B:83:0x018e  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.ui.unit.d dVar3;
                        Float fValueOf;
                        o oVar;
                        long j2;
                        q qVar2;
                        float f3;
                        float fFloatValue;
                        b2 b2Var = (b2) obj;
                        androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                        b2Var.getClass();
                        float fI = androidx.compose.ui.unit.b.i(bVar.f8722a);
                        long j3 = bVar.f8722a;
                        float fH = androidx.compose.ui.unit.b.h(j3);
                        final in.swiggy.android.widget.tooltip.compose.kit.e eVar2 = eVar;
                        androidx.compose.ui.geometry.c cVarG = n.g(((androidx.compose.ui.geometry.b) h1Var.getValue()).f6991a, eVar2.f78922a.f78918a);
                        androidx.compose.ui.unit.d dVar4 = dVar;
                        y0 y0Var = (y0) CollectionsKt.U(b2Var.n("scrim", new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.text.info.widget.compose.b(1, cVarG, eVar2, dVar4), true, 203184501)));
                        int i6 = androidx.compose.ui.unit.b.i(j3);
                        int iH = androidx.compose.ui.unit.b.h(j3);
                        if (!((i6 >= 0) & (iH >= 0))) {
                            androidx.compose.ui.unit.j.a("width and height must be >= 0");
                        }
                        final t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.h(i6, i6, iH, iH));
                        final float f4 = fV0;
                        final float f5 = fV1;
                        final float f6 = fV2;
                        final in.swiggy.android.widget.tooltip.compose.kit.d dVar5 = dVar2;
                        t1 t1VarR2 = ((y0) CollectionsKt.U(b2Var.n("bubble-sizing", new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.i
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                int i7 = 0;
                                i0 i0Var3 = (i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    long j4 = a0.f7014j;
                                    Object objU5 = i0Var3.U();
                                    if (objU5 == androidx.compose.runtime.l.f6605a) {
                                        objU5 = new in.swiggy.android.widget.stackedDiscovery.utils.b(4);
                                        i0Var3.t0(objU5);
                                    }
                                    n.f(f4, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, dVar5, j4, (Function0) objU5, androidx.compose.runtime.internal.g.d(-1558444994, new c(eVar2, i7), i0Var3), i0Var3, 907742592);
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, -1926989455)))).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
                        float f7 = t1VarR2.f7711a;
                        float f8 = t1VarR2.b;
                        in.swiggy.android.widget.tooltip.compose.kit.c cVar3 = cVar2;
                        if (cVar3 != null) {
                            dVar3 = dVar4;
                            fValueOf = Float.valueOf(dVar3.v0(20.0f));
                        } else {
                            dVar3 = dVar4;
                            fValueOf = null;
                        }
                        Float fValueOf2 = cVar3 != null ? Float.valueOf(dVar3.v0(32.0f)) : null;
                        float f9 = cVarG.f6994c;
                        Float f10 = fValueOf2;
                        float f11 = cVarG.b;
                        float f12 = cVarG.f6995d;
                        float f13 = cVarG.f6993a;
                        float f14 = f9 - f13;
                        if (f14 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f12 - f11 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fI <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fH <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            j3 = j3;
                            oVar = null;
                        } else {
                            float f15 = fH - f12;
                            boolean z4 = f11 < f8 || f15 < f8 ? !(f11 < f8 && (f15 >= f8 || f11 <= f15)) : f11 > f15;
                            float f16 = (f14 / 2.0f) + f13;
                            float f17 = f16 - (f7 / 2.0f);
                            float f18 = fV3;
                            float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : f18;
                            float f19 = (fI - f7) - fFloatValue2;
                            float f20 = f19 >= fFloatValue2 ? f17 : (fI - f7) / 2.0f;
                            if (f19 < fFloatValue2) {
                                qVar2 = new q(f20, false, false);
                            } else {
                                qVar2 = new q(kotlin.ranges.r.c(f17, fFloatValue2, f19), f17 < fFloatValue2, f17 > f19);
                            }
                            if (z4) {
                                f3 = f11 - f8;
                                if (f3 < f18) {
                                    f3 = f18;
                                }
                            } else {
                                f3 = (fH - f8) - f18;
                                if (f12 <= f3) {
                                    f3 = f12;
                                }
                            }
                            float f21 = f3;
                            boolean z5 = !z4;
                            float f22 = qVar2.f78942a;
                            float f23 = f16 - f22;
                            if (f10 != null) {
                                fFloatValue = f10.floatValue();
                                if (!qVar2.b) {
                                    if (qVar2.f78943c) {
                                        fFloatValue = (f7 - fFloatValue) - f4;
                                    } else {
                                        fFloatValue = f23 - (f4 / 2.0f);
                                    }
                                }
                            } else {
                                fFloatValue = f23 - (f4 / 2.0f);
                            }
                            float f24 = f7 - f4;
                            float f25 = f24 - 8.0f;
                            oVar = new o(f22, f21, f25 >= 8.0f ? kotlin.ranges.r.c(fFloatValue, 8.0f, f25) : f24 / 2.0f, z5, qVar2.b, qVar2.f78943c);
                        }
                        if (cVar3 == null || oVar == null) {
                            j2 = a0.f7014j;
                        } else {
                            j2 = cVar3.f78920a;
                            long j4 = cVar3.b;
                            long j5 = cVar3.f78921c;
                            if (!oVar.f78936e) {
                                j2 = oVar.f78937f ? j5 : j4;
                            }
                        }
                        final float f26 = f2;
                        final boolean z6 = z;
                        final Function0 function3 = function1;
                        final o oVar2 = oVar;
                        final long j6 = j2;
                        final t1 t1VarR3 = ((y0) CollectionsKt.U(b2Var.n("bubble", new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.j
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                int i7 = 1;
                                i0 i0Var3 = (i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    o oVar3 = oVar2;
                                    n.f(f4, f5, oVar3 != null ? oVar3.f78934c : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, oVar3 != null ? oVar3.f78935d : true, f6, f26, z6, dVar5, j6, function3, androidx.compose.runtime.internal.g.d(-1824529716, new c(eVar2, i7), i0Var3), i0Var3, 0);
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, 2101893119)))).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
                        int i7 = androidx.compose.ui.unit.b.i(j3);
                        int iH2 = androidx.compose.ui.unit.b.h(j3);
                        final float f27 = fV4;
                        return b2Var.c0(i7, iH2, p0.c(), new Function1() { // from class: in.swiggy.android.widget.tooltip.compose.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                s1 s1Var = (s1) obj3;
                                s1Var.getClass();
                                s1Var.f(t1VarR, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                o oVar3 = oVar2;
                                if (oVar3 != null) {
                                    s1Var.f(t1VarR3, kotlin.math.c.b(oVar3.f78933a), kotlin.math.c.b(oVar3.b + ((oVar3.f78935d ? 1.0f : -1.0f) * f27 * f26)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                                return Unit.f87273a;
                            }
                        });
                    }
                };
                i0Var.t0(function2);
                objU4 = function2;
            } else {
                i0Var = i0Var2;
            }
            androidx.compose.ui.layout.f0.b(qVarA, (Function2) objU4, i0Var, 0, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    n.d(eVar, f2, z, qVar, function0, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(final androidx.compose.ui.geometry.c cVar, final float f2, final long j2, final float f3, final long j3, final float f4, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-183300289);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.f(j2) ? 256 : 128) | (i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.f(j3) ? 16384 : 8192) | (i0Var.d(f4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new Paint(1);
                i0Var.t0(objU);
            }
            final Paint paint = (Paint) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new Path();
                i0Var.t0(objU2);
            }
            final Path path = (Path) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new RectF();
                i0Var.t0(objU3);
            }
            final RectF rectF = (RectF) objU3;
            boolean z = (i3 & 458752) == 131072;
            Object objU4 = i0Var.U();
            if (z || objU4 == w0Var) {
                objU4 = f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new BlurMaskFilter(f4, BlurMaskFilter.Blur.NORMAL) : null;
                i0Var.t0(objU4);
            }
            final BlurMaskFilter blurMaskFilter = (BlurMaskFilter) objU4;
            androidx.compose.ui.q qVarJ = androidx.compose.ui.graphics.i0.j(n2.f3607c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 458751);
            boolean zI = ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | ((i3 & 14) == 4) | i0Var.i(blurMaskFilter) | ((i3 & 57344) == 16384) | i0Var.i(paint) | i0Var.i(rectF) | i0Var.i(path) | ((i3 & 112) == 32);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.tooltip.compose.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws Throwable {
                        z zVar;
                        long j4;
                        long j5 = j2;
                        float f5 = f3;
                        androidx.compose.ui.geometry.c cVar2 = cVar;
                        float f6 = cVar2.f6994c;
                        long j6 = j3;
                        Paint paint2 = paint;
                        RectF rectF2 = rectF;
                        Path path2 = path;
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                        z zVarX0 = dVar.x0();
                        long jY = zVarX0.y();
                        zVarX0.k().save();
                        try {
                            j4 = jY;
                            try {
                                ((androidx.appcompat.app.v) zVarX0.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, fIntBitsToFloat2, 1);
                                long jC = a0.c(f5, j5, 14);
                                zVar = zVarX0;
                                try {
                                    androidx.compose.ui.graphics.drawscope.d.j(dVar, jC, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                                    float f7 = cVar2.b;
                                    float f8 = cVar2.f6995d;
                                    float f9 = cVar2.f6993a;
                                    if (f6 - f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f8 - f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        BlurMaskFilter blurMaskFilter2 = blurMaskFilter;
                                        float f10 = f2;
                                        if (blurMaskFilter2 != null && a0.e(j6) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            paint2.setMaskFilter(blurMaskFilter2);
                                            paint2.setColor(androidx.compose.ui.graphics.i0.o(j6));
                                            paint2.setAlpha(kotlin.math.c.b(a0.e(j6) * 255.0f));
                                            rectF2.set(f9, f7, f6, f8);
                                            path2.reset();
                                            path2.addRoundRect(rectF2, f10, f10, Path.Direction.CW);
                                            androidx.compose.ui.graphics.d.a(dVar.x0().k()).drawPath(path2, paint2);
                                        }
                                        androidx.compose.ui.graphics.drawscope.d.T(dVar, a0.b, cVar2.d(), cVar2.c(), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), null, 112);
                                    }
                                    w.C(zVar, j4);
                                    return Unit.f87273a;
                                } catch (Throwable th) {
                                    th = th;
                                    w.C(zVar, j4);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                zVar = zVarX0;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            zVar = zVarX0;
                            j4 = jY;
                        }
                    }
                };
                i0Var.t0(function1);
                objU5 = function1;
            }
            f2.c(qVarJ, (Function1) objU5, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, j2, f3, j3, f4, i2) { // from class: in.swiggy.android.widget.tooltip.compose.b
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f78860c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f78861d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f78862e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f78863f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    n.e(this.f78859a, this.b, this.f78860c, this.f78861d, this.f78862e, this.f78863f, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(final float f2, final float f3, final float f4, final boolean z, final float f5, final float f6, final boolean z2, final in.swiggy.android.widget.tooltip.compose.kit.d dVar, final long j2, final Function0 function0, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        float f7;
        i0 i0Var;
        Object pVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2021097423);
        int i3 = (i0Var2.d(f2) ? 4 : 2) | i2 | (i0Var2.d(f3) ? 32 : 16);
        if ((i2 & 384) == 0) {
            f7 = f4;
            i3 |= i0Var2.d(f7) ? 256 : 128;
        } else {
            f7 = f4;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | (i0Var2.d(f5) ? 16384 : 8192);
        if ((196608 & i2) == 0) {
            i4 |= i0Var2.d(f6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.h(z2) ? 1048576 : 524288;
        }
        int i5 = i4 | (i0Var2.g(dVar) ? 8388608 : 4194304);
        if ((i2 & 100663296) == 0) {
            i5 |= i0Var2.f(j2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= i0Var2.i(function0) ? 536870912 : 268435456;
        }
        if (i0Var2.Z(i5 & 1, (i5 & 306783379) != 306783378)) {
            boolean zE = Intrinsics.e(dVar, in.swiggy.android.widget.tooltip.compose.kit.b.f78919a);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (zE) {
                i0Var2.j0(-632751349);
                boolean z3 = ((i5 & 14) == 4) | ((i5 & 112) == 32) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z3 || objU == w0Var) {
                    pVar = new p(f2, f3, f7, f5, z);
                    i0Var2.t0(pVar);
                } else {
                    pVar = objU;
                }
                p pVar2 = (p) pVar;
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.graphics.i0.j(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), pVar2), f78932a, pVar2);
                Boolean boolValueOf = Boolean.valueOf(z2);
                boolean z4 = ((3670016 & i5) == 1048576) | ((1879048192 & i5) == 536870912);
                Object objU2 = i0Var2.U();
                if (z4 || objU2 == w0Var) {
                    objU2 = new l(z2, function0, 2);
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.q qVarA = f0.a(qVarD, boolValueOf, (PointerInputEventHandler) objU2);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                fVar.invoke(i0Var2, 6);
                i0Var2.s(true);
                i0Var2.s(false);
                i0Var = i0Var2;
            } else {
                int i6 = i5;
                if (!(dVar instanceof in.swiggy.android.widget.tooltip.compose.kit.c)) {
                    throw w.y(949419371, i0Var2, false);
                }
                i0Var2.j0(-631266790);
                androidx.compose.ui.q qVarI = n1.i(androidx.compose.ui.graphics.i0.j(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), IntrinsicSize.Max);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarI);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                if (z) {
                    i0Var2.j0(-995198299);
                    int i7 = i6 >> 12;
                    i0Var = i0Var2;
                    b(f2, f4, true, j2, i0Var, ((i6 << 3) & 112) | 3072 | (i6 & 896) | (i7 & 57344));
                    a(z2, function0, fVar, i0Var, (i7 & 896) | ((i6 >> 18) & 7168) | 24576);
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(-994933404);
                    int i8 = i6 >> 12;
                    a(z2, function0, fVar, i0Var, (i8 & 896) | ((i6 >> 18) & 7168) | 24576);
                    b(f2, f4, false, j2, i0Var, ((i6 << 3) & 112) | 3072 | (i6 & 896) | (i8 & 57344));
                    i0Var.s(false);
                }
                i0Var.s(true);
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.tooltip.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    n.f(f2, f3, f4, z, f5, f6, z2, dVar, j2, function0, fVar, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final androidx.compose.ui.geometry.c g(long j2, androidx.compose.ui.geometry.c cVar) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return new androidx.compose.ui.geometry.c(cVar.f6993a - Float.intBitsToFloat(i2), cVar.b - Float.intBitsToFloat(i3), cVar.f6994c - Float.intBitsToFloat(i2), cVar.f6995d - Float.intBitsToFloat(i3));
    }
}
