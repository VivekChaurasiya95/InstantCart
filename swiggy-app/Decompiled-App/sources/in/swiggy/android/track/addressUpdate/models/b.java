package in.swiggy.android.track.addressUpdate.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\n\u0010\u0005R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\f\u0010\u0005R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/track/addressUpdate/models/b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "addressId", "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, EntityTileTextContainer.TITLE, "c", "subtitle", "e", "type", "", "Ljava/lang/Float;", "()Ljava/lang/Float;", "distanceKm", "", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isSelected", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("addressId")
    private final String addressId = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("subtitle")
    private final String subtitle = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("type")
    private final String type = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("distanceKm")
    private final Float distanceKm = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isSelected")
    private final Boolean isSelected = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Float getDistanceKm() {
        return this.distanceKm;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.addressId, bVar.addressId) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subtitle, bVar.subtitle) && Intrinsics.e(this.type, bVar.type) && Intrinsics.e(this.distanceKm, bVar.distanceKm) && Intrinsics.e(this.isSelected, bVar.isSelected);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getIsSelected() {
        return this.isSelected;
    }

    public final int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f2 = this.distanceKm;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool = this.isSelected;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str = this.addressId;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.type;
        Float f2 = this.distanceKm;
        Boolean bool = this.isSelected;
        StringBuilder sbW = w.w("EligibleAddressItem(addressId=", str, ", title=", str2, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", type=", str4, ", distanceKm=");
        sbW.append(f2);
        sbW.append(", isSelected=");
        sbW.append(bool);
        sbW.append(")");
        return sbW.toString();
    }
}
