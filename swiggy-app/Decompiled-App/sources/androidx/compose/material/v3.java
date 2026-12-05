package androidx.compose.material;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v3 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6030a;
    public final /* synthetic */ String b;

    public /* synthetic */ v3(String str, int i2) {
        this.f6030a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f6030a;
        String strO = this.b;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    q5.b(this.b, null, 0L, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, i0Var, 0, 0, 131070);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                String str = this.b;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                if (str == null) {
                    i0Var2.j0(-1692872216);
                } else {
                    i0Var2.j0(-1692872215);
                    com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                }
                i0Var2.s(false);
                break;
            case 2:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                if (strO.length() > 32) {
                    strO = androidx.camera.camera2.internal.l.o(StringsKt.w0(kotlin.text.b0.I(31, strO)).toString(), "…");
                }
                com.facebook.internal.x.g(strO, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_BUTTON_PRIMARY, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.n2.t(nVar, 68.0f, 200.0f), 8.0f, 4.0f), 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, mVar2, 1600944, 0, 8064);
                break;
            case 3:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.j2) obj).getClass();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    com.facebook.internal.x.g(this.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8184);
                } else {
                    i0Var3.c0();
                }
                break;
            case 4:
                in.swiggy.android.dls.compose.textview.a aVar = (in.swiggy.android.dls.compose.textview.a) obj;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                aVar.getClass();
                androidx.compose.ui.text.d dVar = aVar.f44532a;
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar4).g(aVar) : ((androidx.compose.runtime.i0) mVar4).i(aVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    kotlin.sequences.k kVar = new kotlin.sequences.k(Regex.c(in.swiggy.android.compose.search.result.filters.t.f36827a, strO));
                    int i3 = 0;
                    while (kVar.hasNext()) {
                        MatchResult matchResult = (MatchResult) kVar.next();
                        dVar.c(strO.substring(i3, matchResult.b().f87487a));
                        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                        i0Var4.j0(-153655293);
                        int iD = aVar.d(textStyleV2, null, i0Var4, (((((iIntValue3 << 9) & 7168) | 4102) >> 3) & 896) | 518);
                        i0Var4.j0(-145680833);
                        dVar.c(matchResult.getValue().substring(2, matchResult.getValue().length() - 2));
                        i0Var4.s(false);
                        dVar.f(iD);
                        i0Var4.s(false);
                        i3 = matchResult.b().b + 1;
                    }
                    dVar.c(strO.substring(i3));
                } else {
                    i0Var4.c0();
                }
                break;
            case 5:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    i0Var5.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var5.s(false);
                    long jF = wVar.f();
                    i0Var5.j0(1076531830);
                    in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var5.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
                    i0Var5.s(false);
                    in.swiggy.android.commons.utils.c.p(this.b, null, jF, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 0, 0, null, in.swiggy.android.composer.common.g.k(g0Var.f44743l, i0Var5), false, i0Var5, 0, 48, 194042);
                } else {
                    i0Var5.c0();
                }
                break;
            case 6:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.j2) obj).getClass();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    Locale locale = Locale.ROOT;
                    in.swiggy.android.commons.utils.c.p(o6.q(locale, strO, locale), androidx.compose.foundation.layout.k.n(nVar, 23.0f, 10.0f, 23.0f, 10.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var6, in.swiggy.android.commonsui.ui.f.white100), in.swiggy.android.composer.common.g.l(i0Var6, 15), null, 0L, null, 0L, 0, false, 0, 0, null, (androidx.compose.ui.text.b1) in.swiggy.android.widget.list.label.di.a.B().b, false, i0Var6, 0, 0, 196592);
                } else {
                    i0Var6.c0();
                }
                break;
            case 7:
                Function2 function2 = (Function2) obj;
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                function2.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((androidx.compose.runtime.i0) mVar7).i(function2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var7.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.n2.o(nVar, 40.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iJ = androidx.compose.runtime.t.j(i0Var7);
                    androidx.compose.runtime.internal.k kVarM = i0Var7.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var7, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function0);
                    } else {
                        i0Var7.w0();
                    }
                    Function2 function3 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var7, z0VarD, function3);
                    Function2 function4 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var7, kVarM, function4);
                    Function2 function5 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var7.S || !Intrinsics.e(i0Var7.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var7, iJ, function5);
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var7, qVarD, function6);
                    String str2 = this.b;
                    if (str2.length() > 0) {
                        i0Var7.j0(1339061998);
                        com.facebook.internal.x.g(str2, TextStyleV2.HERO_NEUTRAL_BLACK, TextColor.COLOR_PRIMARY, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var7, 432, 0, 8152);
                    } else {
                        i0Var7.j0(1325156266);
                    }
                    i0Var7.s(false);
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.n2.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iJ2 = androidx.compose.runtime.t.j(i0Var7);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarO2);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function0);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var7, kVarM2, function4);
                    if (i0Var7.S || !Intrinsics.e(i0Var7.U(), Integer.valueOf(iJ2))) {
                        defpackage.w.A(iJ2, i0Var7, iJ2, function5);
                    }
                    androidx.compose.runtime.j.r(i0Var7, qVarD2, function6);
                    function2.invoke(i0Var7, Integer.valueOf(iIntValue6 & 14));
                    i0Var7.s(true);
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                break;
            default:
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                yVar.getClass();
                long j2 = yVar.b;
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((androidx.compose.runtime.i0) mVar8).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var8.Z(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    String strA = in.swiggy.android.widget.compose.kit.r.a(androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), 248, null, this.b, false, false, false, false);
                    i0Var8.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var8.s(false);
                    coil.compose.l.a(strA, null, androidx.compose.foundation.layout.n2.f3607c, null, null, androidx.compose.ui.layout.o.b, new androidx.compose.ui.graphics.q(wVar2.T(), 16), i0Var8, 1573296, 696);
                } else {
                    i0Var8.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
