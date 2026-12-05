package in.swiggy.android.tejas.feature.order.history;

import in.swiggy.android.dependencyconfig.d;
import io.reactivex.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements IOrderHistoryAPI {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String GIFTING_ORDER_TYPE = "GIFTING";

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final IOrderHistoryJsonAPI orderHistoryJsonAPI;

    @NotNull
    private final IOrderHistoryProtoAPI orderHistoryProtoAPI;

    public b(IOrderHistoryJsonAPI iOrderHistoryJsonAPI, IOrderHistoryProtoAPI iOrderHistoryProtoAPI, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.orderHistoryJsonAPI = iOrderHistoryJsonAPI;
        this.orderHistoryProtoAPI = iOrderHistoryProtoAPI;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.order.history.IOrderHistoryAPI
    public final t getGiftingOrderHistory(int i2, String str) {
        return ((d) this.appBuildDetails).g() ? this.orderHistoryProtoAPI.getGiftingOrderHistory(GIFTING_ORDER_TYPE, i2, str) : this.orderHistoryJsonAPI.getGiftingOrderHistory(GIFTING_ORDER_TYPE, i2, str);
    }

    @Override // in.swiggy.android.tejas.feature.order.history.IOrderHistoryAPI
    public final t getOrderHistory(int i2, String str) {
        return ((d) this.appBuildDetails).g() ? this.orderHistoryProtoAPI.getOrderHistory(i2, str) : this.orderHistoryJsonAPI.getOrderHistory(i2, str);
    }
}
