package in.swiggy.android.tejas.deliveryInstructions;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/deliveryInstructions/c;", "", "", "", "selectedIds", "Ljava/util/List;", "getSelectedIds", "()Ljava/util/List;", "", "isDirectionsToReachUpdated", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "updatedAddressId", "Ljava/lang/String;", "getUpdatedAddressId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/deliveryInstructions/h;", "irctcUserDetails", "Lin/swiggy/android/tejas/deliveryInstructions/h;", "getIrctcUserDetails", "()Lin/swiggy/android/tejas/deliveryInstructions/h;", "receiverName", "getReceiverName", "receiverContact", "getReceiverContact", "permanentUpdate", "getPermanentUpdate", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("irctc_user_details")
    private final h irctcUserDetails;

    @SerializedName("is_address_updated")
    private final Boolean isDirectionsToReachUpdated;

    @SerializedName("save_receiver_details")
    private final Boolean permanentUpdate;

    @SerializedName(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)
    private final String receiverContact;

    @SerializedName("contact_name")
    private final String receiverName;

    @SerializedName("selected_instruction_ids")
    private final List<String> selectedIds;

    @SerializedName("new_address_id")
    private final String updatedAddressId;

    public c(List list, Boolean bool, String str, h hVar, String str2, String str3, Boolean bool2, int i2) {
        str = (i2 & 4) != 0 ? null : str;
        hVar = (i2 & 8) != 0 ? null : hVar;
        str2 = (i2 & 16) != 0 ? null : str2;
        str3 = (i2 & 32) != 0 ? null : str3;
        bool2 = (i2 & 64) != 0 ? null : bool2;
        this.selectedIds = list;
        this.isDirectionsToReachUpdated = bool;
        this.updatedAddressId = str;
        this.irctcUserDetails = hVar;
        this.receiverName = str2;
        this.receiverContact = str3;
        this.permanentUpdate = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.selectedIds, cVar.selectedIds) && Intrinsics.e(this.isDirectionsToReachUpdated, cVar.isDirectionsToReachUpdated) && Intrinsics.e(this.updatedAddressId, cVar.updatedAddressId) && Intrinsics.e(this.irctcUserDetails, cVar.irctcUserDetails) && Intrinsics.e(this.receiverName, cVar.receiverName) && Intrinsics.e(this.receiverContact, cVar.receiverContact) && Intrinsics.e(this.permanentUpdate, cVar.permanentUpdate);
    }

    public final int hashCode() {
        List<String> list = this.selectedIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.isDirectionsToReachUpdated;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.updatedAddressId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        h hVar = this.irctcUserDetails;
        int iHashCode4 = (iHashCode3 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str2 = this.receiverName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.receiverContact;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.permanentUpdate;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        List<String> list = this.selectedIds;
        Boolean bool = this.isDirectionsToReachUpdated;
        String str = this.updatedAddressId;
        h hVar = this.irctcUserDetails;
        String str2 = this.receiverName;
        String str3 = this.receiverContact;
        Boolean bool2 = this.permanentUpdate;
        StringBuilder sb = new StringBuilder("EditDetails(selectedIds=");
        sb.append(list);
        sb.append(", isDirectionsToReachUpdated=");
        sb.append(bool);
        sb.append(", updatedAddressId=");
        sb.append(str);
        sb.append(", irctcUserDetails=");
        sb.append(hVar);
        sb.append(", receiverName=");
        androidx.compose.ui.unit.a.z(sb, str2, ", receiverContact=", str3, ", permanentUpdate=");
        return k.j(sb, bool2, ")");
    }
}
