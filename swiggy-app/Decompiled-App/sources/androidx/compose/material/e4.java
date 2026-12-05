package androidx.compose.material;

import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5555a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5561h;

    public /* synthetic */ e4(androidx.compose.ui.q qVar, boolean z, z2 z2Var, boolean z2, Function0 function0, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.internal.f fVar2) {
        this.f5558e = qVar;
        this.b = z;
        this.f5559f = z2Var;
        this.f5556c = z2;
        this.f5557d = function0;
        this.f5560g = fVar;
        this.f5561h = fVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5555a;
        Object obj3 = this.f5561h;
        Object obj4 = this.f5560g;
        Object obj5 = this.f5557d;
        Object obj6 = this.f5559f;
        Object obj7 = this.f5558e;
        switch (i2) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj7;
                androidx.compose.foundation.h1 h1Var = (androidx.compose.foundation.h1) obj6;
                Function0 function0 = (Function0) obj5;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj4;
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.selection.c.a(androidx.compose.foundation.layout.n2.g(qVar, 48.0f), this.b, null, h1Var, this.f5556c, new androidx.compose.ui.semantics.k(4), function0)), 1.0f);
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
                    int iJ = androidx.compose.runtime.t.j(i0Var);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(i0Var, 0);
                    androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.n(androidx.compose.ui.n.b, j4.b));
                    q5.a(androidx.compose.ui.text.b1.b(((r5) i0Var.k(s5.b)).f5934k, 0L, 0L, null, null, 0L, 3, 0L, null, null, 16744447), fVar2, i0Var, 0);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                com.payu.crashlogger.e.d((String) obj7, (String) obj6, (String) obj4, this.b, this.f5556c, (ThemeType) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart.discovery.landing.compose.screen.t1.b((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj3, (androidx.compose.ui.q) obj7, this.b, this.f5556c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                List list = (List) obj7;
                in.swiggy.android.widget.deal.and.offer.compose.kit.v vVar = (in.swiggy.android.widget.deal.and.offer.compose.kit.v) obj6;
                in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) obj5;
                in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar = (in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj4;
                androidx.compose.ui.graphics.w wVar = (androidx.compose.ui.graphics.w) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    boolean z = this.b;
                    if (z) {
                        i0Var2.j0(-166952914);
                        in.swiggy.android.widget.deal.and.offer.compose.r.u(list, vVar.b, vVar.f70172d, kotlin.ranges.r.d(vVar.f70171c, 0, kotlin.collections.a0.i(list)), yVar, i0Var2, 0);
                    } else {
                        i0Var2.j0(-184261020);
                    }
                    i0Var2.s(false);
                    if (this.f5556c) {
                        i0Var2.j0(-166522572);
                        in.swiggy.android.widget.deal.and.offer.compose.r.e(lVar, z, wVar, yVar, i0Var2, 0);
                    } else {
                        i0Var2.j0(-184261020);
                    }
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e4(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.ui.q qVar, boolean z, boolean z2, int i2) {
        this.f5559f = aVar;
        this.f5557d = function0;
        this.f5560g = function1;
        this.f5561h = function2;
        this.f5558e = qVar;
        this.b = z;
        this.f5556c = z2;
    }

    public /* synthetic */ e4(String str, String str2, String str3, boolean z, boolean z2, ThemeType themeType, Function0 function0, int i2) {
        this.f5558e = str;
        this.f5559f = str2;
        this.f5560g = str3;
        this.b = z;
        this.f5556c = z2;
        this.f5561h = themeType;
        this.f5557d = function0;
    }

    public /* synthetic */ e4(boolean z, List list, in.swiggy.android.widget.deal.and.offer.compose.kit.v vVar, in.swiggy.android.widget.compose.kit.y yVar, boolean z2, in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar, androidx.compose.ui.graphics.m0 m0Var) {
        this.b = z;
        this.f5558e = list;
        this.f5559f = vVar;
        this.f5557d = yVar;
        this.f5556c = z2;
        this.f5560g = lVar;
        this.f5561h = m0Var;
    }
}
