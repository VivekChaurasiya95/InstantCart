package in.swiggy.android.tejas.payment.manager;

import in.swiggy.android.tejas.payment.IRefundsAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final IRefundsAPI refundsAPI;

    public d(IRefundsAPI iRefundsAPI) {
        this.refundsAPI = iRefundsAPI;
    }

    public final io.reactivex.d a() {
        return this.refundsAPI.removeRefundsNotification();
    }
}
