package in.swiggy.android.compose.screen.host;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.nudge.callout.compose.NudgeCallOutStyle;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImagePosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f34866a = new androidx.compose.animation.core.x(5);
    public static final androidx.compose.animation.core.x b = new androidx.compose.animation.core.x(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f34867c = androidx.compose.ui.graphics.i0.c(4279967268L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f34868d = 10.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f34869e = 8.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f34870f = 16.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f34871g = 8.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f34872h = 6.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f34873i = 22.0f;

    public static final void a(q9 q9Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.animation.core.b bVar;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.animation.core.b bVar2;
        boolean z;
        int i3 = q9Var.f35466d;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-60775122);
        int i4 = i2 | (i0Var.i(q9Var) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            int i5 = q9Var.f35465c;
            int iT = t(i3, i5);
            int iCeil = (int) Math.ceil(iT * 0.4f);
            int i6 = iT + iCeil;
            int i7 = i6 + AnalyticsEvent.EVENT_TYPE_LIMIT;
            float fV0 = dVar.v0(16.0f);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(fV0);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(1.0f);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var.t0(objU3);
            }
            androidx.compose.animation.core.b bVar5 = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU4;
            boolean zE = i0Var.e(iCeil) | i0Var.i(bVar3);
            Object objU5 = i0Var.U();
            if (zE || objU5 == w0Var) {
                objU5 = new MenuCartFooterKt$MenuBackwardTwoCircleExitMilestones$1$1(iCeil, bVar3, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var, q9Var, (Function2) objU5);
            boolean zE2 = i0Var.e(i6) | i0Var.i(bVar4);
            Object objU6 = i0Var.U();
            if (zE2 || objU6 == w0Var) {
                objU6 = new MenuCartFooterKt$MenuBackwardTwoCircleExitMilestones$2$1(i6, bVar4, null);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var, q9Var, (Function2) objU6);
            boolean zE3 = i0Var.e(i7) | i0Var.i(q9Var) | i0Var.i(bVar5);
            Object objU7 = i0Var.U();
            if (zE3 || objU7 == w0Var) {
                bVar = bVar5;
                h1Var = h1Var2;
                bVar2 = bVar4;
                MenuCartFooterKt$MenuBackwardTwoCircleExitMilestones$3$1 menuCartFooterKt$MenuBackwardTwoCircleExitMilestones$3$1 = new MenuCartFooterKt$MenuBackwardTwoCircleExitMilestones$3$1(i7, q9Var, bVar, h1Var, null);
                i0Var.t0(menuCartFooterKt$MenuBackwardTwoCircleExitMilestones$3$1);
                objU7 = menuCartFooterKt$MenuBackwardTwoCircleExitMilestones$3$1;
            } else {
                bVar2 = bVar4;
                bVar = bVar5;
                h1Var = h1Var2;
            }
            androidx.compose.runtime.j.g(i0Var, q9Var, (Function2) objU7);
            float f2 = ((Boolean) h1Var.getValue()).booleanValue() ? 56.0f : 40.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarS = androidx.compose.foundation.layout.n2.s(nVar, f2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarS);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            androidx.compose.animation.core.b bVar6 = bVar;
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
            MenuOfferProgressMilestone menuOfferProgressMilestone = q9Var.f35467e;
            MenuOfferProgressMilestone menuOfferProgressMilestone2 = MenuOfferProgressMilestone.OneCircle;
            p(menuOfferProgressMilestone == menuOfferProgressMilestone2 ? i5 / 100.0f : 1.0f, 1.0f, false, 0, false, menuOfferProgressMilestone == menuOfferProgressMilestone2 ? i6 + 500 : 0, null, 0, false, false, i0Var, 3504, 976);
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(nVar, ((Number) bVar6.d()).floatValue());
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var, 3510, 1008);
            i0Var = i0Var;
            i0Var.s(true);
            if (((Number) bVar2.d()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(26180737);
                boolean zI = i0Var.i(bVar3);
                Object objU8 = i0Var.U();
                if (zI || objU8 == w0Var) {
                    objU8 = new r8(bVar3, 5);
                    i0Var.t0(objU8);
                }
                androidx.compose.ui.q qVarJ2 = com.google.android.gms.ads.y.j(androidx.compose.foundation.layout.n1.f(nVar, (Function1) objU8), ((Number) bVar2.d()).floatValue());
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarJ2, wVar.Q1(), androidx.compose.foundation.shape.g.f4514a);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarD3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                z = true;
                p(i5 / 100.0f, i3 / 100.0f, false, 0, false, 0, null, 0, false, false, i0Var, 3456, 1008);
                i0Var = i0Var;
                i0Var.s(true);
            } else {
                z = true;
                i0Var.j0(-33668018);
            }
            i0Var.s(false);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s8(q9Var, i2, 3);
        }
    }

    public static final void b(k9 k9Var, Function0 function0, Function0 function1, Function0 function2, Function1 function3, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2 = qVar;
        k9Var.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1758096019);
        int i3 = i2 | (i0Var.g(k9Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? 2048 : 1024) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(qVar2) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 7168) == 2048);
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new MenuCartFooterKt$MenuCartFooter$4$1(k9Var, function2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, k9Var, (Function2) objU);
            if (k9Var.equals(i9.f35055a)) {
                i0Var.j0(1608141751);
                i0Var.s(false);
            } else if (k9Var instanceof f9) {
                i0Var.j0(1608143402);
                int i4 = i3 >> 9;
                r((f9) k9Var, function0, z, qVar2, i0Var, (i3 & 126) | (i4 & 896) | (i4 & 7168));
                i0Var.s(false);
                qVar2 = qVar;
            } else if (k9Var instanceof j9) {
                i0Var.j0(1608150893);
                int i5 = i3 >> 3;
                l((j9) k9Var, function0, function1, function3, z, qVar, i0Var, (i3 & 1022) | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
                qVar2 = qVar;
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                qVar2 = qVar;
                if (k9Var instanceof h9) {
                    i0Var.j0(1608162252);
                    i((h9) k9Var, function0, qVar2, i0Var, ((i3 >> 12) & 896) | (i3 & 126));
                    i0Var.s(false);
                } else {
                    if (!(k9Var instanceof g9)) {
                        throw defpackage.w.y(1608140976, i0Var, false);
                    }
                    i0Var.j0(1608167661);
                    c((g9) k9Var, function0, qVar2, i0Var, ((i3 >> 12) & 896) | (i3 & 126));
                    i0Var.s(false);
                }
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.v(k9Var, function0, function1, function2, function3, z, qVar2, i2);
        }
    }

    public static final void c(g9 g9Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1502325321);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(g9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-29394526, new x8(g9Var, function0, qVar), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(g9Var, function0, qVar, i2, 28);
        }
    }

    public static final void d(g9 g9Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1173805474);
        int i3 = (i0Var.g(g9Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(dVar.v0(64.0f));
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU2;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(view) | i0Var.i(bVar);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new MenuCartFooterKt$MenuCartRejectFooterContent$1$1(view, bVar, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU3);
            int i4 = g9Var.f34972c;
            String str = g9Var.f34971a;
            String str2 = g9Var.b;
            Integer numValueOf = Integer.valueOf(i4);
            boolean zI2 = ((i3 & 14) == 4) | i0Var.i(view) | i0Var.i(bVar2);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new MenuCartFooterKt$MenuCartRejectFooterContent$2$1(g9Var, view, bVar2, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, numValueOf, (Function2) objU4);
            ArrayList arrayListS = CollectionsKt.S(kotlin.collections.a0.j(str, str2));
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListS) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList, ". ", null, null, null, 62);
            boolean zI3 = i0Var.i(bVar2) | i0Var.i(bVar);
            Object objU5 = i0Var.U();
            if (zI3 || objU5 == w0Var) {
                objU5 = new w8(bVar2, bVar, 0);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarF = androidx.compose.foundation.layout.n1.f(qVar, (Function1) objU5);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.n2.e(qVarF, com.facebook.appevents.c.E(context) ? 0.6f : 1.0f)), 16.0f, 22.0f), androidx.compose.foundation.shape.g.b(16.0f)), f34867c, androidx.compose.ui.graphics.i0.b);
            boolean zG = i0Var.g(strB0);
            Object objU6 = i0Var.U();
            if (zG || objU6 == w0Var) {
                objU6 = new s3(strB0, 5);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.k(androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU6), false, null, null, null, function0, 15), f34868d, f34869e, f34870f, f34871g);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.menu_cart_reject_error_icon, i0Var, 0), null, androidx.compose.foundation.layout.n2.o(androidx.compose.ui.n.b, f34873i), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), f34872h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, g9Var.f34973d, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
            i0Var = i0Var;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            if (str3 == null) {
                i0Var.j0(-1632168498);
            } else {
                i0Var.j0(-1632168497);
                com.facebook.internal.x.g(str3, TextStyleV2.BODY3_NEUTRAL_BOLD, g9Var.f34974e, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x8(g9Var, function0, qVar, i2);
        }
    }

    public static final void e(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1868514276);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), 16.0f, 4.0f), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y8(str, i2, 0);
        }
    }

    public static final void f(m9 m9Var, androidx.compose.runtime.m mVar, int i2) {
        long jS;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1893649295);
        int i3 = (i0Var.i(m9Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            if (m9Var.f35248c) {
                i0Var.j0(1269171106);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jS = wVar.H();
                i0Var.s(false);
            } else {
                i0Var.j0(1269172969);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jS = wVar2.S();
                i0Var.s(false);
            }
            float f2 = 16.0f;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarE, jS, androidx.compose.ui.graphics.i0.b), 16.0f, 4.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            String strConcat = m9Var.b;
            if (strConcat == null || StringsKt.T(strConcat)) {
                strConcat = null;
            }
            if (strConcat == null) {
                i0Var.j0(-786778327);
                i0Var.s(false);
            } else {
                i0Var.j0(-786778326);
                Integer num = m9Var.f35251f;
                if (num != null && num.intValue() == 2) {
                    f2 = 13.0f;
                } else if (num == null || num.intValue() != 4) {
                    f2 = 12.5f;
                }
                if (!kotlin.text.x.x(strConcat, "http://", false) && !kotlin.text.x.x(strConcat, "https://", false)) {
                    strConcat = "https://media-assets.swiggy.com/swiggy/image/upload/".concat(strConcat);
                }
                coil.compose.l.c(strConcat, null, androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, 1, androidx.compose.foundation.layout.n2.g(nVar, f2)), null, null, null, androidx.compose.ui.layout.o.b, i0Var, 48, 15352);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 6.0f, i0Var, false);
            }
            String str = m9Var.f35247a;
            List list = m9Var.f35250e;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(1.0f, true);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new a8(13);
                i0Var.t0(objU);
            }
            h(str, list, textStyleV2, textStyleV3, textColor, androidx.compose.ui.semantics.r.a(r1Var, (Function1) objU), 0, 0, i0Var, 28032, 192);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(m9Var, i2, 6);
        }
    }

    public static final void g(n9 n9Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1542708895);
        int i3 = (i0Var.g(n9Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.nudge.callout.compose.c.a(n9Var.b, androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), NudgeCallOutStyle.Embedded, ThemeColorMode.Light, true, i0Var, 12586416, 112);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(n9Var, i2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Code duplicated, block: B:91:0x0173  */
    /* JADX WARN: Code duplicated, block: B:94:0x0187  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f4 A[ORIG_RETURN, RETURN] */
    public static final void h(String str, List list, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, androidx.compose.runtime.m mVar, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        androidx.compose.runtime.y1 y1VarW;
        b9 b9Var;
        int i12;
        ArrayList arrayList;
        Iterator it;
        List listS0;
        int i13;
        int i14;
        IntRange intRangeK;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1788360540);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.i(list) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(textStyleV2.ordinal()) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var.e(textStyleV3.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var.e(textColor.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i15 = i5 & 64;
        if (i15 == 0) {
            if ((1572864 & i4) == 0) {
                i7 = i2;
                i6 |= i0Var.e(i7) ? 1048576 : 524288;
            }
            i8 = i5 & 128;
            if (i8 != 0) {
                if ((12582912 & i4) == 0) {
                    i9 = i3;
                    if (i0Var.e(i9)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i6 |= i10;
                }
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i6 & 1, z)) {
                    if (i15 != 0) {
                        i12 = 1;
                    } else {
                        i12 = i7;
                    }
                    if (i8 != 0) {
                        i9 = 2;
                    }
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        IntRange intRange = (IntRange) it.next();
                        int iD = kotlin.ranges.r.d(intRange.f87487a, 0, str.length());
                        intRangeK = kotlin.ranges.r.k(iD, kotlin.ranges.r.d(intRange.b + 1, iD, str.length()));
                        if (intRangeK.isEmpty()) {
                            intRangeK = null;
                        }
                        if (intRangeK != null) {
                            arrayList.add(intRangeK);
                        }
                    }
                    listS0 = CollectionsKt.s0(new e4(1), arrayList);
                    if (listS0.isEmpty()) {
                        i0Var.j0(-2019811094);
                        int i16 = i6 >> 3;
                        int i17 = (i6 & 14) | (i16 & 112);
                        int i18 = i6 >> 6;
                        i13 = i12;
                        i14 = i9;
                        com.facebook.internal.x.g(str, textStyleV2, textColor, qVar, i13, null, i14, false, null, false, null, null, null, i0Var, (i18 & 57344) | i17 | (i18 & 896) | (i18 & 7168) | (i16 & 3670016), 0, 8096);
                        i0Var.s(false);
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            return;
                        } else {
                            b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i13, i14, i4, i5, 0);
                        }
                    } else {
                        int i19 = i12;
                        i0Var.j0(-2093787386);
                        i0Var.s(false);
                        int i20 = i6 >> 3;
                        int i21 = i9;
                        com.facebook.internal.x.d(qVar, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(2082960448, new c6(str, listS0, textStyleV3, textColor, 2), i0Var), i0Var), textStyleV2, textColor, i19, null, i21, false, null, null, false, i0Var, ((i6 >> 6) & 57344) | ((i6 >> 15) & 14) | (i6 & 896) | (i20 & 7168) | (i20 & 3670016), 1952);
                        i11 = i19;
                        i9 = i21;
                    }
                    y1VarW.f6839d = b9Var;
                }
                i0Var.c0();
                i11 = i7;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i11, i9, i4, i5, 1);
                    y1VarW.f6839d = b9Var;
                }
            }
            i6 |= 12582912;
            i9 = i3;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                if (i15 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i8 != 0) {
                    i9 = 2;
                }
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    IntRange intRange2 = (IntRange) it.next();
                    int iD2 = kotlin.ranges.r.d(intRange2.f87487a, 0, str.length());
                    intRangeK = kotlin.ranges.r.k(iD2, kotlin.ranges.r.d(intRange2.b + 1, iD2, str.length()));
                    if (intRangeK.isEmpty()) {
                        intRangeK = null;
                    }
                    if (intRangeK != null) {
                        arrayList.add(intRangeK);
                    }
                }
                listS0 = CollectionsKt.s0(new e4(1), arrayList);
                if (listS0.isEmpty()) {
                    i0Var.j0(-2019811094);
                    int i110 = i6 >> 3;
                    int i111 = (i6 & 14) | (i110 & 112);
                    int i112 = i6 >> 6;
                    i13 = i12;
                    i14 = i9;
                    com.facebook.internal.x.g(str, textStyleV2, textColor, qVar, i13, null, i14, false, null, false, null, null, null, i0Var, (i112 & 57344) | i111 | (i112 & 896) | (i112 & 7168) | (i110 & 3670016), 0, 8096);
                    i0Var.s(false);
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    } else {
                        b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i13, i14, i4, i5, 0);
                    }
                } else {
                    int i113 = i12;
                    i0Var.j0(-2093787386);
                    i0Var.s(false);
                    int i22 = i6 >> 3;
                    int i23 = i9;
                    com.facebook.internal.x.d(qVar, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(2082960448, new c6(str, listS0, textStyleV3, textColor, 2), i0Var), i0Var), textStyleV2, textColor, i113, null, i23, false, null, null, false, i0Var, ((i6 >> 6) & 57344) | ((i6 >> 15) & 14) | (i6 & 896) | (i22 & 7168) | (i22 & 3670016), 1952);
                    i11 = i113;
                    i9 = i23;
                }
                y1VarW.f6839d = b9Var;
            }
            i0Var.c0();
            i11 = i7;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i11, i9, i4, i5, 1);
                y1VarW.f6839d = b9Var;
            }
        }
        i6 |= 1572864;
        i7 = i2;
        i8 = i5 & 128;
        if (i8 != 0) {
            if ((12582912 & i4) == 0) {
                i9 = i3;
                if (i0Var.e(i9)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i6 |= i10;
            }
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                if (i15 != 0) {
                    i12 = 1;
                } else {
                    i12 = i7;
                }
                if (i8 != 0) {
                    i9 = 2;
                }
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    IntRange intRange3 = (IntRange) it.next();
                    int iD3 = kotlin.ranges.r.d(intRange3.f87487a, 0, str.length());
                    intRangeK = kotlin.ranges.r.k(iD3, kotlin.ranges.r.d(intRange3.b + 1, iD3, str.length()));
                    if (intRangeK.isEmpty()) {
                        intRangeK = null;
                    }
                    if (intRangeK != null) {
                        arrayList.add(intRangeK);
                    }
                }
                listS0 = CollectionsKt.s0(new e4(1), arrayList);
                if (listS0.isEmpty()) {
                    i0Var.j0(-2019811094);
                    int i114 = i6 >> 3;
                    int i115 = (i6 & 14) | (i114 & 112);
                    int i116 = i6 >> 6;
                    i13 = i12;
                    i14 = i9;
                    com.facebook.internal.x.g(str, textStyleV2, textColor, qVar, i13, null, i14, false, null, false, null, null, null, i0Var, (i116 & 57344) | i115 | (i116 & 896) | (i116 & 7168) | (i114 & 3670016), 0, 8096);
                    i0Var.s(false);
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    } else {
                        b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i13, i14, i4, i5, 0);
                    }
                } else {
                    int i117 = i12;
                    i0Var.j0(-2093787386);
                    i0Var.s(false);
                    int i24 = i6 >> 3;
                    int i25 = i9;
                    com.facebook.internal.x.d(qVar, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(2082960448, new c6(str, listS0, textStyleV3, textColor, 2), i0Var), i0Var), textStyleV2, textColor, i117, null, i25, false, null, null, false, i0Var, ((i6 >> 6) & 57344) | ((i6 >> 15) & 14) | (i6 & 896) | (i24 & 7168) | (i24 & 3670016), 1952);
                    i11 = i117;
                    i9 = i25;
                }
                y1VarW.f6839d = b9Var;
            }
            i0Var.c0();
            i11 = i7;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i11, i9, i4, i5, 1);
                y1VarW.f6839d = b9Var;
            }
        }
        i6 |= 12582912;
        i9 = i3;
        if ((4793491 & i6) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i6 & 1, z)) {
            if (i15 != 0) {
                i12 = 1;
            } else {
                i12 = i7;
            }
            if (i8 != 0) {
                i9 = 2;
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
                IntRange intRange4 = (IntRange) it.next();
                int iD4 = kotlin.ranges.r.d(intRange4.f87487a, 0, str.length());
                intRangeK = kotlin.ranges.r.k(iD4, kotlin.ranges.r.d(intRange4.b + 1, iD4, str.length()));
                if (intRangeK.isEmpty()) {
                    intRangeK = null;
                }
                if (intRangeK != null) {
                    arrayList.add(intRangeK);
                }
            }
            listS0 = CollectionsKt.s0(new e4(1), arrayList);
            if (listS0.isEmpty()) {
                i0Var.j0(-2019811094);
                int i118 = i6 >> 3;
                int i119 = (i6 & 14) | (i118 & 112);
                int i1110 = i6 >> 6;
                i13 = i12;
                i14 = i9;
                com.facebook.internal.x.g(str, textStyleV2, textColor, qVar, i13, null, i14, false, null, false, null, null, null, i0Var, (i1110 & 57344) | i119 | (i1110 & 896) | (i1110 & 7168) | (i118 & 3670016), 0, 8096);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    return;
                } else {
                    b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i13, i14, i4, i5, 0);
                }
            } else {
                int i1111 = i12;
                i0Var.j0(-2093787386);
                i0Var.s(false);
                int i26 = i6 >> 3;
                int i27 = i9;
                com.facebook.internal.x.d(qVar, coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(2082960448, new c6(str, listS0, textStyleV3, textColor, 2), i0Var), i0Var), textStyleV2, textColor, i1111, null, i27, false, null, null, false, i0Var, ((i6 >> 6) & 57344) | ((i6 >> 15) & 14) | (i6 & 896) | (i26 & 7168) | (i26 & 3670016), 1952);
                i11 = i1111;
                i9 = i27;
            }
            y1VarW.f6839d = b9Var;
        }
        i0Var.c0();
        i11 = i7;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            b9Var = new b9(str, list, textStyleV2, textStyleV3, textColor, qVar, i11, i9, i4, i5, 1);
            y1VarW.f6839d = b9Var;
        }
    }

    public static final void i(h9 h9Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function1;
        Object yVar;
        float f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(765259219);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(h9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= i0Var.i(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_group_cart_content_description);
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            boolean zG = ((i3 & 112) == 32) | i0Var.g(h9Var.f35011c);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                in.swiggy.android.dls.icon.compose.b bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_ic_forward_arrow_20dp);
                IconColor iconColor = IconColor.COLOR_BACKGROUND_PRIMARY;
                String str = h9Var.f35011c;
                in.swiggy.android.dls.compose.superbutton.s sVar = new in.swiggy.android.dls.compose.superbutton.s(new in.swiggy.android.dls.compose.superbutton.t(bVar, iconColor, str));
                ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                yVar = new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.j.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, sVar, buttonElevationConfig, str, str, (in.swiggy.android.dls.compose.superbutton.i) null, function1, 1536);
                i0Var.t0(yVar);
            } else {
                yVar = objU;
                f2 = 0.0f;
            }
            in.swiggy.android.dls.compose.superbutton.y yVar2 = (in.swiggy.android.dls.compose.superbutton.y) yVar;
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, com.facebook.appevents.c.E(context) ? 0.6f : 1.0f);
            qVarE.getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.o(androidx.compose.ui.j.a(qVarE, androidx.compose.ui.platform.t1.a(), new androidx.compose.foundation.contextmenu.b(18)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 8.0f, fVarD, false, 0L, 0L, 28), fVarD);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(84.0f, f2, 2, androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b)));
            boolean zG2 = i0Var.g(strA);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new s3(strA, 6);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU2), 16.0f, 12.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            com.facebook.internal.x.g(h9Var.f35010a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
            String str2 = h9Var.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 0, false, null, false, null, null, null, i0Var, 28080, 0, 8160);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.ui.q qVarS = androidx.compose.foundation.layout.n2.s(nVar, 220.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarS);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            in.swiggy.android.instamart_widgets.di.b.i(yVar2, androidx.compose.foundation.layout.n2.e(nVar, 1.0f), null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(h9Var, function0, qVar, i2, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    public static final void j(final String str, final InlineImage inlineImage, final List list, final TextStyleV2 textStyleV2, int i2, int i3, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        int i7;
        String str2;
        List list2;
        final int i8;
        final int i9;
        String url;
        float fIntBitsToFloat;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-826729650);
        int i10 = i4 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(inlineImage) ? 32 : 16) | (i0Var.i(list) ? 256 : 128) | (i0Var.e(textStyleV2.ordinal()) ? Barcode.FORMAT_PDF417 : 1024);
        int i11 = i5 & 16;
        if (i11 != 0) {
            i7 = i10 | 24576;
            i6 = i2;
        } else {
            i6 = i2;
            i7 = i10 | (i0Var.e(i6) ? 16384 : 8192);
        }
        int i12 = i5 & 32;
        int i13 = i12 != 0 ? i7 | 196608 : i7 | (i0Var.e(i3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i13 & 1, (74899 & i13) != 74898)) {
            int i14 = i11 != 0 ? 1 : i6;
            i8 = i12 != 0 ? 2 : i3;
            if (inlineImage == null || (url = inlineImage.getUrl()) == null) {
                url = null;
            } else {
                if (StringsKt.T(url)) {
                    url = null;
                }
                if (url == null) {
                    url = null;
                } else if (!kotlin.text.x.x(url, "http://", false) && !kotlin.text.x.x(url, "https://", false)) {
                    url = "https://media-assets.swiggy.com/swiggy/image/upload/".concat(url);
                }
            }
            coil.compose.j jVarH = coil.compose.b.h(url, i0Var, 0);
            boolean z = url != null && (((coil.compose.g) ((androidx.compose.runtime.w2) jVarH.r).getValue()) instanceof coil.compose.f);
            String placeholderText = inlineImage != null ? inlineImage.getPlaceholderText() : null;
            if (placeholderText == null) {
                placeholderText = "";
            }
            if (z || StringsKt.T(placeholderText)) {
                placeholderText = null;
            }
            boolean z2 = (inlineImage != null ? inlineImage.getPosition() : null) == InlineImagePosition.PREFIX;
            String strM = placeholderText == null ? str : z2 ? defpackage.w.m(placeholderText, " ", str) : defpackage.w.m(str, " ", placeholderText);
            int length = (placeholderText == null || !z2) ? 0 : placeholderText.length() + 1;
            List<IntRange> list3 = list;
            boolean z3 = z2;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (IntRange intRange : list3) {
                arrayList.add(new IntRange(intRange.f87487a + length, intRange.b + length, 1));
                i13 = i13;
            }
            int i15 = i13;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (!z) {
                i0Var.j0(-1759429182);
                int i16 = i15 << 6;
                final int i17 = i8;
                h(strM, arrayList, textStyleV2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.n2.e(nVar, 1.0f), i14, i17, i0Var, ((i15 >> 3) & 896) | 224256 | (i16 & 3670016) | (i16 & 29360128), 0);
                i0Var.s(false);
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i18 = 0;
                    final int i19 = i14;
                    y1VarW.f6839d = new Function2(str, inlineImage, list, textStyleV2, i19, i17, i4, i5, i18) { // from class: in.swiggy.android.compose.screen.host.z8

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f35981a;
                        public final /* synthetic */ String b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ InlineImage f35982c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ List f35983d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ TextStyleV2 f35984e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ int f35985f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ int f35986g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ int f35987h;

                        {
                            this.f35981a = i18;
                            this.f35987h = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f35981a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    e9.j(this.b, this.f35982c, this.f35983d, this.f35984e, this.f35985f, this.f35986g, (androidx.compose.runtime.m) obj, iT, this.f35987h);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    e9.j(this.b, this.f35982c, this.f35983d, this.f35984e, this.f35985f, this.f35986g, (androidx.compose.runtime.m) obj, iT2, this.f35987h);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            str2 = str;
            list2 = list;
            i0Var.j0(-1830102796);
            i0Var.s(false);
            long jI = jVarH.i();
            int i20 = (int) (jI >> 32);
            if (Math.abs(Float.intBitsToFloat(i20)) <= Float.MAX_VALUE) {
                int i21 = (int) (jI & 4294967295L);
                if (Math.abs(Float.intBitsToFloat(i21)) > Float.MAX_VALUE || Float.intBitsToFloat(i20) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat(i21) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat = 1.0f;
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat(i20) / Float.intBitsToFloat(i21);
                }
            } else {
                fIntBitsToFloat = 1.0f;
            }
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            int i22 = i14;
            com.facebook.internal.x.d(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), coil3.svg.internal.a.j(androidx.compose.runtime.internal.g.d(84643562, new androidx.compose.material.w4(z3, str2, list2, 3), i0Var), i0Var), textStyleV2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, i22, null, i8, false, null, kotlin.collections.o0.b(new Pair("menu-progress-inline-image", new androidx.compose.foundation.text.b1(new androidx.compose.ui.text.e0(7, dVar.p(fIntBitsToFloat * 17.0f), dVar.p(17.0f)), androidx.compose.runtime.internal.g.d(-931849551, new m0(jVarH, 4), i0Var)))), false, i0Var, ((i15 >> 3) & 896) | 3078 | (i15 & 57344) | ((i15 << 3) & 3670016), 1440);
            i9 = i22;
        } else {
            str2 = str;
            list2 = list;
            i0Var.c0();
            i8 = i3;
            i9 = i6;
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i23 = 1;
            final String str3 = str2;
            final List list4 = list2;
            y1VarW2.f6839d = new Function2(str3, inlineImage, list4, textStyleV2, i9, i8, i4, i5, i23) { // from class: in.swiggy.android.compose.screen.host.z8

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f35981a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InlineImage f35982c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ List f35983d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ TextStyleV2 f35984e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f35985f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f35986g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ int f35987h;

                {
                    this.f35981a = i23;
                    this.f35987h = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f35981a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            e9.j(this.b, this.f35982c, this.f35983d, this.f35984e, this.f35985f, this.f35986g, (androidx.compose.runtime.m) obj, iT, this.f35987h);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            e9.j(this.b, this.f35982c, this.f35983d, this.f35984e, this.f35985f, this.f35986g, (androidx.compose.runtime.m) obj, iT2, this.f35987h);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void k(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(427720974);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarE, wVar.k(), androidx.compose.ui.graphics.i0.b), 16.0f, 4.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new a8(14);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8096);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y8(str, i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    public static final void l(j9 j9Var, Function0 function0, Function0 function1, Function1 function2, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVarD;
        q9 q9Var;
        int i4;
        boolean z2;
        ?? r13;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(128643786);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(j9Var) : i0Var.i(j9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            boolean z3 = j9Var.f35113f;
            r9 r9Var = j9Var.f35111d;
            boolean z4 = z3 || (r9Var instanceof q9);
            u9 u9VarU = u(r9Var, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small), z, z4);
            boolean z5 = u9VarU.f35704e && (r9Var instanceof q9);
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(20.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z4) {
                i0Var.j0(1317382664);
                androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(nVar2, u9VarU.f35703d, fVarD, false, 0L, 0L, 24);
                nVar = nVar2;
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), fVarD);
                i0Var.s(false);
            } else {
                nVar = nVar2;
                i0Var.j0(1317563053);
                i0Var.s(false);
                qVarD = nVar;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            context.getClass();
            androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(qVar, com.facebook.appevents.c.E(context) ? 0.6f : 1.0f);
            qVarE2.getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(qVarE2, androidx.compose.ui.platform.t1.a(), new androidx.compose.foundation.contextmenu.b(18));
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            if (z5) {
                i0Var.j0(-2132297393);
                z2 = false;
                q9Var = null;
                i4 = 6;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 35.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.f7014j, i0Var, 468356887), new androidx.compose.ui.graphics.a0(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.25f, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            } else {
                q9Var = null;
                i4 = 6;
                z2 = false;
                i0Var.j0(-2144706786);
            }
            i0Var.s(z2);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13).then(qVarD));
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z2);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.n2.e(kc.k(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, f34866a, 2)), 1.0f), 6.0f, 6.0f, 6.0f, 6.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
            q9 q9Var2 = r9Var instanceof q9 ? (q9) r9Var : q9Var;
            if (q9Var2 == null) {
                i0Var.j0(-2042266571);
                r13 = 0;
            } else {
                r13 = 0;
                i0Var.j0(-2042266570);
                o(q9Var2, i0Var, 0);
            }
            i0Var.s(r13);
            n9 n9Var = r9Var instanceof n9 ? (n9) r9Var : q9Var;
            if (n9Var == 0) {
                i0Var.j0(-2042129706);
            } else {
                i0Var.j0(-2042129705);
                g(n9Var, i0Var, r13);
            }
            i0Var.s(r13);
            m(j9Var, function0, function1, function2, i0Var, i3 & 8190);
            i0Var.s(true);
            i0Var.s(true);
            n(androidx.compose.foundation.layout.w.f3660a, r9Var, i0Var, i4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(j9Var, function0, function1, function2, z, qVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02e9  */
    public static final void m(j9 j9Var, Function0 function0, Function0 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function3;
        long jD;
        boolean z;
        String str;
        boolean z2;
        int i4;
        j9 j9Var2 = j9Var;
        Function1 function4 = function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1092668664);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(j9Var2) : i0Var.i(j9Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z3 = j9Var2.f35113f;
            String str2 = j9Var2.b;
            int i5 = j9Var2.f35109a;
            r9 r9Var = j9Var2.f35111d;
            u9 u9VarU = u(r9Var, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small), false, z3 || (r9Var instanceof q9));
            float f2 = u9VarU.f35701a;
            float f3 = u9VarU.b;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            float fV0 = dVar.v0(6.0f);
            Integer numValueOf = Integer.valueOf(j9Var2.f35114g);
            boolean zD = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(j9Var2))) | i0Var.d(fV0) | i0Var.i(bVar);
            Object objU2 = i0Var.U();
            if (zD || objU2 == w0Var) {
                objU2 = new MenuCartFooterKt$MenuMultiCartFooterContent$1$1(j9Var2, fV0, bVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, numValueOf, (Function2) objU2);
            String strW = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.compose.menu.b.menu_cart_crouton_item, i0Var, i5);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.action_menu_cart_checkout);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_multi_cart_content_description, new Object[]{Integer.valueOf(i5), strW, str2}, i0Var);
            boolean zI = i0Var.i(view) | ((i3 & 112) == 32);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new t8(1, view, function0);
                i0Var.t0(objU3);
            }
            Function0 function5 = (Function0) objU3;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), "menu_multi_cart_layout"), f2, f3, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            int i6 = i3;
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            boolean zI2 = i0Var.i(bVar);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new r8(bVar, 2);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.n1.f(qVarE, (Function1) objU4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.foundation.shape.g.b(16.0f), false, 0L, 0L, 24), androidx.compose.foundation.shape.g.b(16.0f));
            if (j9Var2.f35112e) {
                i0Var.j0(-159300583);
                i0Var.j0(468356887);
                jD = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-159299558);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jK = wVar.k();
                i0Var.s(false);
                jD = jK;
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarA, jD, androidx.compose.ui.graphics.i0.b), "cart_fab");
            boolean zG = i0Var.g(strZ);
            Object objU5 = i0Var.U();
            if (zG || objU5 == w0Var) {
                objU5 = new s3(strZ, 4);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU5), false, null, null, null, function5, 15);
            boolean zG2 = i0Var.g(strA) | i0Var.g(function5);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var) {
                objU6 = new u8(1, strA, function5);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU6);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
            m9 m9Var = r9Var instanceof m9 ? (m9) r9Var : null;
            if (m9Var == null) {
                i0Var.j0(-913222168);
                z = false;
            } else {
                z = false;
                i0Var.j0(-913222167);
                f(m9Var, i0Var, 0);
            }
            i0Var.s(z);
            o9 o9Var = r9Var instanceof o9 ? (o9) r9Var : null;
            if (o9Var != null) {
                str = o9Var.f35330a;
                if (StringsKt.T(str)) {
                    str = null;
                }
            } else {
                str = null;
            }
            if (str == null) {
                i0Var.j0(-913021660);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-913021659);
                k(str, i0Var, 0);
            }
            i0Var.s(z2);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 16.0f, 10.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
            androidx.activity.a.u(iHashCode3, i0Var, function9, i0Var, function10);
            androidx.compose.foundation.layout.r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD3, function11, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
            androidx.activity.a.u(iHashCode4, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function11);
            String str3 = i5 + " " + strW;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new a8(8);
                i0Var.t0(objU7);
            }
            com.facebook.internal.x.g(str3, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU7), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
            Object objU8 = i0Var.U();
            if (objU8 == w0Var) {
                objU8 = new a8(9);
                i0Var.t0(objU8);
            }
            com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU8), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var.s(true);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function8);
            androidx.activity.a.u(iHashCode5, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function11);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_cart_checkout);
            Object objU9 = i0Var.U();
            if (objU9 == w0Var) {
                objU9 = new a8(10);
                i0Var.t0(objU9);
            }
            com.facebook.internal.x.g(strA2, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU9), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            in.swiggy.android.dls.icon.compose.b bVar2 = androidx.transition.h.f12101d;
            if (bVar2 == null) {
                bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar2;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, false, i0Var, 3504, 16);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
            j9Var2 = j9Var;
            String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_view_all_carts, new Object[]{Integer.valueOf(j9Var2.f35110c)}, i0Var);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.action_menu_cart_crouton);
            boolean zI3 = i0Var.i(view) | ((i6 & 896) == 256);
            Object objU10 = i0Var.U();
            if (zI3 || objU10 == w0Var) {
                function3 = function1;
                i4 = 2;
                objU10 = new t8(2, view, function3);
                i0Var.t0(objU10);
            } else {
                function3 = function1;
                i4 = 2;
            }
            Function0 function12 = (Function0) objU10;
            function4 = function2;
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13).then(in.swiggy.android.widget.compose.kit.e.g(true, function4, i0Var, ((i6 >> 6) & 112) | 6)), "view_all_carts");
            Object objU11 = i0Var.U();
            if (objU11 == w0Var) {
                objU11 = new a8(11);
                i0Var.t0(objU11);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.semantics.r.b(qVarJ2, false, (Function1) objU11), function12);
            boolean zG3 = i0Var.g(strA3) | i0Var.g(function12);
            Object objU12 = i0Var.U();
            if (zG3 || objU12 == w0Var) {
                objU12 = new u8(i4, strA3, function12);
                i0Var.t0(objU12);
            }
            com.facebook.internal.x.g(strZ2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.l(androidx.compose.ui.semantics.r.b(qVarC, false, (Function1) objU12), 8.0f, 6.0f), 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8660c, i0Var, 25008, 384, 4064);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            function3 = function1;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 10, j9Var2, function0, function3, function4);
        }
    }

    public static final void n(final androidx.compose.foundation.layout.v vVar, final r9 r9Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final r9 r9Var2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        int i4;
        Integer num;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-209531132);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var2.g(r9Var) : i0Var2.i(r9Var) ? 32 : 16;
        }
        final int i5 = 1;
        final int i6 = 0;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = r9Var instanceof m9;
            if (z) {
                i4 = ((m9) r9Var).f35249d;
            } else {
                i4 = r9Var instanceof q9 ? ((q9) r9Var).f35472j : 0;
            }
            androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var2.k(androidx.compose.ui.platform.i1.f8070l);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zE = i0Var2.e(i4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU;
            Integer numValueOf = Integer.valueOf(i4);
            boolean zE2 = i0Var2.e(i4) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && i0Var2.i(r9Var))) | i0Var2.i(view) | i0Var2.g(h1Var2) | i0Var2.i(aVar);
            Object objU2 = i0Var2.U();
            if (zE2 || objU2 == w0Var) {
                num = numValueOf;
                h1Var = h1Var2;
                MenuCartFooterKt$MenuNudgeCelebration$1$1 menuCartFooterKt$MenuNudgeCelebration$1$1 = new MenuCartFooterKt$MenuNudgeCelebration$1$1(i4, r9Var, view, aVar, h1Var, null);
                i0Var2.t0(menuCartFooterKt$MenuNudgeCelebration$1$1);
                objU2 = menuCartFooterKt$MenuNudgeCelebration$1$1;
            } else {
                num = numValueOf;
                h1Var = h1Var2;
            }
            androidx.compose.runtime.j.i(num, r9Var2, (Function2) objU2, i0Var2);
            if (i4 <= 0) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.compose.screen.host.v8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 2:
                                    e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (z) {
                    i0Var2.j0(-1551984076);
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
                    i0Var2.g0(504126948, Integer.valueOf(i4));
                    boolean zG = i0Var2.g(dVar);
                    Object objU3 = i0Var2.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = new eg(dVar, 13);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.ui.viewinterop.g.a((Function1) objU3, vVar.a(nVar, androidx.compose.ui.b.f6882e).then(androidx.compose.foundation.layout.n2.f3607c), null, i0Var2, 0, 4);
                    i0Var2.s(false);
                    i0Var2.s(false);
                    y1VarW = i0Var2.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: in.swiggy.android.compose.screen.host.v8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i7 = i5;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).intValue();
                                switch (i7) {
                                    case 0:
                                        e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    case 1:
                                        e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    case 2:
                                        e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    default:
                                        e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(-1629254242);
                    i0Var.s(false);
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        i0Var.g0(504155857, Integer.valueOf(i4));
                        com.airbnb.lottie.j value = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.m("menu_progress_bar_confetti_webp.lottie"), null, i0Var, 6, 62).getValue();
                        androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.c.a(4.4651165f, androidx.compose.foundation.layout.n2.e(vVar.a(nVar, androidx.compose.ui.b.b), 1.0f), false);
                        Object objU4 = i0Var.U();
                        if (objU4 == w0Var) {
                            objU4 = new a8(12);
                            i0Var.t0(objU4);
                        }
                        com.airbnb.lottie.compose.c.b(value, androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU4), true, null, 1, false, androidx.compose.ui.layout.o.f7681d, false, i0Var, 1573248, 14155776, 3997624);
                        i0Var.s(false);
                    } else {
                        y1VarW = i0Var.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i7 = 2;
                        function2 = new Function2() { // from class: in.swiggy.android.compose.screen.host.v8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i8 = i7;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).intValue();
                                switch (i8) {
                                    case 0:
                                        e9.n(vVar, r9Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    case 1:
                                        e9.n(vVar, r9Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    case 2:
                                        e9.n(vVar, r9Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                    default:
                                        e9.n(vVar, r9Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                }
            }
            y1VarW.f6839d = function2;
        }
        r9Var2 = r9Var;
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 3;
            function2 = new Function2() { // from class: in.swiggy.android.compose.screen.host.v8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i8;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i9) {
                        case 0:
                            e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 1:
                            e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 2:
                            e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            e9.n(vVar, r9Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void o(q9 q9Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1067959713);
        int i5 = (i0Var.i(q9Var) ? 4 : 2) | i2;
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            boolean z = q9Var.f35475m;
            boolean zH = i0Var.h(z);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var) {
                objU = com.airbnb.lottie.compose.a.c(!z, i0Var);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = i0Var.i(q9Var) | i0Var.g(h1Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new MenuCartFooterKt$MenuOfferProgressRow$1$1(q9Var, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU2);
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f);
            boolean zG = i0Var.g(h1Var);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = new t6(2, h1Var);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU3), 2.0f, 4.0f, 8.0f, 6.0f);
            boolean zI2 = i0Var.i(q9Var);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new eg(q9Var, 12);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU4);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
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
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q(q9Var, i0Var, i5 & 14);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(q9Var);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.animation.core.c.a(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                i0Var.t0(objU6);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU6;
            boolean zI3 = i0Var.i(q9Var) | i0Var.i(bVar);
            Object objU7 = i0Var.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new MenuCartFooterKt$MenuOfferProgressRow$4$1$1(q9Var, bVar, h1Var2, null);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var, q9Var, (Function2) objU7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true).then(new androidx.compose.foundation.layout.v2(androidx.compose.ui.b.f6888k)), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            boolean zI4 = i0Var.i(bVar);
            Object objU8 = i0Var.U();
            if (zI4 || objU8 == w0Var) {
                i4 = 0;
                objU8 = new r8(bVar, 0);
                i0Var.t0(objU8);
            } else {
                i4 = 0;
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, i4);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = ((q9) h1Var2.getValue()).f35464a;
            InlineImage inlineImage = ((q9) h1Var2.getValue()).f35469g;
            List list = ((q9) h1Var2.getValue()).n;
            MenuOfferProgressMilestone menuOfferProgressMilestone = ((q9) h1Var2.getValue()).f35467e;
            MenuOfferProgressMilestone menuOfferProgressMilestone2 = MenuOfferProgressMilestone.Unlocked;
            j(str, inlineImage, list, menuOfferProgressMilestone == menuOfferProgressMilestone2 ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_MEDIUM, ((q9) h1Var2.getValue()).f35467e == menuOfferProgressMilestone2 ? (char) 1 : (char) 65535, ((q9) h1Var2.getValue()).f35467e == menuOfferProgressMilestone2 ? 2 : 1, i0Var, 0, 0);
            String str2 = ((q9) h1Var2.getValue()).b;
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var.j0(85227546);
            } else {
                i0Var.j0(85227547);
                j(str2, ((q9) h1Var2.getValue()).f35470h, ((q9) h1Var2.getValue()).o, ((q9) h1Var2.getValue()).f35467e == menuOfferProgressMilestone2 ? TextStyleV2.BODY2_NEUTRAL_REGULAR : TextStyleV2.BODY2_NEUTRAL_BOLD, 0, 0, i0Var, 0, 48);
            }
            i3 = 0;
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s8(q9Var, i2, i3);
        }
    }

    public static final void p(final float f2, final float f3, final boolean z, final int i2, boolean z2, int i3, Integer num, int i4, boolean z3, boolean z4, androidx.compose.runtime.m mVar, final int i5, final int i6) {
        int i7;
        boolean z5;
        int i8;
        int i9;
        int i10;
        Integer num2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        final boolean z6;
        final Integer num3;
        final boolean z7;
        final int i16;
        final int i17;
        final boolean z8;
        int i18;
        boolean z9;
        boolean z10;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1993503734);
        if ((i5 & 6) == 0) {
            i7 = (i0Var.d(f2) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= i0Var.d(f3) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i19 = i6 & 16;
        if (i19 != 0) {
            i8 = i7 | 24576;
            z5 = z2;
        } else {
            z5 = z2;
            i8 = i7 | (i0Var.h(z5) ? 16384 : 8192);
        }
        int i20 = i6 & 32;
        if (i20 != 0) {
            i10 = i8 | 196608;
            i9 = i3;
        } else {
            i9 = i3;
            i10 = i8 | (i0Var.e(i9) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        int i21 = i6 & 64;
        if (i21 != 0) {
            i11 = i10 | 1572864;
            num2 = num;
        } else {
            num2 = num;
            i11 = i10 | (i0Var.g(num2) ? 1048576 : 524288);
        }
        int i22 = i6 & 128;
        if (i22 != 0) {
            i13 = i11 | 12582912;
            i12 = i4;
        } else {
            i12 = i4;
            i13 = i11 | (i0Var.e(i12) ? 8388608 : 4194304);
        }
        int i23 = i6 & 256;
        if (i23 != 0) {
            i14 = i13 | 100663296;
        } else {
            i14 = i13 | (i0Var.h(z3) ? 67108864 : 33554432);
        }
        int i24 = i6 & 512;
        if (i24 != 0) {
            i15 = i14 | 805306368;
        } else {
            i15 = i14 | (i0Var.h(z4) ? 536870912 : 268435456);
        }
        if (i0Var.Z(i15 & 1, (i15 & 306783379) != 306783378)) {
            boolean z11 = i19 != 0 ? false : z5;
            if (i20 != 0) {
                i9 = 0;
            }
            if (i21 != 0) {
                num2 = null;
            }
            int i25 = i22 != 0 ? 0 : i12;
            boolean z12 = i23 != 0 ? false : z3;
            boolean z13 = i24 != 0 ? false : z4;
            float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            float fC2 = kotlin.ranges.r.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            int iIntValue = num2 != null ? num2.intValue() : (int) Math.ceil(Math.abs(fC - fC2) * 250.0f);
            boolean z14 = (29360128 & i15) == 8388608;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z14 || objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(fC2);
                i0Var.t0(objU);
            }
            final androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Object[] objArr = {Float.valueOf(fC), Integer.valueOf(i9), Integer.valueOf(iIntValue), Integer.valueOf(i25)};
            boolean zE = ((458752 & i15) == 131072) | i0Var.e(iIntValue) | i0Var.i(bVar) | i0Var.d(fC);
            Object objU2 = i0Var.U();
            if (zE || objU2 == w0Var) {
                int i26 = i9;
                objU2 = new MenuCartFooterKt$MenuProgressCircle$1$1(i26, iIntValue, bVar, fC, null);
                i18 = i26;
                i0Var.t0(objU2);
            } else {
                i18 = i9;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU2, i0Var);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(z12 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                i0Var.t0(objU3);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU3;
            Boolean boolValueOf = Boolean.valueOf(z12);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Boolean boolValueOf3 = Boolean.valueOf(z13);
            int i27 = 234881024 & i15;
            boolean zI = (i27 == 67108864) | i0Var.i(bVar2) | ((i15 & 896) == 256) | ((1879048192 & i15) == 536870912);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                boolean z15 = z13;
                objU4 = new MenuCartFooterKt$MenuProgressCircle$2$1(z12, bVar2, z, z15, null);
                z9 = z15;
                i0Var.t0(objU4);
            } else {
                z9 = z13;
            }
            androidx.compose.runtime.j.h(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objU4, i0Var);
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            final long jX1 = wVar.X1();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            z6 = z9;
            final long jK = wVar2.k();
            boolean z16 = z12 && z && z11;
            int i28 = i15;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.animation.core.c.a(z16 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                i0Var.t0(objU5);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU5;
            int i29 = i25;
            Boolean boolValueOf4 = Boolean.valueOf(z16);
            boolean zH = i0Var.h(z16) | i0Var.i(bVar3);
            int i30 = i18;
            Object objU6 = i0Var.U();
            if (zH || objU6 == w0Var) {
                objU6 = new MenuCartFooterKt$MenuProgressCircle$3$1(bVar3, null, z16);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf4, (Function2) objU6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(nVar, 40.0f);
            boolean zI2 = i0Var.i(bVar3);
            Object objU7 = i0Var.U();
            if (zI2 || objU7 == w0Var) {
                objU7 = new r8(bVar3, 6);
                i0Var.t0(objU7);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU7);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            Integer num4 = num2;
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(androidx.compose.foundation.layout.n2.f3607c, ((Number) bVar2.d()).floatValue());
            boolean zF = i0Var.f(jX1) | i0Var.f(jK) | i0Var.i(bVar);
            Object objU8 = i0Var.U();
            if (zF || objU8 == w0Var) {
                objU8 = new Function1() { // from class: in.swiggy.android.compose.screen.host.c9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(dVar.v0(6.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26);
                        float fV0 = (dVar.v0(6.0f) / 2.0f) + dVar.v0(4.0f);
                        float f4 = 2.0f * fV0;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32)) - f4;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) - f4;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                        androidx.compose.ui.graphics.drawscope.d.q0(dVar, jX1, -90.0f, 360.0f, (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0)) & 4294967295L), jFloatToRawIntBits, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
                        androidx.compose.ui.graphics.drawscope.d.q0(dVar, jK, -90.0f, 360.0f * ((Number) bVar.d()).floatValue(), (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0)) & 4294967295L), jFloatToRawIntBits, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU8);
            }
            androidx.compose.foundation.f2.c(qVarJ, (Function1) objU8, i0Var, 0);
            if (z) {
                i0Var.j0(-297701283);
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.m("progress_unlock_animation.json"), null, i0Var, 6, 62);
                com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var);
                Object objU9 = i0Var.U();
                if (objU9 == w0Var) {
                    objU9 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU9);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU9;
                Object objU10 = i0Var.U();
                if (objU10 == w0Var) {
                    objU10 = com.airbnb.lottie.compose.a.c(!z11 || ((Boolean) h1Var.getValue()).booleanValue(), i0Var);
                }
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU10;
                com.airbnb.lottie.j value = lVarG.getValue();
                Integer numValueOf = Integer.valueOf(i2);
                Boolean boolValueOf5 = Boolean.valueOf(z11);
                boolean zG = i0Var.g(lVarG) | ((i28 & 57344) == 16384) | (i27 == 67108864) | i0Var.g(fVarB) | i0Var.e(iIntValue);
                Object objU11 = i0Var.U();
                if (zG || objU11 == w0Var) {
                    objU11 = new MenuCartFooterKt$MenuProgressCircle$5$2$1(z11, z12, fVarB, iIntValue, lVarG, h1Var, h1Var2, null);
                    i0Var.t0(objU11);
                }
                androidx.compose.runtime.j.h(value, numValueOf, boolValueOf5, (Function2) objU11, i0Var);
                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    i0Var.j0(-294389026);
                    com.airbnb.lottie.j jVarF = fVarB.f();
                    boolean zG2 = i0Var.g(fVarB);
                    Object objU12 = i0Var.U();
                    if (zG2 || objU12 == w0Var) {
                        objU12 = new d(fVarB, 3);
                        i0Var.t0(objU12);
                    }
                    com.airbnb.lottie.compose.c.c(jVarF, (Function0) objU12, androidx.compose.foundation.layout.n2.o(androidx.compose.foundation.layout.n1.g(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6879a), 3.0f, 3.5f), 33.0f), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
                    z10 = false;
                } else {
                    z10 = false;
                    i0Var.j0(-363524482);
                }
                i0Var.s(z10);
            } else {
                z11 = z11;
                z12 = z12;
                z10 = false;
                i0Var.j0(-363524482);
            }
            i0Var.s(z10);
            i0Var.s(true);
            z7 = z11;
            i16 = i29;
            i17 = i30;
            num3 = num4;
            z8 = z12;
        } else {
            i0Var.c0();
            z6 = z4;
            num3 = num2;
            z7 = z5;
            i16 = i12;
            i17 = i9;
            z8 = z3;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e9.p(f2, f3, z, i2, z7, i17, num3, i16, z8, z6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0226  */
    /* JADX WARN: Code duplicated, block: B:105:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x025a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0263  */
    /* JADX WARN: Code duplicated, block: B:113:0x0267  */
    /* JADX WARN: Code duplicated, block: B:116:0x0270  */
    /* JADX WARN: Code duplicated, block: B:120:0x029a  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:136:0x0346  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x0409  */
    /* JADX WARN: Code duplicated, block: B:148:0x041a  */
    /* JADX WARN: Code duplicated, block: B:151:0x041f  */
    /* JADX WARN: Code duplicated, block: B:155:0x043c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x043e  */
    /* JADX WARN: Code duplicated, block: B:159:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x045c  */
    /* JADX WARN: Code duplicated, block: B:165:0x049d  */
    /* JADX WARN: Code duplicated, block: B:166:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x04c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x04c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x04cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:183:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:184:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x04db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:190:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:196:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:198:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:202:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x0505  */
    /* JADX WARN: Code duplicated, block: B:210:0x0513  */
    /* JADX WARN: Code duplicated, block: B:211:0x0516  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    public static final void q(q9 q9Var, androidx.compose.runtime.m mVar, int i2) {
        q9 q9Var2;
        boolean z;
        int iCeil;
        float fV0;
        Object objU;
        float f2;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.animation.core.b bVar;
        boolean zE;
        Object objU2;
        float f3;
        androidx.compose.animation.core.b bVar2;
        boolean zH;
        Object objU3;
        Integer numValueOf;
        boolean zE2;
        float f4;
        Object objU4;
        androidx.compose.animation.core.b bVar3;
        boolean z2;
        Integer num;
        int i3;
        Object objU5;
        androidx.compose.runtime.h1 h1Var;
        boolean zE3;
        Object objU6;
        androidx.compose.animation.core.b bVar4;
        boolean zH2;
        Object objU7;
        Boolean boolValueOf;
        boolean zH3;
        Object menuCartFooterKt$MenuProgressMilestones$5$1;
        int i4;
        boolean z3;
        Boolean bool;
        boolean z4;
        Object objU8;
        MenuOfferProgressMilestone menuOfferProgressMilestone;
        androidx.compose.runtime.h1 h1Var2;
        Boolean boolValueOf2;
        boolean zH4;
        androidx.compose.runtime.h1 h1Var3;
        Object menuCartFooterKt$MenuProgressMilestones$6$1;
        Boolean bool2;
        float f5;
        androidx.compose.ui.q qVarD;
        androidx.compose.ui.g gVar;
        androidx.compose.animation.core.b bVar5;
        Function0 function0;
        boolean z5;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function2 function5;
        Integer num2;
        androidx.compose.animation.core.b bVar6;
        boolean z6;
        Function2 function6;
        MenuOfferProgressMilestone menuOfferProgressMilestone2;
        androidx.compose.runtime.w0 w0Var2;
        Function2 function7;
        boolean zI;
        Object objU9;
        androidx.compose.runtime.w0 w0Var3;
        boolean zI2;
        Object objU10;
        float f6;
        boolean z7;
        ?? r14;
        boolean z8;
        int i5;
        boolean z9;
        Integer numValueOf2;
        boolean z10;
        boolean z11;
        boolean z12;
        float f7;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1941206078);
        int i6 = (i0Var.i(q9Var) ? 4 : 2) | i2;
        if (i0Var.Z(i6 & 1, (i6 & 3) != 2)) {
            MenuOfferProgressMilestone menuOfferProgressMilestone3 = q9Var.f35467e;
            int i7 = q9Var.f35466d;
            int i8 = q9Var.f35465c;
            boolean z13 = q9Var.f35474l;
            boolean z14 = q9Var.f35475m;
            MenuOfferProgressMilestone menuOfferProgressMilestone4 = q9Var.f35468f;
            MenuOfferProgressMilestone menuOfferProgressMilestone5 = MenuOfferProgressMilestone.TwoCircle;
            boolean z15 = menuOfferProgressMilestone3 == menuOfferProgressMilestone5;
            boolean z16 = menuOfferProgressMilestone4 == menuOfferProgressMilestone5;
            MenuOfferProgressMilestone menuOfferProgressMilestone6 = MenuOfferProgressMilestone.Unlocked;
            boolean z17 = menuOfferProgressMilestone4 == menuOfferProgressMilestone6 && menuOfferProgressMilestone3 == menuOfferProgressMilestone5;
            boolean z18 = menuOfferProgressMilestone4 == menuOfferProgressMilestone6 && menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle;
            if (z16 && z13 == 0 && menuOfferProgressMilestone3 != menuOfferProgressMilestone5) {
                i0Var.j0(-1263652453);
                a(q9Var, i0Var, i6 & 14);
                i0Var.s(false);
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new s8(q9Var, i2, 1);
                    return;
                }
                return;
            }
            i0Var.j0(-1311242940);
            i0Var.s(false);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            int iT = t(i7, i8);
            if (z14) {
                z = z15;
            } else {
                if (!z16 || menuOfferProgressMilestone3 == menuOfferProgressMilestone5) {
                    z = z15;
                    if (menuOfferProgressMilestone4 != menuOfferProgressMilestone6 || !z) {
                        iCeil = 0;
                    }
                } else if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                    z = z15;
                    iCeil = 500;
                } else {
                    z = z15;
                    iCeil = (int) Math.ceil(iT * 0.4f);
                }
                fV0 = dVar.v0(16.0f);
                objU = i0Var.U();
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    if (z16) {
                        f7 = fV0;
                    } else {
                        f7 = 0.0f;
                    }
                    objU = androidx.compose.animation.core.c.a(f7);
                    i0Var.t0(objU);
                }
                bVar = (androidx.compose.animation.core.b) objU;
                if (!z) {
                    fV0 = 0.0f;
                }
                zE = i0Var.e(menuOfferProgressMilestone4.ordinal()) | i0Var.e(menuOfferProgressMilestone3.ordinal()) | i0Var.h(z14);
                objU2 = i0Var.U();
                if (zE || objU2 == w0Var) {
                    if (z17) {
                        f3 = 0.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    objU2 = androidx.compose.animation.core.c.a(f3);
                    i0Var.t0(objU2);
                }
                bVar2 = (androidx.compose.animation.core.b) objU2;
                Boolean boolValueOf3 = Boolean.valueOf(z17);
                zH = i0Var.h(z17) | i0Var.i(bVar2);
                objU3 = i0Var.U();
                if (zH || objU3 == w0Var) {
                    objU3 = new MenuCartFooterKt$MenuProgressMilestones$2$1(bVar2, null, z17);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.g(i0Var, boolValueOf3, (Function2) objU3);
                Float fValueOf = Float.valueOf(fV0);
                numValueOf = Integer.valueOf(iCeil);
                Boolean boolValueOf4 = Boolean.valueOf(z14);
                zE2 = i0Var.e(iCeil) | i0Var.i(q9Var) | i0Var.i(bVar) | i0Var.d(fV0);
                f4 = fV0;
                objU4 = i0Var.U();
                if (!zE2 || objU4 == w0Var) {
                    bVar3 = bVar;
                    z2 = z;
                    num = numValueOf;
                    i3 = iCeil;
                    objU4 = new MenuCartFooterKt$MenuProgressMilestones$3$1(i3, q9Var, bVar3, f4, null);
                    i0Var.t0(objU4);
                } else {
                    z2 = z;
                    num = numValueOf;
                    i3 = iCeil;
                    bVar3 = bVar;
                }
                androidx.compose.runtime.j.h(fValueOf, num, boolValueOf4, (Function2) objU4, i0Var);
                objU5 = i0Var.U();
                if (objU5 == w0Var) {
                    if (z2 || z14) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    objU5 = com.airbnb.lottie.compose.a.c(z12, i0Var);
                }
                h1Var = (androidx.compose.runtime.h1) objU5;
                zE3 = i0Var.e(menuOfferProgressMilestone4.ordinal()) | i0Var.e(menuOfferProgressMilestone3.ordinal());
                objU6 = i0Var.U();
                if (zE3 || objU6 == w0Var) {
                    objU6 = androidx.compose.animation.core.c.a(z18 ? 1.0f : 0.0f);
                    i0Var.t0(objU6);
                }
                bVar4 = (androidx.compose.animation.core.b) objU6;
                Boolean boolValueOf5 = Boolean.valueOf(z18);
                zH2 = i0Var.h(z18) | i0Var.i(bVar4);
                objU7 = i0Var.U();
                if (zH2 || objU7 == w0Var) {
                    objU7 = new MenuCartFooterKt$MenuProgressMilestones$4$1(bVar4, null, z18);
                    i0Var.t0(objU7);
                }
                androidx.compose.runtime.j.g(i0Var, boolValueOf5, (Function2) objU7);
                Boolean boolValueOf6 = Boolean.valueOf(z2);
                boolValueOf = Boolean.valueOf(z16);
                zH3 = i0Var.h(z2) | i0Var.i(q9Var) | i0Var.e(iT) | i0Var.h(z16) | i0Var.e(i3);
                Object objU11 = i0Var.U();
                if (!zH3 || objU11 == w0Var) {
                    i4 = i3;
                    z3 = z2;
                    boolean z19 = z16;
                    bool = boolValueOf;
                    menuCartFooterKt$MenuProgressMilestones$5$1 = new MenuCartFooterKt$MenuProgressMilestones$5$1(z3, q9Var, iT, z19, i4, h1Var, null);
                    z4 = z19;
                    i0Var.t0(menuCartFooterKt$MenuProgressMilestones$5$1);
                } else {
                    z4 = z16;
                    bool = boolValueOf;
                    menuCartFooterKt$MenuProgressMilestones$5$1 = objU11;
                    i4 = i3;
                    z3 = z2;
                }
                androidx.compose.runtime.j.h(q9Var, boolValueOf6, bool, (Function2) menuCartFooterKt$MenuProgressMilestones$5$1, i0Var);
                objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    if (z4) {
                        menuOfferProgressMilestone = menuOfferProgressMilestone4;
                    } else {
                        if (z3 || z14) {
                            menuOfferProgressMilestone = menuOfferProgressMilestone4;
                        } else {
                            menuOfferProgressMilestone = menuOfferProgressMilestone4;
                            if (menuOfferProgressMilestone != menuOfferProgressMilestone6) {
                            }
                            objU8 = com.airbnb.lottie.compose.a.c(z11, i0Var);
                        }
                        z11 = false;
                        objU8 = com.airbnb.lottie.compose.a.c(z11, i0Var);
                    }
                    z11 = true;
                    objU8 = com.airbnb.lottie.compose.a.c(z11, i0Var);
                } else {
                    menuOfferProgressMilestone = menuOfferProgressMilestone4;
                }
                h1Var2 = (androidx.compose.runtime.h1) objU8;
                Boolean boolValueOf7 = Boolean.valueOf(z3);
                boolValueOf2 = Boolean.valueOf(z4);
                zH4 = i0Var.h(z3) | i0Var.i(q9Var) | i0Var.h(z4) | i0Var.e(i4);
                Object objU12 = i0Var.U();
                if (!zH4 || objU12 == w0Var) {
                    int i9 = i4;
                    h1Var3 = h1Var2;
                    bool2 = boolValueOf2;
                    menuCartFooterKt$MenuProgressMilestones$6$1 = new MenuCartFooterKt$MenuProgressMilestones$6$1(z3, q9Var, z4, i9, h1Var3, null);
                    i0Var.t0(menuCartFooterKt$MenuProgressMilestones$6$1);
                } else {
                    h1Var3 = h1Var2;
                    menuCartFooterKt$MenuProgressMilestones$6$1 = objU12;
                    bool2 = boolValueOf2;
                }
                androidx.compose.runtime.j.h(q9Var, boolValueOf7, bool2, (Function2) menuCartFooterKt$MenuProgressMilestones$6$1, i0Var);
                if (((Boolean) h1Var3.getValue()).booleanValue()) {
                    f5 = 56.0f;
                } else {
                    f5 = 40.0f;
                }
                qVarD = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarS = androidx.compose.foundation.layout.n2.s(qVarD, f5);
                gVar = androidx.compose.ui.b.f6879a;
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarS);
                androidx.compose.ui.node.g.N0.getClass();
                bVar5 = bVar3;
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                z5 = z3;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf3 = Integer.valueOf(iHashCode);
                function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf3, function4);
                function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                if (!((Boolean) h1Var.getValue()).booleanValue() || z17) {
                    i0Var.j0(2076021625);
                    num2 = null;
                    bVar6 = bVar5;
                    z6 = false;
                    function6 = function5;
                    menuOfferProgressMilestone2 = menuOfferProgressMilestone;
                    w0Var2 = w0Var;
                    function7 = function3;
                    p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var, 3510, 1008);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    i0Var.j0(2022594954);
                    z6 = false;
                    i0Var.s(false);
                    function6 = function5;
                    menuOfferProgressMilestone2 = menuOfferProgressMilestone;
                    w0Var2 = w0Var;
                    bVar6 = bVar5;
                    num2 = null;
                    function7 = function3;
                }
                if (((Number) bVar4.d()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i0Var.j0(2076278026);
                    androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(qVarD, ((Number) bVar4.d()).floatValue());
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z6);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarJ);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var2, 3510, 1008);
                    i0Var = i0Var2;
                    i0Var.s(true);
                } else {
                    i0Var.j0(2022594954);
                }
                i0Var.s(z6);
                androidx.compose.animation.core.b bVar7 = bVar6;
                zI = i0Var.i(bVar7);
                objU9 = i0Var.U();
                if (zI) {
                    w0Var3 = w0Var2;
                } else {
                    w0Var3 = w0Var2;
                    if (objU9 == w0Var3) {
                    }
                    androidx.compose.ui.q qVarF = androidx.compose.foundation.layout.n1.f(qVarD, (Function1) objU9);
                    zI2 = i0Var.i(bVar2);
                    objU10 = i0Var.U();
                    if (zI2 || objU10 == w0Var3) {
                        objU10 = new r8(bVar2, 4);
                        i0Var.t0(objU10);
                    }
                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarF, (Function1) objU10);
                    if (!z5 || z4) {
                        i0Var.j0(2077075284);
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(z6);
                        qVarD = androidx.compose.foundation.p.d(qVarD, wVar.Q1(), androidx.compose.foundation.shape.g.f4514a);
                        i0Var.s(z6);
                    } else {
                        i0Var.j0(2077196370);
                        i0Var.s(z6);
                    }
                    androidx.compose.ui.q qVarThen = qVarH.then(qVarD);
                    androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, z6);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(r32);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function7);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
                    if (z14 || menuOfferProgressMilestone3 != menuOfferProgressMilestone6) {
                        if (z5 || z4 != 0) {
                            f6 = i7;
                        }
                        float f8 = f2;
                        if (z4 == 0 && menuOfferProgressMilestone3 == menuOfferProgressMilestone6 && z13) {
                            z7 = true;
                        } else {
                            z7 = z6;
                        }
                        if (z14) {
                            r14 = 500;
                        } else {
                            if (z17 != 0) {
                                if (z13 != 0) {
                                    r14 = 500;
                                }
                            } else if (menuOfferProgressMilestone2 == menuOfferProgressMilestone6 || menuOfferProgressMilestone3 != MenuOfferProgressMilestone.OneCircle) {
                                r14 = z6;
                            }
                            r14 = 250;
                        }
                        float f9 = i8 / 100.0f;
                        if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                            z8 = true;
                        } else {
                            z8 = z6;
                        }
                        q9Var2 = q9Var;
                        boolean z20 = z7;
                        i5 = q9Var2.f35473k;
                        if (i5 > 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (z17 == 0 || z20) {
                            numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                        } else {
                            numValueOf2 = num2;
                        }
                        int iOrdinal = menuOfferProgressMilestone3.ordinal();
                        boolean z21 = q9Var2.f35475m;
                        if (menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle) {
                            z10 = true;
                        } else {
                            z10 = z6;
                        }
                        androidx.compose.runtime.i0 i0Var3 = i0Var;
                        p(f9, f8, z8, i5, z9, r14, numValueOf2, iOrdinal, z21, z10, i0Var3, 0, 0);
                        i0Var = i0Var3;
                        i0Var.s(true);
                        i0Var.s(true);
                    } else {
                        f6 = i8;
                    }
                    f2 = f6 / 100.0f;
                    float f10 = f2;
                    if (z4 == 0) {
                        z7 = z6;
                    } else {
                        z7 = z6;
                    }
                    if (z14) {
                        if (z17 != 0) {
                            if (menuOfferProgressMilestone2 == menuOfferProgressMilestone6) {
                            }
                            r14 = z6;
                        } else if (z13 != 0) {
                            r14 = 500;
                        }
                        r14 = 250;
                    } else {
                        r14 = 500;
                    }
                    float f11 = i8 / 100.0f;
                    if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                        z8 = true;
                    } else {
                        z8 = z6;
                    }
                    q9Var2 = q9Var;
                    boolean z22 = z7;
                    i5 = q9Var2.f35473k;
                    if (i5 > 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (z17 == 0) {
                        numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                    } else {
                        numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                    }
                    int iOrdinal2 = menuOfferProgressMilestone3.ordinal();
                    boolean z23 = q9Var2.f35475m;
                    if (menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle) {
                        z10 = true;
                    } else {
                        z10 = z6;
                    }
                    androidx.compose.runtime.i0 i0Var4 = i0Var;
                    p(f11, f10, z8, i5, z9, r14, numValueOf2, iOrdinal2, z23, z10, i0Var4, 0, 0);
                    i0Var = i0Var4;
                    i0Var.s(true);
                    i0Var.s(true);
                }
                objU9 = new r8(bVar7, 3);
                i0Var.t0(objU9);
                androidx.compose.ui.q qVarF2 = androidx.compose.foundation.layout.n1.f(qVarD, (Function1) objU9);
                zI2 = i0Var.i(bVar2);
                objU10 = i0Var.U();
                if (zI2) {
                    objU10 = new r8(bVar2, 4);
                    i0Var.t0(objU10);
                } else {
                    objU10 = new r8(bVar2, 4);
                    i0Var.t0(objU10);
                }
                androidx.compose.ui.q qVarH2 = androidx.compose.ui.graphics.i0.h(qVarF2, (Function1) objU10);
                if (z5) {
                    i0Var.j0(2077075284);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar2.Q1(), androidx.compose.foundation.shape.g.f4514a);
                    i0Var.s(z6);
                } else {
                    i0Var.j0(2077075284);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar3.Q1(), androidx.compose.foundation.shape.g.f4514a);
                    i0Var.s(z6);
                }
                androidx.compose.ui.q qVarThen2 = qVarH2.then(qVarD);
                androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, z6);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(r32);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function7);
                androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
                if (z14) {
                    if (z5) {
                    }
                    f6 = i7;
                    f2 = f6 / 100.0f;
                } else {
                    if (z5) {
                    }
                    f6 = i7;
                    f2 = f6 / 100.0f;
                }
                float f12 = f2;
                if (z4 == 0) {
                    z7 = z6;
                } else {
                    z7 = z6;
                }
                if (z14) {
                    if (z17 != 0) {
                        if (menuOfferProgressMilestone2 == menuOfferProgressMilestone6) {
                        }
                        r14 = z6;
                    } else if (z13 != 0) {
                        r14 = 500;
                    }
                    r14 = 250;
                } else {
                    r14 = 500;
                }
                float f13 = i8 / 100.0f;
                if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                q9Var2 = q9Var;
                boolean z24 = z7;
                i5 = q9Var2.f35473k;
                if (i5 > 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (z17 == 0) {
                    numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                } else {
                    numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                }
                int iOrdinal3 = menuOfferProgressMilestone3.ordinal();
                boolean z25 = q9Var2.f35475m;
                if (menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle) {
                    z10 = true;
                } else {
                    z10 = z6;
                }
                androidx.compose.runtime.i0 i0Var5 = i0Var;
                p(f13, f12, z8, i5, z9, r14, numValueOf2, iOrdinal3, z25, z10, i0Var5, 0, 0);
                i0Var = i0Var5;
                i0Var.s(true);
                i0Var.s(true);
            }
            iCeil = 250;
            fV0 = dVar.v0(16.0f);
            objU = i0Var.U();
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                if (z16) {
                    f7 = fV0;
                } else {
                    f7 = 0.0f;
                }
                objU = androidx.compose.animation.core.c.a(f7);
                i0Var.t0(objU);
            }
            bVar = (androidx.compose.animation.core.b) objU;
            if (!z) {
                fV0 = 0.0f;
            }
            zE = i0Var.e(menuOfferProgressMilestone4.ordinal()) | i0Var.e(menuOfferProgressMilestone3.ordinal()) | i0Var.h(z14);
            objU2 = i0Var.U();
            if (zE) {
                if (z17) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                objU2 = androidx.compose.animation.core.c.a(f3);
                i0Var.t0(objU2);
            } else {
                if (z17) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                objU2 = androidx.compose.animation.core.c.a(f3);
                i0Var.t0(objU2);
            }
            bVar2 = (androidx.compose.animation.core.b) objU2;
            Boolean boolValueOf8 = Boolean.valueOf(z17);
            zH = i0Var.h(z17) | i0Var.i(bVar2);
            objU3 = i0Var.U();
            if (zH) {
                objU3 = new MenuCartFooterKt$MenuProgressMilestones$2$1(bVar2, null, z17);
                i0Var.t0(objU3);
            } else {
                objU3 = new MenuCartFooterKt$MenuProgressMilestones$2$1(bVar2, null, z17);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf8, (Function2) objU3);
            Float fValueOf2 = Float.valueOf(fV0);
            numValueOf = Integer.valueOf(iCeil);
            Boolean boolValueOf9 = Boolean.valueOf(z14);
            zE2 = i0Var.e(iCeil) | i0Var.i(q9Var) | i0Var.i(bVar) | i0Var.d(fV0);
            f4 = fV0;
            objU4 = i0Var.U();
            if (zE2) {
                bVar3 = bVar;
                z2 = z;
                num = numValueOf;
                i3 = iCeil;
                objU4 = new MenuCartFooterKt$MenuProgressMilestones$3$1(i3, q9Var, bVar3, f4, null);
                i0Var.t0(objU4);
            } else {
                bVar3 = bVar;
                z2 = z;
                num = numValueOf;
                i3 = iCeil;
                objU4 = new MenuCartFooterKt$MenuProgressMilestones$3$1(i3, q9Var, bVar3, f4, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.h(fValueOf2, num, boolValueOf9, (Function2) objU4, i0Var);
            objU5 = i0Var.U();
            if (objU5 == w0Var) {
                if (z2) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                objU5 = com.airbnb.lottie.compose.a.c(z12, i0Var);
            }
            h1Var = (androidx.compose.runtime.h1) objU5;
            zE3 = i0Var.e(menuOfferProgressMilestone4.ordinal()) | i0Var.e(menuOfferProgressMilestone3.ordinal());
            objU6 = i0Var.U();
            if (zE3) {
                objU6 = androidx.compose.animation.core.c.a(z18 ? 1.0f : 0.0f);
                i0Var.t0(objU6);
            } else {
                objU6 = androidx.compose.animation.core.c.a(z18 ? 1.0f : 0.0f);
                i0Var.t0(objU6);
            }
            bVar4 = (androidx.compose.animation.core.b) objU6;
            Boolean boolValueOf10 = Boolean.valueOf(z18);
            zH2 = i0Var.h(z18) | i0Var.i(bVar4);
            objU7 = i0Var.U();
            if (zH2) {
                objU7 = new MenuCartFooterKt$MenuProgressMilestones$4$1(bVar4, null, z18);
                i0Var.t0(objU7);
            } else {
                objU7 = new MenuCartFooterKt$MenuProgressMilestones$4$1(bVar4, null, z18);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf10, (Function2) objU7);
            Boolean boolValueOf11 = Boolean.valueOf(z2);
            boolValueOf = Boolean.valueOf(z16);
            zH3 = i0Var.h(z2) | i0Var.i(q9Var) | i0Var.e(iT) | i0Var.h(z16) | i0Var.e(i3);
            Object objU13 = i0Var.U();
            if (zH3) {
                i4 = i3;
                z3 = z2;
                boolean z110 = z16;
                bool = boolValueOf;
                menuCartFooterKt$MenuProgressMilestones$5$1 = new MenuCartFooterKt$MenuProgressMilestones$5$1(z3, q9Var, iT, z110, i4, h1Var, null);
                z4 = z110;
                i0Var.t0(menuCartFooterKt$MenuProgressMilestones$5$1);
            } else {
                i4 = i3;
                z3 = z2;
                boolean z111 = z16;
                bool = boolValueOf;
                menuCartFooterKt$MenuProgressMilestones$5$1 = new MenuCartFooterKt$MenuProgressMilestones$5$1(z3, q9Var, iT, z111, i4, h1Var, null);
                z4 = z111;
                i0Var.t0(menuCartFooterKt$MenuProgressMilestones$5$1);
            }
            androidx.compose.runtime.j.h(q9Var, boolValueOf11, bool, (Function2) menuCartFooterKt$MenuProgressMilestones$5$1, i0Var);
            objU8 = i0Var.U();
            if (objU8 == w0Var) {
                if (z4) {
                    if (z3) {
                        menuOfferProgressMilestone = menuOfferProgressMilestone4;
                    } else {
                        menuOfferProgressMilestone = menuOfferProgressMilestone4;
                    }
                    z11 = false;
                    objU8 = com.airbnb.lottie.compose.a.c(z11, i0Var);
                } else {
                    menuOfferProgressMilestone = menuOfferProgressMilestone4;
                }
                z11 = true;
                objU8 = com.airbnb.lottie.compose.a.c(z11, i0Var);
            } else {
                menuOfferProgressMilestone = menuOfferProgressMilestone4;
            }
            h1Var2 = (androidx.compose.runtime.h1) objU8;
            Boolean boolValueOf12 = Boolean.valueOf(z3);
            boolValueOf2 = Boolean.valueOf(z4);
            zH4 = i0Var.h(z3) | i0Var.i(q9Var) | i0Var.h(z4) | i0Var.e(i4);
            Object objU14 = i0Var.U();
            if (zH4) {
                int i10 = i4;
                h1Var3 = h1Var2;
                bool2 = boolValueOf2;
                menuCartFooterKt$MenuProgressMilestones$6$1 = new MenuCartFooterKt$MenuProgressMilestones$6$1(z3, q9Var, z4, i10, h1Var3, null);
                i0Var.t0(menuCartFooterKt$MenuProgressMilestones$6$1);
            } else {
                int i11 = i4;
                h1Var3 = h1Var2;
                bool2 = boolValueOf2;
                menuCartFooterKt$MenuProgressMilestones$6$1 = new MenuCartFooterKt$MenuProgressMilestones$6$1(z3, q9Var, z4, i11, h1Var3, null);
                i0Var.t0(menuCartFooterKt$MenuProgressMilestones$6$1);
            }
            androidx.compose.runtime.j.h(q9Var, boolValueOf12, bool2, (Function2) menuCartFooterKt$MenuProgressMilestones$6$1, i0Var);
            if (((Boolean) h1Var3.getValue()).booleanValue()) {
                f5 = 56.0f;
            } else {
                f5 = 40.0f;
            }
            qVarD = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarS2 = androidx.compose.foundation.layout.n2.s(qVarD, f5);
            gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarS2);
            androidx.compose.ui.node.g.N0.getClass();
            bVar5 = bVar3;
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            z5 = z3;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD5, function2);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            Integer numValueOf4 = Integer.valueOf(iHashCode5);
            function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf4, function4);
            function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD6, function5);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(2076021625);
                num2 = null;
                bVar6 = bVar5;
                z6 = false;
                function6 = function5;
                menuOfferProgressMilestone2 = menuOfferProgressMilestone;
                w0Var2 = w0Var;
                function7 = function3;
                p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var, 3510, 1008);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(2076021625);
                num2 = null;
                bVar6 = bVar5;
                z6 = false;
                function6 = function5;
                menuOfferProgressMilestone2 = menuOfferProgressMilestone;
                w0Var2 = w0Var;
                function7 = function3;
                p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var, 3510, 1008);
                i0Var = i0Var;
                i0Var.s(false);
            }
            if (((Number) bVar4.d()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(2076278026);
                androidx.compose.ui.q qVarJ2 = com.google.android.gms.ads.y.j(qVarD, ((Number) bVar4.d()).floatValue());
                androidx.compose.ui.layout.z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar, z6);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarJ2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD6, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function7);
                androidx.activity.a.u(iHashCode6, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function6);
                androidx.compose.runtime.i0 i0Var6 = i0Var;
                p(1.0f, 1.0f, true, 0, false, 0, null, 0, false, false, i0Var6, 3510, 1008);
                i0Var = i0Var6;
                i0Var.s(true);
            } else {
                i0Var.j0(2022594954);
            }
            i0Var.s(z6);
            androidx.compose.animation.core.b bVar8 = bVar6;
            zI = i0Var.i(bVar8);
            objU9 = i0Var.U();
            if (zI) {
                w0Var3 = w0Var2;
                if (objU9 == w0Var3) {
                }
                androidx.compose.ui.q qVarF3 = androidx.compose.foundation.layout.n1.f(qVarD, (Function1) objU9);
                zI2 = i0Var.i(bVar2);
                objU10 = i0Var.U();
                if (zI2) {
                    objU10 = new r8(bVar2, 4);
                    i0Var.t0(objU10);
                } else {
                    objU10 = new r8(bVar2, 4);
                    i0Var.t0(objU10);
                }
                androidx.compose.ui.q qVarH3 = androidx.compose.ui.graphics.i0.h(qVarF3, (Function1) objU10);
                if (z5) {
                    i0Var.j0(2077075284);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar4.Q1(), androidx.compose.foundation.shape.g.f4514a);
                    i0Var.s(z6);
                } else {
                    i0Var.j0(2077075284);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar5.Q1(), androidx.compose.foundation.shape.g.f4514a);
                    i0Var.s(z6);
                }
                androidx.compose.ui.q qVarThen3 = qVarH3.then(qVarD);
                androidx.compose.ui.layout.z0 z0VarD7 = androidx.compose.foundation.layout.r.d(gVar, z6);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarThen3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(r32);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD7, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function7);
                androidx.activity.a.u(iHashCode7, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD8, function6);
                if (z14) {
                    if (z5) {
                    }
                    f6 = i7;
                    f2 = f6 / 100.0f;
                } else {
                    if (z5) {
                    }
                    f6 = i7;
                    f2 = f6 / 100.0f;
                }
                float f14 = f2;
                if (z4 == 0) {
                    z7 = z6;
                } else {
                    z7 = z6;
                }
                if (z14) {
                    if (z17 != 0) {
                        if (menuOfferProgressMilestone2 == menuOfferProgressMilestone6) {
                        }
                        r14 = z6;
                    } else if (z13 != 0) {
                        r14 = 500;
                    }
                    r14 = 250;
                } else {
                    r14 = 500;
                }
                float f15 = i8 / 100.0f;
                if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                q9Var2 = q9Var;
                boolean z26 = z7;
                i5 = q9Var2.f35473k;
                if (i5 > 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (z17 == 0) {
                    numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                } else {
                    numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
                }
                int iOrdinal4 = menuOfferProgressMilestone3.ordinal();
                boolean z27 = q9Var2.f35475m;
                if (menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle) {
                    z10 = true;
                } else {
                    z10 = z6;
                }
                androidx.compose.runtime.i0 i0Var7 = i0Var;
                p(f15, f14, z8, i5, z9, r14, numValueOf2, iOrdinal4, z27, z10, i0Var7, 0, 0);
                i0Var = i0Var7;
                i0Var.s(true);
                i0Var.s(true);
            } else {
                w0Var3 = w0Var2;
            }
            objU9 = new r8(bVar8, 3);
            i0Var.t0(objU9);
            androidx.compose.ui.q qVarF4 = androidx.compose.foundation.layout.n1.f(qVarD, (Function1) objU9);
            zI2 = i0Var.i(bVar2);
            objU10 = i0Var.U();
            if (zI2) {
                objU10 = new r8(bVar2, 4);
                i0Var.t0(objU10);
            } else {
                objU10 = new r8(bVar2, 4);
                i0Var.t0(objU10);
            }
            androidx.compose.ui.q qVarH4 = androidx.compose.ui.graphics.i0.h(qVarF4, (Function1) objU10);
            if (z5) {
                i0Var.j0(2077075284);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z6);
                qVarD = androidx.compose.foundation.p.d(qVarD, wVar6.Q1(), androidx.compose.foundation.shape.g.f4514a);
                i0Var.s(z6);
            } else {
                i0Var.j0(2077075284);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z6);
                qVarD = androidx.compose.foundation.p.d(qVarD, wVar7.Q1(), androidx.compose.foundation.shape.g.f4514a);
                i0Var.s(z6);
            }
            androidx.compose.ui.q qVarThen4 = qVarH4.then(qVarD);
            androidx.compose.ui.layout.z0 z0VarD8 = androidx.compose.foundation.layout.r.d(gVar, z6);
            int iHashCode8 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
            androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarThen4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(r32);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD8, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM8, function7);
            androidx.activity.a.u(iHashCode8, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD9, function6);
            if (z14) {
                if (z5) {
                }
                f6 = i7;
                f2 = f6 / 100.0f;
            } else {
                if (z5) {
                }
                f6 = i7;
                f2 = f6 / 100.0f;
            }
            float f16 = f2;
            if (z4 == 0) {
                z7 = z6;
            } else {
                z7 = z6;
            }
            if (z14) {
                if (z17 != 0) {
                    if (menuOfferProgressMilestone2 == menuOfferProgressMilestone6) {
                    }
                    r14 = z6;
                } else if (z13 != 0) {
                    r14 = 500;
                }
                r14 = 250;
            } else {
                r14 = 500;
            }
            float f17 = i8 / 100.0f;
            if (menuOfferProgressMilestone3 == menuOfferProgressMilestone6) {
                z8 = true;
            } else {
                z8 = z6;
            }
            q9Var2 = q9Var;
            boolean z28 = z7;
            i5 = q9Var2.f35473k;
            if (i5 > 0) {
                z9 = true;
            } else {
                z9 = z6;
            }
            if (z17 == 0) {
                numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
            } else {
                numValueOf2 = Integer.valueOf(AnalyticsEvent.EVENT_TYPE_LIMIT);
            }
            int iOrdinal5 = menuOfferProgressMilestone3.ordinal();
            boolean z29 = q9Var2.f35475m;
            if (menuOfferProgressMilestone3 == MenuOfferProgressMilestone.OneCircle) {
                z10 = true;
            } else {
                z10 = z6;
            }
            androidx.compose.runtime.i0 i0Var8 = i0Var;
            p(f17, f16, z8, i5, z9, r14, numValueOf2, iOrdinal5, z29, z10, i0Var8, 0, 0);
            i0Var = i0Var8;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            q9Var2 = q9Var;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new s8(q9Var2, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static final void r(f9 f9Var, Function0 function0, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function1;
        boolean z2;
        String str;
        boolean z3;
        ?? r12;
        f9 f9Var2 = f9Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1841492824);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(f9Var2) : i0Var.i(f9Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z4 = f9Var2.f34923g;
            r9 r9Var = f9Var2.f34921e;
            u9 u9VarU = u(r9Var, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_x_small), z, z4 || (r9Var instanceof q9));
            boolean z5 = u9VarU.f35704e;
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(20.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            context.getClass();
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, com.facebook.appevents.c.E(context) ? 0.6f : 1.0f);
            qVarE.getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(qVarE, androidx.compose.ui.platform.t1.a(), new androidx.compose.foundation.contextmenu.b(18));
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            if (z5) {
                i0Var.j0(-1887116361);
                z2 = !com.facebook.appevents.c.E((Context) i0Var.k(z2Var));
                i0Var.s(false);
            } else {
                i0Var.j0(1628936190);
                i0Var.s(false);
                z2 = false;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z2) {
                i0Var.j0(1629022561);
                z3 = false;
                str = null;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 35.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.f7014j, i0Var, 468356887), new androidx.compose.ui.graphics.a0(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.25f, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            } else {
                str = null;
                z3 = false;
                i0Var.j0(1604625840);
            }
            i0Var.s(z3);
            androidx.compose.ui.q qVarE2 = androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), u9VarU.f35703d, fVarD, false, 0L, 0L, 24);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.p.d(qVarE2, wVar.Q1(), fVarD));
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(kc.k(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, f34866a, 2)), 1.0f), 6.0f, 6.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            f9Var2 = f9Var;
            String str2 = f9Var2.f34920d;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = str;
            }
            if (str2 == null) {
                i0Var.j0(-1546412266);
                r12 = 0;
            } else {
                r12 = 0;
                i0Var.j0(-1546412265);
                e(str2, i0Var, 0);
            }
            i0Var.s(r12);
            q9 q9Var = r9Var instanceof q9 ? (q9) r9Var : str;
            if (q9Var == 0) {
                i0Var.j0(-1546227289);
            } else {
                i0Var.j0(-1546227288);
                o(q9Var, i0Var, r12);
            }
            i0Var.s(r12);
            n9 n9Var = r9Var instanceof n9 ? (n9) r9Var : str;
            if (n9Var == 0) {
                i0Var.j0(-1546090424);
            } else {
                i0Var.j0(-1546090423);
                g(n9Var, i0Var, r12);
            }
            i0Var.s(r12);
            function1 = function0;
            s(f9Var2, function1, i0Var, i3 & 126);
            i0Var.s(true);
            i0Var.s(true);
            n(androidx.compose.foundation.layout.w.f3660a, r9Var, i0Var, 6);
            i0Var.s(true);
        } else {
            function1 = function0;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(f9Var2, function1, z, qVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v59 */
    public static final void s(f9 f9Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        int i3;
        float f2;
        float f3;
        long jK;
        ?? r6;
        String str;
        ?? r2;
        androidx.compose.ui.q qVarD;
        long jY1;
        androidx.compose.ui.n nVar;
        Object obj;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(591420224);
        int i4 = (i2 & 6) == 0 ? i2 | ((i2 & 8) == 0 ? i0Var4.g(f9Var) : i0Var4.i(f9Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var4.i(function0) ? 32 : 16;
        }
        if (i0Var4.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z = f9Var.f34923g;
            String str2 = f9Var.b;
            int i5 = f9Var.f34918a;
            r9 r9Var = f9Var.f34921e;
            u9 u9VarU = u(r9Var, kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.spacing_x_small), false, z || (r9Var instanceof q9));
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var4.k(androidx.compose.ui.platform.i1.f8066h);
            View view = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var4.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU == obj2) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var4.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            float fV0 = dVar.v0(6.0f);
            Integer numValueOf = Integer.valueOf(f9Var.f34924h);
            boolean zD = ((i4 & 14) == 4 || ((i4 & 8) != 0 && i0Var4.i(f9Var))) | i0Var4.d(fV0) | i0Var4.i(bVar);
            Object objU2 = i0Var4.U();
            if (zD || objU2 == obj2) {
                objU2 = new MenuCartFooterKt$MenuStandardCartFooterContent$1$1(f9Var, fV0, bVar, null);
                i0Var4.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var4, numValueOf, (Function2) objU2);
            String strW = in.swiggy.android.widget.instamart.grid.di.a.w(str2 == null || StringsKt.T(str2) ? in.swiggy.android.compose.menu.b.menu_cart_crouton_item_added : in.swiggy.android.compose.menu.b.menu_cart_crouton_item, i0Var4, i5);
            String strB0 = "";
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_cart_crouton_content_description, new Object[]{Integer.valueOf(i5), strW, str2 == null ? "" : str2}, i0Var4);
            p9 p9Var = p9.f35365a;
            if (r9Var.equals(p9Var)) {
                i3 = i4;
            } else {
                if (r9Var instanceof o9) {
                    strB0 = ((o9) r9Var).f35330a;
                } else if (r9Var instanceof m9) {
                    strB0 = ((m9) r9Var).f35247a;
                } else if (r9Var instanceof q9) {
                    q9 q9Var = (q9) r9Var;
                    List listJ = kotlin.collections.a0.j(q9Var.f35464a, q9Var.b);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listJ) {
                        int i6 = i4;
                        if (!StringsKt.T((String) obj3)) {
                            arrayList.add(obj3);
                        }
                        i4 = i6;
                    }
                    i3 = i4;
                    strB0 = CollectionsKt.b0(arrayList, ". ", null, null, null, 62);
                } else {
                    i3 = i4;
                    if (r9Var instanceof l9) {
                        l9 l9Var = (l9) r9Var;
                        ArrayList arrayListS = CollectionsKt.S(kotlin.collections.a0.j(l9Var.f35206a, l9Var.b));
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : arrayListS) {
                            if (!StringsKt.T((String) obj4)) {
                                arrayList2.add(obj4);
                            }
                        }
                        strB0 = CollectionsKt.b0(arrayList2, ". ", null, null, null, 62);
                    } else if (!(r9Var instanceof n9)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                }
                i3 = i4;
            }
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.compose.menu.c.action_menu_cart_crouton);
            boolean zI = i0Var4.i(view) | ((i3 & 112) == 32);
            Object objU3 = i0Var4.U();
            if (zI || objU3 == obj2) {
                objU3 = new t8(0, view, function0);
                i0Var4.t0(objU3);
            }
            Function0 function1 = (Function0) objU3;
            boolean z2 = r9Var instanceof o9;
            TextColor textColor = z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            TextColor textColor2 = z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            String str3 = f9Var.f34920d;
            boolean z3 = str3 == null || StringsKt.T(str3);
            boolean z4 = r9Var instanceof m9;
            TextColor textColor3 = textColor;
            if (z4 || z2) {
                f2 = 16.0f;
                f3 = 16.0f;
            } else {
                f2 = 16.0f;
                if (r9Var instanceof q9) {
                    f3 = !z3 ? 14.0f : 18.0f;
                } else {
                    r9Var.equals(p9Var);
                    f3 = 20.0f;
                }
            }
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, f34866a, 2);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.animation.o.j(nVar2, w1VarI, 2), 1.0f);
            float f4 = u9VarU.f35701a;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, f4, u9VarU.b, f4, u9VarU.f35702c);
            boolean zI2 = i0Var4.i(bVar);
            Object objU4 = i0Var4.U();
            if (zI2 || objU4 == obj2) {
                objU4 = new r8(bVar, 1);
                i0Var4.t0(objU4);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.n1.f(qVarN, (Function1) objU4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.foundation.shape.g.b(f2), false, 0L, 0L, 24), androidx.compose.foundation.shape.g.b(f2));
            if (f9Var.f34922f) {
                i0Var4.j0(1419252263);
                i0Var4.j0(468356887);
                jK = com.airbnb.lottie.compose.a.D(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var4.j0(1419253288);
                i0Var4.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var4.s(false);
                jK = wVar.k();
                i0Var4.s(false);
            }
            float f5 = f3;
            long j2 = jK;
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.d(qVarA, j2, u0Var), "cart_fab");
            boolean zG = i0Var4.g(strB0) | i0Var4.g(strZ);
            Object objU5 = i0Var4.U();
            if (zG || objU5 == obj2) {
                objU5 = new t7(11, strB0, strZ);
                i0Var4.t0(objU5);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU5), false, null, null, null, function1, 15);
            boolean zG2 = i0Var4.g(strA) | i0Var4.g(function1);
            Object objU6 = i0Var4.U();
            if (zG2 || objU6 == obj2) {
                r6 = 0;
                objU6 = new u8(0, strA, function1);
                i0Var4.t0(objU6);
            } else {
                r6 = 0;
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarK, r6, (Function1) objU6);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var4, r6);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function4);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf2, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function7);
            m9 m9Var = z4 ? (m9) r9Var : null;
            if (m9Var == null) {
                i0Var4.j0(104204482);
                i0Var4.s(false);
            } else {
                i0Var4.j0(104204483);
                f(m9Var, i0Var4, 0);
                i0Var4.s(false);
            }
            o9 o9Var = z2 ? (o9) r9Var : null;
            if (o9Var != null) {
                str = o9Var.f35330a;
                if (StringsKt.T(str)) {
                    str = null;
                }
            } else {
                str = null;
            }
            if (str == null) {
                i0Var4.j0(104385398);
                r2 = 0;
            } else {
                r2 = 0;
                i0Var4.j0(104385399);
                k(str, i0Var4, 0);
            }
            i0Var4.s(r2);
            androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
            if (z2) {
                i0Var4.j0(104562626);
                i0Var4.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var4.s(r2);
                qVarD = androidx.compose.foundation.p.d(nVar2, wVar2.t(), u0Var);
                i0Var4.s(r2);
            } else {
                i0Var4.j0(104775968);
                i0Var4.s(r2);
                qVarD = nVar2;
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(qVarE2.then(qVarD), f2, f5);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var4, r2);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarL);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var4, function5, i0Var4, function6);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function7);
            androidx.compose.ui.q qVarE3 = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var4, 48);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarE3);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var4, function5, i0Var4, function6);
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function7);
            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.j2.a(nVar2, 1.0f);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var4, 48);
            int iHashCode4 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarA2);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA2, function3);
            androidx.compose.runtime.j.r(i0Var4, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var4, function5, i0Var4, function6);
            androidx.compose.runtime.j.r(i0Var4, qVarD5, function7);
            String str4 = i5 + " " + strW;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            Object objU7 = i0Var4.U();
            if (objU7 == obj2) {
                objU7 = new a8(5);
                i0Var4.t0(objU7);
            }
            com.facebook.internal.x.g(str4, textStyleV2, textColor3, androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU7), 1, null, 0, false, null, false, null, null, null, i0Var4, 24624, 0, 8160);
            androidx.compose.runtime.i0 i0Var5 = i0Var4;
            String str5 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            if (str5 == null) {
                i0Var5.j0(1440744358);
                i0Var5.s(false);
                obj = obj2;
                nVar = nVar2;
                i0Var3 = i0Var5;
            } else {
                i0Var5.j0(1440744359);
                androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 2.0f, 14.0f);
                if (z2) {
                    i0Var5.j0(-2123499207);
                    i0Var5.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var5.s(false);
                    jY1 = wVar3.X1();
                    i0Var5.s(false);
                } else {
                    i0Var5.j0(-2123496770);
                    i0Var5.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var5.s(false);
                    jY1 = wVar4.Y1();
                    i0Var5.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarP, jY1, u0Var), i0Var5, 0);
                Object objU8 = i0Var5.U();
                if (objU8 == obj2) {
                    objU8 = new a8(6);
                    i0Var5.t0(objU8);
                }
                androidx.compose.ui.q qVarA3 = androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU8);
                nVar = nVar2;
                obj = obj2;
                com.facebook.internal.x.g(str5, textStyleV2, textColor3, qVarA3, 1, null, 0, false, null, false, null, null, null, i0Var5, 24624, 0, 8160);
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                String str6 = f9Var.f34919c;
                if (str6 == null || StringsKt.T(str6)) {
                    str6 = null;
                }
                if (str6 == null) {
                    i0Var6.j0(-1403269499);
                    i0Var2 = i0Var6;
                } else {
                    i0Var6.j0(-1403269498);
                    if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                    }
                    com.facebook.internal.x.g(str6, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor2, androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var6, 1597488, 384, 4000);
                    i0Var2 = i0Var6;
                }
                i0Var2.s(false);
                i0Var2.s(false);
                i0Var3 = i0Var2;
            }
            i0Var3.s(true);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.ui.n nVar3 = nVar;
            androidx.compose.foundation.layout.i2 i2VarA3 = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var3, 48);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA3, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM5, function4);
            androidx.activity.a.u(iHashCode5, i0Var3, function5, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD6, function7);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.compose.menu.c.menu_cart_crouton_view_cart);
            Object objU9 = i0Var3.U();
            if (objU9 == obj) {
                objU9 = new a8(7);
                i0Var3.t0(objU9);
            }
            androidx.compose.runtime.i0 i0Var7 = i0Var3;
            com.facebook.internal.x.g(strA2, textStyleV2, textColor3, androidx.compose.ui.semantics.r.a(nVar3, (Function1) objU9), 1, null, 0, false, null, false, null, null, null, i0Var7, 24624, 0, 8160);
            in.swiggy.android.dls.icon.compose.b bVar2 = androidx.transition.h.f12101d;
            if (bVar2 == null) {
                bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar2;
            }
            androidx.compose.runtime.i0 i0Var8 = i0Var7;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.layout.k.o(nVar3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), z2 ? IconColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, false, i0Var8, 432, 16);
            i0Var8.s(true);
            i0Var8.s(true);
            i0Var8.s(true);
            i0Var8.s(true);
            i0Var = i0Var8;
        } else {
            i0Var4.c0();
            i0Var = i0Var4;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(f9Var, function0, i2, 20);
        }
    }

    public static final int t(int i2, int i3) {
        return (int) Math.ceil((Math.abs(i3 - i2) / 100.0f) * 250.0f);
    }

    public static final u9 u(r9 r9Var, float f2, boolean z, boolean z2) {
        return z2 ? new u9(4.0f, 4.0f, 20.0f, 10.0f, !z) : new u9(f2, f2, 6.0f, 32.0f, false);
    }
}
