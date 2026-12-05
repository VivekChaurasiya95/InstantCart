package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c6 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34721a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34724e;

    public /* synthetic */ c6(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f34721a = i2;
        this.b = obj;
        this.f34722c = obj2;
        this.f34723d = obj3;
        this.f34724e = obj4;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j1 j1Var;
        androidx.compose.runtime.w0 w0Var;
        int i2;
        int i3 = this.f34721a;
        int i4 = 4;
        Object obj4 = this.f34724e;
        Object obj5 = this.f34723d;
        Object obj6 = this.f34722c;
        Object obj7 = this.b;
        switch (i3) {
            case 0:
                j1 j1Var2 = (j1) obj7;
                ThemeColorMode themeColorMode = (ThemeColorMode) obj6;
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj5;
                androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) obj4;
                androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                vVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(vVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    i5.b(vVar, j1Var2.E, i0Var, iIntValue & 14);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.z2.k(vVar.a(nVar, gVar));
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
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
                    s5 s5Var = (s5) y2Var.getValue();
                    boolean zI = i0Var.i(j1Var2);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var2) {
                        j1Var = j1Var2;
                        w0Var = w0Var2;
                        i2 = 48;
                        LandingCollectionNavEntry$Content$21$2$1$1$1 landingCollectionNavEntry$Content$21$2$1$1$1 = new LandingCollectionNavEntry$Content$21$2$1$1$1(0, j1Var, j1.class, "onContextualTriggerClick", "onContextualTriggerClick()V", 0);
                        i0Var.t0(landingCollectionNavEntry$Content$21$2$1$1$1);
                        objU = landingCollectionNavEntry$Content$21$2$1$1$1;
                    } else {
                        j1Var = j1Var2;
                        w0Var = w0Var2;
                        i2 = 48;
                    }
                    Function0 function1 = (Function0) ((kotlin.reflect.f) objU);
                    boolean zI2 = i0Var.i(j1Var);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        LandingCollectionNavEntry$Content$21$2$1$2$1 landingCollectionNavEntry$Content$21$2$1$2$1 = new LandingCollectionNavEntry$Content$21$2$1$2$1(0, j1Var, j1.class, "onContextualTriggerDismiss", "onContextualTriggerDismiss()V", 0);
                        i0Var.t0(landingCollectionNavEntry$Content$21$2$1$2$1);
                        objU2 = landingCollectionNavEntry$Content$21$2$1$2$1;
                    }
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    r5.f(s5Var, function1, (Function0) ((kotlin.reflect.f) objU2), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), i0Var, 0);
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(835690463, new h7(i4, j1Var, y2Var2), i0Var), i0Var, i2);
                    i0Var.s(true);
                    if (!((in.swiggy.android.compose.mrocart.t) y2Var2.getValue()).f33808d || ((in.swiggy.android.compose.mrocart.t) y2Var2.getValue()).f33807c == null) {
                        i0Var.j0(1777917838);
                    } else {
                        i0Var.j0(1797939219);
                        in.swiggy.android.compose.mrocart.s.a(j1Var.F, i0Var, 8);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) obj7;
                s5 s5Var2 = (s5) obj6;
                Function0 function2 = (Function0) obj5;
                Function0 function3 = (Function0) obj4;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                if (aVar == null) {
                    i0Var2.j0(16404366);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(16404367);
                    r5.c(aVar, s5Var2.b == LandingCollectionContextualTriggerPresentation.Expanded, function2, function3, i0Var2, 0);
                    i0Var2.s(false);
                }
                break;
            default:
                String str = (String) obj7;
                List<IntRange> list = (List) obj6;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj5;
                TextColor textColor = (TextColor) obj4;
                in.swiggy.android.dls.compose.textview.a aVar2 = (in.swiggy.android.dls.compose.textview.a) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                aVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar2).g(aVar2) : ((androidx.compose.runtime.i0) mVar2).i(aVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    str.getClass();
                    aVar2.f44532a.c(str);
                    for (IntRange intRange : list) {
                        aVar2.a(textStyleV2, textColor, intRange.f87487a, intRange.b + 1, i0Var3, 32768 | ((iIntValue2 << 12) & 57344));
                    }
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
