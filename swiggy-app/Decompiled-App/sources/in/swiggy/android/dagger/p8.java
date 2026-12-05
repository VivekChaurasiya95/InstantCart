package in.swiggy.android.dagger;

import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class p8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuRoute f40153a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.usecase.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f40154c;

    public p8(MenuRoute menuRoute, in.swiggy.android.tejas.feature.menu.usecase.impl.a aVar, in.swiggy.koordinates.core.e eVar) {
        this.f40153a = menuRoute;
        this.b = aVar;
        this.f40154c = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    public final Object a(String str, String str2, Double d2, Double d3, kotlin.coroutines.d dVar) {
        FlowContext flowContext;
        String str3;
        MenuRoute menuRoute = this.f40153a;
        String str4 = menuRoute.T;
        if (str4 != null && !StringsKt.T(str4) && ((str3 = menuRoute.U) == null || StringsKt.T(str3))) {
            return null;
        }
        in.swiggy.koordinates.core.e eVar = this.f40154c;
        double dDoubleValue = d2 != null ? d2.doubleValue() : eVar.f85061a;
        double dDoubleValue2 = d3 != null ? d3.doubleValue() : eVar.b;
        String str5 = menuRoute.f34500f;
        String str6 = menuRoute.y;
        if (str6 == null) {
            flowContext = null;
        } else {
            String str7 = !StringsKt.T(str6) ? str6 : null;
            if (str7 == null) {
                flowContext = null;
            } else {
                Long l2 = menuRoute.C;
                long jLongValue = l2 != null ? l2.longValue() : 0L;
                Long l3 = menuRoute.D;
                flowContext = new FlowContext(str7, jLongValue, l3 != null ? l3.longValue() : 0L, menuRoute.E);
            }
        }
        return this.b.a(dDoubleValue, dDoubleValue2, new in.swiggy.android.tejas.feature.relevance.model.k(str, null, null, null, str5, flowContext, null, 158), str2, (SuspendLambda) dVar);
    }
}
