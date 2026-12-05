package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/feature/user/m;", "", "", "benefitType", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setBenefitType", "(Ljava/lang/String;)V", EntityTileTextContainer.TITLE, "e", "setTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "c", "setDescription", "walletMessage", "f", "setWalletMessage", "icon", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setIcon", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "b", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "setCta", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName("benefit_type")
    @NotNull
    private String benefitType = "";

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private String title = "";

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private String description = "";

    @SerializedName("wallet_message")
    @NotNull
    private String walletMessage = "";

    @SerializedName("icon")
    @NotNull
    private String icon = "";

    @SerializedName("cta")
    private CTA cta = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBenefitType() {
        return this.benefitType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.benefitType, mVar.benefitType) && Intrinsics.e(this.title, mVar.title) && Intrinsics.e(this.description, mVar.description) && Intrinsics.e(this.walletMessage, mVar.walletMessage) && Intrinsics.e(this.icon, mVar.icon) && Intrinsics.e(this.cta, mVar.cta);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getWalletMessage() {
        return this.walletMessage;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.benefitType.hashCode() * 31, 31, this.title), 31, this.description), 31, this.walletMessage), 31, this.icon);
        CTA cta = this.cta;
        return iB + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        String str = this.benefitType;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.walletMessage;
        String str5 = this.icon;
        CTA cta = this.cta;
        StringBuilder sbW = defpackage.w.w("UnBoxingDataResponse(benefitType=", str, ", title=", str2, ", description=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", walletMessage=", str4, ", icon=");
        sbW.append(str5);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
