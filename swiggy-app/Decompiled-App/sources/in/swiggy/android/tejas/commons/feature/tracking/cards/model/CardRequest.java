package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.maps.model.LatLng;
import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eBS\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0011\u0012\u0006\u0010\u0007\u001a\u00020\u0011\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0012J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0006HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R,\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequest;", "", "orderId", "", "orderLatLng", "showRateApp", "", "showNps", APIConstants.BIN_INFO_MESSAGE_VERSION, "cardMetaData", "", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequestMetadata;", "orderType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "", "(Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;ZZLjava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getOrderLatLng", "setOrderLatLng", "getShowRateApp", "()Ljava/lang/Integer;", "setShowRateApp", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getShowNps", "setShowNps", "getMessageVersion", "setMessageVersion", "getCardMetaData", "()Ljava/util/Map;", "setCardMetaData", "(Ljava/util/Map;)V", "getOrderType", "setOrderType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequest;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardRequest {

    @SerializedName("cardMetaData")
    private Map<String, CardRequestMetadata> cardMetaData;

    @SerializedName(APIConstants.BIN_INFO_MESSAGE_VERSION)
    private String messageVersion;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("latlng")
    private String orderLatLng;

    @SerializedName("orderType")
    private String orderType;

    @SerializedName("showNps")
    private Integer showNps;

    @SerializedName("showRateApp")
    private Integer showRateApp;

    /* JADX WARN: Illegal instructions before constructor call */
    public CardRequest(String str, LatLng latLng, boolean z, boolean z2, @NotNull String str2, Map<String, CardRequestMetadata> map, @NotNull String str3) {
        String str4;
        str2.getClass();
        str3.getClass();
        if (latLng != null) {
            str4 = latLng.f21233a + "," + latLng.b;
        } else {
            str4 = null;
        }
        this(str, str4, Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0), str2, map, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardRequest copy$default(CardRequest cardRequest, String str, String str2, Integer num, Integer num2, String str3, Map map, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardRequest.orderId;
        }
        if ((i2 & 2) != 0) {
            str2 = cardRequest.orderLatLng;
        }
        if ((i2 & 4) != 0) {
            num = cardRequest.showRateApp;
        }
        if ((i2 & 8) != 0) {
            num2 = cardRequest.showNps;
        }
        if ((i2 & 16) != 0) {
            str3 = cardRequest.messageVersion;
        }
        if ((i2 & 32) != 0) {
            map = cardRequest.cardMetaData;
        }
        if ((i2 & 64) != 0) {
            str4 = cardRequest.orderType;
        }
        Map map2 = map;
        String str5 = str4;
        String str6 = str3;
        Integer num3 = num;
        return cardRequest.copy(str, str2, num3, num2, str6, map2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderLatLng() {
        return this.orderLatLng;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getShowRateApp() {
        return this.showRateApp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getShowNps() {
        return this.showNps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessageVersion() {
        return this.messageVersion;
    }

    public final Map<String, CardRequestMetadata> component6() {
        return this.cardMetaData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    @NotNull
    public final CardRequest copy(String orderId, String orderLatLng, Integer showRateApp, Integer showNps, String messageVersion, Map<String, CardRequestMetadata> cardMetaData, String orderType) {
        return new CardRequest(orderId, orderLatLng, showRateApp, showNps, messageVersion, cardMetaData, orderType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRequest)) {
            return false;
        }
        CardRequest cardRequest = (CardRequest) other;
        return Intrinsics.e(this.orderId, cardRequest.orderId) && Intrinsics.e(this.orderLatLng, cardRequest.orderLatLng) && Intrinsics.e(this.showRateApp, cardRequest.showRateApp) && Intrinsics.e(this.showNps, cardRequest.showNps) && Intrinsics.e(this.messageVersion, cardRequest.messageVersion) && Intrinsics.e(this.cardMetaData, cardRequest.cardMetaData) && Intrinsics.e(this.orderType, cardRequest.orderType);
    }

    public final Map<String, CardRequestMetadata> getCardMetaData() {
        return this.cardMetaData;
    }

    public final String getMessageVersion() {
        return this.messageVersion;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getOrderLatLng() {
        return this.orderLatLng;
    }

    public final String getOrderType() {
        return this.orderType;
    }

    public final Integer getShowNps() {
        return this.showNps;
    }

    public final Integer getShowRateApp() {
        return this.showRateApp;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderLatLng;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.showRateApp;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.showNps;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.messageVersion;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, CardRequestMetadata> map = this.cardMetaData;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.orderType;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCardMetaData(Map<String, CardRequestMetadata> map) {
        this.cardMetaData = map;
    }

    public final void setMessageVersion(String str) {
        this.messageVersion = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOrderLatLng(String str) {
        this.orderLatLng = str;
    }

    public final void setOrderType(String str) {
        this.orderType = str;
    }

    public final void setShowNps(Integer num) {
        this.showNps = num;
    }

    public final void setShowRateApp(Integer num) {
        this.showRateApp = num;
    }

    @NotNull
    public String toString() {
        String str = this.orderId;
        String str2 = this.orderLatLng;
        Integer num = this.showRateApp;
        Integer num2 = this.showNps;
        String str3 = this.messageVersion;
        Map<String, CardRequestMetadata> map = this.cardMetaData;
        String str4 = this.orderType;
        StringBuilder sbW = w.w("CardRequest(orderId=", str, ", orderLatLng=", str2, ", showRateApp=");
        a1.A(sbW, num, ", showNps=", num2, ", messageVersion=");
        sbW.append(str3);
        sbW.append(", cardMetaData=");
        sbW.append(map);
        sbW.append(", orderType=");
        return l.v(sbW, str4, ")");
    }

    public CardRequest(String str, String str2, Integer num, Integer num2, String str3, Map<String, CardRequestMetadata> map, String str4) {
        this.orderId = str;
        this.orderLatLng = str2;
        this.showRateApp = num;
        this.showNps = num2;
        this.messageVersion = str3;
        this.cardMetaData = map;
        this.orderType = str4;
    }

    public /* synthetic */ CardRequest(String str, String str2, Integer num, Integer num2, String str3, Map map, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : num, (i2 & 8) != 0 ? 0 : num2, (i2 & 16) != 0 ? null : str3, (Map<String, CardRequestMetadata>) ((i2 & 32) != 0 ? null : map), (i2 & 64) != 0 ? null : str4);
    }

    public CardRequest() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
