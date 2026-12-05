package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm$PrefixLogo;", "prefixLogo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm$PrefixLogo;", "getPrefixLogo", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm$PrefixLogo;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "offerType", "Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/enums/HeaderTypeV2;", "PrefixLogo", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferComm implements Serializable {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("headerTypeV2")
    private final HeaderTypeV2 offerType;

    @SerializedName("prefixLogo")
    private final PrefixLogo prefixLogo;

    public OfferComm(PrefixLogo prefixLogo, String str, HeaderTypeV2 headerTypeV2) {
        this.prefixLogo = prefixLogo;
        this.description = str;
        this.offerType = headerTypeV2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HeaderTypeV2 getOfferType() {
        return this.offerType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfferComm)) {
            return false;
        }
        OfferComm offerComm = (OfferComm) obj;
        return Intrinsics.e(this.prefixLogo, offerComm.prefixLogo) && Intrinsics.e(this.description, offerComm.description) && this.offerType == offerComm.offerType;
    }

    public final int hashCode() {
        PrefixLogo prefixLogo = this.prefixLogo;
        int iHashCode = (prefixLogo == null ? 0 : prefixLogo.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        HeaderTypeV2 headerTypeV2 = this.offerType;
        return iHashCode2 + (headerTypeV2 != null ? headerTypeV2.hashCode() : 0);
    }

    public final String toString() {
        return "OfferComm(prefixLogo=" + this.prefixLogo + ", description=" + this.description + ", offerType=" + this.offerType + ")";
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferComm$PrefixLogo;", "Ljava/io/Serializable;", "", "logo", "Ljava/lang/String;", "getLogo", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PrefixLogo implements Serializable {

        @SerializedName("logo")
        private final String logo;

        public PrefixLogo(String str) {
            this.logo = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PrefixLogo) && Intrinsics.e(this.logo, ((PrefixLogo) obj).logo);
        }

        public final int hashCode() {
            String str = this.logo;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return w.D("PrefixLogo(logo=", this.logo, ")");
        }

        public PrefixLogo() {
            this(null);
        }
    }

    public OfferComm() {
        this(null, null, HeaderTypeV2.HEADER_TYPE_V2_INVALID);
    }
}
