package in.swiggy.android.dash.databinding;

import com.newrelic.agent.android.Agent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40785a;
    public in.swiggy.android.dash.orderdetails.refund.d b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f40785a) {
            case 0:
                in.swiggy.android.dash.orderdetails.refund.d dVar = this.b;
                dVar.f40853i.f(true);
                dVar.f40851g.f(false);
                dVar.a(Agent.MONO_INSTRUMENTATION_FLAG);
                break;
            default:
                in.swiggy.android.dash.orderdetails.refund.d dVar2 = this.b;
                dVar2.f40852h.f(true);
                dVar2.f40851g.f(false);
                dVar2.a("YES");
                break;
        }
        return null;
    }
}
