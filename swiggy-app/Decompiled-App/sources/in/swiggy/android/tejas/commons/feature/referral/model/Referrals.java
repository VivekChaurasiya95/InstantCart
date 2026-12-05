package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.activity.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\\\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\nHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "", EntityTileTextContainer.TITLE, "", "subTitle", "link", "referralList", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralListModel;", "pageSize", "", "expandCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getLink", "getReferralList", "()Ljava/util/List;", "getPageSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExpandCTA", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/referral/model/Referrals;", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Referrals {

    @SerializedName("expand_cta")
    private final String expandCTA;

    @SerializedName("link")
    private final String link;

    @SerializedName("page_size")
    private final Integer pageSize;

    @SerializedName("referrals_list")
    private final List<ReferralListModel> referralList;

    @SerializedName("subtitle")
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public Referrals(String str, String str2, String str3, List<ReferralListModel> list, Integer num, String str4) {
        this.title = str;
        this.subTitle = str2;
        this.link = str3;
        this.referralList = list;
        this.pageSize = num;
        this.expandCTA = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Referrals copy$default(Referrals referrals, String str, String str2, String str3, List list, Integer num, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = referrals.title;
        }
        if ((i2 & 2) != 0) {
            str2 = referrals.subTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = referrals.link;
        }
        if ((i2 & 8) != 0) {
            list = referrals.referralList;
        }
        if ((i2 & 16) != 0) {
            num = referrals.pageSize;
        }
        if ((i2 & 32) != 0) {
            str4 = referrals.expandCTA;
        }
        Integer num2 = num;
        String str5 = str4;
        return referrals.copy(str, str2, str3, list, num2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public final List<ReferralListModel> component4() {
        return this.referralList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpandCTA() {
        return this.expandCTA;
    }

    @NotNull
    public final Referrals copy(String title, String subTitle, String link, List<ReferralListModel> referralList, Integer pageSize, String expandCTA) {
        return new Referrals(title, subTitle, link, referralList, pageSize, expandCTA);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Referrals)) {
            return false;
        }
        Referrals referrals = (Referrals) other;
        return Intrinsics.e(this.title, referrals.title) && Intrinsics.e(this.subTitle, referrals.subTitle) && Intrinsics.e(this.link, referrals.link) && Intrinsics.e(this.referralList, referrals.referralList) && Intrinsics.e(this.pageSize, referrals.pageSize) && Intrinsics.e(this.expandCTA, referrals.expandCTA);
    }

    public final String getExpandCTA() {
        return this.expandCTA;
    }

    public final String getLink() {
        return this.link;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final List<ReferralListModel> getReferralList() {
        return this.referralList;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ReferralListModel> list = this.referralList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.pageSize;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.expandCTA;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.link;
        List<ReferralListModel> list = this.referralList;
        Integer num = this.pageSize;
        String str4 = this.expandCTA;
        StringBuilder sbW = w.w("Referrals(title=", str, ", subTitle=", str2, ", link=");
        a.A(sbW, str3, ", referralList=", list, ", pageSize=");
        sbW.append(num);
        sbW.append(", expandCTA=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }
}
