package in.swiggy.android.compose.screen.host;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f3 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34893a;
    public final /* synthetic */ h3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeHostRoute f34894c;

    public /* synthetic */ f3(h3 h3Var, ComposeHostRoute composeHostRoute, int i2) {
        this.f34893a = i2;
        this.b = h3Var;
        this.f34894c = composeHostRoute;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f34893a;
        ComposeHostRoute composeHostRoute = this.f34894c;
        h3 h3Var = this.b;
        switch (i2) {
            case 0:
                return h3Var.e(composeHostRoute);
            default:
                a3 a3VarA = h3Var.b.a(composeHostRoute);
                if (!Intrinsics.e(a3VarA, z2.f35960a) && !Intrinsics.e(a3VarA, y2.f35927a)) {
                    return NavigationRoutingOutcome.Unhandled;
                }
                ComposeHostRoute composeHostRouteB = h3Var.b();
                if (composeHostRouteB == null) {
                    return NavigationRoutingOutcome.Unhandled;
                }
                h3Var.c(composeHostRoute);
                u0 u0Var = h3Var.f34994c;
                String f33929c = composeHostRouteB.getF33929c();
                u0Var.getClass();
                LinkedHashMap linkedHashMap = u0Var.f35669a;
                f33929c.getClass();
                androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) linkedHashMap.get(f33929c);
                if (fVar != null) {
                    fVar.clear();
                }
                String f33929c2 = composeHostRouteB.getF33929c();
                f33929c2.getClass();
                linkedHashMap.remove(f33929c2);
                u0Var.b.remove(f33929c2);
                androidx.navigation3.runtime.f fVar2 = h3Var.f34993a;
                return NavigationRoutingOutcome.CreatedNonResultEntry;
        }
    }
}
