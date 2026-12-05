package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/SwiggyMoneyContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", EntityTileTextContainer.TITLE, "subtitle", "totalReferrals", "", "successfulReferrals", "balance", "cta", "Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;)V", "getType", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getTotalReferrals", "()I", "getSuccessfulReferrals", "getBalance", "getCta", "()Lin/swiggy/android/tejas/commons/feature/referral/model/Cta;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwiggyMoneyContactSynWidget extends ContactSynWidget {

    @SerializedName("balance")
    private final String balance;

    @SerializedName("cta")
    private final Cta cta;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("successful_referrals")
    private final int successfulReferrals;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("total_referrals")
    private final int totalReferrals;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ SwiggyMoneyContactSynWidget(String str, String str2, String str3, int i2, int i3, String str4, Cta cta, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? ContactSynWidget.SWIGGY_MONEY : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : str3, i2, i3, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : cta);
    }

    public static /* synthetic */ SwiggyMoneyContactSynWidget copy$default(SwiggyMoneyContactSynWidget swiggyMoneyContactSynWidget, String str, String str2, String str3, int i2, int i3, String str4, Cta cta, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = swiggyMoneyContactSynWidget.type;
        }
        if ((i4 & 2) != 0) {
            str2 = swiggyMoneyContactSynWidget.title;
        }
        if ((i4 & 4) != 0) {
            str3 = swiggyMoneyContactSynWidget.subtitle;
        }
        if ((i4 & 8) != 0) {
            i2 = swiggyMoneyContactSynWidget.totalReferrals;
        }
        if ((i4 & 16) != 0) {
            i3 = swiggyMoneyContactSynWidget.successfulReferrals;
        }
        if ((i4 & 32) != 0) {
            str4 = swiggyMoneyContactSynWidget.balance;
        }
        if ((i4 & 64) != 0) {
            cta = swiggyMoneyContactSynWidget.cta;
        }
        String str5 = str4;
        Cta cta2 = cta;
        int i5 = i3;
        String str6 = str3;
        return swiggyMoneyContactSynWidget.copy(str, str2, str6, i2, i5, str5, cta2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalReferrals() {
        return this.totalReferrals;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSuccessfulReferrals() {
        return this.successfulReferrals;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final SwiggyMoneyContactSynWidget copy(@NotNull String type, String title, String subtitle, int totalReferrals, int successfulReferrals, String balance, Cta cta) {
        type.getClass();
        return new SwiggyMoneyContactSynWidget(type, title, subtitle, totalReferrals, successfulReferrals, balance, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwiggyMoneyContactSynWidget)) {
            return false;
        }
        SwiggyMoneyContactSynWidget swiggyMoneyContactSynWidget = (SwiggyMoneyContactSynWidget) other;
        return Intrinsics.e(this.type, swiggyMoneyContactSynWidget.type) && Intrinsics.e(this.title, swiggyMoneyContactSynWidget.title) && Intrinsics.e(this.subtitle, swiggyMoneyContactSynWidget.subtitle) && this.totalReferrals == swiggyMoneyContactSynWidget.totalReferrals && this.successfulReferrals == swiggyMoneyContactSynWidget.successfulReferrals && Intrinsics.e(this.balance, swiggyMoneyContactSynWidget.balance) && Intrinsics.e(this.cta, swiggyMoneyContactSynWidget.cta);
    }

    public final String getBalance() {
        return this.balance;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getSuccessfulReferrals() {
        return this.successfulReferrals;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalReferrals() {
        return this.totalReferrals;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iB = l.b(this.successfulReferrals, l.b(this.totalReferrals, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.balance;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        Cta cta = this.cta;
        return iHashCode3 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.title;
        String str3 = this.subtitle;
        int i2 = this.totalReferrals;
        int i3 = this.successfulReferrals;
        String str4 = this.balance;
        Cta cta = this.cta;
        StringBuilder sbW = w.w("SwiggyMoneyContactSynWidget(type=", str, ", title=", str2, ", subtitle=");
        a.y(sbW, str3, ", totalReferrals=", i2, ", successfulReferrals=");
        a.x(sbW, i3, ", balance=", str4, ", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    public SwiggyMoneyContactSynWidget(@NotNull String str, String str2, String str3, int i2, int i3, String str4, Cta cta) {
        str.getClass();
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.totalReferrals = i2;
        this.successfulReferrals = i3;
        this.balance = str4;
        this.cta = cta;
    }
}
