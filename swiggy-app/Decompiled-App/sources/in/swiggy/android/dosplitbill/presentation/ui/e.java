package in.swiggy.android.dosplitbill.presentation.ui;

import androidx.compose.animation.core.d1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.material.f0;
import androidx.compose.material.t2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import com.facebook.internal.x;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.dosplitbill.presentation.mvi.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static final void a(j jVar, Function1 function1, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1859020326);
        int i3 = (i0Var.i(jVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) i0Var.k(i1.f8067i);
            Boolean boolValueOf = Boolean.valueOf(d0VarA.f3764j.a());
            boolean zG = i0Var.g(d0VarA) | i0Var.i(jVar2);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new ContactPickerScreenKt$ContactList$1$1(d0VarA, jVar2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU);
            List list = jVar.f47296g;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Contact) it.next()).f47278a);
            }
            Set setI0 = CollectionsKt.I0(arrayList);
            q qVarG = h2.g(n2.f3607c, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill_contact_list));
            boolean zI = i0Var.i(jVar) | i0Var.i(setI0) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(2, jVar, setI0, function1);
                i0Var.t0(objU2);
            }
            s.a(qVarG, d0VarA, null, null, null, null, false, null, (Function1) objU2, i0Var, 0, 508);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(jVar, function1, i2, 9);
        }
    }

    public static final void b(j jVar, Function1 function1, Function0 function0, m mVar, int i2) {
        jVar.getClass();
        List list = jVar.f47296g;
        String str = jVar.f47297h;
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1906475114);
        int i3 = i2 | (i0Var.i(jVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarI = z2.i(z2.m(p.d(k0Var, wVar.Q1(), androidx.compose.ui.graphics.i0.b)));
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new b(0);
                i0Var.t0(objU);
            }
            q qVarB = r.b(qVarI, false, (Function1) objU);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            g.N0.getClass();
            Function0 function2 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            Function2 function4 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Function2 function5 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function5);
            }
            Function2 function6 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            String str2 = jVar.f47291a;
            List list2 = jVar.f47295f;
            String str3 = jVar.f47299j;
            g(str2, function0, i0Var, (i3 >> 3) & 112);
            int i4 = i3 & 112;
            boolean z = i4 == 32;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new d1(27, function1);
                i0Var.t0(objU2);
            }
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill_search_bar);
            n nVar = n.b;
            com.google.common.util.concurrent.c.a(str, (Function1) objU2, h2.g(nVar, strA), i0Var, 0);
            boolean z2 = i4 == 32;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new d1(28, function1);
                i0Var.t0(objU3);
            }
            in.swiggy.android.dosplitbill.presentation.ui.components.c.d(list, (Function1) objU3, null, i0Var, 0);
            n1.a(i0Var, n2.s(nVar, 15.0f));
            r1 r1Var = new r1(1.0f, true);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iJ2 = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function5);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            if (jVar.f47298i) {
                i0Var.j0(-2053627233);
                f(i0Var, 0);
                i0Var.s(false);
            } else if (str3 != null) {
                i0Var.j0(-2053625518);
                e(str3, i0Var, 0);
                i0Var.s(false);
            } else if (list2.isEmpty() && !StringsKt.T(str)) {
                i0Var.j0(-2053621725);
                d(i0Var, 0);
                i0Var.s(false);
            } else if (list2.isEmpty()) {
                i0Var.j0(-2053619483);
                c(i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-2053618047);
                a(jVar, function1, i0Var, i3 & 126);
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.j0(-1988799301);
            String strA2 = jVar.b;
            if (StringsKt.T(strA2)) {
                strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill);
            }
            i0Var.s(false);
            boolean z3 = !list.isEmpty();
            boolean z4 = i4 == 32;
            Object objU4 = i0Var.U();
            if (z4 || objU4 == w0Var) {
                objU4 = new in.swiggy.address.formV2.ui.common.d(21, function1);
                i0Var.t0(objU4);
            }
            com.payu.crashlogger.e.i(strA2, z3, (Function0) objU4, h2.g(nVar, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill_confirm_button)), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(jVar, function1, function0, i2, 23);
        }
    }

    public static final void c(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(64517195);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            Function2 function2 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            x.f(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.no_contacts_available), TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 984);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(i2, 0);
        }
    }

    public static final void d(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-724191648);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            Function2 function2 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            x.f(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.no_contacts_found), TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 984);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(i2, 1);
        }
    }

    public static final void e(String str, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(996995714);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            Function2 function2 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            x.f(str, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, (i3 & 14) | 432, 984);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 8);
        }
    }

    public static final void f(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-776304057);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            Function2 function2 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            t2.a(null, wVar.I(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var, 0, 29);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 29);
        }
    }

    public static final void g(String str, Function0 function0, m mVar, int i2) {
        int i3;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(397733832);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarM = k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 56.0f));
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            g.N0.getClass();
            Function0 function1 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            Function2 function2 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            f0.h(function0, h2.g(nVar, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.split_bill_back_button)), false, a.f47304a, i0Var, ((i3 >> 3) & 14) | 24576, 12);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            i0Var.j0(2075644735);
            String strA = StringsKt.T(str) ? in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dosplitbill.b.select_contact) : str;
            i0Var.s(false);
            String str2 = strA;
            i4 = 3;
            x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            i0Var.s(true);
        } else {
            i4 = 3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str, function0, i2, i4);
        }
    }
}
