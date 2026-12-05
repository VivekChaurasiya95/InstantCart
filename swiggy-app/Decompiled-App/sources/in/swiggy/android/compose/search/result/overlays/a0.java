package in.swiggy.android.compose.search.result.overlays;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36988a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f36989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TriggerPresentation f36990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f36992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t0 f36993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e0 f36994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f36995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function0 f36996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f36997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f36998l;

    public /* synthetic */ a0(androidx.compose.ui.q qVar, q qVar2, TriggerPresentation triggerPresentation, androidx.compose.animation.core.b bVar, s0 s0Var, t0 t0Var, e0 e0Var, Function0 function0, Function0 function1, h1 h1Var, h1 h1Var2, int i2) {
        this.f36988a = i2;
        this.b = qVar;
        this.f36989c = qVar2;
        this.f36990d = triggerPresentation;
        this.f36991e = bVar;
        this.f36992f = s0Var;
        this.f36993g = t0Var;
        this.f36994h = e0Var;
        this.f36995i = function0;
        this.f36996j = function1;
        this.f36997k = h1Var;
        this.f36998l = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36988a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-212081570, new a0(this.b, this.f36989c, this.f36990d, this.f36991e, this.f36992f, this.f36993g, this.f36994h, this.f36995i, this.f36996j, this.f36997k, this.f36998l, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.b(n2.g(n2.e(this.b, 1.0f), 68.0f)), "contextual_trigger_view");
                    final q qVar = this.f36989c;
                    final TriggerPresentation triggerPresentation = this.f36990d;
                    final androidx.compose.animation.core.b bVar = this.f36991e;
                    final s0 s0Var = this.f36992f;
                    final t0 t0Var = this.f36993g;
                    final e0 e0Var = this.f36994h;
                    final Function0 function0 = this.f36995i;
                    final Function0 function1 = this.f36996j;
                    final h1 h1Var = this.f36997k;
                    final h1 h1Var2 = this.f36998l;
                    z2.a(qVarJ, null, false, androidx.compose.runtime.internal.g.d(486655048, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.result.overlays.b0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            float fD;
                            float fD2;
                            float f2;
                            float f3;
                            float fD3;
                            final s0 s0Var2;
                            boolean z;
                            float f4;
                            boolean z2;
                            androidx.compose.ui.n nVar;
                            w0 w0Var;
                            androidx.compose.foundation.layout.w wVar;
                            androidx.compose.runtime.i0 i0Var3;
                            boolean z3;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj3;
                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                            yVar.getClass();
                            if ((iIntValue3 & 6) == 0) {
                                iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                            if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
                                final q qVar2 = qVar;
                                String str = qVar2.f37110a;
                                boolean z4 = qVar2.f37121m;
                                boolean zG = i0Var4.g(str);
                                Object objU = i0Var4.U();
                                w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                if (zG || objU == w0Var2) {
                                    objU = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(60.0f));
                                    i0Var4.t0(objU);
                                }
                                h1 h1Var3 = (h1) objU;
                                float f5 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(1.0f, new androidx.compose.ui.unit.g(yVar.d() - 32.0f))).f8729a;
                                float f6 = ((androidx.compose.ui.unit.g) kotlin.ranges.r.a(new androidx.compose.ui.unit.g(58.3f + ((androidx.compose.ui.unit.g) h1Var3.getValue()).f8729a + 12.0f), new androidx.compose.ui.unit.g(f5))).f8729a;
                                float fFloatValue = ((Number) bVar.d()).floatValue();
                                int i2 = c0.f37019a[triggerPresentation.ordinal()];
                                if (i2 != 1) {
                                    s0 s0Var3 = s0Var;
                                    if (i2 == 2) {
                                        s0Var2 = new s0(in.swiggy.android.widget.list.expandable.cta.di.a.H(s0Var3 != null ? s0Var3.f37132a : f6, f6, fFloatValue), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widget.list.expandable.cta.di.a.H(s0Var3 != null ? s0Var3.f37133c : 30.0f, 30.0f, fFloatValue), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (1.0f - fFloatValue) * (s0Var3 != null ? s0Var3.f37137g : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), d0.d(fFloatValue, 0.95f, 1.0f), fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 15034);
                                    } else {
                                        if (i2 != 3) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        if (s0Var3 == null) {
                                            s0Var3 = new s0(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 32766);
                                        }
                                        boolean z5 = s0Var3.o;
                                        float fH = in.swiggy.android.widget.list.expandable.cta.di.a.H(s0Var3.f37132a, 1.0f, fFloatValue);
                                        float fD4 = (1.0f - (z5 ? d0.d(fFloatValue, 0.99f, 1.0f) : fFloatValue)) * s0Var3.b;
                                        float fH2 = in.swiggy.android.widget.list.expandable.cta.di.a.H(s0Var3.f37133c, 30.0f, fFloatValue);
                                        float fH3 = in.swiggy.android.widget.list.expandable.cta.di.a.H(s0Var3.f37134d, 29.0f, fFloatValue);
                                        float f7 = 1.0f - fFloatValue;
                                        float f8 = s0Var3.f37136f * f7;
                                        float fD5 = (1.0f - (z5 ? d0.d(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.6f) : fFloatValue)) * s0Var3.f37137g;
                                        float f9 = s0Var3.f37138h;
                                        s0Var2 = new s0(fH, fD4, fH2, fH3, s0Var3.f37135e, f8, fD5, a1.a(z5 ? 0.1f : 1.0f, f9, fFloatValue, f9), s0Var3.f37139i, s0Var3.f37140j * f7, s0Var3.f37141k, s0Var3.f37142l, s0Var3.f37143m * f7, f7, s0Var3.o);
                                    }
                                } else {
                                    float fH4 = in.swiggy.android.widget.list.expandable.cta.di.a.H(1.0f, f5, fFloatValue);
                                    float fD6 = d0.d(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.01f);
                                    float fH5 = in.swiggy.android.widget.list.expandable.cta.di.a.H(30.0f, 28.0f, fFloatValue);
                                    float fD7 = d0.d(fFloatValue, 0.6f, 1.0f);
                                    float f10 = 0.8f;
                                    if (fFloatValue <= 0.8f) {
                                        f2 = 0.1f;
                                    } else {
                                        if (fFloatValue <= 0.95f) {
                                            fD2 = (d0.d(fFloatValue, 0.8f, 0.95f) * 0.7f) + 0.1f;
                                        } else {
                                            if (fFloatValue <= 0.97f) {
                                                fD = d0.d(fFloatValue, 0.95f, 0.97f) * 0.40000004f;
                                            } else {
                                                fD = d0.d(fFloatValue, 0.97f, 1.0f) * (-0.20000005f);
                                                f10 = 1.2f;
                                            }
                                            fD2 = f10 + fD;
                                        }
                                        f2 = fD2;
                                    }
                                    if (fFloatValue <= 0.3f) {
                                        fD3 = d0.d(fFloatValue, 0.01f, 0.3f) * 0.1f;
                                        f3 = 1.0f;
                                    } else {
                                        f3 = 1.0f;
                                        fD3 = (d0.d(fFloatValue, 0.3f, 1.0f) * 0.9f) + 0.1f;
                                    }
                                    s0Var2 = new s0(fH4, fD6, fH5, fD7, f2, fD3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widget.list.expandable.cta.di.a.H(20.0f, 14.0f, fFloatValue), d0.d(fFloatValue, 0.85f, f3), fFloatValue == f3, 10120);
                                }
                                t0 t0Var2 = t0Var;
                                boolean zI = i0Var4.i(t0Var2) | i0Var4.g(s0Var2);
                                Object objU2 = i0Var4.U();
                                if (zI || objU2 == w0Var2) {
                                    objU2 = new in.swiggy.android.commonapp.search.compose.result.r(18, t0Var2, s0Var2);
                                    i0Var4.t0(objU2);
                                }
                                androidx.compose.runtime.j.k((Function0) objU2, i0Var4);
                                float fD8 = yVar.d() - 16.0f;
                                float f11 = s0Var2.f37132a;
                                float f12 = fD8 - f11;
                                e0 e0Var2 = e0Var;
                                boolean z6 = e0Var2.b && e0Var2.f37029e && e0Var2.f37030f && ((Boolean) function0.invoke()).booleanValue();
                                Object objU3 = i0Var4.U();
                                if (objU3 == w0Var2) {
                                    objU3 = androidx.camera.camera2.internal.l.e(i0Var4);
                                }
                                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
                                androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                                Function0 function2 = function1;
                                boolean zG2 = i0Var4.g(function2);
                                h1 h1Var4 = h1Var;
                                boolean zG3 = zG2 | i0Var4.g(h1Var4);
                                Object objU4 = i0Var4.U();
                                if (zG3 || objU4 == w0Var2) {
                                    objU4 = new s(function2, h1Var4, 1);
                                    i0Var4.t0(objU4);
                                }
                                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar2, lVar, null, z6, null, kVar, (Function0) objU4, 8);
                                boolean z7 = z6;
                                boolean zI2 = i0Var4.i(qVar2);
                                Object objU5 = i0Var4.U();
                                if (zI2 || objU5 == w0Var2) {
                                    z = true;
                                    final char c2 = 1 == true ? 1 : 0;
                                    objU5 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.t
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj6) {
                                            int i3 = c2;
                                            q qVar3 = qVar2;
                                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj6;
                                            switch (i3) {
                                                case 0:
                                                    b0Var.getClass();
                                                    androidx.compose.ui.semantics.y.h(b0Var, qVar3.f37118j);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    androidx.compose.ui.semantics.y.h(b0Var, qVar3.o);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(objU5);
                                } else {
                                    z = true;
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, z, (Function1) objU5);
                                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                                if (z4) {
                                    i0Var4.j0(-1867932359);
                                    androidx.compose.ui.q qVarG = n2.g(n1.h(-16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar2.a(nVar2, androidx.compose.ui.b.f6886i)), 54.0f);
                                    boolean zG4 = i0Var4.g(s0Var2);
                                    Object objU6 = i0Var4.U();
                                    if (zG4 || objU6 == w0Var2) {
                                        final int i3 = 1;
                                        objU6 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i4 = i3;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i4) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f13 = s0Var4.f37140j;
                                                        w0Var3.o(f13);
                                                        w0Var3.t(f13);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f14 = s0Var4.f37136f;
                                                        w0Var3.o(f14);
                                                        w0Var3.t(f14);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f15 = s0Var4.f37136f;
                                                        w0Var3.o(f15);
                                                        w0Var3.t(f15);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f16 = s0Var4.f37138h;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f17 = s0Var4.f37138h;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU6);
                                    }
                                    androidx.compose.ui.q qVarThen = androidx.compose.ui.graphics.i0.h(qVarG, (Function1) objU6).then(qVarB);
                                    z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                                    int iHashCode = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarThen);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function3 = androidx.compose.ui.node.f.b;
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function3);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                                    d0.b(qVar2, z7, n2.g(nVar2, 54.0f), i0Var4, 384);
                                    String str2 = qVar2.f37110a;
                                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                                    TextColor textColor = qVar2.f37114f;
                                    androidx.compose.ui.q qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60.0f, 1, n1.h(-12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar2.a(nVar2, androidx.compose.ui.b.f6883f)));
                                    Object objU7 = i0Var4.U();
                                    if (objU7 == w0Var2) {
                                        objU7 = new le(26);
                                        i0Var4.t0(objU7);
                                    }
                                    androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarU, (Function1) objU7);
                                    w0Var = w0Var2;
                                    f4 = 28.0f;
                                    nVar = nVar2;
                                    com.facebook.internal.x.g(str2, textStyleV2, textColor, qVarA, 0, null, 0, true, null, false, null, null, null, i0Var4, 12582960, 0, 8048);
                                    i0Var3 = i0Var4;
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                    z2 = z4;
                                    wVar = wVar2;
                                } else {
                                    f4 = 28.0f;
                                    i0Var4.j0(-1866713563);
                                    in.swiggy.android.dls.cardcontainer.a aVar = qVar2.f37115g;
                                    z2 = z4;
                                    androidx.compose.ui.q qVarG2 = n2.g(n2.s(n1.g(nVar2, f12, 14.0f), f11), 54.0f);
                                    boolean zG5 = i0Var4.g(s0Var2);
                                    Object objU8 = i0Var4.U();
                                    if (zG5 || objU8 == w0Var2) {
                                        final int i4 = 2;
                                        objU8 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i5 = i4;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i5) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f13 = s0Var4.f37140j;
                                                        w0Var3.o(f13);
                                                        w0Var3.t(f13);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f14 = s0Var4.f37136f;
                                                        w0Var3.o(f14);
                                                        w0Var3.t(f14);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f15 = s0Var4.f37136f;
                                                        w0Var3.o(f15);
                                                        w0Var3.t(f15);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f16 = s0Var4.f37138h;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f17 = s0Var4.f37138h;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU8);
                                    }
                                    com.facebook.appevents.c.a(aVar, androidx.compose.ui.graphics.i0.h(qVarG2, (Function1) objU8).then(qVarB), a.f36987a, i0Var4, 384);
                                    androidx.compose.ui.q qVarG3 = n2.g(n2.e(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 1, nVar2), 1.0f), 54.0f);
                                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                                    int iHashCode2 = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarG3);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function4 = androidx.compose.ui.node.f.b;
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function4);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var4, z0VarD2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                                    float fH6 = in.swiggy.android.widget.list.expandable.cta.di.a.H(20.0f, 12.0f, s0Var2.f37141k) + f12;
                                    float f13 = s0Var2.f37133c;
                                    androidx.compose.ui.q qVarG4 = n1.g(nVar2, fH6, (54.0f - f13) / 2.0f);
                                    float f14 = s0Var2.f37134d;
                                    androidx.compose.ui.q qVarP = n2.p(qVarG4, f14, f13);
                                    boolean zG6 = i0Var4.g(s0Var2);
                                    Object objU9 = i0Var4.U();
                                    if (zG6 || objU9 == w0Var2) {
                                        final int i5 = 3;
                                        objU9 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i6 = i5;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i6) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f15 = s0Var4.f37140j;
                                                        w0Var3.o(f15);
                                                        w0Var3.t(f15);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f16 = s0Var4.f37136f;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f17 = s0Var4.f37136f;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f18 = s0Var4.f37138h;
                                                        w0Var3.o(f18);
                                                        w0Var3.t(f18);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f19 = s0Var4.f37138h;
                                                        w0Var3.o(f19);
                                                        w0Var3.t(f19);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU9);
                                    }
                                    d0.b(qVar2, z7, androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU9), i0Var4, 0);
                                    float f15 = fH6 + f14 + s0Var2.f37142l;
                                    String str3 = qVar2.b;
                                    TextStyleV2 textStyleV3 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
                                    TextColor textColor2 = qVar2.f37112d;
                                    androidx.compose.ui.q qVarG5 = n1.g(nVar2, f15, 9.0f);
                                    boolean zG7 = i0Var4.g(s0Var2);
                                    Object objU10 = i0Var4.U();
                                    if (zG7 || objU10 == w0Var2) {
                                        final int i6 = 4;
                                        objU10 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i7 = i6;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i7) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f16 = s0Var4.f37140j;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f17 = s0Var4.f37136f;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f18 = s0Var4.f37136f;
                                                        w0Var3.o(f18);
                                                        w0Var3.t(f18);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f19 = s0Var4.f37138h;
                                                        w0Var3.o(f19);
                                                        w0Var3.t(f19);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f110 = s0Var4.f37138h;
                                                        w0Var3.o(f110);
                                                        w0Var3.t(f110);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU10);
                                    }
                                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarG5, (Function1) objU10);
                                    Object objU11 = i0Var4.U();
                                    if (objU11 == w0Var2) {
                                        objU11 = new le(27);
                                        i0Var4.t0(objU11);
                                    }
                                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarH, (Function1) objU11);
                                    nVar = nVar2;
                                    w0Var = w0Var2;
                                    com.facebook.internal.x.g(str3, textStyleV3, textColor2, qVarA2, 0, null, 0, true, null, false, null, null, null, i0Var4, 12582960, 0, 8048);
                                    String str4 = qVar2.f37111c;
                                    TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                                    TextColor textColor3 = qVar2.f37113e;
                                    wVar = wVar2;
                                    androidx.compose.ui.q qVarG6 = n1.g(wVar.a(nVar, androidx.compose.ui.b.f6884g), f15, -12.0f);
                                    boolean zG8 = i0Var4.g(s0Var2);
                                    Object objU12 = i0Var4.U();
                                    if (zG8 || objU12 == w0Var) {
                                        final int i7 = 5;
                                        objU12 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i8 = i7;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i8) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f16 = s0Var4.f37140j;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f17 = s0Var4.f37136f;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f18 = s0Var4.f37136f;
                                                        w0Var3.o(f18);
                                                        w0Var3.t(f18);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f19 = s0Var4.f37138h;
                                                        w0Var3.o(f19);
                                                        w0Var3.t(f19);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f110 = s0Var4.f37138h;
                                                        w0Var3.o(f110);
                                                        w0Var3.t(f110);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU12);
                                    }
                                    androidx.compose.ui.q qVarH2 = androidx.compose.ui.graphics.i0.h(qVarG6, (Function1) objU12);
                                    Object objU13 = i0Var4.U();
                                    if (objU13 == w0Var) {
                                        objU13 = new le(24);
                                        i0Var4.t0(objU13);
                                    }
                                    com.facebook.internal.x.g(str4, textStyleV4, textColor3, androidx.compose.ui.semantics.r.a(qVarH2, (Function1) objU13), 0, null, 0, true, null, false, null, null, null, i0Var4, 12582960, 0, 8048);
                                    String str5 = qVar2.f37110a;
                                    TextColor textColor4 = qVar2.f37114f;
                                    androidx.compose.ui.q qVarU2 = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60.0f, 1, n1.h(f12 + 12.0f + f14 + 15.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar.a(nVar, androidx.compose.ui.b.f6881d)));
                                    boolean zG9 = i0Var4.g(h1Var3) | i0Var4.g(dVar);
                                    Object objU14 = i0Var4.U();
                                    if (zG9 || objU14 == w0Var) {
                                        objU14 = new in.swiggy.address.v5.ui.map.i(dVar, h1Var3, 1);
                                        i0Var4.t0(objU14);
                                    }
                                    androidx.compose.ui.q qVarH3 = androidx.compose.ui.layout.f0.h(qVarU2, (Function1) objU14);
                                    boolean zG10 = i0Var4.g(s0Var2);
                                    Object objU15 = i0Var4.U();
                                    if (zG10 || objU15 == w0Var) {
                                        final int i8 = 0;
                                        objU15 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.r
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i9 = i8;
                                                s0 s0Var4 = s0Var2;
                                                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj6;
                                                w0Var3.getClass();
                                                switch (i9) {
                                                    case 0:
                                                        w0Var3.b(s0Var4.f37139i);
                                                        float f16 = s0Var4.f37140j;
                                                        w0Var3.o(f16);
                                                        w0Var3.t(f16);
                                                        break;
                                                    case 1:
                                                        w0Var3.b(s0Var4.b);
                                                        float f17 = s0Var4.f37136f;
                                                        w0Var3.o(f17);
                                                        w0Var3.t(f17);
                                                        break;
                                                    case 2:
                                                        w0Var3.b(s0Var4.b);
                                                        break;
                                                    case 3:
                                                        w0Var3.b(s0Var4.f37135e);
                                                        float f18 = s0Var4.f37136f;
                                                        w0Var3.o(f18);
                                                        w0Var3.t(f18);
                                                        break;
                                                    case 4:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f19 = s0Var4.f37138h;
                                                        w0Var3.o(f19);
                                                        w0Var3.t(f19);
                                                        break;
                                                    default:
                                                        w0Var3.b(s0Var4.f37137g);
                                                        float f110 = s0Var4.f37138h;
                                                        w0Var3.o(f110);
                                                        w0Var3.t(f110);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var4.t0(objU15);
                                    }
                                    androidx.compose.ui.q qVarH4 = androidx.compose.ui.graphics.i0.h(qVarH3, (Function1) objU15);
                                    Object objU16 = i0Var4.U();
                                    if (objU16 == w0Var) {
                                        objU16 = new le(25);
                                        i0Var4.t0(objU16);
                                    }
                                    com.facebook.internal.x.g(str5, textStyleV4, textColor4, androidx.compose.ui.semantics.r.a(qVarH4, (Function1) objU16), 0, null, 0, true, null, false, null, null, null, i0Var4, 12582960, 0, 8048);
                                    i0Var3 = i0Var4;
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                }
                                if (qVar2.n) {
                                    z3 = false;
                                    i0Var3.j0(-1875643206);
                                } else {
                                    i0Var3.j0(-1863371732);
                                    float f16 = z2 ? 24.0f : f4;
                                    in.swiggy.android.dls.cardcontainer.a aVar2 = qVar2.f37116h;
                                    androidx.compose.ui.q qVarO = n2.o(n1.h(-4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar.a(nVar, androidx.compose.ui.b.f6880c)), f16);
                                    boolean zI3 = i0Var3.i(qVar2) | i0Var3.g(s0Var2);
                                    Object objU17 = i0Var3.U();
                                    if (zI3 || objU17 == w0Var) {
                                        objU17 = new in.swiggy.android.compose.search.result.l0(3, qVar2, s0Var2);
                                        i0Var3.t0(objU17);
                                    }
                                    androidx.compose.ui.q qVarH5 = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU17);
                                    Object objU18 = i0Var3.U();
                                    if (objU18 == w0Var) {
                                        objU18 = androidx.camera.camera2.internal.l.e(i0Var3);
                                    }
                                    androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU18;
                                    androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(0);
                                    boolean zG11 = i0Var3.g(function2);
                                    h1 h1Var5 = h1Var2;
                                    boolean zG12 = zG11 | i0Var3.g(h1Var5);
                                    Object objU19 = i0Var3.U();
                                    if (zG12 || objU19 == w0Var) {
                                        objU19 = new s(function2, h1Var5, 0);
                                        i0Var3.t0(objU19);
                                    }
                                    androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarH5, lVar2, null, z7, null, kVar2, (Function0) objU19, 8);
                                    boolean zI4 = i0Var3.i(qVar2);
                                    Object objU20 = i0Var3.U();
                                    if (zI4 || objU20 == w0Var) {
                                        z3 = false;
                                        final Object[] objArr = 0 == true ? 1 : 0;
                                        objU20 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.t
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj6) {
                                                int i9 = objArr;
                                                q qVar3 = qVar2;
                                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj6;
                                                switch (i9) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        androidx.compose.ui.semantics.y.h(b0Var, qVar3.f37118j);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        androidx.compose.ui.semantics.y.h(b0Var, qVar3.o);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU20);
                                    } else {
                                        z3 = false;
                                    }
                                    com.facebook.appevents.c.a(aVar2, androidx.compose.ui.semantics.r.b(qVarI2, z3, (Function1) objU20), androidx.compose.runtime.internal.g.d(1867662546, new in.swiggy.android.commonsui.ui.view.quickfilter.d(qVar2, 11), i0Var3), i0Var3, 384);
                                }
                                i0Var3.s(z3);
                            } else {
                                i0Var4.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var2, 3072, 6);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
