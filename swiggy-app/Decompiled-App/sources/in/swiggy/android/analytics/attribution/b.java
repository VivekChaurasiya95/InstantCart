package in.swiggy.android.analytics.attribution;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\b\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/analytics/attribution/b;", "", "", "a", "Ljava/lang/String;", "getScreen", "()Ljava/lang/String;", PaymentConstants.Event.SCREEN, "b", "getCardType", "cardType", "c", "getCardId", "cardId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getContext", LogCategory.CONTEXT, "Lin/swiggy/android/analytics/attribution/a;", "e", "Lin/swiggy/android/analytics/attribution/a;", "()Lin/swiggy/android/analytics/attribution/a;", "additionalEventDetails", "f", "getCardTitle", "cardTitle", "analytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sn")
    private final String screen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(APIConstants.BIN_INFO_CARD_TYPE)
    private final String cardType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("card_id")
    private final String cardId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(LogCategory.CONTEXT)
    private final String context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("additional_details")
    private final a additionalEventDetails;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("card_title")
    private final String cardTitle;

    public /* synthetic */ b(String str, String str2, String str3, String str4, a aVar, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : aVar, (String) null);
    }

    public static b a(b bVar, a aVar, int i2) {
        String str = bVar.screen;
        String str2 = bVar.cardType;
        String str3 = bVar.cardId;
        String str4 = (i2 & 8) != 0 ? bVar.context : "delivering_now";
        if ((i2 & 16) != 0) {
            aVar = bVar.additionalEventDetails;
        }
        String str5 = bVar.cardTitle;
        bVar.getClass();
        return new b(str, str2, str3, str4, aVar, str5);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getAdditionalEventDetails() {
        return this.additionalEventDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.screen, bVar.screen) && Intrinsics.e(this.cardType, bVar.cardType) && Intrinsics.e(this.cardId, bVar.cardId) && Intrinsics.e(this.context, bVar.context) && Intrinsics.e(this.additionalEventDetails, bVar.additionalEventDetails) && Intrinsics.e(this.cardTitle, bVar.cardTitle);
    }

    public final int hashCode() {
        String str = this.screen;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.context;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        a aVar = this.additionalEventDetails;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str5 = this.cardTitle;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.screen;
        String str2 = this.cardType;
        String str3 = this.cardId;
        String str4 = this.context;
        a aVar = this.additionalEventDetails;
        String str5 = this.cardTitle;
        StringBuilder sbW = w.w("AttributionEventStep(screen=", str, ", cardType=", str2, ", cardId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", context=", str4, ", additionalEventDetails=");
        sbW.append(aVar);
        sbW.append(", cardTitle=");
        sbW.append(str5);
        sbW.append(")");
        return sbW.toString();
    }

    public b() {
        this((String) null, (String) null, (String) null, (String) null, (a) null, 63);
    }

    public b(String str, String str2, String str3, String str4, a aVar, String str5) {
        this.screen = str;
        this.cardType = str2;
        this.cardId = str3;
        this.context = str4;
        this.additionalEventDetails = aVar;
        this.cardTitle = str5;
    }
}
