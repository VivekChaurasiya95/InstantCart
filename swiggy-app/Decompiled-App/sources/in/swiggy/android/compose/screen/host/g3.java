package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g3 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f34951a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeHostRoute f34952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34953d;

    public /* synthetic */ g3(h3 h3Var, Object obj, ComposeHostRoute composeHostRoute, String str) {
        this.f34951a = h3Var;
        this.b = obj;
        this.f34952c = composeHostRoute;
        this.f34953d = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        String str;
        h3 h3Var = this.f34951a;
        Object obj = this.b;
        if (obj == null) {
            z = true;
        } else {
            ComposeHostRoute composeHostRouteA = h3Var.a();
            if (Intrinsics.e(composeHostRouteA != null ? composeHostRouteA.getF34584d() : null, obj)) {
                z = true;
            } else {
                z = false;
            }
        }
        androidx.navigation3.runtime.f fVar = h3Var.f34993a;
        f2 f2Var = h3Var.b;
        if (!z) {
            return NavigationRoutingOutcome.SourceMismatch;
        }
        ComposeHostRoute composeHostRouteB = h3Var.b();
        SearchRoute searchRoute = composeHostRouteB instanceof SearchRoute ? (SearchRoute) composeHostRouteB : null;
        ComposeHostRoute composeHostRouteR0 = this.f34952c;
        if ((composeHostRouteR0 instanceof SearchRoute) && searchRoute != null) {
            Set set = nh.f35316a;
            if (nh.a(searchRoute.b) && nh.a(((SearchRoute) composeHostRouteR0).b)) {
                return h3Var.e(composeHostRouteR0);
            }
        }
        a3 a3VarA = f2Var.a(composeHostRouteR0);
        boolean zE = Intrinsics.e(a3VarA, z2.f35960a);
        String str2 = this.f34953d;
        if (zE || Intrinsics.e(a3VarA, y2.f35927a)) {
            h3Var.c(composeHostRouteR0);
            str = obj != null ? str2 : null;
            if (str != null) {
                composeHostRouteR0 = composeHostRouteR0.r0(str);
            }
            fVar.f11132a.add(composeHostRouteR0);
            return str == null ? NavigationRoutingOutcome.CreatedNonResultEntry : NavigationRoutingOutcome.CreatedResultEntry;
        }
        if (!(a3VarA instanceof x2)) {
            if (a3VarA == null) {
                return NavigationRoutingOutcome.Unhandled;
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        x2 x2Var = (x2) a3VarA;
        u0 u0Var = h3Var.f34994c;
        ComposeHostRoute composeHostRouteB2 = h3Var.b();
        if (composeHostRouteB2 == null || !x2Var.a(composeHostRouteB2)) {
            return NavigationRoutingOutcome.Unhandled;
        }
        str = obj != null ? str2 : null;
        if (str != null) {
            composeHostRouteR0 = composeHostRouteR0.r0(str);
        }
        if (((composeHostRouteR0 instanceof SearchPreSearchRoute) || (composeHostRouteR0 instanceof SearchAutoSuggestRoute) || (composeHostRouteR0 instanceof SearchResultRoute)) && composeHostRouteR0.getF34583c() == null) {
            u0Var.a(composeHostRouteR0, composeHostRouteB2.getF34584d());
        } else {
            h3Var.c(composeHostRouteR0);
            String f34584d = composeHostRouteB2.getF34584d();
            u0Var.getClass();
            f34584d.getClass();
            androidx.navigation3.runtime.f fVar2 = (androidx.navigation3.runtime.f) u0Var.f35669a.get(f34584d);
            if (fVar2 == null) {
                LinkedHashMap linkedHashMap = u0Var.b;
                Object arrayList = linkedHashMap.get(f34584d);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(f34584d, arrayList);
                }
                ((List) arrayList).add(composeHostRouteR0);
            } else {
                fVar2.f11132a.add(composeHostRouteR0);
            }
        }
        return str == null ? NavigationRoutingOutcome.CreatedNonResultEntry : NavigationRoutingOutcome.CreatedResultEntry;
    }
}
