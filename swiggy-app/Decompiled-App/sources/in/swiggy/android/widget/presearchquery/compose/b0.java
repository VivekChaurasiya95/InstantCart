package in.swiggy.android.widget.presearchquery.compose;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f76146a = com.google.android.gms.dynamite.f.h0(0.17d);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(d0 d0Var, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        float f2;
        boolean z;
        boolean z2;
        Integer num;
        d0 d0Var2 = d0Var;
        Function2 function3 = function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1850126501);
        int i5 = i2 | (i0Var.g(d0Var2) ? 4 : 2);
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        int i6 = i5 | (i0Var.g(nVar) ? 32 : 16) | (i0Var.i(function3) ? 256 : 128);
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Integer num2 = d0Var2.t;
            Integer num3 = d0Var2.r;
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), androidx.compose.ui.graphics.a0.f7009e, fVarD), fVarD), "layout_pre_search_widget");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            if (num2 != null) {
                i0Var.j0(-292835775);
                num = num3;
                i4 = i6;
                f2 = 16.0f;
                z = true;
                z2 = false;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num2.intValue(), i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else {
                i4 = i6;
                f2 = 16.0f;
                z = true;
                z2 = false;
                num = num3;
                if (d0Var2.s != null) {
                    i0Var.j0(-292828047);
                    coil.compose.l.a(d0Var2.s, null, n2.o(nVar, 16.0f), null, null, null, null, i0Var, 432, 1016);
                } else {
                    i0Var.j0(-504125245);
                }
                i0Var.s(false);
            }
            float f3 = f2;
            boolean z3 = z;
            com.facebook.internal.x.g(d0Var2.f76158e.a(), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), z), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var.s(z3);
            androidx.compose.foundation.lazy.staggeredgrid.x xVar = new androidx.compose.foundation.lazy.staggeredgrid.x(Math.max(z3 ? 1 : 0, num != null ? num.intValue() : 2));
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 5), (((num != null ? num.intValue() : 2) - 1) * 8.0f) + (32.0f * (num != null ? num.intValue() : 2)));
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, z3, new androidx.appcompat.app.c0(false));
            c2 c2VarC = androidx.compose.foundation.layout.k.c(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i3 = 4;
            boolean z4 = ((i4 & 14) == 4 ? z3 ? 1 : 0 : (char) 0) | (i0Var.i(view) ? 1 : 0) | ((i4 & 896) == 256 ? z3 ? 1 : 0 : (char) 0);
            Object objU = i0Var.U();
            if (z4 != 0 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.dish.compose.factory.j(13, d0Var, view, function2);
                i0Var.t0(objU);
            }
            function3 = function2;
            d0Var2 = d0Var;
            in.swiggy.android.widget.list.label.di.a.d(xVar, qVarG, null, c2VarC, hVar, 7.0f, null, false, null, (Function1) objU, i0Var, 1772544);
            i0Var = i0Var;
            i0Var.s(z3);
        } else {
            i3 = 4;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(d0Var2, function3, i2, i3);
        }
    }

    public static final void b(m mVar, float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar2, int i2) {
        androidx.compose.ui.graphics.q qVarL;
        int i3;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(1977978108);
        int i4 = (i0Var.g(mVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 256 : 128);
        if (!i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var.c0();
        } else if (mVar.equals(k.f76221a)) {
            i0Var.j0(-1833544704);
            i0Var.s(false);
        } else if (mVar instanceof j) {
            i0Var.j0(-1005231366);
            j jVar = (j) mVar;
            int i5 = a0.f76143d[jVar.f76220a.ordinal()];
            if (i5 == 1) {
                i3 = e0.ic_pre_search_query_trending;
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = e0.ic_pre_search_query_recent;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(qVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, l(jVar.b, i0Var), i0Var, 56, 56);
            i0Var.s(false);
        } else {
            if (!(mVar instanceof l)) {
                throw defpackage.w.y(-1833545569, i0Var, false);
            }
            i0Var.j0(-1004679039);
            l lVar = (l) mVar;
            String str = lVar.f76222a;
            PreSearchQueryIconTint preSearchQueryIconTint = lVar.b;
            if (preSearchQueryIconTint == null) {
                i0Var.j0(-1004505130);
                i0Var.s(false);
                qVarL = null;
            } else {
                i0Var.j0(-1833518709);
                qVarL = l(preSearchQueryIconTint, i0Var);
                i0Var.s(false);
            }
            coil.compose.l.a(str, null, n2.o(qVar, f2), null, null, androidx.compose.ui.layout.o.b, qVarL, i0Var, 1572912, 696);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(mVar, f2, qVar, i2, 9);
        }
    }

    public static final void c(n nVar, PreSearchQueryPresentation preSearchQueryPresentation, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1579858870);
        int i3 = i2 | (i0Var.g(nVar) ? 4 : 2) | (i0Var.e(preSearchQueryPresentation.ordinal()) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            boolean zG = i0Var.g(nVar.f76223a);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.q qVarB = null;
            i iVar = preSearchQueryPresentation == PreSearchQueryPresentation.V2 ? nVar.f76227f : null;
            String str = iVar != null ? iVar.b : null;
            androidx.compose.ui.semantics.k kVar = iVar != null ? new androidx.compose.ui.semantics.k(0) : null;
            boolean zI = ((i3 & 896) == 256) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(23, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar2, lVar, null, false, str, kVar, (Function0) objU2, 4);
            if (iVar == null) {
                i0Var.j0(-1323103499);
            } else {
                i0Var.j0(-1323103498);
                boolean zG2 = i0Var.g(iVar);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new w(iVar, 0);
                    i0Var.t0(objU3);
                }
                qVarB = androidx.compose.ui.semantics.r.b(nVar2, true, (Function1) objU3);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVar = qVarB == null ? nVar2 : qVarB;
            int[] iArr = a0.b;
            int i4 = iArr[preSearchQueryPresentation.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-2120881424);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                f2 = 32.0f;
            } else {
                if (i4 != 2) {
                    throw defpackage.w.y(-2120884167, i0Var, false);
                }
                i0Var.j0(-2120879624);
                i0Var.s(false);
                f2 = 36.0f;
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(nVar2, f2), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarThen = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.f(qVarA, 1.0f, wVar.z0(), fVarB), "layout_query_item").then(qVarI).then(qVar);
            int i5 = iArr[preSearchQueryPresentation.ordinal()];
            if (i5 == 1) {
                i0Var.j0(-2120866681);
                d(nVar, qVarThen, i0Var, i3 & 14);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(-2120868492, i0Var, false);
                }
                i0Var.j0(-2120862329);
                f(nVar, qVarThen, i0Var, i3 & 14);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(nVar, preSearchQueryPresentation, function0, i2, 3);
        }
    }

    public static final void d(n nVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        int i3;
        String str;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(375800771);
        int i4 = (i0Var2.g(nVar) ? 4 : 2) | i2 | (i0Var2.g(qVar) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            PreSearchQueryWidgetKind preSearchQueryWidgetKind = nVar.f76225d;
            m mVar2 = nVar.f76226e;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVar, preSearchQueryWidgetKind == PreSearchQueryWidgetKind.RECENT ? 11.0f : 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var), 1043118094, z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            if (mVar2.equals(k.f76221a) || (mVar2 instanceof j)) {
                str = "pre_search_query_image";
            } else {
                if (!(mVar2 instanceof l)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = "pre_search_query_remote_image";
            }
            b(mVar2, 15.0f, in.swiggy.android.widget.compose.kit.e.j(qVarO2, str), i0Var2, 48);
            String str2 = nVar.b;
            i3 = 1;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            i0Var2.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var2.getClass();
            com.facebook.internal.x.g(str2, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), "pre_search_query_title"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(nVar, qVar, i2, i3);
        }
    }

    public static final void e(d0 d0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(568502778);
        int i3 = (i0Var.g(d0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = d0Var.f76159f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str == null) {
                i0Var.j0(1210338030);
                i0Var.s(false);
                qVarA = null;
            } else {
                i0Var.j0(1210338031);
                boolean zG = i0Var.g(str);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.menu.header.compose.p(str, 6);
                    i0Var.t0(objU);
                }
                qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
                i0Var.s(false);
            }
            if (qVarA == null) {
                qVarA = nVar;
            }
            String strA = d0Var.f76158e.a();
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            float fM = m(d0Var.o, i0Var);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            com.facebook.internal.x.g(strA, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.n(qVarE, 16.0f, fM, 16.0f, 12.0f).then(qVarA), "titleText"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(d0Var, i2, 0);
        }
    }

    public static final void f(n nVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(160971618);
        int i3 = (i0Var.g(nVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVar, 8.0f, 8.0f, 14.0f, 8.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            m mVar2 = nVar.f76226e;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            m mVar3 = nVar.f76226e;
            if (mVar3.equals(k.f76221a) || (mVar3 instanceof j)) {
                str = "pre_search_query_image";
            } else {
                if (!(mVar3 instanceof l)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = "pre_search_query_remote_image";
            }
            b(mVar2, 20.0f, in.swiggy.android.widget.compose.kit.e.j(qVarO, str), i0Var, 48);
            String str2 = nVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(3);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.g(str2, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO2, (Function1) objU), "pre_search_query_title"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y(nVar, qVar, i2, 0);
        }
    }

    public static final void g(d0 d0Var, androidx.compose.runtime.m mVar, int i2) {
        d0 d0Var2;
        int i3;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        TextStyleV2 textStyleV4;
        androidx.compose.ui.q qVarA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-72583365);
        int i4 = i2 | (i0Var.g(d0Var) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            o oVar = d0Var.f76158e;
            PreSearchQueryTitleStyle preSearchQueryTitleStyle = d0Var.f76160g;
            int[] iArr = a0.f76142c;
            int i5 = iArr[preSearchQueryTitleStyle.ordinal()];
            if (i5 == 1) {
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            int i6 = iArr[preSearchQueryTitleStyle.ordinal()];
            if (i6 == 1) {
                textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            } else {
                if (i6 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            s0 s0VarA = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var).f8379a;
            PreSearchQueryTitleStyle preSearchQueryTitleStyle2 = PreSearchQueryTitleStyle.V2_ALL_CAPS;
            if (preSearchQueryTitleStyle == preSearchQueryTitleStyle2) {
                s0VarA = s0.a(s0VarA, 0L, 0L, null, null, f76146a, null, 65407);
            }
            s0 s0VarA2 = androidx.compose.ui.text.android.k.f(textStyleV3, i0Var).f8379a;
            if (preSearchQueryTitleStyle == preSearchQueryTitleStyle2) {
                s0VarA2 = s0.a(s0VarA2, 0L, 0L, null, null, f76146a, null, 65407);
            }
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            for (p pVar : oVar.f76228a) {
                int i7 = dVar.i(pVar.b ? s0VarA2 : s0VarA);
                try {
                    dVar.c(pVar.f76229a);
                    dVar.f(i7);
                } catch (Throwable th) {
                    dVar.f(i7);
                    throw th;
                }
            }
            androidx.compose.ui.text.h hVarJ = dVar.j();
            int i8 = a0.f76142c[preSearchQueryTitleStyle.ordinal()];
            if (i8 == 1) {
                textStyleV4 = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            } else {
                if (i8 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textStyleV4 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            TextStyleV2 textStyleV5 = textStyleV4;
            String str = d0Var.f76159f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str == null) {
                i0Var.j0(-1962038579);
                i0Var.s(false);
                qVarA = null;
            } else {
                i0Var.j0(-1962038578);
                boolean zG = i0Var.g(str);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.menu.header.compose.p(str, 7);
                    i0Var.t0(objU);
                }
                qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
                i0Var.s(false);
            }
            if (qVarA == null) {
                qVarA = nVar;
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "titleText");
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, m(d0Var.o, i0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var4 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var4.getClass();
            com.facebook.internal.x.d(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11).then(qVarA), hVarJ, textStyleV5, textColor, 0, null, 0, false, null, null, false, i0Var, 3072, 2032);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var5 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var5.getClass();
            i3 = 1;
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.g(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14).then(new r1(1.0f, true)), 1.0f), "label_divider");
            d0Var2 = d0Var;
            if (d0Var2.n) {
                i0Var.j0(-236774413);
                long j2 = in.swiggy.android.dls.compose.theme.a.Y;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarJ2, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.15f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-236402382);
                androidx.compose.foundation.layout.r.a(qVarJ2, i0Var, 0);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            d0Var2 = d0Var;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(d0Var2, i2, i3);
        }
    }

    public static final void h(d0 d0Var, androidx.compose.ui.q qVar, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(389247180);
        int i3 = (i0Var.g(d0Var) ? 4 : 2) | i2 | 48 | (i0Var.i(function2) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else {
            if (!d0Var.f76165l) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new u(d0Var, function2, i2, 0);
                    return;
                }
                return;
            }
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(-932876811, new u(d0Var, function2), i0Var), i0Var, 54, 0);
            qVar = androidx.compose.ui.n.b;
        }
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(i2, 5, qVar2, d0Var, function2);
        }
    }

    public static final void i(n nVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        boolean z;
        boolean z2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1297174654);
        int i3 = i2 | (i0Var2.g(nVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | 384;
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            boolean zG = i0Var2.g(nVar.f76223a);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            i iVar = nVar.f76227f;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(nVar2, 32.0f), fVarB);
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.Q1(), fVarB);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.z0(), fVarB), "layout_query_item");
            androidx.compose.ui.q qVarB = null;
            String str = iVar != null ? iVar.b : null;
            androidx.compose.ui.semantics.k kVar = iVar != null ? new androidx.compose.ui.semantics.k(0) : null;
            boolean zI = ((i3 & 112) == 32) | i0Var2.i(view);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(24, view, function0);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, str, kVar, (Function0) objU2, 4);
            if (iVar == null) {
                i0Var2.j0(1986862573);
                z2 = false;
                i0Var2.s(false);
                z = true;
            } else {
                i0Var2.j0(1986862574);
                boolean zG2 = i0Var2.g(iVar);
                Object objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    z = true;
                    objU3 = new w(iVar, 1);
                    i0Var2.t0(objU3);
                } else {
                    z = true;
                }
                qVarB = androidx.compose.ui.semantics.r.b(nVar2, z, (Function1) objU3);
                z2 = false;
                i0Var2.s(false);
            }
            androidx.compose.ui.q qVar3 = qVarB;
            if (qVar3 == null) {
                qVar3 = nVar2;
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI.then(qVar3));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z2);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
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
            qVar2 = nVar2;
            com.facebook.internal.x.g(nVar.f76224c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar2, "pre_search_query_title"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(nVar, function0, qVar2, i2, 4);
        }
    }

    public static final void j(List list, int i2, Function2 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(303173012);
        int i4 = i3 | (i0Var.i(list) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.foundation.lazy.staggeredgrid.x xVar = new androidx.compose.foundation.lazy.staggeredgrid.x(i2);
            androidx.compose.ui.q qVarG = n2.g(qVar, ((i2 - 1) * 8.0f) + (32.0f * i2));
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false));
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            boolean zI = i0Var.i(list) | ((i4 & 896) == 256);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(23, list, function2);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.list.label.di.a.d(xVar, qVarG, null, c2VarC, hVar, 7.0f, null, false, null, (Function1) objU, i0Var, 1772544);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(list, i2, function2, qVar, i3);
        }
    }

    public static final void k(d0 d0Var, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.foundation.shape.f fVarD;
        Function2 function3 = function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1523160512);
        int i4 = i2 | (i0Var.g(d0Var) ? 4 : 2);
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        int i5 = i4 | (i0Var.g(nVar) ? 32 : 16) | (i0Var.i(function3) ? 256 : 128);
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            PreSearchQueryWidgetBackground preSearchQueryWidgetBackground = d0Var.q;
            int i6 = d0Var.f76163j;
            int i7 = a0.f76141a[preSearchQueryWidgetBackground.ordinal()];
            if (i7 == 1) {
                fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3);
            } else {
                if (i7 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fVarD = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), fVarD), fVarD), "layout_pre_search_widget");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            i3 = 1;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(e0.ic_recent_searches_16, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            com.facebook.internal.x.g(d0Var.f76158e.a(), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var.s(true);
            if (i6 > 0) {
                i0Var.j0(-912125047);
                kotlinx.collections.immutable.b bVar = d0Var.f76161h;
                int i8 = d0Var.f76163j;
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "flow_recycle_view");
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var2.getClass();
                function3 = function2;
                j(bVar, i8, function3, androidx.compose.foundation.layout.k.o(qVarJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i6 == 2 ? 16.0f : 12.0f, 5), i0Var, i5 & 896);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var = i0Var;
                function3 = function2;
                i0Var.j0(-911496398);
                int i9 = d0Var.f76162i;
                androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var3.getClass();
                in.swiggy.android.dish.dishviewmodels.s.d(7.0f, 8.0f, i9, androidx.compose.foundation.layout.k.n(qVarE2, 16.0f, 12.0f, 16.0f, d0Var.f76162i == 2 ? 16.0f : 12.0f), androidx.compose.runtime.internal.g.d(-1388137363, new u(d0Var, function3, 5), i0Var), i0Var, 197046);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(d0Var, function3, i2, i3);
        }
    }

    public static final androidx.compose.ui.graphics.q l(PreSearchQueryIconTint preSearchQueryIconTint, androidx.compose.runtime.m mVar) {
        int i2 = a0.f76144e[preSearchQueryIconTint.ordinal()];
        if (i2 == 1) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(1408781469);
            i0Var.s(false);
            return null;
        }
        if (i2 == 2) {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(599635693);
            i0Var2.s(false);
            return new androidx.compose.ui.graphics.q(in.swiggy.android.dls.compose.theme.a.e0, 5);
        }
        if (i2 != 3) {
            throw defpackage.w.y(599632548, (i0) mVar, false);
        }
        i0 i0Var3 = (i0) mVar;
        i0Var3.j0(599638250);
        i0Var3.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var3.s(false);
        androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(wVar.H(), 5);
        i0Var3.s(false);
        return qVar;
    }

    public static final float m(float f2, androidx.compose.runtime.m mVar) {
        if (f2 == 2.0f) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-41056183);
            i0Var.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 2.0f;
        }
        if (f2 == 4.0f) {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-41054936);
            i0Var2.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var2, false, (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 4.0f;
        }
        if (f2 == 8.0f) {
            i0 i0Var3 = (i0) mVar;
            i0Var3.j0(-41053721);
            i0Var3.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var3, false, (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 8.0f;
        }
        if (f2 == 12.0f) {
            i0 i0Var4 = (i0) mVar;
            i0Var4.j0(-41052506);
            i0Var4.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var4, false, (in.swiggy.android.dls.compose.theme.d0) i0Var4.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 12.0f;
        }
        if (f2 == 16.0f) {
            i0 i0Var5 = (i0) mVar;
            i0Var5.j0(-41051321);
            i0Var5.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var5, false, (in.swiggy.android.dls.compose.theme.d0) i0Var5.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 16.0f;
        }
        if (f2 == 24.0f) {
            i0 i0Var6 = (i0) mVar;
            i0Var6.j0(-41050106);
            i0Var6.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var6, false, (in.swiggy.android.dls.compose.theme.d0) i0Var6.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            return 24.0f;
        }
        if (f2 != 32.0f) {
            i0 i0Var7 = (i0) mVar;
            i0Var7.j0(-41048317);
            i0Var7.s(false);
            return f2;
        }
        i0 i0Var8 = (i0) mVar;
        i0Var8.j0(-41048921);
        i0Var8.j0(1043118094);
        com.swiggy.gandalf.widgets.v2.h.u(i0Var8, false, (in.swiggy.android.dls.compose.theme.d0) i0Var8.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
        return 32.0f;
    }
}
