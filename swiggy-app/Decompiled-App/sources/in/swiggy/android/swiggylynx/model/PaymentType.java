package in.swiggy.android.swiggylynx.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/swiggylynx/model/PaymentType;", "", "identifier", "", "wpConfigValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getWpConfigValue", "NONE", "JUSPAY", "JUSPAY_NB", "AMAZON_PAY", "UPI_INTENT", "UPI_COLLECT", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum PaymentType {
    NONE("NONE", null, 2, null),
    JUSPAY("Juspay", "android_enable_webiew_refresh_juspay"),
    JUSPAY_NB("Juspay-NB", "android_enable_webiew_refresh_juspay_nb"),
    AMAZON_PAY("AmazonPay", "android_enable_webiew_refresh_amazon_pay"),
    UPI_INTENT("UPIIntent", "android_enable_webiew_refresh_upi_intent"),
    UPI_COLLECT("UPICollect", "android_enable_webiew_refresh_upi_collect");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String identifier;

    @NotNull
    private final String wpConfigValue;

    /* synthetic */ PaymentType(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final String getWpConfigValue() {
        return this.wpConfigValue;
    }

    PaymentType(String str, String str2) {
        this.identifier = str;
        this.wpConfigValue = str2;
    }
}
