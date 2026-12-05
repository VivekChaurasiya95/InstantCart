package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ag {
    public static final void a(bg bgVar, pc pcVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        Object menuToolbarChromeKt$AnimatedStickySearchToolbar$1$1;
        androidx.compose.animation.core.b bVar;
        androidx.compose.animation.core.b bVar2;
        boolean z2;
        bgVar.getClass();
        pcVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1527920447);
        int i3 = (i0Var2.g(bgVar) ? 4 : 2) | i2 | (i0Var2.g(pcVar) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.i(function3) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (599187 & i4) != 599186)) {
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = com.airbnb.lottie.compose.a.c(z, i0Var2);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(z ? 1.0f : 0.0f);
                i0Var2.t0(objU2);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(z ? 1.0f : 0.0f);
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU3;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i4 & 896) == 256) | i0Var2.i(bVar3) | i0Var2.i(bVar4);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var) {
                bVar = bVar4;
                bVar2 = bVar3;
                menuToolbarChromeKt$AnimatedStickySearchToolbar$1$1 = new MenuToolbarChromeKt$AnimatedStickySearchToolbar$1$1(z, bVar2, bVar, h1Var, null);
                i0Var2.t0(menuToolbarChromeKt$AnimatedStickySearchToolbar$1$1);
            } else {
                menuToolbarChromeKt$AnimatedStickySearchToolbar$1$1 = objU4;
                bVar2 = bVar3;
                bVar = bVar4;
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) menuToolbarChromeKt$AnimatedStickySearchToolbar$1$1);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var2.j0(216872174);
                boolean zI2 = i0Var2.i(bVar2) | i0Var2.i(bVar);
                Object objU5 = i0Var2.U();
                if (zI2 || objU5 == w0Var) {
                    objU5 = new w8(bVar2, bVar, 2);
                    i0Var2.t0(objU5);
                }
                int i5 = i4 >> 3;
                f(bgVar, pcVar, function0, function1, function2, function3, androidx.compose.ui.graphics.i0.h(androidx.compose.ui.n.b, (Function1) objU5), i0Var2, (i4 & 126) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
                i0Var = i0Var2;
                z2 = false;
            } else {
                i0Var = i0Var2;
                z2 = false;
                i0Var.j0(206530915);
            }
            i0Var.s(z2);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.b(bgVar, pcVar, z, function0, function1, function2, function3, i2);
        }
    }

    public static final void b(final in.swiggy.android.widget.compose.kit.h0 h0Var, final in.swiggy.android.widget.compose.factory.a aVar, final boolean z, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        h0Var.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-38548995);
        int i3 = i2 | (i0Var.g(h0Var) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            in.swiggy.android.widget.menu.filter.badge.compose.kit.k kVar = c2Var instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.k ? (in.swiggy.android.widget.menu.filter.badge.compose.kit.k) c2Var : null;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (kVar == null || kVar.f75267f.f75262f.isEmpty()) {
                i0Var.j0(-1656524943);
                String str = kVar != null ? kVar.f75264c : null;
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new MenuToolbarChromeKt$MenuStickyFilters$1$1(function1, null);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var, str, (Function2) objU);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(h0Var, aVar, z, function1, i2, i4) { // from class: in.swiggy.android.compose.screen.host.zf

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f36013a;
                    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f36014c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f36015d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function1 f36016e;

                    {
                        this.f36013a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f36013a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(3137);
                                ag.b(this.b, this.f36014c, this.f36015d, this.f36016e, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(3137);
                                ag.b(this.b, this.f36014c, this.f36015d, this.f36016e, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-1662116475);
                i0Var.s(false);
                in.swiggy.android.widget.compose.kit.y yVarT = kc.t(h0Var, i0Var);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.compose.kit.k0(new in.swiggy.android.widget.compose.kit.a1(null, 6), null, 23);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) objU2;
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new p3(3, function1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarE, (Function1) objU3);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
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
                aVar.a(kVar, k0Var, yVarT, i0Var, 4144 | ((i3 << 6) & 7168));
                if (z) {
                    i0Var.j0(-1179062005);
                    kc.h(i0Var, 0);
                } else {
                    i0Var.j0(-1185124613);
                }
                i0Var.s(false);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(h0Var, aVar, z, function1, i2, i5) { // from class: in.swiggy.android.compose.screen.host.zf

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f36013a;
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f36014c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f36015d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f36016e;

                {
                    this.f36013a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f36013a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(3137);
                            ag.b(this.b, this.f36014c, this.f36015d, this.f36016e, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(3137);
                            ag.b(this.b, this.f36014c, this.f36015d, this.f36016e, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void c(androidx.compose.ui.q qVar, Function1 function1, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        Function1 function2;
        boolean z;
        androidx.compose.runtime.internal.f fVar2;
        androidx.compose.ui.q qVar2;
        Function1 function3;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.runtime.w0 w0Var;
        Function1 function4;
        boolean z2;
        Object objU;
        Function0 function0;
        Object objU2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(258914502);
        int i4 = i2 | 6;
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                function2 = function1;
                i4 |= i0Var.i(function2) ? 32 : 16;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i5 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new le(5);
                        i0Var.t0(objU2);
                    }
                    function4 = (Function1) objU2;
                } else {
                    function4 = function2;
                }
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2 || objU == w0Var) {
                    objU = new p3(2, function4);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarE, (Function1) objU);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.z2.m(androidx.compose.foundation.p.d(qVarH, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                defpackage.w.B(6, fVar2, i0Var, true);
                function3 = function4;
                qVar2 = nVar;
            } else {
                fVar2 = fVar;
                i0Var.c0();
                qVar2 = qVar;
                function3 = function2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(qVar2, function3, fVar2, i2, i3, 6);
            }
        }
        i4 = i2 | 54;
        function2 = function1;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i5 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new le(5);
                    i0Var.t0(objU2);
                }
                function4 = (Function1) objU2;
            } else {
                function4 = function2;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU = i0Var.U();
            if (z2) {
                objU = new p3(2, function4);
                i0Var.t0(objU);
            } else {
                objU = new p3(2, function4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH2 = androidx.compose.ui.layout.f0.h(qVarE2, (Function1) objU);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.z2.m(androidx.compose.foundation.p.d(qVarH2, wVar2.Q1(), androidx.compose.ui.graphics.i0.b));
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            fVar2 = fVar;
            defpackage.w.B(6, fVar2, i0Var, true);
            function3 = function4;
            qVar2 = nVar2;
        } else {
            fVar2 = fVar;
            i0Var.c0();
            qVar2 = qVar;
            function3 = function2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(qVar2, function3, fVar2, i2, i3, 6);
        }
    }

    public static final void d(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1047985148);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, kc.b, i0Var, 54);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 0);
        }
    }

    public static final void e(bg bgVar, pc pcVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        bgVar.getClass();
        boolean z2 = bgVar.f34705c;
        pcVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1052689471);
        int i3 = i2 | (i0Var.g(bgVar) ? 4 : 2) | (i0Var.g(pcVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), 62.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z && z2) {
                i0Var.j0(1244565213);
            } else {
                i0Var.j0(1252099732);
                int i4 = i3 >> 6;
                g(bgVar, function0, function1, i0Var, (i3 & 14) | (i4 & 112) | (i4 & 896));
            }
            i0Var.s(false);
            boolean z3 = z && z2;
            int i5 = i3 & 7294;
            int i6 = i3 >> 3;
            a(bgVar, pcVar, z3, function0, function2, function3, function4, i0Var, i5 | (57344 & i6) | (458752 & i6) | (i6 & 3670016));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.atlas.d(bgVar, pcVar, z, function0, function1, function2, function3, function4, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0382  */
    /* JADX WARN: Code duplicated, block: B:104:0x039a  */
    /* JADX WARN: Code duplicated, block: B:107:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:114:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:117:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:120:0x0407  */
    /* JADX WARN: Code duplicated, block: B:123:0x0435  */
    /* JADX WARN: Code duplicated, block: B:126:0x0452  */
    /* JADX WARN: Code duplicated, block: B:127:0x0454  */
    /* JADX WARN: Code duplicated, block: B:133:0x0462  */
    /* JADX WARN: Code duplicated, block: B:136:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:141:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x0358  */
    public static final void f(bg bgVar, pc pcVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        bg bgVar2;
        pc pcVar2;
        Function0 function4;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.ui.graphics.u0 u0Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zG;
        Object objU;
        boolean z4;
        boolean z5;
        Object objU2;
        in.swiggy.android.dls.icon.compose.b bVar;
        Object objU3;
        boolean z6;
        boolean z7;
        Object objU4;
        bgVar.getClass();
        pcVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1069271557);
        int i3 = (i0Var.g(bgVar) ? 4 : 2) | i2 | (i0Var.g(pcVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3 | (i0Var.g(qVar) ? 1048576 : 524288);
        if (i0Var.Z(i4 & 1, (599187 & i4) != 599186)) {
            in.swiggy.android.dls.compose.theme.j0 j0Var = (in.swiggy.android.dls.compose.theme.j0) i0Var.k(in.swiggy.android.dls.compose.theme.k0.f44780a);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_voice_search_content_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_toolbar_back_content_description);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_action_go_to_search);
            String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_mic_content_description);
            String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_group_order_content_description);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), 62.0f);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            androidx.compose.ui.graphics.u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(qVarG, jQ1, u0Var2), 16.0f, 4.0f, 16.0f, 14.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), 44.0f), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d))), com.google.android.gms.dynamite.f.b0(i0Var).r0(), u0Var2), "layout_search_query_container");
            int i5 = i4 & 7168;
            boolean zI = i0Var.i(view) | (i5 == 2048);
            Object objU5 = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zI || objU5 == w0Var2) {
                function4 = function1;
                objU5 = new t8(10, view, function4);
                i0Var.t0(objU5);
            } else {
                function4 = function1;
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarJ, (Function0) objU5);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 44.0f), 44.0f), "toolbar_action_icon");
            boolean zG2 = i0Var.g(strA2);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var2) {
                objU6 = new s3(strA2, 14);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ2, false, (Function1) objU6);
            boolean zI2 = ((i4 & 896) == 256) | i0Var.i(view);
            Object objU7 = i0Var.U();
            if (zI2 || objU7 == w0Var2) {
                objU7 = new t8(11, view, function0);
                i0Var.t0(objU7);
            }
            androidx.compose.ui.q qVarF = in.swiggy.android.widget.compose.kit.e.f(qVarB, null, strA3, (Function0) objU7);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarF);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function7);
            androidx.activity.a.u(iHashCode3, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function10);
            androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_left_16dp, i0Var, 0), strA2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), com.google.android.gms.dynamite.f.b0(i0Var).f(), i0Var, 392, 0);
            i0Var.s(true);
            bgVar2 = bgVar;
            com.facebook.internal.x.g(bgVar.b, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.j2.a(nVar, 1.0f), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8064);
            i0Var = i0Var;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_search_20dp, i0Var, 0);
            String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_search_icon_content_description);
            long jF = com.google.android.gms.dynamite.f.b0(i0Var).f();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            boolean zI3 = (i5 == 2048) | i0Var.i(view);
            Object objU8 = i0Var.U();
            if (zI3) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU8 == w0Var) {
                }
                androidx.compose.material.k1.b(cVarA0, strA6, in.swiggy.android.widget.compose.kit.e.c(qVarM, (Function0) objU8), jF, i0Var, 8, 0);
                if (bgVar2.f34706d) {
                    i0Var.j0(1370280712);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 1.0f), 28.0f), com.google.android.gms.dynamite.f.b0(i0Var).X1(), u0Var2), i0Var, 0);
                    bVar = org.slf4j.helpers.g.f90834d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                        org.slf4j.helpers.g.f90834d = bVar;
                    }
                    IconColor iconColor = IconColor.COLOR_PRIMARY;
                    androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(nVar, "microphone_icon");
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new le(6);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarJ3, false, (Function1) objU3);
                    boolean zI4 = i0Var.i(view);
                    if ((i4 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zI4 | z6;
                    objU4 = i0Var.U();
                    if (z7 || objU4 == w0Var) {
                        objU4 = new t8(13, view, function2);
                        i0Var.t0(objU4);
                    }
                    u0Var = u0Var2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, strA4, androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.f(qVarB2, null, strA, (Function0) objU4)), iconColor, false, i0Var, 3072, 16);
                    z = false;
                } else {
                    u0Var = u0Var2;
                    z = false;
                    i0Var.j0(1350739087);
                }
                i0Var.s(z);
                i0Var.s(true);
                pcVar2 = pcVar;
                if (pcVar2.b) {
                    com.swiggy.assure.v1.x0.t(i0Var, -282348308, nVar, 8.0f, i0Var);
                    androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.o(nVar, 44.0f), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var).Q0(), u0Var);
                    zG = i0Var.g(strA5);
                    objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new s3(strA5, 15);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarD4, false, (Function1) objU);
                    boolean zI5 = i0Var.i(view);
                    if ((i4 & 458752) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zI5 | z4;
                    objU2 = i0Var.U();
                    if (z5 || objU2 == w0Var) {
                        objU2 = new t8(14, view, function3);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.k(qVarB3, false, null, null, null, (Function0) objU2, 15), 14.0f);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarK);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function5);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function6);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function7);
                    androidx.activity.a.u(iHashCode4, i0Var, function8, i0Var, function9);
                    androidx.compose.runtime.j.r(i0Var, qVarD5, function10);
                    z3 = false;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.ic_menu_group_order_invite, i0Var, 0), null, androidx.compose.foundation.layout.n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    i0Var = i0Var;
                    z2 = true;
                    i0Var.s(true);
                } else {
                    z2 = true;
                    z3 = false;
                    i0Var.j0(-303092981);
                }
                i0Var.s(z3);
                i0Var.s(z2);
            }
            objU8 = new t8(12, view, function4);
            i0Var.t0(objU8);
            androidx.compose.material.k1.b(cVarA0, strA6, in.swiggy.android.widget.compose.kit.e.c(qVarM, (Function0) objU8), jF, i0Var, 8, 0);
            if (bgVar2.f34706d) {
                i0Var.j0(1370280712);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 1.0f), 28.0f), com.google.android.gms.dynamite.f.b0(i0Var).X1(), u0Var2), i0Var, 0);
                bVar = org.slf4j.helpers.g.f90834d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                    org.slf4j.helpers.g.f90834d = bVar;
                }
                IconColor iconColor2 = IconColor.COLOR_PRIMARY;
                androidx.compose.ui.q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(nVar, "microphone_icon");
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new le(6);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarJ4, false, (Function1) objU3);
                boolean zI6 = i0Var.i(view);
                if ((i4 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zI6 | z6;
                objU4 = i0Var.U();
                if (z7) {
                    objU4 = new t8(13, view, function2);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new t8(13, view, function2);
                    i0Var.t0(objU4);
                }
                u0Var = u0Var2;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, strA4, androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.f(qVarB4, null, strA, (Function0) objU4)), iconColor2, false, i0Var, 3072, 16);
                z = false;
            } else {
                u0Var = u0Var2;
                z = false;
                i0Var.j0(1350739087);
            }
            i0Var.s(z);
            i0Var.s(true);
            pcVar2 = pcVar;
            if (pcVar2.b) {
                com.swiggy.assure.v1.x0.t(i0Var, -282348308, nVar, 8.0f, i0Var);
                androidx.compose.ui.q qVarD6 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.o(nVar, 44.0f), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var).Q0(), u0Var);
                zG = i0Var.g(strA5);
                objU = i0Var.U();
                if (zG) {
                    objU = new s3(strA5, 15);
                    i0Var.t0(objU);
                } else {
                    objU = new s3(strA5, 15);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVarD6, false, (Function1) objU);
                boolean zI7 = i0Var.i(view);
                if ((i4 & 458752) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zI7 | z4;
                objU2 = i0Var.U();
                if (z5) {
                    objU2 = new t8(14, view, function3);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new t8(14, view, function3);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.k(qVarB5, false, null, null, null, (Function0) objU2, 15), 14.0f);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarK2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function5);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function6);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function7);
                androidx.activity.a.u(iHashCode5, i0Var, function8, i0Var, function9);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function10);
                z3 = false;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.ic_menu_group_order_invite, i0Var, 0), null, androidx.compose.foundation.layout.n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
                z2 = true;
                i0Var.s(true);
            } else {
                z2 = true;
                z3 = false;
                i0Var.j0(-303092981);
            }
            i0Var.s(z3);
            i0Var.s(z2);
        } else {
            bgVar2 = bgVar;
            pcVar2 = pcVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.h(bgVar2, pcVar2, function0, function1, function2, function3, qVar, i2, 2);
        }
    }

    public static final void g(bg bgVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        bgVar.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-887612626);
        int i3 = 4;
        int i4 = (i0Var.g(bgVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_toolbar_back_content_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_search_icon_content_description);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 62.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarG, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            int i5 = i4;
            h(strA, function0, "back_iv", androidx.compose.runtime.internal.g.d(-1191913486, new y8(strA, i3), i0Var), i0Var, (i4 & 112) | 3456);
            androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(1.0f, true);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            com.facebook.internal.x.g(bgVar.f34704a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, bgVar.f34707e ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.m(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1600560, 0, 8064);
            i0Var = i0Var;
            i0Var.s(true);
            if (bgVar.f34705c) {
                i0Var.j0(-1841620813);
                h(strA2, function1, "search_iv", androidx.compose.runtime.internal.g.d(-2100003337, new y8(strA2, 5), i0Var), i0Var, ((i5 >> 3) & 112) | 3456);
                i0Var.s(false);
            } else {
                i0Var.j0(-1840592574);
                androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.o(nVar, 48.0f));
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) bgVar, (Object) function0, (Object) function1, i2, 1);
        }
    }

    public static final void h(String str, Function0 function0, String str2, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVarJ;
        str.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(216329647);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.q qVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(qVar, 48.0f);
            if (str2 != null && (qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar, str2)) != null) {
                qVar = qVarJ;
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarO.then(qVar), androidx.compose.foundation.shape.g.f4514a);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new s3(str, 13);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU);
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new t8(9, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarB, (Function0) objU2);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B((i3 >> 9) & 14, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(str, function0, str2, fVar, i2);
        }
    }
}
