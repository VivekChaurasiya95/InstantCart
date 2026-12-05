package in.swiggy.android.tejas.payment.model.juspay.request;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "", "", "_requestId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "_service", "get_service", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class a {

    @SerializedName("requestId")
    @NotNull
    private final String _requestId;

    @SerializedName(PaymentConstants.SERVICE)
    @NotNull
    private final String _service;

    public a(int i2) {
        this._requestId = androidx.compose.ui.unit.a.g();
        this._service = "in.juspay.ec";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String get_requestId() {
        return this._requestId;
    }

    public a() {
        this(0);
    }
}
