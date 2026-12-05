package in.swiggy.android.widget.restaurant.license.compose;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.pagination.compose.f;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f77312a = i0.b(637666828);
    public static final long b = i0.c(4291085508L);

    public static final void a(String str, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1874973877);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.c0();
        } else {
            if (StringsKt.T(str)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(str, i2, 3);
                    return;
                }
                return;
            }
            n nVar = n.b;
            q qVarO = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
            g.N0.getClass();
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
            r.a(p.d(n2.o(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 5.0f), b, androidx.compose.foundation.shape.g.f4514a), i0Var, 0);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8176);
            i0Var.s(true);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new f(str, i2, 4);
        }
    }

    public static final void b(final in.swiggy.android.widget.restaurant.license.compose.kit.b bVar, m mVar, final int i2) {
        int i3;
        final int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(895020935);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i5 = 0;
        if (!i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i4 = 1;
            i0Var.c0();
        } else {
            if (!bVar.b) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.license.compose.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    c.b(bVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    c.b(bVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(23);
                i0Var.t0(objU);
            }
            n nVar = n.b;
            q qVarB = androidx.compose.ui.semantics.r.b(nVar, true, (Function1) objU);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarB);
            g.N0.getClass();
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
            x.g(bVar.f77326c, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var.j0(-1250049460);
            Iterator it = bVar.f77327d.iterator();
            while (it.hasNext()) {
                a((String) it.next(), i0Var, 0);
            }
            i0Var.s(false);
            n1.a(i0Var, n2.g(nVar, 16.0f));
            c(i0Var, 0);
            i4 = 1;
            i0Var.s(true);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.license.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            c.b(bVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            c.b(bVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-394407904);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            q qVarG = n2.g(n2.e(n.b, 1.0f), 0.5f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            n1.a(i0Var, p.d(qVarG, wVar.w1(), i0.b));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 13);
        }
    }

    public static final void d(String str, String str2, m mVar, int i2) {
        String str3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-409947758);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(22);
                i0Var.t0(objU);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarE, true, (Function1) objU);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6889l, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarB);
            g.N0.getClass();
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
            coil.compose.l.a(str, null, n2.p(nVar, 68.0f, 33.0f), null, null, o.b, null, i0Var, (i3 & 14) | 1573296, 952);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            str3 = str2;
            x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, k.o(new r1(1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 2, null, 2, false, null, false, null, null, null, i0Var, ((i3 >> 3) & 14) | 1597872, 0, 8096);
            i0Var.s(true);
        } else {
            str3 = str2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, 7, str, str3);
        }
    }

    public static final void e(String str, Function0 function0, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-196060506);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            n nVar = n.b;
            q qVarI = p.i(h.l(nVar, 12.0f, i0Var, nVar, 1.0f), new androidx.compose.foundation.interaction.l(), null, false, null, null, function0, 28);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarI);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            p.a(com.google.android.play.core.appupdate.b.A0(a.ic_report_issue_icon, i0Var, 0), null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.s(nVar, 6.0f));
            i0Var = i0Var;
            x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8096);
            n1.a(i0Var, n2.s(nVar, 6.0f));
            p.a(com.google.android.play.core.appupdate.b.A0(a.ic_report_issue_right_arrow, i0Var, 0), null, n2.p(nVar, 6.0f, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            x0.u(i0Var, true, nVar, 12.0f, i0Var);
            c(i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str, function0, i2, 5);
        }
    }

    public static final void f(in.swiggy.android.widget.restaurant.license.compose.kit.b bVar, q qVar, Function0 function0, m mVar, int i2) {
        q qVar2;
        bVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1054925849);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | 48 | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(1017127017);
            i0Var.s(false);
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            long jB = i0.b(bVar.f77325a);
            u0 u0Var = i0.b;
            q qVarO = k.o(p.d(qVarE, jB, u0Var), 16.0f, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
            g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            b(bVar, i0Var, i3 & 14);
            if (bVar.f77328e) {
                i0Var.j0(368664532);
                e(bVar.f77329f, function0, i0Var, (i3 >> 3) & 112);
            } else {
                i0Var.j0(364931667);
            }
            i0Var.s(false);
            if (bVar.b) {
                x0.D(i0Var, 368853849, nVar, 16.0f, i0Var);
            } else {
                i0Var.j0(364931667);
            }
            i0Var.s(false);
            d(bVar.f77330g, bVar.f77331h, i0Var, 0);
            n1.a(i0Var, p.d(n2.g(h.l(nVar, 18.0f, i0Var, nVar, 1.0f), 0.5f), f77312a, u0Var));
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(i2, 9, qVar2, bVar, function0);
        }
    }
}
