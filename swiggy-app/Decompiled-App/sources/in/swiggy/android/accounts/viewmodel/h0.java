package in.swiggy.android.accounts.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29727a;
    public final /* synthetic */ i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a f29728c;

    public /* synthetic */ h0(i0 i0Var, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar, int i2) {
        this.f29727a = i2;
        this.b = i0Var;
        this.f29728c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29727a;
        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar = this.f29728c;
        i0 i0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.order.history.model.d ratingInfoIM = aVar.getRatingInfoIM();
                if (ratingInfoIM != null) {
                    i0.p4(i0Var, aVar.getOrderId(), ratingInfoIM.getIsRated());
                }
                break;
            case 1:
                i0.t4(i0Var, aVar.getOrderId());
                break;
            case 2:
                in.swiggy.android.tejas.feature.order.history.model.d ratingInfoIM2 = aVar.getRatingInfoIM();
                if (ratingInfoIM2 != null) {
                    i0.p4(i0Var, aVar.getOrderId(), ratingInfoIM2.getIsRated());
                }
                break;
            default:
                i0.t4(i0Var, aVar.getOrderId());
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h0(in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar, i0 i0Var, int i2) {
        this.f29727a = i2;
        this.f29728c = aVar;
        this.b = i0Var;
    }
}
