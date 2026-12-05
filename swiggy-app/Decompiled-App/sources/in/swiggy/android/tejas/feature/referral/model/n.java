package in.swiggy.android.tejas.feature.referral.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.referral.model.HighlightedDescription;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/n;", "", "", "balance", "Ljava/lang/String;", "getBalance", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "invite", "Ljava/util/List;", "getInvite", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/referral/model/h;", "referCtaSuccess", "Lin/swiggy/android/tejas/feature/referral/model/h;", "getReferCtaSuccess", "()Lin/swiggy/android/tejas/feature/referral/model/h;", "subtitle", "getSubtitle", "", "successfulReferrals", "Ljava/lang/Integer;", "getSuccessfulReferrals", "()Ljava/lang/Integer;", EntityTileTextContainer.TITLE, "getTitle", "totalReferrals", "getTotalReferrals", "Lin/swiggy/android/tejas/feature/referral/model/p;", "walletInfo", "Lin/swiggy/android/tejas/feature/referral/model/p;", "getWalletInfo", "()Lin/swiggy/android/tejas/feature/referral/model/p;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class n {

    @SerializedName("balance")
    private final String balance;

    @SerializedName("invite")
    private final List<HighlightedDescription> invite;

    @SerializedName("refer_cta_success")
    private final h referCtaSuccess;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("successful_referrals")
    private final Integer successfulReferrals;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("total_referrals")
    private final Integer totalReferrals;

    @SerializedName("wallet_info")
    private final p walletInfo;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.balance, nVar.balance) && Intrinsics.e(this.invite, nVar.invite) && Intrinsics.e(this.referCtaSuccess, nVar.referCtaSuccess) && Intrinsics.e(this.subtitle, nVar.subtitle) && Intrinsics.e(this.successfulReferrals, nVar.successfulReferrals) && Intrinsics.e(this.title, nVar.title) && Intrinsics.e(this.totalReferrals, nVar.totalReferrals) && Intrinsics.e(this.walletInfo, nVar.walletInfo);
    }

    public final int hashCode() {
        String str = this.balance;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<HighlightedDescription> list = this.invite;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        h hVar = this.referCtaSuccess;
        int iHashCode3 = (iHashCode2 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.successfulReferrals;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.totalReferrals;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        p pVar = this.walletInfo;
        return iHashCode7 + (pVar != null ? pVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.balance;
        List<HighlightedDescription> list = this.invite;
        h hVar = this.referCtaSuccess;
        String str2 = this.subtitle;
        Integer num = this.successfulReferrals;
        String str3 = this.title;
        Integer num2 = this.totalReferrals;
        p pVar = this.walletInfo;
        StringBuilder sbQ = a1.q("SwiggyMoney(balance=", str, ", invite=", list, ", referCtaSuccess=");
        sbQ.append(hVar);
        sbQ.append(", subtitle=");
        sbQ.append(str2);
        sbQ.append(", successfulReferrals=");
        a1.y(num, ", title=", str3, ", totalReferrals=", sbQ);
        sbQ.append(num2);
        sbQ.append(", walletInfo=");
        sbQ.append(pVar);
        sbQ.append(")");
        return sbQ.toString();
    }
}
