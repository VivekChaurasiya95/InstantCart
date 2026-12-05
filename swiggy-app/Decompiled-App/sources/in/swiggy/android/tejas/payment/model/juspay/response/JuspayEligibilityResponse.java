package in.swiggy.android.tejas.payment.model.juspay.response;

import androidx.activity.a;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayBaseResponse;", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload;", "<init>", "()V", "Payload", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class JuspayEligibilityResponse extends JuspayBaseResponse<Payload> {
    public JuspayEligibilityResponse() {
        super(null, null, 3, null);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload;", "Lin/swiggy/android/tejas/payment/model/juspay/response/BasePayloadJuspay;", "appsData", "", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData;", "<init>", "(Ljava/util/List;)V", "getAppsData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AppsData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Payload extends BasePayloadJuspay {

        @SerializedName("apps")
        private final List<AppsData> appsData;

        public /* synthetic */ Payload(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Payload copy$default(Payload payload, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = payload.appsData;
            }
            return payload.copy(list);
        }

        public final List<AppsData> component1() {
            return this.appsData;
        }

        @NotNull
        public final Payload copy(List<AppsData> appsData) {
            return new Payload(appsData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Payload) && Intrinsics.e(this.appsData, ((Payload) other).appsData);
        }

        public final List<AppsData> getAppsData() {
            return this.appsData;
        }

        public int hashCode() {
            List<AppsData> list = this.appsData;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return a.k("Payload(appsData=", ")", this.appsData);
        }

        public Payload(List<AppsData> list) {
            super(null, 1, null);
            this.appsData = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Payload() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData;", "", "paymentMethodsEligibility", "", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods;", "<init>", "(Ljava/util/List;)V", "getPaymentMethodsEligibility", "()Ljava/util/List;", "PaymentMethods", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class AppsData {

            @SerializedName("paymentMethodsEligibility")
            private final List<PaymentMethods> paymentMethodsEligibility;

            public AppsData(List<PaymentMethods> list) {
                this.paymentMethodsEligibility = list;
            }

            public final List<PaymentMethods> getPaymentMethodsEligibility() {
                return this.paymentMethodsEligibility;
            }

            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0015BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods;", "", "paymentMethodType", "", "paymentMethod", "layout", "Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods$Layoutdata;", "isEligible", "", "flowType", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods$Layoutdata;ZLjava/lang/String;Ljava/lang/String;)V", "getPaymentMethodType", "()Ljava/lang/String;", "getPaymentMethod", "getLayout", "()Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods$Layoutdata;", "()Z", "getFlowType", "getDescription", "Layoutdata", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class PaymentMethods {

                @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
                private final String description;

                @SerializedName("flowType")
                private final String flowType;

                @SerializedName("isEligible")
                private final boolean isEligible;

                @SerializedName("layout")
                private final Layoutdata layout;

                @SerializedName("paymentMethod")
                private final String paymentMethod;

                @SerializedName("paymentMethodType")
                private final String paymentMethodType;

                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/response/JuspayEligibilityResponse$Payload$AppsData$PaymentMethods$Layoutdata;", "", EntityTileTextContainer.TITLE, "", "subText", "icon", "ctaText", "bannerText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubText", "getIcon", "getCtaText", "getBannerText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final class Layoutdata {

                    @SerializedName("bannerText")
                    private final String bannerText;

                    @SerializedName("ctaText")
                    private final String ctaText;

                    @SerializedName("icon")
                    private final String icon;

                    @SerializedName("subText")
                    private final String subText;

                    @SerializedName(EntityTileTextContainer.TITLE)
                    private final String title;

                    public Layoutdata(String str, String str2, String str3, String str4, String str5) {
                        this.title = str;
                        this.subText = str2;
                        this.icon = str3;
                        this.ctaText = str4;
                        this.bannerText = str5;
                    }

                    public final String getBannerText() {
                        return this.bannerText;
                    }

                    public final String getCtaText() {
                        return this.ctaText;
                    }

                    public final String getIcon() {
                        return this.icon;
                    }

                    public final String getSubText() {
                        return this.subText;
                    }

                    public final String getTitle() {
                        return this.title;
                    }
                }

                public PaymentMethods(String str, String str2, Layoutdata layoutdata, boolean z, String str3, String str4) {
                    this.paymentMethodType = str;
                    this.paymentMethod = str2;
                    this.layout = layoutdata;
                    this.isEligible = z;
                    this.flowType = str3;
                    this.description = str4;
                }

                public final String getDescription() {
                    return this.description;
                }

                public final String getFlowType() {
                    return this.flowType;
                }

                public final Layoutdata getLayout() {
                    return this.layout;
                }

                public final String getPaymentMethod() {
                    return this.paymentMethod;
                }

                public final String getPaymentMethodType() {
                    return this.paymentMethodType;
                }

                /* JADX INFO: renamed from: isEligible, reason: from getter */
                public final boolean getIsEligible() {
                    return this.isEligible;
                }

                public /* synthetic */ PaymentMethods(String str, String str2, Layoutdata layoutdata, boolean z, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, layoutdata, (i2 & 8) != 0 ? false : z, str3, str4);
                }
            }
        }
    }
}
