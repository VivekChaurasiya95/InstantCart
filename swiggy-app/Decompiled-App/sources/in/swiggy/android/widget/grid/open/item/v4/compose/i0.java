package in.swiggy.android.widget.grid.open.item.v4.compose;

import androidx.camera.camera2.internal.u1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4Classifier;
import in.swiggy.dls.im.componentkit.addbutton.compose.ImAddItemButtonSize;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f72597a = androidx.compose.foundation.shape.g.b(8.0f);
    public static final androidx.compose.foundation.shape.f b = androidx.compose.foundation.shape.g.b(4.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f72598c = 4.0f;

    public static final void a(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        final in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar2;
        Function2 function2;
        Function2 function3;
        int i3;
        androidx.compose.ui.n nVar;
        Function1 function1;
        androidx.compose.ui.q qVarK;
        androidx.compose.ui.n nVar2;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.ui.n nVar3;
        h1 h1Var;
        androidx.compose.ui.q qVar;
        w0 w0Var;
        androidx.compose.ui.q qVarI;
        long jE;
        boolean z2;
        Object objJ;
        i2 = i2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-990725442);
        int i4 = (i0Var2.g(wVar) ? 4 : 2) | i2 | (i0Var2.i(function0) ? 32 : 16);
        final int i5 = 0;
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z3 = wVar.f72705e;
            String str = wVar.f72702a;
            String str2 = wVar.f72704d;
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            String str3 = null;
            if (z3) {
                i0Var2.j0(313854223);
                String str4 = wVar.f72706f;
                if (str4 == null) {
                    i0Var2.s(false);
                    y1 y1VarW = i0Var2.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2(wVar, function0, i2, i5) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.c0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f72449a;
                            public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.w b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ Function0 f72450c;

                            {
                                this.f72449a = i5;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i6 = this.f72449a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i6) {
                                    case 0:
                                        i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        return;
                    }
                    return;
                }
                boolean zG = i0Var2.g(str4);
                Object objU = i0Var2.U();
                w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                if (zG || objU == w0Var2) {
                    objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var2.t0(objU);
                }
                h1 h1Var2 = (h1) objU;
                androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 24.0f), ((Boolean) h1Var2.getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (!((Boolean) h1Var2.getValue()).booleanValue() || str2 == null || StringsKt.T(str2)) {
                    nVar3 = nVar4;
                    h1Var = h1Var2;
                    qVar = qVarJ;
                    w0Var = w0Var2;
                    qVarI = nVar3;
                } else {
                    nVar3 = nVar4;
                    w0Var = w0Var2;
                    h1Var = h1Var2;
                    qVar = qVarJ;
                    qVarI = androidx.compose.foundation.p.i(nVar3, null, null, false, null, new androidx.compose.ui.semantics.k(0), function0, 12);
                }
                androidx.compose.ui.q qVarThen = qVar.then(qVarI);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                Function2 function5 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function5);
                Function2 function6 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
                Function1 function8 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function8);
                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                boolean zG2 = i0Var2.g(h1Var);
                Object objU2 = i0Var2.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(24, h1Var);
                    i0Var2.t0(objU2);
                }
                Function1 function10 = (Function1) objU2;
                boolean zG3 = i0Var2.g(h1Var);
                Object objU3 = i0Var2.U();
                if (zG3 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(25, h1Var);
                    i0Var2.t0(objU3);
                }
                w0 w0Var3 = w0Var;
                androidx.compose.ui.n nVar5 = nVar3;
                coil.compose.l.b(str4, null, k0Var, null, null, null, function10, (Function1) objU3, null, androidx.compose.ui.layout.o.f7684g, null, i0Var2, 432, 6, 14968);
                Integer num = wVar.f72707g;
                androidx.compose.ui.graphics.a0 a0Var = num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null;
                if (a0Var == null) {
                    i0Var2.j0(-1761915544);
                    jE = androidx.compose.ui.text.android.k.e(wVar.f72709i, i0Var2);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1761917373);
                    i0Var2.s(false);
                    jE = a0Var.f7017a;
                }
                boolean zG4 = i0Var2.g(str) | i0Var2.f(jE);
                Object objU4 = i0Var2.U();
                if (zG4 || objU4 == w0Var3) {
                    androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                    dVar.c(str);
                    StringBuilder sb = dVar.f8393a;
                    sb.append((char) 160);
                    d1.a(dVar, "bxgyChevron", "￼");
                    z2 = false;
                    dVar.a(new s0(jE, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), 0, sb.length());
                    objJ = dVar.j();
                    i0Var2.t0(objJ);
                } else {
                    objJ = objU4;
                    z2 = false;
                }
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) objJ;
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z2);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, k0Var);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, function5);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
                androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
                final int i6 = 1;
                y.a(hVar, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, kotlin.collections.o0.b(new Pair("bxgyChevron", new b1(new androidx.compose.ui.text.e0(4, com.google.android.gms.dynamite.f.o0(5), com.google.android.gms.dynamite.f.o0(8)), androidx.compose.runtime.internal.g.d(-1329173782, new in.swiggy.android.compose.screen.host.composable.c(jE, 1), i0Var2)))), androidx.compose.foundation.layout.k.m(6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar5, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), i0Var2, 1794480);
                i0Var2.s(true);
                i0Var2.s(true);
                i0Var2.s(false);
                y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new Function2(wVar, function0, i2, i6) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.c0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72449a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.w b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72450c;

                        {
                            this.f72449a = i6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = this.f72449a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i7) {
                                case 0:
                                    i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                case 1:
                                    i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var2.j0(285175844);
            i0Var2.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function11 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function11);
            } else {
                i0Var2.w0();
            }
            Function2 function12 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function13);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function14 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf2, function14);
            Function1 function15 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function15);
            Function2 function16 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function16);
            String str5 = wVar.b;
            if (str5 == null || StringsKt.T(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                i0Var2.j0(1138469122);
                i3 = 0;
                i0Var2.s(false);
                function2 = function12;
                function3 = function16;
            } else {
                i0Var2.j0(1138469123);
                String str6 = str5;
                function2 = function12;
                function3 = function16;
                y.b(str6, wVar.f72710j, wVar.f72711k, null, 1, 2, null, null, i0Var2, 221184, 200);
                i0Var2 = i0Var2;
                i3 = 0;
                i0Var2.s(false);
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            if (str2 == null || StringsKt.T(str2)) {
                nVar = nVar4;
                function1 = function15;
                qVarK = nVar;
            } else {
                function1 = function15;
                nVar = nVar4;
                qVarK = androidx.compose.foundation.p.k(nVar, false, null, new androidx.compose.ui.semantics.k(i3), null, function0, 11);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarK);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function11);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function13);
            androidx.activity.a.u(iHashCode4, i0Var2, function14, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function3);
            String str7 = wVar.f72703c;
            if (str7 != null && !StringsKt.T(str7)) {
                str3 = str7;
            }
            if (str3 == null) {
                i0Var2.j0(-896493922);
                i0Var2.s(false);
                nVar2 = nVar;
                wVar2 = wVar;
                i0Var = i0Var2;
            } else {
                i0Var2.j0(-896493921);
                nVar2 = nVar;
                wVar2 = wVar;
                i0Var = i0Var2;
                coil.compose.l.a(str3, null, n2.o(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 10.0f), null, null, null, null, i0Var, 432, 1016);
                i0Var.s(false);
            }
            androidx.compose.runtime.i0 i0Var3 = i0Var;
            y.b(wVar2.f72702a, wVar2.f72708h, wVar2.f72709i, null, 2, 2, null, null, i0Var3, 221184, 200);
            i0Var2 = i0Var3;
            if (str2 == 0 || StringsKt.T(str2)) {
                z = false;
                i0Var2.j0(-929260022);
            } else {
                x0.t(i0Var2, -895927613, nVar2, 4.0f, i0Var2);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_chevron_right_8dp, i0Var2, 0), null, n2.p(nVar2, 5.0f, 8.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                i0Var2 = i0Var2;
                z = false;
            }
            i0Var2.s(z);
            i0Var2.s(true);
            i0Var2.s(true);
        } else {
            wVar2 = wVar;
            function0 = function0;
            i0Var2.c0();
        }
        y1 y1VarW3 = i0Var2.w();
        if (y1VarW3 != null) {
            final int i7 = 2;
            y1VarW3.f6839d = new Function2(wVar2, function0, i2, i7) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.c0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72449a;
                public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.w b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f72450c;

                {
                    this.f72449a = i7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.f72449a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            i0.a(this.b, this.f72450c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:154:0x0402  */
    /* JADX WARN: Code duplicated, block: B:156:0x0406  */
    /* JADX WARN: Code duplicated, block: B:158:0x0411  */
    /* JADX WARN: Code duplicated, block: B:162:0x0433  */
    /* JADX WARN: Code duplicated, block: B:164:0x043e  */
    /* JADX WARN: Code duplicated, block: B:166:0x046e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0472  */
    /* JADX WARN: Code duplicated, block: B:171:0x0498  */
    /* JADX WARN: Code duplicated, block: B:173:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:175:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c5  */
    public static final void b(in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar, Function1 function1, y2 y2Var, Function1 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar2;
        boolean z;
        String strO;
        androidx.compose.ui.q qVarB;
        in.swiggy.android.widget.compose.kit.x xVar;
        kotlin.reflect.f fVar;
        Function0 function0;
        Function2 function3;
        androidx.compose.runtime.i0 i0Var;
        w0 w0Var;
        androidx.compose.runtime.i0 i0Var2;
        Function0 function4;
        Function1 function5;
        Function2 function6;
        String str;
        boolean z2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar;
        boolean z3;
        boolean z4;
        Object objU;
        jVar.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1321534188);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.g(y2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var3.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var3.g(qVar) ? 16384 : 8192;
        }
        int i4 = i3;
        if (i0Var3.Z(i4 & 1, (i4 & 9363) != 9362)) {
            int i5 = i4 & 14;
            in.swiggy.android.widget.compose.kit.x xVarD = in.swiggy.android.restaurantlistingpage.repeatitems.e.D(jVar, function2, i0Var3, ((i4 >> 6) & 112) | i5);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar = jVar.f72646j;
            String str2 = jVar.s;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar = jVar.f72643g;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar2 = jVar.f72642f;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = jVar.f72641e;
            boolean zB = y.B(nVar, yVar, jVar.t);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = yVar.f72727k;
            String strI = yVar.f72718a;
            boolean zG = i0Var3.g(str2);
            Object objU2 = i0Var3.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            r0 r0VarC = y.C(str2, jVar.f72644h.f72677f, ((Boolean) h1Var.getValue()).booleanValue(), i0Var3);
            kotlinx.collections.immutable.b bVar = jVar.f72640d;
            if (bVar != null && bVar.isEmpty()) {
                z = false;
                break;
            }
            Iterator<E> it = bVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (q0.c((in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) it.next())) {
                    z = true;
                    break;
                }
            }
            u1 u1VarD = q0.d(z, i0Var3);
            String str3 = zVar.f72730a;
            String str4 = zVar.f72730a;
            boolean z5 = mVar2.f72666a;
            boolean z6 = mVar2.f72666a;
            boolean zG2 = i0Var3.g(rVar != null ? Integer.valueOf(rVar.f72685a) : null) | i0Var3.g(str3) | i0Var3.h(z5) | i0Var3.g(strI);
            Object objU3 = i0Var3.U();
            if (zG2 || objU3 == w0Var2) {
                if (z6) {
                    if (strI == null) {
                        strI = rVar != null ? androidx.camera.camera2.internal.l.i(rVar.f72685a, "₹") : null;
                        if (strI == null) {
                            strI = "";
                        }
                    }
                    strO = defpackage.w.m(str4, ", ", strI);
                } else {
                    strO = androidx.camera.camera2.internal.l.o(str4, ", sold out");
                }
                objU3 = strO;
                i0Var3.t0(objU3);
            }
            String str5 = (String) objU3;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (zB) {
                i0Var3.j0(-2138468002);
                boolean zI = i0Var3.i(xVarD);
                Object objU4 = i0Var3.U();
                if (zI || objU4 == w0Var2) {
                    objU4 = new c(xVarD, 1);
                    i0Var3.t0(objU4);
                }
                qVarB = j1.b(nVar2, (Function1) objU4);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1315902924);
                i0Var3.s(false);
                qVarB = nVar2;
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVarB);
            boolean zG3 = i0Var3.g(str5) | (i5 == 4);
            Object objU5 = i0Var3.U();
            if (zG3 || objU5 == w0Var2) {
                objU5 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(9, str5, jVar);
                i0Var3.t0(objU5);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarThen, false, (Function1) objU5);
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            int i6 = i4 & 112;
            boolean zG4 = i0Var3.g(u1VarD) | (i6 == 32);
            Object objU6 = i0Var3.U();
            if (zG4 || objU6 == w0Var2) {
                objU6 = new j(u1VarD, function1, 1);
                i0Var3.t0(objU6);
            }
            androidx.compose.ui.q qVarThen2 = com.google.android.gms.ads.y.j(in.swiggy.android.swiggylynx.utils.f.f(qVarB2, kVar, (Function0) objU6, 7), z6 ? 1.0f : 0.55f).then((androidx.compose.ui.q) u1VarD.f1238c);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function7);
            } else {
                i0Var3.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function12);
            if (zB) {
                i0Var3.j0(-1633519171);
                boolean zI2 = i0Var3.i(xVarD);
                Object objU7 = i0Var3.U();
                if (zI2 || objU7 == w0Var2) {
                    xVar = xVarD;
                    objU7 = new OpenItemV4PriceFirstCardKt$OpenItemV4PriceFirstCard$5$1$1(1, xVar, in.swiggy.android.widget.compose.kit.x.class, "onPrimaryPositioned", "onPrimaryPositioned(Landroidx/compose/ui/geometry/Rect;)V", 0);
                    i0Var3.t0(objU7);
                } else {
                    xVar = xVarD;
                }
                fVar = (kotlin.reflect.f) objU7;
                i0Var3.s(false);
            } else {
                xVar = xVarD;
                i0Var3.j0(-1633479461);
                i0Var3.s(false);
                fVar = null;
            }
            Function1 function13 = (Function1) fVar;
            boolean zG5 = i0Var3.g(h1Var);
            Object objU8 = i0Var3.U();
            if (zG5 || objU8 == w0Var2) {
                objU8 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(26, h1Var);
                i0Var3.t0(objU8);
            }
            in.swiggy.android.widget.compose.kit.x xVar2 = xVar;
            d(jVar, function1, function13, (Function1) objU8, u1VarD.b, ((Boolean) h1Var.getValue()).booleanValue(), i0Var3, i4 & 126);
            jVar2 = jVar;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function7);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function8);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function9);
            androidx.activity.a.u(iHashCode2, i0Var3, function10, i0Var3, function11);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function12);
            String str6 = mVar2.b;
            if (str6 == null || StringsKt.T(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                i0Var3.j0(-1279424513);
                i0Var3.s(false);
                function0 = function7;
                i0Var = i0Var3;
                function3 = function12;
            } else {
                i0Var3.j0(-1279424512);
                String str7 = str6;
                function0 = function7;
                function3 = function12;
                y.b(str7, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, 2, null, null, i0Var3, 221616, 200);
                i0Var = i0Var3;
                i0Var.s(false);
            }
            f(jVar2, i0Var, i5);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar2 = jVar2.f72643g;
            boolean zI3 = i0Var.i(xVar2);
            Object objU9 = i0Var.U();
            if (zI3) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU9 == w0Var) {
                }
                w0 w0Var3 = w0Var;
                i0Var2 = i0Var;
                y.n(yVar2, 2.0f, false, (Function1) ((kotlin.reflect.f) objU9), jVar2.t, jVar2.v, r0VarC.b, true, i0Var2, 12582960, 4);
                if (jVar2.o.isEmpty()) {
                    function4 = function0;
                    function5 = r13;
                    function6 = function10;
                    i0Var3 = i0Var2;
                    i0Var3.j0(-1277898165);
                    str = jVar2.q;
                    if (str != null || StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        i0Var3.j0(-1277898166);
                        z2 = false;
                    } else {
                        z2 = false;
                        i0Var3.j0(-1277898165);
                        y.j(str, i0Var3, 0);
                    }
                    i0Var3.s(z2);
                    i0Var3.s(z2);
                } else {
                    i0Var2.j0(512961546);
                    int i7 = (i4 >> 3) & 112;
                    function4 = function0;
                    i0Var3 = i0Var2;
                    function5 = function11;
                    function6 = function10;
                    y.l(jVar2.o, y2Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, i7, 4);
                    i0Var3.s(false);
                }
                y.q(48, i0Var3, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), str4);
                a0Var = jVar2.f72648l;
                if (a0Var == null) {
                    i0Var3.j0(-1277660458);
                } else {
                    i0Var3.j0(-1277660457);
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarO2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function4);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, function8);
                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function9);
                    androidx.activity.a.u(iHashCode3, i0Var3, function6, i0Var3, function5);
                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function3);
                    y.s(a0Var, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 0, 6);
                    i0Var3.s(true);
                }
                i0Var3.s(false);
                g(jVar2.n, r0VarC.f72786a, i0Var3, 0);
                wVar = jVar2.p;
                if (wVar == null) {
                    i0Var3.j0(-1277375785);
                    i0Var3.s(false);
                } else {
                    i0Var3.j0(-1277375784);
                    boolean zG6 = i0Var3.g(wVar);
                    if (i6 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zG6 | z3;
                    objU = i0Var3.U();
                    if (z4 || objU == w0Var3) {
                        objU = new in.swiggy.android.widget.cart.crouton.compose.p(14, (Object) wVar, (Object) function1);
                        i0Var3.t0(objU);
                    }
                    a(wVar, (Function0) objU, i0Var3, 0);
                    i0Var3.s(false);
                }
                i0Var3.s(true);
                i0Var3.s(true);
            }
            objU9 = new OpenItemV4PriceFirstCardKt$OpenItemV4PriceFirstCard$5$3$3$1(1, xVar2, in.swiggy.android.widget.compose.kit.x.class, "onSecondaryPositioned", "onSecondaryPositioned(Landroidx/compose/ui/geometry/Rect;)V", 0);
            i0Var.t0(objU9);
            w0 w0Var4 = w0Var;
            i0Var2 = i0Var;
            y.n(yVar2, 2.0f, false, (Function1) ((kotlin.reflect.f) objU9), jVar2.t, jVar2.v, r0VarC.b, true, i0Var2, 12582960, 4);
            if (jVar2.o.isEmpty()) {
                i0Var2.j0(512961546);
                int i8 = (i4 >> 3) & 112;
                function4 = function0;
                i0Var3 = i0Var2;
                function5 = function11;
                function6 = function10;
                y.l(jVar2.o, y2Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, i8, 4);
                i0Var3.s(false);
            } else {
                function4 = function0;
                function5 = r13;
                function6 = function10;
                i0Var3 = i0Var2;
                i0Var3.j0(-1277898165);
                str = jVar2.q;
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                if (str == null) {
                    i0Var3.j0(-1277898166);
                    z2 = false;
                } else {
                    z2 = false;
                    i0Var3.j0(-1277898165);
                    y.j(str, i0Var3, 0);
                }
                i0Var3.s(z2);
                i0Var3.s(z2);
            }
            y.q(48, i0Var3, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), str4);
            a0Var = jVar2.f72648l;
            if (a0Var == null) {
                i0Var3.j0(-1277660458);
            } else {
                i0Var3.j0(-1277660457);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode4 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarO3);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function4);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD2, function8);
                androidx.compose.runtime.j.r(i0Var3, kVarM4, function9);
                androidx.activity.a.u(iHashCode4, i0Var3, function6, i0Var3, function5);
                androidx.compose.runtime.j.r(i0Var3, qVarD4, function3);
                y.s(a0Var, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 0, 6);
                i0Var3.s(true);
            }
            i0Var3.s(false);
            g(jVar2.n, r0VarC.f72786a, i0Var3, 0);
            wVar = jVar2.p;
            if (wVar == null) {
                i0Var3.j0(-1277375785);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1277375784);
                boolean zG7 = i0Var3.g(wVar);
                if (i6 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zG7 | z3;
                objU = i0Var3.U();
                if (z4) {
                    objU = new in.swiggy.android.widget.cart.crouton.compose.p(14, (Object) wVar, (Object) function1);
                    i0Var3.t0(objU);
                } else {
                    objU = new in.swiggy.android.widget.cart.crouton.compose.p(14, (Object) wVar, (Object) function1);
                    i0Var3.t0(objU);
                }
                a(wVar, (Function0) objU, i0Var3, 0);
                i0Var3.s(false);
            }
            i0Var3.s(true);
            i0Var3.s(true);
        } else {
            jVar2 = jVar;
            i0Var3.c0();
        }
        y1 y1VarW = i0Var3.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(jVar2, function1, y2Var, function2, qVar, i2, 13);
        }
    }

    public static final void c(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar, final boolean z, final boolean z2, final boolean z3, final boolean z4, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(431796504);
        int i3 = i2 | (i0Var.g(tVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z4) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarA = y.A(k0Var, tVar.f72694e, z4 ? f72597a : androidx.compose.ui.graphics.i0.b, i0Var, 0);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            if (tVar.f72692c) {
                i0Var.j0(13223421);
                q0.a(tVar, z, z2, z3, z4, k0Var, i0Var, (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (i3 & 57344));
            } else {
                i0Var.j0(-5491868);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, z2, z3, z4, i2) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.e0
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f72460c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f72461d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f72462e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    i0.c(this.f72459a, this.b, this.f72460c, this.f72461d, this.f72462e, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar, Function1 function1, final Function1 function2, final Function1 function3, final boolean z, final boolean z2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function4;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1134416684);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function4 = function1;
            i3 |= i0Var2.i(function4) ? 32 : 16;
        } else {
            function4 = function1;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            final kotlinx.collections.immutable.b bVar = jVar.f72640d;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) CollectionsKt.p0(bVar);
            boolean z3 = (tVar == null || !tVar.f72692c || q0.c(tVar)) ? false : true;
            boolean zG = i0Var2.g(bVar);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.view.filtergroup.s(bVar, 15);
                i0Var2.t0(objU);
            }
            final androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(0, (Function0) objU, i0Var2, 0, 3);
            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.c.a(0.8515712f, n2.e(androidx.compose.ui.n.b, 1.0f), false);
            Integer num = jVar.u;
            float f2 = y.f72822c;
            qVarA.getClass();
            if (num != null) {
                qVarA = androidx.compose.ui.draw.h.b(qVarA, new in.swiggy.android.widget.faq.compose.a(num, 6));
            }
            androidx.compose.ui.q qVar = qVarA;
            final Function1 function5 = function4;
            final boolean z4 = z3;
            i0Var = i0Var2;
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(1812952894, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f0
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v11 */
                /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r15v17 */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.runtime.i0 i0Var3;
                    kotlinx.collections.immutable.b bVar2;
                    boolean z5;
                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar2;
                    Function2 function6;
                    boolean z6;
                    boolean z7;
                    int i4;
                    int i5;
                    Object obj4;
                    ?? r15;
                    boolean z8;
                    androidx.compose.runtime.i0 i0Var4;
                    float f3;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.foundation.shape.f fVar = i0.f72597a;
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6884g;
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var5.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float f4 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - 28.0f))).f8729a;
                        final in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar3 = jVar;
                        float f5 = jVar3.r;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2 = jVar3.f72645i;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar3 = jVar3.f72642f;
                        boolean z9 = jVar3.f72647k;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = jVar3.f72641e;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar = jVar3.f72644h;
                        boolean z10 = f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && androidx.compose.ui.unit.g.b(yVar.d(), jVar3.r) >= 0;
                        androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                        final boolean z11 = z4;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarThen = k0Var.then(z11 ? nVar : androidx.compose.ui.draw.n.a(nVar, fVar));
                        boolean z12 = z10;
                        i0Var5.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var5.s(false);
                        androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarThen, 1.0f, wVar.l1(), fVar);
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                        androidx.compose.foundation.layout.k0 k0Var2 = k0Var;
                        int iHashCode = Long.hashCode(i0Var5.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var5.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarF);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function0);
                        } else {
                            i0Var5.w0();
                        }
                        Function2 function7 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var5, z0VarD, function7);
                        Function2 function8 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var5, kVarM, function8);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function9 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var5, numValueOf, function9);
                        Function1 function10 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var5, function10);
                        Function2 function11 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var5, qVarD, function11);
                        final kotlinx.collections.immutable.b bVar3 = bVar;
                        int size = bVar3.size();
                        androidx.compose.foundation.pager.f0 f0Var = cVarB;
                        final boolean z13 = z;
                        final boolean z14 = z2;
                        androidx.compose.foundation.pager.f0 f0Var2 = f0Var;
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (size > 1) {
                            i0Var5.j0(16336178);
                            final int iQ = f0Var2.q();
                            boolean zG2 = i0Var5.g(bVar3);
                            Object objU2 = i0Var5.U();
                            if (zG2 || objU2 == w0Var) {
                                objU2 = new in.swiggy.android.widget.faq.compose.a(bVar3, 10);
                                i0Var5.t0(objU2);
                            }
                            z5 = z9;
                            bVar2 = bVar3;
                            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1771902116, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.d0
                                @Override // kotlin.jvm.functions.d
                                public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                    int iIntValue2 = ((Integer) obj6).intValue();
                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj7;
                                    ((Integer) obj8).intValue();
                                    ((androidx.compose.foundation.pager.a0) obj5).getClass();
                                    i0.c((in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) bVar3.get(iIntValue2), z13 && iIntValue2 == iQ, z14, jVar3.f72644h.f72677f, z11, mVar4, 0);
                                    return Unit.f87273a;
                                }
                            }, i0Var5);
                            jVar2 = jVar3;
                            androidx.compose.foundation.pager.g.a(f0Var2, k0Var2, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, (Function1) objU2, null, null, null, fVarD, i0Var5, 24624, 15340);
                            i0Var3 = i0Var5;
                            i0Var3.s(false);
                            function6 = function7;
                            function0 = function0;
                            function8 = function8;
                            k0Var2 = k0Var2;
                            f0Var2 = f0Var2;
                        } else {
                            i0Var3 = i0Var5;
                            bVar2 = bVar3;
                            z5 = z9;
                            jVar2 = jVar3;
                            function6 = function7;
                            i0Var3.j0(17128662);
                            in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar2 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.t) CollectionsKt.firstOrNull(bVar2);
                            if (tVar2 == null) {
                                i0Var3.j0(17128661);
                                i0Var3.s(false);
                                z6 = false;
                            } else {
                                i0Var3.j0(17128662);
                                z6 = false;
                                i0.c(tVar2, z13, z14, oVar.f72677f, z11, i0Var3, 0);
                                i0Var3 = i0Var3;
                                i0Var3.s(false);
                            }
                            i0Var3.s(z6);
                        }
                        i0Var3.s(true);
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        if (z5) {
                            i0Var3.j0(468086933);
                            androidx.compose.ui.q qVarA2 = wVar2.a(nVar, gVar);
                            float f6 = zVar.f72732d == null ? 5.0f : 20.0f;
                            z7 = false;
                            y.d(androidx.compose.foundation.layout.k.o(qVarA2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, 7), i0Var3, 0);
                        } else {
                            z7 = false;
                            i0Var3.j0(454113156);
                        }
                        i0Var3.s(z7);
                        if (bVar2.size() > 1) {
                            i0Var3.j0(468374613);
                            int size2 = bVar2.size();
                            int iD = f0Var2.f4370d.d();
                            androidx.compose.ui.q qVarA3 = wVar2.a(nVar, gVar);
                            OpenItemV4Classifier openItemV4Classifier = r22.f72732d;
                            int i6 = openItemV4Classifier == null ? -1 : h0.f72594a[openItemV4Classifier.ordinal()];
                            if (i6 == -1) {
                                f3 = 4.0f;
                            } else if (i6 == 1 || i6 == 2) {
                                f3 = 20.0f;
                            } else {
                                if (i6 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                f3 = 41.0f;
                            }
                            i5 = 0;
                            i0.e(size2, iD, 0, i0Var3, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(qVarA3, ((androidx.compose.ui.unit.g) kotlin.comparisons.b.e(new androidx.compose.ui.unit.g(f3), new androidx.compose.ui.unit.g(z5 ? 24.0f : 0.0f))).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 7));
                            i0Var3.s(false);
                            i4 = 454113156;
                        } else {
                            i4 = 454113156;
                            i5 = 0;
                            i0Var3.j0(454113156);
                            i0Var3.s(false);
                        }
                        y.g(r22.f72732d, wVar2.a(nVar, gVar), i0Var3, i5);
                        androidx.compose.runtime.i0 i0Var6 = i0Var3;
                        long j2 = oVar.f72675d;
                        int i7 = oVar.f72673a;
                        int i8 = i4;
                        y.z(j2, oVar.f72676e, jVar2.t, null, function3, i0Var6, 0);
                        androidx.compose.runtime.i0 i0Var7 = i0Var6;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar2 = jVar2.f72646j;
                        if (nVar2 == null) {
                            i0Var7.j0(469976444);
                        } else {
                            i0Var7.j0(469976445);
                            androidx.compose.ui.q qVarA4 = androidx.compose.ui.draw.n.a(k0Var2, fVar);
                            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                            int iHashCode2 = Long.hashCode(i0Var7.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarA4);
                            i0Var7.n0();
                            if (i0Var7.S) {
                                i0Var7.l(function0);
                            } else {
                                i0Var7.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var7, z0VarD2, function6);
                            androidx.compose.runtime.j.r(i0Var7, kVarM2, function8);
                            androidx.activity.a.u(iHashCode2, i0Var7, function9, i0Var7, function10);
                            androidx.compose.runtime.j.r(i0Var7, qVarD2, function11);
                            y.o(nVar2, new androidx.compose.ui.unit.g(f4), function2, i0Var7, 6);
                            i0Var7.s(true);
                        }
                        i0Var7.s(false);
                        boolean z15 = qVar2.f72684a;
                        Function1 function12 = function5;
                        if (z15) {
                            i0Var7.j0(470401827);
                            boolean zG3 = i0Var7.g(function12);
                            Object objU3 = i0Var7.U();
                            if (zG3) {
                                obj4 = w0Var;
                            } else {
                                obj4 = w0Var;
                                if (objU3 == obj4) {
                                }
                                r15 = 0;
                                y.i(qVar2, (Function0) objU3, n1.g(wVar2.a(nVar, androidx.compose.ui.b.f6880c), 2.0f, -3.0f), i0Var7, 0);
                            }
                            objU3 = new in.swiggy.android.widget.entity.masthead.compose.e(15, function12);
                            i0Var7.t0(objU3);
                            r15 = 0;
                            y.i(qVar2, (Function0) objU3, n1.g(wVar2.a(nVar, androidx.compose.ui.b.f6880c), 2.0f, -3.0f), i0Var7, 0);
                        } else {
                            obj4 = w0Var;
                            r15 = 0;
                            i0Var7.j0(i8);
                        }
                        i0Var7.s(r15);
                        if (mVar3.f72666a) {
                            i0Var7.j0(i8);
                        } else {
                            i0Var7.j0(-1508834952);
                            y.v(i0Var7, r15);
                        }
                        i0Var7.s(r15);
                        if (mVar3.f72666a && oVar.b) {
                            i0Var7.j0(470886605);
                            boolean zE = i0Var7.e(i7);
                            Object objU4 = i0Var7.U();
                            if (zE || objU4 == obj4) {
                                objU4 = new in.swiggy.dls.im.componentkit.addbutton.compose.g(i7);
                                i0Var7.t0(objU4);
                            }
                            in.swiggy.dls.im.componentkit.addbutton.compose.g gVar3 = (in.swiggy.dls.im.componentkit.addbutton.compose.g) objU4;
                            boolean zG4 = i0Var7.g(function12) | i0Var7.g(jVar2);
                            Object objU5 = i0Var7.U();
                            if (zG4 || objU5 == obj4) {
                                objU5 = new in.swiggy.android.widget.cart.crouton.compose.p(13, (Object) jVar2, function12);
                                i0Var7.t0(objU5);
                            }
                            Function0 function13 = (Function0) objU5;
                            boolean zG5 = i0Var7.g(function12);
                            Object objU6 = i0Var7.U();
                            if (zG5 || objU6 == obj4) {
                                objU6 = new in.swiggy.android.widget.entity.masthead.compose.e(16, function12);
                                i0Var7.t0(objU6);
                            }
                            Function0 function14 = (Function0) objU6;
                            boolean zG6 = i0Var7.g(function12);
                            Object objU7 = i0Var7.U();
                            if (zG6 || objU7 == obj4) {
                                objU7 = new in.swiggy.android.widget.entity.masthead.compose.e(17, function12);
                                i0Var7.t0(objU7);
                            }
                            in.swiggy.dls.im.componentkit.addbutton.compose.f.b(gVar3, function13, function14, (Function0) objU7, z12 ? ImAddItemButtonSize.LARGE : ImAddItemButtonSize.COMPACT, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1, wVar2.a(nVar, androidx.compose.ui.b.f6886i)), i0Var7, 0, 0);
                            i0Var4 = i0Var7;
                            z8 = false;
                        } else {
                            z8 = false;
                            i0Var7.j0(i8);
                            i0Var4 = i0Var7;
                        }
                        i0Var4.s(z8);
                    } else {
                        i0Var5.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 3072, 6);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.i(jVar, function1, function2, function3, z, z2, i2, 1);
        }
    }

    public static final void e(int i2, int i3, int i4, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i5;
        long jK;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1698072419);
        int i6 = i4 | (i0Var.e(i2) ? 4 : 2) | (i0Var.e(i3) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            int i7 = i2 <= 3 ? i2 : 3;
            boolean z = ((i6 & 112) == 32) | ((i6 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                if (i3 <= 0) {
                    i5 = 0;
                } else {
                    i5 = i3 >= i2 + (-1) ? i7 - 1 : 1;
                }
                objU = Integer.valueOf(i5);
                i0Var.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            i0Var.j0(96687674);
            int i8 = 0;
            while (i8 < i7) {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (i8 > 0) {
                    x0.t(i0Var, 1318591576, nVar, 2.0f, i0Var);
                } else {
                    i0Var.j0(-2092868783);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarO = n2.o(nVar, 6.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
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
                boolean z2 = i8 == iIntValue;
                androidx.compose.ui.q qVarO2 = n2.o(nVar, z2 ? 6.0f : 4.0f);
                if (z2) {
                    i0Var.j0(898109560);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar.s1();
                    i0Var.s(false);
                } else {
                    i0Var.j0(898210093);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar2.K();
                    i0Var.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarO2, jK, androidx.compose.foundation.shape.g.f4514a), i0Var, 0);
                i0Var.s(true);
                i8++;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.h(i2, i3, qVar, i4, 2);
        }
    }

    public static final void f(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        OpenItemV4ComplianceChip openItemV4ComplianceChip;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1366698998);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = jVar.f72641e;
            kotlinx.collections.immutable.b bVar = jVar.f72649m;
            boolean z = zVar.b;
            boolean z2 = zVar.f72731c;
            if (z) {
                openItemV4ComplianceChip = OpenItemV4ComplianceChip.Rx;
            } else {
                openItemV4ComplianceChip = z2 ? OpenItemV4ComplianceChip.Kyc : OpenItemV4ComplianceChip.None;
            }
            OpenItemV4ComplianceChip openItemV4ComplianceChip2 = OpenItemV4ComplianceChip.None;
            if (openItemV4ComplianceChip == openItemV4ComplianceChip2 && bVar.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    i0.f(jVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    i0.f(jVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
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
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                if (openItemV4ComplianceChip != openItemV4ComplianceChip2) {
                    i0Var.j0(788490878);
                    k.a.l(openItemV4ComplianceChip, i0Var, 0);
                    if (bVar.isEmpty()) {
                        i0Var.j0(767597808);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(788584746);
                        com.swiggy.gandalf.widgets.v2.h.v(nVar, y.f72825f, i0Var, false);
                    }
                } else {
                    i0Var.j0(767597808);
                }
                i0Var.s(false);
                if (bVar.isEmpty()) {
                    i0Var.j0(767597808);
                } else {
                    i0Var.j0(788742412);
                    y.x(bVar, new androidx.compose.foundation.layout.r1(1.0f, false), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            i0.f(jVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            i0.f(jVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void g(final List list, final float f2, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        y1 y1VarW;
        Function2 function2;
        long j2;
        long j3;
        char c2;
        androidx.compose.ui.q qVarL;
        boolean z;
        long j4;
        w0 w0Var;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1496732737);
        int i4 = 2;
        int i5 = 32;
        int i6 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.d(f2) ? 32 : 16);
        final int i7 = 1;
        if (i0Var.Z(i6 & 1, (i6 & 19) != 18)) {
            if (list.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(f2, i2, i7, list) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.a0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72443a;
                        public final /* synthetic */ List b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ float f72444c;

                        {
                            this.f72443a = i7;
                            this.b = list;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f72443a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    i0.g(this.b, this.f72444c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    i0.g(this.b, this.f72444c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                long jB = androidx.compose.ui.graphics.i0.b(in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, androidx.compose.ui.graphics.i0.o(y.r), -335544321));
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(f72598c);
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zE = i0Var.e(iS);
                Object objU = i0Var.U();
                w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                if (zE || objU == w0Var2) {
                    objU = new g0(iS);
                    i0Var.t0(objU);
                }
                z0 z0Var = (z0) objU;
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
                androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-1885947253);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.x xVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.x) it.next();
                    boolean z2 = xVar.f72717g;
                    String str = xVar.b;
                    Integer num = xVar.f72715e;
                    if (z2) {
                        i0Var.j0(-72625463);
                        androidx.compose.ui.q qVarI = n2.i(y.q, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i4, nVar2);
                        boolean z3 = (i6 & 112) == i5;
                        Object objU2 = i0Var.U();
                        if (z3 || objU2 == w0Var2) {
                            objU2 = new com.swiggy.android.dw.renderer.compose.view.u(f2, 10);
                            i0Var.t0(objU2);
                        }
                        qVarL = androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.h.b(qVarI, (Function1) objU2), y.o, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, y.p, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                        i0Var.s(false);
                        nVar2 = nVar2;
                        z = false;
                        c2 = 0;
                    } else {
                        i0Var.j0(-71483702);
                        androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (num == null || num.intValue() == -986891) ? 0.0f : -1.0f, 1, nVar2);
                        androidx.compose.ui.graphics.a0 a0Var = num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null;
                        if (a0Var == null) {
                            i0Var.j0(2075920293);
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            long jR0 = wVar.r0();
                            i0Var.s(false);
                            j2 = jR0;
                        } else {
                            i0Var.j0(2075917441);
                            i0Var.s(false);
                            j2 = a0Var.f7017a;
                        }
                        androidx.compose.foundation.shape.f fVar = b;
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarH, j2, fVar);
                        Integer num2 = xVar.f72716f;
                        androidx.compose.ui.graphics.a0 a0Var2 = num2 != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num2.intValue())) : null;
                        if (a0Var2 == null) {
                            i0Var.j0(2075936449);
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            long jX1 = wVar2.X1();
                            i0Var.s(false);
                            j3 = jX1;
                        } else {
                            i0Var.j0(2075933721);
                            i0Var.s(false);
                            j3 = a0Var2.f7017a;
                        }
                        c2 = 0;
                        qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(qVarD2, 1.0f, j3, fVar), (num == null || num.intValue() == -986891) ? 4.0f : 3.0f, 3.0f);
                        z = false;
                        i0Var.s(false);
                    }
                    if (xVar.f72717g) {
                        i0Var.j0(-69768255);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                        int iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function1);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                        w0Var = w0Var2;
                        nVar = nVar2;
                        j4 = jB;
                        y.b(str, xVar.f72713c, xVar.f72714d, null, 1, 2, new androidx.compose.ui.graphics.a0(jB), null, i0Var, 221184, 136);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        j4 = jB;
                        w0Var = w0Var2;
                        nVar = nVar2;
                        i0Var.j0(-69175132);
                        y.b(str, xVar.f72713c, xVar.f72714d, qVarL, 1, 2, null, null, i0Var, 221184, 192);
                        i0Var.s(z);
                    }
                    w0Var2 = w0Var;
                    nVar2 = nVar;
                    jB = j4;
                    i4 = 2;
                    i5 = 32;
                }
                i3 = 0;
                i0Var.s(false);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i3 = 0;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(f2, i2, i3, list) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.a0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72443a;
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f72444c;

                {
                    this.f72443a = i3;
                    this.b = list;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.f72443a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            i0.g(this.b, this.f72444c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            i0.g(this.b, this.f72444c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
