package in.swiggy.android.compose.search.navigation;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.compose.search.result.filters.q0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u implements Function2 {
    public final /* synthetic */ y2 A;
    public final /* synthetic */ y2 B;
    public final /* synthetic */ y2 C;
    public final /* synthetic */ j D;
    public final /* synthetic */ androidx.compose.runtime.internal.f E;
    public final /* synthetic */ SearchRoute F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36414a;
    public final /* synthetic */ in.swiggy.android.compose.search.state.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f36415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.screen.k f36416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f36417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f36418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.loading.g f36419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.n f36420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f36421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a0 f36422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.veg.f f36423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.mrocart.x f36424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f36425m;
    public final /* synthetic */ y2 n;
    public final /* synthetic */ y2 o;
    public final /* synthetic */ y2 p;
    public final /* synthetic */ y2 q;
    public final /* synthetic */ y2 r;
    public final /* synthetic */ y2 s;
    public final /* synthetic */ y2 t;
    public final /* synthetic */ y2 u;
    public final /* synthetic */ y2 v;
    public final /* synthetic */ y2 w;
    public final /* synthetic */ y2 x;
    public final /* synthetic */ y2 y;
    public final /* synthetic */ y2 z;

    public /* synthetic */ u(in.swiggy.android.compose.search.state.l lVar, c0 c0Var, in.swiggy.android.compose.search.screen.k kVar, androidx.compose.ui.focus.r rVar, Function1 function1, in.swiggy.android.compose.search.result.loading.g gVar, in.swiggy.android.compose.search.result.overlays.n nVar, i iVar, a0 a0Var, in.swiggy.android.compose.search.result.veg.f fVar, in.swiggy.android.compose.mrocart.x xVar, boolean z, y2 y2Var, y2 y2Var2, y2 y2Var3, y2 y2Var4, y2 y2Var5, y2 y2Var6, y2 y2Var7, y2 y2Var8, y2 y2Var9, y2 y2Var10, y2 y2Var11, y2 y2Var12, y2 y2Var13, y2 y2Var14, y2 y2Var15, y2 y2Var16, j jVar, androidx.compose.runtime.internal.f fVar2, SearchRoute searchRoute, int i2) {
        this.f36414a = i2;
        this.b = lVar;
        this.f36415c = c0Var;
        this.f36416d = kVar;
        this.f36417e = rVar;
        this.f36418f = function1;
        this.f36419g = gVar;
        this.f36420h = nVar;
        this.f36421i = iVar;
        this.f36422j = a0Var;
        this.f36423k = fVar;
        this.f36424l = xVar;
        this.f36425m = z;
        this.n = y2Var;
        this.o = y2Var2;
        this.p = y2Var3;
        this.q = y2Var4;
        this.r = y2Var5;
        this.s = y2Var6;
        this.t = y2Var7;
        this.u = y2Var8;
        this.v = y2Var9;
        this.w = y2Var10;
        this.x = y2Var11;
        this.y = y2Var12;
        this.z = y2Var13;
        this.A = y2Var14;
        this.B = y2Var15;
        this.C = y2Var16;
        this.D = jVar;
        this.E = fVar2;
        this.F = searchRoute;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36414a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
                    f1 f1Var = (f1) this.n.getValue();
                    List list = (List) this.o.getValue();
                    in.swiggy.android.compose.search.suggestion.r rVar = (in.swiggy.android.compose.search.suggestion.r) this.p.getValue();
                    y2 y2Var = this.q;
                    List list2 = (List) y2Var.getValue();
                    q0 q0Var = (q0) this.r.getValue();
                    t0 t0Var = (t0) this.s.getValue();
                    in.swiggy.android.compose.search.result.overlays.f fVar = (in.swiggy.android.compose.search.result.overlays.f) this.t.getValue();
                    in.swiggy.android.compose.search.result.overlays.f0 f0Var = (in.swiggy.android.compose.search.result.overlays.f0) this.u.getValue();
                    in.swiggy.android.compose.search.state.l lVar = this.b;
                    boolean zI = i0Var.i(lVar);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        SearchParentEntry$Content$22$1$1$1$1$1 searchParentEntry$Content$22$1$1$1$1$1 = new SearchParentEntry$Content$22$1$1$1$1$1(0, lVar, in.swiggy.android.compose.search.state.l.class, "hideSubmitFeedbackToast", "hideSubmitFeedbackToast()V", 0);
                        i0Var.t0(searchParentEntry$Content$22$1$1$1$1$1);
                        objU = searchParentEntry$Content$22$1$1$1$1$1;
                    }
                    kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU;
                    r0 r0Var = (r0) this.v.getValue();
                    boolean zBooleanValue = ((Boolean) this.w.getValue()).booleanValue();
                    boolean zI2 = i0Var.i(lVar);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        SearchParentEntry$Content$22$1$1$1$2$1 searchParentEntry$Content$22$1$1$1$2$1 = new SearchParentEntry$Content$22$1$1$1$2$1(1, lVar, in.swiggy.android.compose.search.state.l.class, "isNextQueryPredictionCurrent", "isNextQueryPredictionCurrent(Lin/swiggy/android/compose/search/result/overlays/SearchNextQueryPredictionState;)Z", 0);
                        i0Var.t0(searchParentEntry$Content$22$1$1$1$2$1);
                        objU2 = searchParentEntry$Content$22$1$1$1$2$1;
                    }
                    in.swiggy.android.compose.search.result.overlays.e0 e0Var = (in.swiggy.android.compose.search.result.overlays.e0) this.x.getValue();
                    in.swiggy.android.compose.search.result.actions.d dVar = (in.swiggy.android.compose.search.result.actions.d) this.y.getValue();
                    in.swiggy.android.compose.search.cart.e eVar = (in.swiggy.android.compose.search.cart.e) this.z.getValue();
                    y2 y2Var2 = this.A;
                    boolean z = ((p0) y2Var2.getValue()).f36137m;
                    boolean z2 = ((p0) y2Var2.getValue()).o;
                    in.swiggy.android.compose.mrocart.t tVar = (in.swiggy.android.compose.mrocart.t) this.B.getValue();
                    String str = ((p0) y2Var2.getValue()).f36136l;
                    c0 c0Var = this.f36415c;
                    in.swiggy.android.compose.search.result.filters.a aVar = c0Var.o;
                    in.swiggy.android.compose.search.screen.d dVar2 = c0Var.p;
                    in.swiggy.android.compose.search.screen.k kVar = this.f36416d;
                    MapBuilder mapBuilder = kVar.f37359a;
                    MapBuilder mapBuilder2 = kVar.b;
                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) this.C.getValue();
                    List list3 = (List) y2Var.getValue();
                    list3.getClass();
                    boolean zM = lVar.p0.m(list3);
                    in.swiggy.android.widget.compose.factory.a aVar2 = c0Var.f36342c;
                    e1 e1Var = ((p0) y2Var2.getValue()).b;
                    Function0 function1 = (Function0) fVar2;
                    Function1 function2 = (Function1) ((kotlin.reflect.f) objU2);
                    final i iVar = this.f36421i;
                    boolean zI3 = i0Var.i(iVar);
                    Object objU3 = i0Var.U();
                    if (zI3 || objU3 == w0Var) {
                        final int i2 = 1;
                        objU3 = new Function0() { // from class: in.swiggy.android.compose.search.navigation.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i3 = i2;
                                i iVar2 = iVar;
                                switch (i3) {
                                    case 0:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.b.f37503a);
                                        break;
                                    case 1:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.d.f37505a);
                                        break;
                                    default:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.e.f37506a);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU3);
                    }
                    Function0 function3 = (Function0) objU3;
                    boolean zI4 = i0Var.i(iVar);
                    Object objU4 = i0Var.U();
                    if (zI4 || objU4 == w0Var) {
                        final int i3 = 0;
                        objU4 = new Function1() { // from class: in.swiggy.android.compose.search.navigation.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i4 = i3;
                                i iVar2 = iVar;
                                switch (i4) {
                                    case 0:
                                        in.swiggy.android.compose.search.result.overlays.m mVar2 = (in.swiggy.android.compose.search.result.overlays.m) obj3;
                                        mVar2.getClass();
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(new in.swiggy.android.compose.search.state.c(mVar2));
                                        break;
                                    default:
                                        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(new in.swiggy.android.compose.search.state.f(zBooleanValue2));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU4);
                    }
                    Function1 function4 = (Function1) objU4;
                    a0 a0Var = this.f36422j;
                    boolean zI5 = i0Var.i(a0Var);
                    Object objU5 = i0Var.U();
                    if (zI5 || objU5 == w0Var) {
                        objU5 = new t(a0Var, 1);
                        i0Var.t0(objU5);
                    }
                    Function0 function5 = (Function0) objU5;
                    boolean zI6 = i0Var.i(iVar);
                    Object objU6 = i0Var.U();
                    if (zI6 || objU6 == w0Var) {
                        final int i4 = 2;
                        objU6 = new Function0() { // from class: in.swiggy.android.compose.search.navigation.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i5 = i4;
                                i iVar2 = iVar;
                                switch (i5) {
                                    case 0:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.b.f37503a);
                                        break;
                                    case 1:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.d.f37505a);
                                        break;
                                    default:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.e.f37506a);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU6);
                    }
                    Function0 function6 = (Function0) objU6;
                    boolean zI7 = i0Var.i(iVar);
                    Object objU7 = i0Var.U();
                    if (zI7 || objU7 == w0Var) {
                        final int i5 = 1;
                        objU7 = new Function1() { // from class: in.swiggy.android.compose.search.navigation.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                int i6 = i5;
                                i iVar2 = iVar;
                                switch (i6) {
                                    case 0:
                                        in.swiggy.android.compose.search.result.overlays.m mVar2 = (in.swiggy.android.compose.search.result.overlays.m) obj3;
                                        mVar2.getClass();
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(new in.swiggy.android.compose.search.state.c(mVar2));
                                        break;
                                    default:
                                        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(new in.swiggy.android.compose.search.state.f(zBooleanValue2));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    Function1 function7 = (Function1) objU7;
                    boolean zI8 = i0Var.i(a0Var) | i0Var.i(iVar);
                    Object objU8 = i0Var.U();
                    if (zI8 || objU8 == w0Var) {
                        objU8 = new in.swiggy.android.commonapp.search.compose.result.r(8, a0Var, iVar);
                        i0Var.t0(objU8);
                    }
                    Function0 function8 = (Function0) objU8;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    boolean zI9 = i0Var.i(iVar);
                    Object objU9 = i0Var.U();
                    if (zI9 || objU9 == w0Var) {
                        final int i6 = 0;
                        objU9 = new Function0() { // from class: in.swiggy.android.compose.search.navigation.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i7 = i6;
                                i iVar2 = iVar;
                                switch (i7) {
                                    case 0:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.b.f37503a);
                                        break;
                                    case 1:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.d.f37505a);
                                        break;
                                    default:
                                        ((SearchBarStateContentKt$rememberParentSearchBarState$2$2) iVar2.f36379e).invoke(in.swiggy.android.compose.search.state.e.f37506a);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU9);
                    }
                    in.swiggy.android.compose.search.screen.a.d(f1Var, list, rVar, list2, aVar2, this.f36417e, this.f36418f, function1, aVar, dVar2, null, zM, h0Var, this.f36419g, q0Var, t0Var, fVar, f0Var, r0Var, zBooleanValue, function2, e0Var, this.f36420h, function3, function4, function5, dVar, this.f36423k, function6, function7, function8, eVar, z, boolValueOf, tVar, this.f36424l, str, (Function0) objU9, androidx.compose.runtime.internal.g.d(1046620546, new androidx.compose.foundation.text.contextmenu.provider.d(iVar, this.D, this.E, this.F, 8), i0Var), e1Var, mapBuilder, mapBuilder2, this.f36425m, i0Var, 134414336);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1884390750, new u(this.b, this.f36415c, this.f36416d, this.f36417e, this.f36418f, this.f36419g, this.f36420h, this.f36421i, this.f36422j, this.f36423k, this.f36424l, this.f36425m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, 0), i0Var2), i0Var2, 48, 1);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-896224921, new u(this.b, this.f36415c, this.f36416d, this.f36417e, this.f36418f, this.f36419g, this.f36420h, this.f36421i, this.f36422j, this.f36423k, this.f36424l, this.f36425m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, 1), i0Var3), i0Var3, 54);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
