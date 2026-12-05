package in.swiggy.android.tejas.feature.statusupdate.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.models.tracknew.o;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/statusupdate/model/a;", "", "", "orderStatus", "Ljava/lang/String;", "getOrderStatus", "()Ljava/lang/String;", "setOrderStatus", "(Ljava/lang/String;)V", "statusMeta", "getStatusMeta", "setStatusMeta", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName(o.ORDER_STATE_MESSAGE_KEY)
    @NotNull
    private String orderStatus;

    @SerializedName("status_meta")
    private String statusMeta;

    public a(String str, String str2) {
        this.orderStatus = str;
        this.statusMeta = str2;
    }
}
