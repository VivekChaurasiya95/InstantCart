package in.swiggy.android.compose.screen.host;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35223a = 0;
    public final /* synthetic */ v4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeHostActivity f35224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35225d;

    public /* synthetic */ m1(ComposeHostActivity composeHostActivity, v4 v4Var, int i2) {
        this.f35224c = composeHostActivity;
        this.b = v4Var;
        this.f35225d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35223a;
        int i3 = this.f35225d;
        ComposeHostActivity composeHostActivity = this.f35224c;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = ComposeHostActivity.F;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{androidx.navigationevent.compose.b.f11228a.a(composeHostActivity), r7.b.a(composeHostActivity.E)}, androidx.compose.runtime.internal.g.d(1935279146, new m1(this.b, composeHostActivity, i3), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = ComposeHostActivity.F;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ImmutableSet immutableSet = composeHostActivity.n;
                    if (immutableSet == null) {
                        Intrinsics.l("entryInstallers");
                        throw null;
                    }
                    Set set = composeHostActivity.o;
                    if (set == null) {
                        Intrinsics.l("routeResolvers");
                        throw null;
                    }
                    a2 a2Var = composeHostActivity.s;
                    if (a2Var == null) {
                        Intrinsics.l("commandSink");
                        throw null;
                    }
                    ImmutableSet immutableSet2 = composeHostActivity.p;
                    if (immutableSet2 == null) {
                        Intrinsics.l("warmLaunchPolicies");
                        throw null;
                    }
                    in.swiggy.android.compose.navigation.i iVar = composeHostActivity.v;
                    if (iVar == null) {
                        Intrinsics.l("navigationResultDecorator");
                        throw null;
                    }
                    in.swiggy.android.compose.navigation.d dVar = composeHostActivity.x;
                    if (dVar == null) {
                        Intrinsics.l("entryNavigationHandlerFactory");
                        throw null;
                    }
                    in.swiggy.android.compose.navigation.h hVar = composeHostActivity.w;
                    if (hVar == null) {
                        Intrinsics.l("navigationResultBusProvider");
                        throw null;
                    }
                    c2 c2Var = composeHostActivity.q;
                    if (c2Var == null) {
                        Intrinsics.l("componentStore");
                        throw null;
                    }
                    w2 w2VarJ0 = composeHostActivity.J0();
                    a2 a2Var2 = composeHostActivity.r;
                    if (a2Var2 == null) {
                        Intrinsics.l("commandSource");
                        throw null;
                    }
                    r2.a(this.b, immutableSet, set, a2Var, immutableSet2, iVar, dVar, hVar, c2Var, w2VarJ0, a2Var2, androidx.compose.ui.graphics.i0.b(i3), i0Var2, 18874368);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ m1(v4 v4Var, ComposeHostActivity composeHostActivity, int i2) {
        this.b = v4Var;
        this.f35224c = composeHostActivity;
        this.f35225d = i2;
    }
}
