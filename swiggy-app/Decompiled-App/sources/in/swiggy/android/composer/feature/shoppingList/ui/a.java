package in.swiggy.android.composer.feature.shoppingList.ui;

import android.content.Context;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.dls.icon.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38915a = new androidx.compose.runtime.internal.f(new yf(17), false, 1704135309);

    public static final void a(Icon icon, m mVar, int i2) {
        int i3;
        icon.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(520122569);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.e(icon.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            n nVar = n.b;
            q qVarA = androidx.compose.ui.draw.n.a(nVar, fVar);
            long j2 = a0.f7009e;
            q qVarF = p.f(qVarA, 0.5f, a0.c(0.5f, j2, 14), fVar);
            long jC = a0.c(0.2f, j2, 14);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarD = p.d(qVarF, jC, u0Var);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            q qVarK = androidx.compose.foundation.layout.k.k(p.d(p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.k(p.c(nVar, new t0(kotlin.collections.a0.j(new a0(a0.f7014j), new a0(a0.c(0.4f, j2, 14))), null, 9205357640488583168L, 100.0f, 0), null, 6), 8.0f), fVar), 0.5f, a0.c(0.5f, j2, 14), fVar), j2, u0Var), 6.0f);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(icon.getResId(), i0Var, 0);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            p.a(cVarA0, null, androidx.compose.foundation.layout.c.a(1.0f, n2.o(nVar, 24.0f), false), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.M1(), 5), i0Var, 440, 56);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(icon, i2, 9);
        }
    }

    public static final void b(String str, m mVar, int i2) {
        int i3;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1825513749);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(1076531830);
            g0 g0Var = (g0) i0Var.k(l0.f44793a);
            i0Var.s(false);
            b1 b1Var = g0Var.s;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            com.facebook.appevents.codeless.i.a(str, null, b1.b(b1Var, wVar.f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 0, null, 0, false, i0Var, i3 & 14, AnalyticsEvent.EVENT_TYPE_LIMIT);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.b(str, i2, 2);
        }
    }

    public static final void c(final q qVar, final String str, Icon icon, final String str2, final long j2, final Function0 function0, m mVar, final int i2) {
        final Icon icon2;
        icon.getClass();
        str2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1245484535);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(str2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            q qVarD = in.swiggy.android.composer.utils.a.d(qVar, str);
            i0Var.j0(49132942);
            z2 z2Var = y.f44895a;
            x xVar = (x) i0Var.k(z2Var);
            i0Var.s(false);
            xVar.getClass();
            q qVarG = n2.g(androidx.compose.ui.draw.n.e(qVarD, 2.0f, androidx.compose.foundation.shape.g.b(16.0f), false, a0.c(0.04f, in.swiggy.android.dls.compose.theme.a.Y, 14), 0L, 20), 110.0f);
            i0Var.j0(49132942);
            x xVar2 = (x) i0Var.k(z2Var);
            i0Var.s(false);
            xVar2.getClass();
            q qVarA = androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.b(16.0f));
            boolean z = (458752 & i3) == 131072;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(27, function0);
                i0Var.t0(objU);
            }
            q qVarC = p.c(p.k(qVarA, false, null, null, null, (Function0) objU, 15), new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(220.0f)) & 4294967295L), null, kotlin.collections.a0.j(new a0(j2), new a0(a0.f7009e))), null, 6);
            long jC = a0.c(0.05f, androidx.compose.ui.graphics.i0.c(1095250611213L), 14);
            i0Var.j0(49132942);
            x xVar3 = (x) i0Var.k(z2Var);
            i0Var.s(false);
            xVar3.getClass();
            q qVarK = androidx.compose.foundation.layout.k.k(p.f(qVarC, 1.0f, jC, androidx.compose.foundation.shape.g.b(16.0f)), 16.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            k0 k0Var = n2.f3607c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, k0Var);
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
            icon2 = icon;
            a(icon2, i0Var, 6);
            b(str2, i0Var, (i3 >> 9) & 14);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            icon2 = icon;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, icon2, str2, j2, function0, i2) { // from class: in.swiggy.android.composer.feature.shoppingList.ui.c
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Icon f38919c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f38920d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f38921e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f38922f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(25009);
                    a.c(this.f38918a, this.b, this.f38919c, this.f38920d, this.f38921e, this.f38922f, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(in.swiggy.android.composer.feature.shoppingList.data.b bVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, m mVar, int i2) {
        bVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1026129350);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0.f7014j, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, function0, false, com.facebook.appevents.c.E((Context) i0Var.k(z2Var)), androidx.compose.runtime.internal.g.d(707083574, new in.swiggy.android.composer.feature.appBlocking.ui.a(((Context) i0Var.k(z2Var)).getResources(), bVar, function1, function2, function3), i0Var), i0Var, ((i3 << 12) & 458752) | 100666752, 83);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(bVar, function0, function1, function2, function3, i2, 15);
        }
    }

    public static final void e(boolean z, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1432735785);
        if ((i3 & 48) == 0) {
            i4 = (i0Var.e(i2) ? 32 : 16) | i3;
        } else {
            i4 = i3;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            u.b(androidx.compose.foundation.layout.c.j(n2.f3607c, new n0()), null, a0.f7009e, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(275132517, new in.swiggy.android.compose.search.screen.a0(z, ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources(), i2), i0Var), i0Var, 1573248, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(z, i2, i3);
        }
    }
}
