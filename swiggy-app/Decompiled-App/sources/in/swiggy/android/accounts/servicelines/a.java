package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29633a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DashOrderDetails f29634c;

    public /* synthetic */ a(DashOrderDetails dashOrderDetails, c cVar) {
        this.f29633a = 0;
        this.f29634c = dashOrderDetails;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29633a;
        DashOrderDetails dashOrderDetails = this.f29634c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = cVar.f29667c;
                if (dashOrderDetails.getType() == 5) {
                    String orderId = dashOrderDetails.getOrderId();
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                    if (orderId != null) {
                        fVar.P();
                        in.swiggy.android.feature.navigator.a.a(fVar.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar, orderId, 13));
                    } else {
                        fVar.getClass();
                    }
                } else if (dashOrderDetails.getType() == 6) {
                    String orderId2 = dashOrderDetails.getOrderId();
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                    if (orderId2 != null) {
                        fVar2.P();
                        in.swiggy.android.feature.navigator.a.a(fVar2.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar2, orderId2, 1));
                    } else {
                        fVar2.getClass();
                    }
                } else if (dashOrderDetails.getType() == 7) {
                    String orderId3 = dashOrderDetails.getOrderId();
                    in.swiggy.android.accounts.fragmentservices.impl.f fVar3 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
                    if (orderId3 != null) {
                        fVar3.P();
                        in.swiggy.android.feature.navigator.a.a(fVar3.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar3, orderId3, 2));
                    } else {
                        fVar3.getClass();
                    }
                } else if (dashOrderDetails.getType() == 4) {
                    ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar).V(dashOrderDetails.getOrderId(), true);
                } else {
                    ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar).V(dashOrderDetails.getOrderId(), false);
                }
                break;
            case 1:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) cVar.f29667c).X(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                break;
            case 2:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) cVar.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                break;
            case 3:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) cVar.f29667c).W(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                break;
            default:
                in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2 = cVar.f29667c;
                in.swiggy.android.accounts.fragmentservices.impl.f fVar4 = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar2;
                fVar4.e0(dashOrderDetails.getType(), dashOrderDetails.getOrderId());
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(c cVar, DashOrderDetails dashOrderDetails, int i2) {
        this.f29633a = i2;
        this.b = cVar;
        this.f29634c = dashOrderDetails;
    }
}
