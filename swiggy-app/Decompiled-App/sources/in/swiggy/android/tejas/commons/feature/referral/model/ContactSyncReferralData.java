package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.activity.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSyncReferralData;", "", "campaignId", "", "contactSynWidgetList", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCampaignId", "()Ljava/lang/String;", "getContactSynWidgetList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContactSyncReferralData {

    @SerializedName(FirebaseAnalytics.Param.CAMPAIGN_ID)
    @NotNull
    private final String campaignId;

    @SerializedName("widgets")
    @NotNull
    private final List<ContactSynWidget> contactSynWidgetList;

    /* JADX WARN: Multi-variable type inference failed */
    public ContactSyncReferralData(@NotNull String str, @NotNull List<? extends ContactSynWidget> list) {
        str.getClass();
        list.getClass();
        this.campaignId = str;
        this.contactSynWidgetList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactSyncReferralData copy$default(ContactSyncReferralData contactSyncReferralData, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = contactSyncReferralData.campaignId;
        }
        if ((i2 & 2) != 0) {
            list = contactSyncReferralData.contactSynWidgetList;
        }
        return contactSyncReferralData.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    public final List<ContactSynWidget> component2() {
        return this.contactSynWidgetList;
    }

    @NotNull
    public final ContactSyncReferralData copy(@NotNull String campaignId, @NotNull List<? extends ContactSynWidget> contactSynWidgetList) {
        campaignId.getClass();
        contactSynWidgetList.getClass();
        return new ContactSyncReferralData(campaignId, contactSynWidgetList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactSyncReferralData)) {
            return false;
        }
        ContactSyncReferralData contactSyncReferralData = (ContactSyncReferralData) other;
        return Intrinsics.e(this.campaignId, contactSyncReferralData.campaignId) && Intrinsics.e(this.contactSynWidgetList, contactSyncReferralData.contactSynWidgetList);
    }

    @NotNull
    public final String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    public final List<ContactSynWidget> getContactSynWidgetList() {
        return this.contactSynWidgetList;
    }

    public int hashCode() {
        return this.contactSynWidgetList.hashCode() + (this.campaignId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return a.j("ContactSyncReferralData(campaignId=", this.campaignId, ", contactSynWidgetList=", this.contactSynWidgetList, ")");
    }
}
