package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantDisabledInfo;", "Ljava/io/Serializable;", "", "isDisabled", "Z", "b", "()Z", "c", "(Z)V", "", "disabledDescription", "Ljava/lang/String;", "a", "()Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantDisabledInfo implements Serializable {

    @SerializedName("disabled_description")
    @NotNull
    private String disabledDescription;

    @SerializedName("is_disabled")
    private boolean isDisabled;

    public RestaurantDisabledInfo(int i2) {
        this.isDisabled = false;
        this.disabledDescription = "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisabledDescription() {
        return this.disabledDescription;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    public final void c(boolean z) {
        this.isDisabled = z;
    }

    public final void d(String str) {
        str.getClass();
        this.disabledDescription = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestaurantDisabledInfo)) {
            return false;
        }
        RestaurantDisabledInfo restaurantDisabledInfo = (RestaurantDisabledInfo) obj;
        return this.isDisabled == restaurantDisabledInfo.isDisabled && Intrinsics.e(this.disabledDescription, restaurantDisabledInfo.disabledDescription);
    }

    public final int hashCode() {
        return this.disabledDescription.hashCode() + (Boolean.hashCode(this.isDisabled) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("RestaurantDisabledInfo(isDisabled=", ", disabledDescription=", this.disabledDescription, this.isDisabled, ")");
    }

    public RestaurantDisabledInfo() {
        this(0);
    }
}
