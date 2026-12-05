package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/PaymentSuccessData;", "", EntityTileTextContainer.RX_NAME, "", "address", "time", "", "webViewUrl", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "orderId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRestaurantName", "()Ljava/lang/String;", "getAddress", "getTime", "()J", "getWebViewUrl", "getRestaurantId", "getOrderId", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentSuccessData {

    @NotNull
    private final String address;

    @NotNull
    private final String orderId;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String restaurantName;
    private final long time;

    @NotNull
    private final String userId;
    private final String webViewUrl;

    public PaymentSuccessData(@NotNull String str, @NotNull String str2, long j2, String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        androidx.compose.ui.unit.a.w(str, str2, str4, str5, str6);
        this.restaurantName = str;
        this.address = str2;
        this.time = j2;
        this.webViewUrl = str3;
        this.restaurantId = str4;
        this.orderId = str5;
        this.userId = str6;
    }

    public static /* synthetic */ PaymentSuccessData copy$default(PaymentSuccessData paymentSuccessData, String str, String str2, long j2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentSuccessData.restaurantName;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentSuccessData.address;
        }
        if ((i2 & 4) != 0) {
            j2 = paymentSuccessData.time;
        }
        if ((i2 & 8) != 0) {
            str3 = paymentSuccessData.webViewUrl;
        }
        if ((i2 & 16) != 0) {
            str4 = paymentSuccessData.restaurantId;
        }
        if ((i2 & 32) != 0) {
            str5 = paymentSuccessData.orderId;
        }
        if ((i2 & 64) != 0) {
            str6 = paymentSuccessData.userId;
        }
        long j3 = j2;
        return paymentSuccessData.copy(str, str2, j3, str3, str4, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    public final PaymentSuccessData copy(@NotNull String restaurantName, @NotNull String address, long time, String webViewUrl, @NotNull String restaurantId, @NotNull String orderId, @NotNull String userId) {
        restaurantName.getClass();
        address.getClass();
        restaurantId.getClass();
        orderId.getClass();
        userId.getClass();
        return new PaymentSuccessData(restaurantName, address, time, webViewUrl, restaurantId, orderId, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSuccessData)) {
            return false;
        }
        PaymentSuccessData paymentSuccessData = (PaymentSuccessData) other;
        return Intrinsics.e(this.restaurantName, paymentSuccessData.restaurantName) && Intrinsics.e(this.address, paymentSuccessData.address) && this.time == paymentSuccessData.time && Intrinsics.e(this.webViewUrl, paymentSuccessData.webViewUrl) && Intrinsics.e(this.restaurantId, paymentSuccessData.restaurantId) && Intrinsics.e(this.orderId, paymentSuccessData.orderId) && Intrinsics.e(this.userId, paymentSuccessData.userId);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    public int hashCode() {
        int iC = l.c(w.b(this.restaurantName.hashCode() * 31, 31, this.address), 31, this.time);
        String str = this.webViewUrl;
        return this.userId.hashCode() + w.b(w.b((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.restaurantId), 31, this.orderId);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantName;
        String str2 = this.address;
        long j2 = this.time;
        String str3 = this.webViewUrl;
        String str4 = this.restaurantId;
        String str5 = this.orderId;
        String str6 = this.userId;
        StringBuilder sbW = w.w("PaymentSuccessData(restaurantName=", str, ", address=", str2, ", time=");
        sbW.append(j2);
        sbW.append(", webViewUrl=");
        sbW.append(str3);
        androidx.compose.ui.unit.a.z(sbW, ", restaurantId=", str4, ", orderId=", str5);
        return w.p(sbW, ", userId=", str6, ")");
    }
}
