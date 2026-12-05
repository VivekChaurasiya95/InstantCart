package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71946a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e0(Object obj, int i2) {
        this.f71946a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71946a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h0 h0Var = (h0) obj;
                n nVar = h0Var.s;
                nVar.getClass();
                nVar.b = GridDishFirstCartTransitionTracker$PendingTransition.REMOVED;
                h0Var.f71968g.e();
                return Unit.f87273a;
            case 1:
                h0 h0Var2 = (h0) obj;
                q0 q0Var = h0Var2.t;
                in.swiggy.android.widget.grid.dish.first.compose.kit.g0 g0VarH = h0Var2.h();
                q0Var.getClass();
                q0Var.l(null, g0VarH);
                return Unit.f87273a;
            default:
                Map<String, String> extraData = ((AnalyticsData) obj).getExtraData();
                return extraData == null ? p0.c() : extraData;
        }
    }
}
