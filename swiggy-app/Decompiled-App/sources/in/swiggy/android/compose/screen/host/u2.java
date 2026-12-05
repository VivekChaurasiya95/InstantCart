package in.swiggy.android.compose.screen.host;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35671a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35673d;

    public /* synthetic */ u2(int i2, Object obj, Object obj2, Object obj3) {
        this.f35671a = i2;
        this.f35672c = obj;
        this.b = obj2;
        this.f35673d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f35671a;
        Object obj = this.f35673d;
        Object obj2 = this.b;
        Object obj3 = this.f35672c;
        androidx.navigation3.runtime.f fVar = null;
        switch (i2) {
            case 0:
                v2 v2Var = (v2) obj3;
                in.swiggy.android.compose.navigation.kit.a aVar = (in.swiggy.android.compose.navigation.kit.a) obj;
                in.swiggy.android.compose.navigation.b bVar = v2Var.f35764c;
                String str = aVar.b;
                bVar.getClass();
                str.getClass();
                obj2.getClass();
                com.payu.crashlogger.e.p();
                if (StringsKt.T(str)) {
                    com.google.gson.internal.c.t("requestId must not be blank");
                    return null;
                }
                if (bVar.f33833a != null) {
                    defpackage.e.f("A navigation invocation is already active");
                    return null;
                }
                bVar.f33833a = str;
                bVar.b = obj2;
                bVar.f33834c = null;
                try {
                    in.swiggy.android.deeplink.c cVar = v2Var.f35763a;
                    Intent intent = new Intent();
                    intent.setData(Uri.parse(aVar.f33847a));
                    cVar.a(intent, v2Var.b, true);
                    return bVar.a();
                } catch (Throwable th) {
                    com.payu.crashlogger.e.p();
                    if (bVar.f33833a != null) {
                        bVar.a();
                    }
                    throw th;
                }
            default:
                h3 h3Var = (h3) obj3;
                in.swiggy.android.compose.navigation.kit.b bVar2 = (in.swiggy.android.compose.navigation.kit.b) obj;
                ComposeHostRoute composeHostRouteA = h3Var.a();
                if (composeHostRouteA == null) {
                    return NavigationCompletionOutcome.Rejected;
                }
                if (!Intrinsics.e(composeHostRouteA.getF34558e(), obj2) || !Intrinsics.e(composeHostRouteA.getF34557d(), bVar2.f33848a)) {
                    return NavigationCompletionOutcome.Rejected;
                }
                in.swiggy.android.compose.navigation.h hVar = h3Var.f34996e;
                hVar.getClass();
                com.payu.crashlogger.e.p();
                if (hVar.f33845a == 0) {
                    hVar.a().f33844a.r(bVar2);
                } else {
                    hVar.b.add(bVar2);
                }
                if (composeHostRouteA == h3Var.b()) {
                    return h3Var.d();
                }
                ComposeHostRoute composeHostRouteB = h3Var.b();
                if (composeHostRouteB != null) {
                    u0 u0Var = h3Var.f34994c;
                    String c0 = composeHostRouteB.getF34558e();
                    u0Var.getClass();
                    c0.getClass();
                    fVar = (androidx.navigation3.runtime.f) u0Var.f35669a.get(c0);
                }
                if (fVar != null) {
                }
                return NavigationCompletionOutcome.Completed;
        }
    }
}
