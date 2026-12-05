package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.activity.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralCompactTracker;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/feature/referral/model/CompactTrackerItems;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReferralCompactTracker extends ContactSynWidget {

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private final List<CompactTrackerItems> items;

    @SerializedName("type")
    @NotNull
    private final String type;

    public ReferralCompactTracker(@NotNull String str, @NotNull List<CompactTrackerItems> list) {
        str.getClass();
        list.getClass();
        this.type = str;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReferralCompactTracker copy$default(ReferralCompactTracker referralCompactTracker, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = referralCompactTracker.type;
        }
        if ((i2 & 2) != 0) {
            list = referralCompactTracker.items;
        }
        return referralCompactTracker.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<CompactTrackerItems> component2() {
        return this.items;
    }

    @NotNull
    public final ReferralCompactTracker copy(@NotNull String type, @NotNull List<CompactTrackerItems> items) {
        type.getClass();
        items.getClass();
        return new ReferralCompactTracker(type, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralCompactTracker)) {
            return false;
        }
        ReferralCompactTracker referralCompactTracker = (ReferralCompactTracker) other;
        return Intrinsics.e(this.type, referralCompactTracker.type) && Intrinsics.e(this.items, referralCompactTracker.items);
    }

    @NotNull
    public final List<CompactTrackerItems> getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.type.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return a.j("ReferralCompactTracker(type=", this.type, ", items=", this.items, ")");
    }

    public /* synthetic */ ReferralCompactTracker(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.COMPACT_TRACKER : str, list);
    }
}
