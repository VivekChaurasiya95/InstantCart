package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/a;", "", "<init>", "()V", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "getLongitude", "", "addressType", "Ljava/lang/String;", "getAddressType", "()Ljava/lang/String;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @NotNull
    public static final String ADDRESS_TYPE_DROP = "DROP";

    @NotNull
    public static final String ADDRESS_TYPE_PICKUP = "PICKUP";

    @SerializedName("addressType")
    private final String addressType;

    @SerializedName("lat")
    private final Double latitude;

    @SerializedName("lng")
    private final Double longitude;
}
