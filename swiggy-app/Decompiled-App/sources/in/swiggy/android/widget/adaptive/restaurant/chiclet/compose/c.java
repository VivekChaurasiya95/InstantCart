package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.compose.theme.c0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.e;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.s;
import in.swiggy.android.widget.compose.kit.t;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f68678a = i0.c(4294962917L);
    public static final float b = 7.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f68679c = 4.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f68680d = 36.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f68681e = 2.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f68682f = -3.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f68683g = 12.0f;

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    public static final void a(in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c cVar, boolean z, Function0 function0, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Function0 function1;
        boolean z2;
        q qVarA;
        float f2;
        float f3;
        boolean z3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1212286576);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            s sVar = (s) i0Var2.k(t.f69965a);
            boolean z4 = cVar.r != null;
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = cVar.f68741f;
            if (aVar instanceof e2) {
                float f4 = ((e2) aVar).b;
                if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i0Var2.j0(-202194458);
                    i0Var2.s(false);
                    qVarA = n2.g(nVar, f4);
                } else if (aVar instanceof k2) {
                    f3 = ((k2) aVar).b;
                    if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i0Var2.j0(-202190442);
                        qVarA = n2.g(nVar, ((Configuration) i0Var2.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp * f3);
                        i0Var2.s(false);
                    } else if (aVar instanceof i2) {
                        f2 = ((i2) aVar).b;
                        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i0Var2.j0(-202185040);
                            i0Var2.s(false);
                            qVarA = androidx.compose.foundation.layout.c.a(1.0f / f2, nVar, false);
                        } else {
                            i0Var2.j0(-202183237);
                            i0Var2.s(false);
                            qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                        }
                    } else {
                        i0Var2.j0(-202183237);
                        i0Var2.s(false);
                        qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                    }
                } else if (aVar instanceof i2) {
                    f2 = ((i2) aVar).b;
                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i0Var2.j0(-202185040);
                        i0Var2.s(false);
                        qVarA = androidx.compose.foundation.layout.c.a(1.0f / f2, nVar, false);
                    } else {
                        i0Var2.j0(-202183237);
                        i0Var2.s(false);
                        qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                    }
                } else {
                    i0Var2.j0(-202183237);
                    i0Var2.s(false);
                    qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                }
            } else if (aVar instanceof k2) {
                f3 = ((k2) aVar).b;
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i0Var2.j0(-202190442);
                    qVarA = n2.g(nVar, ((Configuration) i0Var2.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp * f3);
                    i0Var2.s(false);
                } else if (aVar instanceof i2) {
                    f2 = ((i2) aVar).b;
                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i0Var2.j0(-202185040);
                        i0Var2.s(false);
                        qVarA = androidx.compose.foundation.layout.c.a(1.0f / f2, nVar, false);
                    } else {
                        i0Var2.j0(-202183237);
                        i0Var2.s(false);
                        qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                    }
                } else {
                    i0Var2.j0(-202183237);
                    i0Var2.s(false);
                    qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                }
            } else if (aVar instanceof i2) {
                f2 = ((i2) aVar).b;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i0Var2.j0(-202185040);
                    i0Var2.s(false);
                    qVarA = androidx.compose.foundation.layout.c.a(1.0f / f2, nVar, false);
                } else {
                    i0Var2.j0(-202183237);
                    i0Var2.s(false);
                    qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
                }
            } else {
                i0Var2.j0(-202183237);
                i0Var2.s(false);
                qVarA = androidx.compose.foundation.layout.c.a(0.85763294f, nVar, false);
            }
            q qVarThen = qVarE.then(qVarA);
            g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
            Function2 function4 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            w wVar = w.f3660a;
            int i4 = i3;
            boolean z5 = z4;
            q qVarA2 = androidx.compose.ui.draw.n.a(wVar.b(nVar), androidx.compose.foundation.shape.g.b(16.0f));
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarA2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            String str = cVar.f68747l;
            in.swiggy.android.dls.imageloading.a aVar2 = cVar.f68748m;
            String str2 = cVar.f68742g;
            q qVarH = n2.f3607c;
            qVarH.getClass();
            sVar.getClass();
            if (sVar.f69956a) {
                qVarH = i0.h(qVarH, new in.swiggy.android.swiggylynx.webchromeclient.a(sVar, 23));
            }
            i0Var2.j0(1866375751);
            b0 b0Var = (b0) i0Var2.k(c0.f44682a);
            i0Var2.s(false);
            in.swiggy.android.dls.compose.imagecard.g.b(str, aVar2, qVarH, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var2, 0), str2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 4096, 16352);
            i0Var = i0Var2;
            androidx.camera.core.c.c(cVar.n, cVar.o, wVar.a(nVar, androidx.compose.ui.b.f6884g), i0Var, 384);
            i0Var.s(true);
            if (cVar.p) {
                i0Var.j0(-520324752);
                Integer num = cVar.q;
                int iIntValue = num != null ? num.intValue() : i.one_banner_component_logo;
                q qVarJ = e.j(wVar.a(nVar, gVar), "oneBanner");
                float f5 = f68679c;
                float f6 = b;
                float f7 = z5 ? f6 : f5;
                float f8 = z5 ? f6 : f5;
                z3 = false;
                b(iIntValue, 0, i0Var, androidx.compose.foundation.layout.k.o(qVarJ, f7, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), z5);
            } else {
                z3 = false;
                i0Var.j0(-529358152);
            }
            i0Var.s(z3);
            if (cVar.s) {
                i0Var.j0(-519674620);
                z2 = z;
                function1 = function0;
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.a((i4 >> 3) & 126, i0Var, n1.g(n2.o(e.j(wVar.a(nVar, androidx.compose.ui.b.f6880c), "list_item_fav_icon"), f68680d), f68681e, f68682f), function1, z2);
            } else {
                z2 = z;
                function1 = function0;
                i0Var.j0(-529358152);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            function1 = function0;
            z2 = z;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(cVar, z2, function1, i2, 5);
        }
    }

    public static final void b(final int i2, final int i3, m mVar, final q qVar, final boolean z) {
        q qVar2;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1555322104);
        int i4 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.layout.n nVar = o.b;
            if (z) {
                qVar2 = qVar;
                i0Var.j0(-505323558);
                i0Var.s(false);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, h.one_banner_start_margin), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(n2.z(n2.g(qVar2, kotlin.jvm.internal.m.j(i0Var, h.one_lite_banner_logo_20)), null, 3), f68678a, androidx.compose.foundation.shape.g.b(16.0f)));
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
                androidx.compose.runtime.j.q(i0Var, f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
                p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i4 & 14), null, n2.g(n.b, kotlin.jvm.internal.m.j(i0Var, h.one_banner_logo_height)), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(true);
            } else {
                i0Var.j0(-493438685);
                p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i4 & 14), null, n2.g(qVar, kotlin.jvm.internal.m.j(i0Var, h.one_black_banner_logo_height)), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(i2, z, qVar, i3, i5) { // from class: in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.b

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f68675a;
                    public final /* synthetic */ int b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ boolean f68676c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ q f68677d;

                    {
                        this.f68675a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = this.f68675a;
                        q qVar3 = this.f68677d;
                        boolean z2 = this.f68676c;
                        int i7 = this.b;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                c.b(i7, androidx.compose.runtime.j.t(1), mVar2, qVar3, z2);
                                break;
                            default:
                                c.b(i7, androidx.compose.runtime.j.t(1), mVar2, qVar3, z2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        qVar2 = qVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            final q qVar3 = qVar2;
            function2 = new Function2(i2, z, qVar3, i3, i6) { // from class: in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f68675a;
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f68676c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f68677d;

                {
                    this.f68675a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f68675a;
                    q qVar4 = this.f68677d;
                    boolean z2 = this.f68676c;
                    int i8 = this.b;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            c.b(i8, androidx.compose.runtime.j.t(1), mVar2, qVar4, z2);
                            break;
                        default:
                            c.b(i8, androidx.compose.runtime.j.t(1), mVar2, qVar4, z2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public static final void c(in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c cVar, Function0 function0, Function0 function1, q qVar, m mVar, int i2) {
        int i3;
        Function0 function2;
        Object obj;
        androidx.compose.runtime.i0 i0Var;
        n nVar;
        int i4;
        v1 v1Var;
        ?? r0;
        String str;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4;
        cVar.getClass();
        String str2 = cVar.f68743h;
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        i0Var5.l0(-194040347);
        if ((i2 & 6) == 0) {
            i3 = (i0Var5.g(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function0;
            i3 |= i0Var5.i(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var5.i(function1) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if (i0Var5.Z(i5 & 1, (i5 & 1171) != 1170)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(cVar.t, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            Object objU = i0Var5.U();
            Object obj2 = l.f6605a;
            if (objU == obj2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var5);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var5).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "adaptive-restaurant-chiclet-press", null, i0Var5, 3120, 20);
            n nVar2 = n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            boolean zG = i0Var5.g(y2VarB);
            Object objU2 = i0Var5.U();
            if (zG || objU2 == obj2) {
                objU2 = new defpackage.r(y2VarB, 15);
                i0Var5.t0(objU2);
            }
            q qVarI = p.i(i0.h(qVarE, (Function1) objU2), lVar, null, false, null, null, function2, 28);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
            int iHashCode = Long.hashCode(i0Var5.T);
            k kVarM = i0Var5.m();
            q qVarD = j.d(i0Var5, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function3);
            } else {
                i0Var5.w0();
            }
            Function2 function4 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, a0VarA, function4);
            Function2 function5 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function6);
            Function1 function7 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function7);
            Function2 function8 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function8);
            a(cVar, ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue(), function1, i0Var5, i5 & 910);
            i0Var5.j0(1043118094);
            v1 v1Var2 = e0.f44707a;
            n1.a(i0Var5, com.swiggy.gandalf.widgets.v2.h.k(i0Var5, false, (d0) i0Var5.k(v1Var2), nVar2, 8.0f));
            x.g(cVar.f68742g, TextStyleV2.BODY2_NEUTRAL_BOLD, cVar.v, n2.e(nVar2, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var5, 1600560, 0, 8096);
            androidx.compose.runtime.i0 i0Var6 = i0Var5;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var6, 48);
            int iHashCode2 = Long.hashCode(i0Var6.T);
            k kVarM2 = i0Var6.m();
            q qVarD2 = j.d(i0Var6, qVarO);
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function3);
            } else {
                i0Var6.w0();
            }
            androidx.compose.runtime.j.r(i0Var6, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var6, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var6, function6, i0Var6, function7);
            androidx.compose.runtime.j.r(i0Var6, qVarD2, function8);
            if (StringsKt.T(str2)) {
                nVar = nVar2;
                i4 = -683794569;
                v1Var = v1Var2;
                r0 = 0;
                str = null;
                i0Var6.j0(-683794569);
                i0Var2 = i0Var6;
            } else {
                i0Var6.j0(-678322139);
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.p pVar = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.p(str2, cVar.f68744i, null, 12);
                r0 = 0;
                in.swiggy.android.nux.fragments.b.i(pVar, null, i0Var6, 0);
                i4 = -683794569;
                String str3 = cVar.f68743h;
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                TextColor textColor = cVar.w;
                i0Var6.j0(1043118094);
                d0 d0Var = (d0) i0Var6.k(v1Var2);
                i0Var6.s(false);
                d0Var.getClass();
                nVar = nVar2;
                str = null;
                v1Var = v1Var2;
                x.g(str3, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var6, 48, 0, 8176);
                x.g(" • ", textStyleV2, cVar.w, null, 0, null, 0, false, null, false, null, null, null, i0Var6, 54, 0, 8184);
                i0Var2 = i0Var6;
            }
            i0Var2.s(r0);
            String str4 = cVar.f68745j;
            TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            androidx.compose.runtime.i0 i0Var7 = i0Var2;
            x.g(str4, textStyleV3, cVar.x, new r1(1.0f, r0), 1, null, 2, false, null, false, null, null, null, i0Var7, 1597488, 0, 8096);
            androidx.compose.runtime.i0 i0Var8 = i0Var7;
            if (cVar.y) {
                i0Var8.j0(-677132607);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i.dls_one_blck_express_12dp, i0Var8, r0);
                androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(com.facebook.appevents.ml.g.T(cVar.z, i0Var8), 5);
                i0Var8.j0(1043118094);
                d0 d0Var2 = (d0) i0Var8.k(v1Var);
                i0Var8.s(r0);
                d0Var2.getClass();
                p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f68683g), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var8, 56, 56);
                i0Var3 = i0Var8;
            } else {
                i0Var8.j0(i4);
                i0Var3 = i0Var8;
            }
            i0Var3.s(r0);
            i0Var3.s(true);
            String str5 = cVar.f68746k;
            String str6 = (str5 == null || StringsKt.T(str5)) ? str : str5;
            if (str6 == null) {
                i0Var3.j0(1427968948);
                i0Var4 = i0Var3;
            } else {
                i0Var3.j0(1427968949);
                androidx.compose.runtime.i0 i0Var9 = i0Var3;
                x.g(str6, textStyleV3, cVar.A, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var9, 1600560, 0, 8096);
                i0Var4 = i0Var9;
            }
            i0Var4.s(r0);
            i0Var4.s(true);
            obj = nVar;
            i0Var = i0Var4;
        } else {
            i0Var5.c0();
            obj = qVar;
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 29, cVar, function0, function1, obj);
        }
    }
}
