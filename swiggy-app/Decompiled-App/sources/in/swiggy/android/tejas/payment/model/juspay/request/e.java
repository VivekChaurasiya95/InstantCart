package in.swiggy.android.tejas.payment.model.juspay.request;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0002\u0005\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e;", "Lin/swiggy/android/tejas/payment/model/juspay/request/a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b;", PaymentConstants.PAYLOAD, "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b;", "b", "()Lin/swiggy/android/tejas/payment/model/juspay/request/e$b;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e extends a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName(PaymentConstants.PAYLOAD)
    @NotNull
    private final b payload;

    public e(b bVar) {
        super(0);
        this.payload = bVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getPayload() {
        return this.payload;
    }

    public final boolean c() {
        return this.payload.getData() instanceof b.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.payload, ((e) obj).payload);
    }

    public final int hashCode() {
        return this.payload.hashCode();
    }

    public final String toString() {
        return "JuspayEligibilityRequest(payload=" + this.payload + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static e a(String str, String str2) {
            str.getClass();
            List listC = z.c(str);
            return new e(new b("", "1", new b.a((b.a.C0133a[]) z.c(new b.a.C0133a((String[]) listC.toArray(new String[0]), new b.a.C0133a.C0134a(15))).toArray(new b.a.C0133a[0])), str2));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b;", "", "", "action", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "authToken", "getAuthToken", "b", "(Ljava/lang/String;)V", "amount", "getAmount", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$c;", "data", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$c;", "a", "()Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$c;", PaymentConstants.MERCHANT_ID_CAMEL, "getMerchantId", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class b {

        @SerializedName("action")
        @NotNull
        private final String action;

        @SerializedName("amount")
        @NotNull
        private final String amount;

        @SerializedName("clientAuthToken")
        @NotNull
        private String authToken;

        @SerializedName("data")
        @NotNull
        private final c data;

        @SerializedName(PaymentConstants.MERCHANT_ID_CAMEL)
        private final String merchantId;

        /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.e$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$b;", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$c;", "", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$b$a;", "cards", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class C0135b implements c {

            @SerializedName("cards")
            private final List<a> cards;

            /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.e$b$b$a */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$b$a;", "", "", "cardAlias", "Ljava/lang/String;", "getCardAlias", "()Ljava/lang/String;", "setCardAlias", "(Ljava/lang/String;)V", "cardBin", "getCardBin", "setCardBin", "", "checkType", "Ljava/util/List;", "getCheckType", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class a {

                @SerializedName("cardAlias")
                private String cardAlias;

                @SerializedName("cardBin")
                private String cardBin;

                @SerializedName("checkType")
                private final List<String> checkType;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.e(this.cardAlias, aVar.cardAlias) && Intrinsics.e(this.cardBin, aVar.cardBin) && Intrinsics.e(this.checkType, aVar.checkType);
                }

                public final int hashCode() {
                    String str = this.cardAlias;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.cardBin;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    List<String> list = this.checkType;
                    return iHashCode2 + (list != null ? list.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.cardAlias;
                    String str2 = this.cardBin;
                    return a1.m(w.w("CardDetail(cardAlias=", str, ", cardBin=", str2, ", checkType="), this.checkType, ")");
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0135b) && Intrinsics.e(this.cards, ((C0135b) obj).cards);
            }

            public final int hashCode() {
                List<a> list = this.cards;
                if (list == null) {
                    return 0;
                }
                return list.hashCode();
            }

            public final String toString() {
                return androidx.activity.a.k("CardsData(cards=", ")", this.cards);
            }
        }

        public interface c {
        }

        public b(String str, String str2, a aVar, String str3) {
            str.getClass();
            str2.getClass();
            this.action = "eligibility";
            this.authToken = str;
            this.amount = str2;
            this.data = aVar;
            this.merchantId = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getData() {
            return this.data;
        }

        public final void b(String str) {
            this.authToken = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.action, bVar.action) && Intrinsics.e(this.authToken, bVar.authToken) && Intrinsics.e(this.amount, bVar.amount) && Intrinsics.e(this.data, bVar.data) && Intrinsics.e(this.merchantId, bVar.merchantId);
        }

        public final int hashCode() {
            int iHashCode = (this.data.hashCode() + w.b(w.b(this.action.hashCode() * 31, 31, this.authToken), 31, this.amount)) * 31;
            String str = this.merchantId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            String str = this.action;
            String str2 = this.authToken;
            String str3 = this.amount;
            c cVar = this.data;
            String str4 = this.merchantId;
            StringBuilder sbW = w.w("Payload(action=", str, ", authToken=", str2, ", amount=");
            sbW.append(str3);
            sbW.append(", data=");
            sbW.append(cVar);
            sbW.append(", merchantId=");
            return androidx.camera.camera2.internal.l.v(sbW, str4, ")");
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a;", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$c;", "", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a;", "apps", "[Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a;", "getApps", "()[Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a;", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class a implements c {

            @SerializedName("apps")
            @NotNull
            private final C0133a[] apps;

            public a(C0133a[] c0133aArr) {
                c0133aArr.getClass();
                this.apps = c0133aArr;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.e(this.apps, ((a) obj).apps);
            }

            public final int hashCode() {
                return Arrays.hashCode(this.apps);
            }

            public final String toString() {
                return w.D("AppsData(apps=", Arrays.toString(this.apps), ")");
            }

            /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.e$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a;", "", "", "", "checkType", "[Ljava/lang/String;", "getCheckType", "()[Ljava/lang/String;", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "Ljava/lang/String;", "getMobile", "()Ljava/lang/String;", "setMobile", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a$a;", "udfs", "Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a$a;", "getUdfs", "()Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a$a;", "setUdfs", "(Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a$a;)V", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class C0133a {

                @SerializedName("checkType")
                @NotNull
                private final String[] checkType;

                @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
                private String mobile;

                @SerializedName("udf")
                @NotNull
                private C0134a udfs;

                public C0133a(String[] strArr, C0134a c0134a) {
                    strArr.getClass();
                    this.checkType = strArr;
                    this.mobile = null;
                    this.udfs = c0134a;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0133a)) {
                        return false;
                    }
                    C0133a c0133a = (C0133a) obj;
                    return Intrinsics.e(this.checkType, c0133a.checkType) && Intrinsics.e(this.mobile, c0133a.mobile) && Intrinsics.e(this.udfs, c0133a.udfs);
                }

                public final int hashCode() {
                    int iHashCode = Arrays.hashCode(this.checkType) * 31;
                    String str = this.mobile;
                    return this.udfs.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
                }

                public final String toString() {
                    String string = Arrays.toString(this.checkType);
                    String str = this.mobile;
                    C0134a c0134a = this.udfs;
                    StringBuilder sbW = w.w("PaymentMethods(checkType=", string, ", mobile=", str, ", udfs=");
                    sbW.append(c0134a);
                    sbW.append(")");
                    return sbW.toString();
                }

                /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.model.juspay.request.e$b$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspay/request/e$b$a$a$a;", "", "", "savedCreditCards", "Z", "getSavedCreditCards", "()Z", "setSavedCreditCards", "(Z)V", "dormantUser", "getDormantUser", "setDormantUser", "newToCredPay", "getNewToCredPay", "setNewToCredPay", "showOfferText", "getShowOfferText", "setShowOfferText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
                public static final /* data */ class C0134a {

                    @SerializedName("swiggy_dormant_user")
                    private boolean dormantUser;

                    @SerializedName("swiggy_new_to_credpay")
                    private boolean newToCredPay;

                    @SerializedName("swiggy_saved_credit_card")
                    private boolean savedCreditCards;

                    @SerializedName("show_offer_text")
                    private boolean showOfferText;

                    public C0134a(int i2) {
                        boolean z = (i2 & 8) == 0;
                        this.savedCreditCards = false;
                        this.dormantUser = false;
                        this.newToCredPay = false;
                        this.showOfferText = z;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0134a)) {
                            return false;
                        }
                        C0134a c0134a = (C0134a) obj;
                        return this.savedCreditCards == c0134a.savedCreditCards && this.dormantUser == c0134a.dormantUser && this.newToCredPay == c0134a.newToCredPay && this.showOfferText == c0134a.showOfferText;
                    }

                    public final int hashCode() {
                        return Boolean.hashCode(this.showOfferText) + w.c(w.c(Boolean.hashCode(this.savedCreditCards) * 31, 31, this.dormantUser), 31, this.newToCredPay);
                    }

                    public final String toString() {
                        boolean z = this.savedCreditCards;
                        boolean z2 = this.dormantUser;
                        return com.appsflyer.internal.k.k(x0.q("Udf(savedCreditCards=", ", dormantUser=", ", newToCredPay=", z, z2), this.newToCredPay, ", showOfferText=", this.showOfferText, ")");
                    }

                    public C0134a() {
                        this(15);
                    }
                }
            }
        }
    }
}
