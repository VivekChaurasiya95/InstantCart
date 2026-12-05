package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29639a = 1;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DashOrderDetails f29640c;

    public /* synthetic */ e(f fVar, DashOrderDetails dashOrderDetails) {
        this.b = fVar;
        this.f29640c = dashOrderDetails;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29639a;
        DashOrderDetails dashOrderDetails = this.f29640c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                int status = dashOrderDetails.getStatus();
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = fVar.f29667c;
                if (status == 17) {
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                    fVar2.P();
                    in.swiggy.android.feature.navigator.a.a(fVar2.f29601l, new com.moengage.pushbase.internal.action.b(fVar2, dashOrderDetails, false, 24));
                } else {
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar3 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                    String orderId = dashOrderDetails.getOrderId();
                    fVar3.getClass();
                    orderId.getClass();
                    fVar3.P();
                    in.swiggy.android.feature.navigator.a.a(fVar3.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar3, orderId, 0));
                }
                break;
            default:
                in.swiggy.android.accounts.fragmentservices.impl.f fVar4 = (in.swiggy.android.accounts.fragmentservices.impl.f) fVar.f29667c;
                fVar4.P();
                in.swiggy.android.feature.navigator.a.a(fVar4.f29601l, new com.moengage.pushbase.internal.action.b(fVar4, dashOrderDetails, false, 24));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(DashOrderDetails dashOrderDetails, f fVar) {
        this.f29640c = dashOrderDetails;
        this.b = fVar;
    }
}
