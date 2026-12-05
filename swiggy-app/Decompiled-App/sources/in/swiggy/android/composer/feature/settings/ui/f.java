package in.swiggy.android.composer.feature.settings.ui;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static final void a(boolean z, Function0 function0, Function0 function1, m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-86481942);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new SettingsScreenKt$AccountDeletionSection$1$1(z, function1, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, boolValueOf, (Function2) objU);
            if (z) {
                i0Var.j0(597191207);
                j(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.account_deletion), i0Var, 0);
                boolean z3 = (i3 & 112) == 32;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(19, function0);
                    i0Var.t0(objU2);
                }
                c((Function0) objU2, i0Var, 0);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                f(32.0f, 0, 0, i0Var);
            } else {
                i0Var.j0(586718136);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.b(z, function0, function1, i2, 1);
        }
    }

    public static final void b(List list, Function2 function2, m mVar, int i2) {
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1016512686);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, n.b);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1078617180);
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.composer.feature.settings.ui.state.a aVar = (in.swiggy.android.composer.feature.settings.ui.state.a) obj;
                String str = aVar.f38886a;
                boolean z = aVar.b;
                boolean zG = ((i3 & 112) == 32) | i0Var.g(aVar);
                Object objU = i0Var.U();
                if (zG || objU == l.f6605a) {
                    objU = new l0(21, function2, aVar);
                    i0Var.t0(objU);
                }
                l(str, z, (Function1) objU, i0Var, 0);
                if (i4 != list.size() - 1) {
                    i0Var.j0(1361915655);
                    e(i0Var, 0);
                } else {
                    i0Var.j0(1343728048);
                }
                i0Var.s(false);
                i4 = i5;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(list, function2, i2, 22);
        }
    }

    public static final void c(Function0 function0, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1486194239);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            long jO0 = com.google.android.gms.dynamite.f.o0(16);
            com.google.android.gms.dynamite.f.M(jO0);
            long jF0 = com.google.android.gms.dynamite.f.F0(1095216660480L & jO0, o.c(jO0) * (-0.015f));
            q qVarO = k.o(p.d(n2.w(n2.e(n.b, 1.0f), null, 3), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 4);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(20, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(qVarO, false, null, null, null, (Function0) objU, 15);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.delete_account);
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1367e;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(strA, null, wVar.T0(), jO0, null, jF0, null, com.google.android.gms.dynamite.f.o0(20), 0, false, 0, 0, null, b1Var, false, i0Var, 3072, 6, 195442);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 2);
        }
    }

    public static final void d(String str, m mVar, int i2) {
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1580903859);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarN = k.n(p.d(n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f, 16.0f, 48.0f, 16.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1366d;
            in.swiggy.android.commons.utils.c.p(str, n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.ui.graphics.i0.c(4286480524L), com.google.android.gms.dynamite.f.o0(14), null, 0L, null, com.google.android.gms.dynamite.f.o0(17), 0, false, 0, 0, null, b1Var, false, i0Var, (i3 & 14) | 3504, 6, 195568);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 4);
        }
    }

    public static final void e(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-830853667);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            r.a(p.d(k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(n2.g(n.b, 1.0f), 1.0f)), androidx.compose.ui.graphics.i0.c(4293454574L), androidx.compose.ui.graphics.i0.b), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 16);
        }
    }

    public static final void f(float f2, int i2, int i3, m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1222805549);
        int i4 = (((i3 & 1) == 0 && i0Var.d(f2)) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                int i5 = i3 & 1;
            } else if ((i3 & 1) != 0) {
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                f2 = 8.0f;
            }
            i0Var.t();
            r.a(p.d(n2.e(n2.g(n.b, f2), 1.0f), androidx.compose.ui.graphics.i0.c(4294243573L), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.b(f2, i2, i3);
        }
    }

    public static final void g(Function0 function0, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(13728666);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            long jO0 = com.google.android.gms.dynamite.f.o0(16);
            com.google.android.gms.dynamite.f.M(jO0);
            long jF0 = com.google.android.gms.dynamite.f.F0(1095216660480L & jO0, o.c(jO0) * (-0.015f));
            n nVar = n.b;
            q qVarN = k.n(p.d(n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f, 14.0f, 16.0f, 14.0f);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(21, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(qVarN, false, null, null, null, (Function0) objU, 15);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function6);
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, function2);
            j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            j.r(i0Var, qVarD2, function6);
            in.swiggy.android.commons.utils.c.p(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.hidden_restaurants_title), null, androidx.compose.ui.graphics.i0.c(4282270034L), jO0, null, jF0, null, com.google.android.gms.dynamite.f.o0(20), 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1367e, false, i0Var, 3456, 6, 195442);
            in.swiggy.android.commons.utils.c.p(IconTextView.r(10), null, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape100_75), in.swiggy.android.composer.common.g.l(i0Var, 13), null, 0L, null, 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f, false, i0Var, 0, 0, 196594);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 3);
        }
    }

    public static final void h(Function0 function0, m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-45370621);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            j(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.hidden_restaurants_header), i0Var, 0);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(18, function0);
                i0Var.t0(objU);
            }
            g((Function0) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 1);
        }
    }

    public static final void i(String str, Function0 function0, Function0 function1, m mVar, int i2) {
        str.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-674480420);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.recommendations_and_reminder, new Object[]{str}, i0Var);
            String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.keep_this_on_to_receive_relevant_offer_recommendation, new Object[]{str}, i0Var);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.keep_it_on);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.no_turn_off);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(22, function1);
                i0Var.t0(objU);
            }
            Function0 function2 = (Function0) objU;
            boolean z2 = (i3 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(23, function0);
                i0Var.t0(objU2);
            }
            in.swiggy.android.nux.fragments.b.a(strZ, strZ2, strA, strA2, function2, (Function0) objU2, false, null, null, null, i0Var, 0, 960);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, function0, function1, i2, 12);
        }
    }

    public static final void j(String str, m mVar, int i2) {
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1677123145);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarO = k.o(p.d(n2.w(n2.e(n.b, 1.0f), null, 3), androidx.compose.ui.graphics.i0.c(4294243573L), androidx.compose.ui.graphics.i0.b), 16.0f, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 4);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            g.N0.getClass();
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
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1366d;
            in.swiggy.android.commons.utils.c.p(upperCase, null, androidx.compose.ui.graphics.i0.c(4285033336L), com.google.android.gms.dynamite.f.o0(12), null, com.google.android.gms.dynamite.f.n0(0.8d), null, com.google.android.gms.dynamite.f.o0(13), 0, false, 0, 0, null, b1Var, false, i0Var, 12586368, 6, 195442);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 5);
        }
    }

    public static final void k(final in.swiggy.android.composer.feature.settings.ui.state.e eVar, final Function2 function2, final Function1 function1, final Function0 function0, final Function0 function3, final Function0 function4, final Function1 function5, final Function0 function6, final Function0 function7, final Function0 function8, final Function0 function9, final boolean z, final ThemeType themeType, m mVar, int i2) {
        boolean z2;
        eVar.getClass();
        function2.getClass();
        function1.getClass();
        function0.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1085731277);
        int i3 = i2 | (i0Var.i(eVar) ? 4 : 2) | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function5) ? 1048576 : 524288) | (i0Var.i(function6) ? 8388608 : 4194304) | (i0Var.i(function7) ? 67108864 : 33554432) | (i0Var.i(function8) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, ((306783379 & i3) == 306783378 && ((((i0Var.i(function9) ? (char) 4 : (char) 2) | (i0Var.h(z) ? SafeJsonPrimitive.NULL_CHAR : (char) 16)) | (i0Var.e(themeType == null ? -1 : themeType.ordinal()) ? 256 : 128)) & 147) == 146) ? false : true)) {
            Context baseContext = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            baseContext.getClass();
            while (true) {
                z2 = baseContext instanceof AppCompatActivity;
                if (z2 || !(baseContext instanceof ContextWrapper)) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                baseContext.getClass();
            }
            final AppCompatActivity appCompatActivity = z2 ? (AppCompatActivity) baseContext : null;
            u.b(n2.f3607c, null, 0L, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(691912567, new Function2() { // from class: in.swiggy.android.composer.feature.settings.ui.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    in.swiggy.android.composer.feature.settings.ui.state.a aVar;
                    Object next;
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        q qVarK = z2.k(f2.g(n.b, f2.f(i0Var2), true));
                        a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
                        g.N0.getClass();
                        Function0 function10 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function10);
                        } else {
                            i0Var2.w0();
                        }
                        j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        in.swiggy.android.composer.feature.settings.ui.state.e eVar2 = eVar;
                        in.swiggy.android.composer.feature.settings.ui.state.d dVar = eVar2.b;
                        in.swiggy.android.composer.feature.settings.ui.state.b bVar = eVar2.f38899c;
                        if (dVar != null) {
                            i0Var2.j0(592170950);
                            f.j(dVar.f38895a, i0Var2, 0);
                            f.d(dVar.b, i0Var2, 0);
                            f.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 1, i0Var2);
                            f.b(dVar.f38896c, function2, i0Var2, 0);
                        } else {
                            i0Var2.j0(588390965);
                        }
                        i0Var2.s(false);
                        in.swiggy.android.composer.feature.settings.ui.state.c cVar = eVar2.f38898a;
                        if (cVar != null) {
                            i0Var2.j0(592761779);
                            f.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 1, i0Var2);
                            f.d(cVar.b, i0Var2, 0);
                        } else {
                            i0Var2.j0(588390965);
                        }
                        i0Var2.s(false);
                        if (z) {
                            i0Var2.j0(592954289);
                            f.h(function6, i0Var2, 0);
                        } else {
                            i0Var2.j0(588390965);
                        }
                        i0Var2.s(false);
                        f.a(bVar != null ? bVar.f38891d : false, function4, function3, i0Var2, 0);
                        i0Var2.s(true);
                        if (dVar != null) {
                            Iterator it = dVar.f38896c.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!((in.swiggy.android.composer.feature.settings.ui.state.a) next).f38888d);
                            aVar = (in.swiggy.android.composer.feature.settings.ui.state.a) next;
                        } else {
                            aVar = null;
                        }
                        List list = dVar != null ? dVar.f38897d : null;
                        w0 w0Var = l.f6605a;
                        if (aVar != null) {
                            String str = aVar.f38887c;
                            i0Var2.j0(1221230177);
                            Function1 function11 = function1;
                            if (list == null || !list.contains(str)) {
                                i0Var2.j0(1221506635);
                                String str2 = aVar.f38886a;
                                boolean zG = i0Var2.g(function11) | i0Var2.g(aVar);
                                Object objU = i0Var2.U();
                                if (zG || objU == w0Var) {
                                    objU = new in.swiggy.android.composer.feature.referral.ui.n(6, function11, aVar);
                                    i0Var2.t0(objU);
                                }
                                f.i(str2, (Function0) objU, function0, i0Var2, 0);
                                i0Var2.s(false);
                            } else {
                                i0Var2.j0(1221383069);
                                i0Var2.s(false);
                                function11.invoke(str);
                            }
                        } else {
                            i0Var2.j0(1215804619);
                        }
                        i0Var2.s(false);
                        AppCompatActivity appCompatActivity2 = appCompatActivity;
                        ThemeType themeType2 = themeType;
                        Function0 function12 = function9;
                        if (bVar == null || !bVar.f38889a || appCompatActivity2 == null) {
                            if (bVar == null || !bVar.b || appCompatActivity2 == null) {
                                i0Var2.j0(1215804619);
                            } else {
                                i0Var2.j0(1224083200);
                                Lifecycle.State state = ((LifecycleOwner) i0Var2.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle().getState();
                                boolean zE = i0Var2.e(state.ordinal()) | i0Var2.i(appCompatActivity2) | i0Var2.i(eVar2) | i0Var2.e(themeType2.ordinal());
                                Function0 function13 = function7;
                                boolean zG2 = i0Var2.g(function13) | zE | i0Var2.g(function12);
                                Object objU2 = i0Var2.U();
                                if (zG2 || objU2 == w0Var) {
                                    SettingsScreenKt$SettingsScreen$1$4$1 settingsScreenKt$SettingsScreen$1$4$1 = new SettingsScreenKt$SettingsScreen$1$4$1(state, appCompatActivity2, eVar2, themeType2, function13, function12, null);
                                    i0Var2.t0(settingsScreenKt$SettingsScreen$1$4$1);
                                    objU2 = settingsScreenKt$SettingsScreen$1$4$1;
                                }
                                j.g(i0Var2, "alertdialog", (Function2) objU2);
                            }
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(1222043834);
                            Lifecycle.State state2 = ((LifecycleOwner) i0Var2.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle().getState();
                            boolean zE2 = i0Var2.e(state2.ordinal()) | i0Var2.i(eVar2) | i0Var2.i(appCompatActivity2) | i0Var2.e(themeType2.ordinal());
                            Function1 function14 = function5;
                            boolean zG3 = zE2 | i0Var2.g(function14) | i0Var2.g(function12);
                            Function0 function15 = function8;
                            boolean zG4 = i0Var2.g(function15) | zG3;
                            Object objU3 = i0Var2.U();
                            if (zG4 || objU3 == w0Var) {
                                SettingsScreenKt$SettingsScreen$1$3$1 settingsScreenKt$SettingsScreen$1$3$1 = new SettingsScreenKt$SettingsScreen$1$3$1(state2, eVar2, appCompatActivity2, themeType2, function15, function14, function12, null);
                                i0Var2.t0(settingsScreenKt$SettingsScreen$1$3$1);
                                objU3 = settingsScreenKt$SettingsScreen$1$3$1;
                            }
                            j.g(i0Var2, "deletedialog", (Function2) objU3);
                            i0Var2.s(false);
                        }
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1572870, 62);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(eVar, function2, function1, function0, function3, function4, function5, function6, function7, function8, function9, z, themeType, i2);
        }
    }

    public static final void l(String str, boolean z, Function1 function1, m mVar, int i2) {
        str.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-763146244);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            q qVarK = k.k(p.d(n2.w(n2.e(n.b, 1.0f), null, 3), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            in.swiggy.android.commons.utils.c.p(str, h.h(i0Var, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, true), androidx.compose.ui.graphics.i0.c(4282270034L), com.google.android.gms.dynamite.f.o0(16), null, 0L, null, com.google.android.gms.dynamite.f.o0(18), 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1367e, false, i0Var, (i3 & 14) | 3456, 6, 195568);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                objU = new androidx.compose.foundation.selection.h(3, function1, z);
                i0Var.t0(objU);
            }
            Function0 function2 = (Function0) objU;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.composer.common.g.c(z, function2, 0L, 0L, wVar.T0(), 0L, null, null, i0Var, (i3 >> 3) & 14, 236);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(str, z, function1, i2, 5);
        }
    }

    public static final void m(int i2, m mVar, q qVar, String str, Function1 function1, boolean z) {
        i0 i0Var;
        qVar.getClass();
        str.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1159397420);
        int i3 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.g(str) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.i(function1) ? 2048 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarD = p.d(n2.w(n2.e(qVar, 1.0f), null, 3), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, h.h(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d, 1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var2, ((i3 >> 3) & 14) | 432, 0, 8176);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objU = i0Var2.U();
            if (z2 || objU == l.f6605a) {
                objU = new androidx.compose.foundation.selection.h(2, function1, z);
                i0Var2.t0(objU);
            }
            i0Var2.j0(468356887);
            w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            in.swiggy.android.composer.common.g.c(z, (Function0) objU, 0L, 0L, wVar.T0(), 0L, new androidx.compose.ui.unit.g(44.0f), new androidx.compose.ui.unit.g(26.0f), i0Var2, ((i3 >> 6) & 14) | 14155776, 44);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar, str, z, function1, i2);
        }
    }
}
