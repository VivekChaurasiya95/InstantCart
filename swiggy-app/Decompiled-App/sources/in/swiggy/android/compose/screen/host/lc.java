package in.swiggy.android.compose.screen.host;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lc implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35212a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35213c;

    public /* synthetic */ lc(int i2, Object obj, Object obj2) {
        this.f35212a = i2;
        this.b = obj;
        this.f35213c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        if (r13.equals(r1 != null ? r1.getC0() : null) != false) goto L92;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        Object failure;
        int i2 = 4;
        androidx.navigation3.runtime.f fVar = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        labelViewAttributes = null;
        LabelViewAttributes labelViewAttributes = null;
        switch (this.f35212a) {
            case 0:
                oc ocVar = (oc) this.b;
                String str = (String) this.f35213c;
                in.swiggy.android.dagger.u8 u8Var = ocVar.f35346l;
                MenuGroupOrderController$create$createGroupOrder$1$1 menuGroupOrderController$create$createGroupOrder$1$1 = new MenuGroupOrderController$create$createGroupOrder$1$1(0, ocVar, oc.class, "onInteractionRefresh", "onInteractionRefresh()V", 0);
                u8Var.getClass();
                in.swiggy.android.dagger.u8.a(u8Var, InteractionType.CREATE, null, null, str, null, null, menuGroupOrderController$create$createGroupOrder$1$1, 54);
                return Unit.f87273a;
            case 1:
                j1 j1Var = (j1) this.b;
                if (!j1Var.T3((in.swiggy.android.foodcart.partialcart.e) this.f35213c)) {
                    j1Var.U3();
                }
                return Unit.f87273a;
            case 2:
                od odVar = (od) this.b;
                Function0 function0 = (Function0) this.f35213c;
                odVar.f35348a = null;
                function0.invoke();
                return Unit.f87273a;
            case 3:
                h3 h3Var = (h3) this.b;
                a2 a2Var = (a2) this.f35213c;
                if (((NavigationBackOutcome) h3Var.f34996e.b(new lc(i2, h3Var, fVar))) == NavigationBackOutcome.AtActivityRoot) {
                    a2Var.f34619a.a(u1.f35670a);
                }
                return Unit.f87273a;
            case 4:
                h3 h3Var2 = (h3) this.b;
                Object obj = this.f35213c;
                if (obj != null) {
                    ComposeHostRoute composeHostRouteB = h3Var2.b();
                    if (composeHostRouteB != null) {
                        if (!obj.equals(composeHostRouteB.getF33965g())) {
                            ComposeHostRoute composeHostRouteA = h3Var2.a();
                        }
                        break;
                    }
                    return NavigationBackOutcome.SourceMismatch;
                }
                ComposeHostRoute composeHostRouteA2 = h3Var2.a();
                if (composeHostRouteA2 == null) {
                    return NavigationBackOutcome.AtActivityRoot;
                }
                String a0 = composeHostRouteA2.getF33964f();
                if (a0 != null) {
                    in.swiggy.android.compose.navigation.h hVar = h3Var2.f34996e;
                    in.swiggy.android.compose.navigation.kit.b bVar = new in.swiggy.android.compose.navigation.kit.b(0, null, a0);
                    hVar.getClass();
                    com.payu.crashlogger.e.p();
                    if (hVar.f33845a == 0) {
                        hVar.a().f33844a.r(bVar);
                    } else {
                        hVar.b.add(bVar);
                    }
                }
                if (composeHostRouteA2 == h3Var2.b()) {
                    int i3 = t2.f35600a[h3Var2.d().ordinal()];
                    if (i3 == 1) {
                        return NavigationBackOutcome.Popped;
                    }
                    if (i3 == 2) {
                        return NavigationBackOutcome.AtActivityRoot;
                    }
                    if (i3 == 3) {
                        return NavigationBackOutcome.SourceMismatch;
                    }
                    androidx.work.impl.model.p.j();
                    return null;
                }
                ComposeHostRoute composeHostRouteB2 = h3Var2.b();
                if (composeHostRouteB2 != null) {
                    u0 u0Var = h3Var2.f34994c;
                    String c0 = composeHostRouteB2.getF33965g();
                    u0Var.getClass();
                    c0.getClass();
                    fVar = (androidx.navigation3.runtime.f) u0Var.f35669a.get(c0);
                }
                if (fVar != null) {
                }
                return NavigationBackOutcome.Popped;
            case 5:
                y5 y5Var = (y5) this.b;
                x5 x5Var = (x5) this.f35213c;
                synchronized (y5Var.f35930a) {
                    x5Var.f35863a = null;
                    kotlin.collections.f0.A(y5Var.f35930a, new eg(x5Var, i2));
                }
                return Unit.f87273a;
            case 6:
                x7 x7Var = (x7) this.b;
                androidx.compose.ui.layout.c0 c0Var = ((u7) this.f35213c).b;
                View view = x7Var.f35874j;
                if (view != null && c0Var.f() && ((int) (c0Var.g() >> 32)) > 0 && ((int) (c0Var.g() & 4294967295L)) > 0) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = com.facebook.internal.x.q(c0Var, true);
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    boolean z = failure instanceof Result.Failure;
                    Object obj2 = failure;
                    if (z) {
                        obj2 = null;
                    }
                    androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) obj2;
                    if (cVar != null) {
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        int[] iArr2 = new int[2];
                        view.getLocationOnScreen(iArr2);
                        float f2 = cVar.f6993a;
                        int i4 = (int) f2;
                        float f3 = cVar.b;
                        int i5 = (int) f3;
                        int i6 = (int) (cVar.f6994c - f2);
                        int i7 = (int) (cVar.f6995d - f3);
                        int i8 = iArr[0];
                        int i9 = iArr[1];
                        int width = view.getWidth() + i8;
                        int height = view.getHeight() + i9;
                        if (i4 >= i8 && i5 >= i9 && i4 + i6 <= width && i5 + i7 <= height) {
                            labelViewAttributes = new LabelViewAttributes((i4 + iArr2[0]) - iArr[0], (i5 + iArr2[1]) - iArr[1], i6, i7);
                        }
                    }
                    break;
                }
                return labelViewAttributes == null ? new LabelViewAttributes(0, 0, 0, 0) : labelViewAttributes;
            case 7:
                return Integer.valueOf(((androidx.compose.ui.unit.d) this.b).S(((vb) this.f35213c).f35804e));
            case 8:
                oc ocVar2 = (oc) this.b;
                lc lcVar = (lc) this.f35213c;
                ICartServiceProvider.clearAllFoodCarts$default(ocVar2.f35341g, null, 1, null);
                lcVar.invoke();
                return Unit.f87273a;
            case 9:
                pb pbVar = (pb) this.b;
                String str2 = ((yc) ((id) this.f35213c)).f35946a;
                str2.getClass();
                if (StringsKt.T(str2) || str2.equals(pbVar.b.f35390c)) {
                    pbVar.r4();
                } else {
                    pbVar.z4(str2, "store-selector");
                }
                return Unit.f87273a;
            case 10:
                ((Function1) this.b).invoke(((xe) this.f35213c).f35908a);
                return Unit.f87273a;
            case 11:
                ig igVar = (ig) this.b;
                LabelViewAttributes labelViewAttributes2 = (LabelViewAttributes) this.f35213c;
                LabelViewAttributes labelViewAttributesC = igVar.c(igVar.r);
                return labelViewAttributesC == null ? labelViewAttributes2 : labelViewAttributesC;
            case 12:
                LabelViewAttributes labelViewAttributesD = ((ig) this.b).d(((kg) this.f35213c).f35168a);
                return labelViewAttributesD == null ? new LabelViewAttributes(0, 0, 0, 0) : labelViewAttributesD;
            case 13:
                LabelViewAttributes labelViewAttributesE = ((ig) this.b).e(((in.swiggy.android.widget.dish.compose.kit.s0) this.f35213c).f70954a);
                return labelViewAttributesE == null ? new LabelViewAttributes(0, 0, 0, 0) : labelViewAttributesE;
            default:
                View view2 = (View) this.b;
                Function1 function1 = (Function1) this.f35213c;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                function1.invoke(Boolean.FALSE);
                return Unit.f87273a;
        }
    }
}
