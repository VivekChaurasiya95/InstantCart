package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.referral.model.Referrals;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/j;", "", "Lin/swiggy/android/tejas/feature/referral/model/f;", "faq", "Lin/swiggy/android/tejas/feature/referral/model/f;", "getFaq", "()Lin/swiggy/android/tejas/feature/referral/model/f;", "Lin/swiggy/android/tejas/feature/referral/model/g;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD, "Lin/swiggy/android/tejas/feature/referral/model/g;", "getMasthead", "()Lin/swiggy/android/tejas/feature/referral/model/g;", "Lin/swiggy/android/tejas/feature/referral/model/k;", "referralDefaultBanner", "Lin/swiggy/android/tejas/feature/referral/model/k;", "getReferralDefaultBanner", "()Lin/swiggy/android/tejas/feature/referral/model/k;", "Lin/swiggy/android/tejas/feature/referral/model/l;", "referralError", "Lin/swiggy/android/tejas/feature/referral/model/l;", "getReferralError", "()Lin/swiggy/android/tejas/feature/referral/model/l;", "Lin/swiggy/android/tejas/feature/referral/model/n;", "swiggyMoney", "Lin/swiggy/android/tejas/feature/referral/model/n;", "getSwiggyMoney", "()Lin/swiggy/android/tejas/feature/referral/model/n;", "Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "referrals", "Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "getReferrals", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("faq")
    private final f faq;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD)
    private final g masthead;

    @SerializedName("referral_default_banner")
    private final k referralDefaultBanner;

    @SerializedName("referral_error")
    private final l referralError;

    @SerializedName("referrals")
    private final Referrals referrals;

    @SerializedName("swiggy_money")
    private final n swiggyMoney;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.faq, jVar.faq) && Intrinsics.e(this.masthead, jVar.masthead) && Intrinsics.e(this.referralDefaultBanner, jVar.referralDefaultBanner) && Intrinsics.e(this.referralError, jVar.referralError) && Intrinsics.e(this.swiggyMoney, jVar.swiggyMoney) && Intrinsics.e(this.referrals, jVar.referrals);
    }

    public final int hashCode() {
        f fVar = this.faq;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        g gVar = this.masthead;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        k kVar = this.referralDefaultBanner;
        int iHashCode3 = (iHashCode2 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        l lVar = this.referralError;
        int iHashCode4 = (iHashCode3 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        n nVar = this.swiggyMoney;
        int iHashCode5 = (iHashCode4 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        Referrals referrals = this.referrals;
        return iHashCode5 + (referrals != null ? referrals.hashCode() : 0);
    }

    public final String toString() {
        return "ReferralData(faq=" + this.faq + ", masthead=" + this.masthead + ", referralDefaultBanner=" + this.referralDefaultBanner + ", referralError=" + this.referralError + ", swiggyMoney=" + this.swiggyMoney + ", referrals=" + this.referrals + ")";
    }
}
