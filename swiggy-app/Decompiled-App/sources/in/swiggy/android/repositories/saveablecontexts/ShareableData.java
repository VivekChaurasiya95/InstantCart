package in.swiggy.android.repositories.saveablecontexts;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00011Bg\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0082\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b*\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0011R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b.\u0010\u0011R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b/\u0010\u0011¨\u00062"}, d2 = {"Lin/swiggy/android/repositories/saveablecontexts/ShareableData;", "", "", "name", "phoneNumber", "email", "tid", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "customerId", "", "Lin/swiggy/android/tejas/feature/address/model/Address;", "addressList", "authToken", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/repositories/saveablecontexts/ShareableData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getPhoneNumber", "getEmail", "getTid", "getToken", "getCustomerId", "Ljava/util/List;", "getAddressList", "getAuthToken", "getSessionId", "Companion", "in/swiggy/android/repositories/saveablecontexts/e", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ShareableData {

    @NotNull
    public static final e Companion = new e();

    @NotNull
    private static final String DATA_JSON = "dataSharingJson";

    @SerializedName("address_list")
    private final List<Address> addressList;

    @SerializedName("authToken")
    private final String authToken;

    @SerializedName("customerId")
    private final String customerId;

    @SerializedName("email")
    private final String email;

    @SerializedName("name")
    private final String name;

    @SerializedName("phoneNumber")
    private final String phoneNumber;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("tid")
    private final String tid;

    @SerializedName(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN)
    private final String token;

    public ShareableData(String str, String str2, String str3, String str4, String str5, String str6, List<Address> list, String str7, String str8) {
        this.name = str;
        this.phoneNumber = str2;
        this.email = str3;
        this.tid = str4;
        this.token = str5;
        this.customerId = str6;
        this.addressList = list;
        this.authToken = str7;
        this.sessionId = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareableData copy$default(ShareableData shareableData, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shareableData.name;
        }
        if ((i2 & 2) != 0) {
            str2 = shareableData.phoneNumber;
        }
        if ((i2 & 4) != 0) {
            str3 = shareableData.email;
        }
        if ((i2 & 8) != 0) {
            str4 = shareableData.tid;
        }
        if ((i2 & 16) != 0) {
            str5 = shareableData.token;
        }
        if ((i2 & 32) != 0) {
            str6 = shareableData.customerId;
        }
        if ((i2 & 64) != 0) {
            list = shareableData.addressList;
        }
        if ((i2 & 128) != 0) {
            str7 = shareableData.authToken;
        }
        if ((i2 & 256) != 0) {
            str8 = shareableData.sessionId;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        List list2 = list;
        String str12 = str5;
        String str13 = str3;
        return shareableData.copy(str, str2, str13, str4, str12, str11, list2, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    public final List<Address> component7() {
        return this.addressList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final ShareableData copy(String name, String phoneNumber, String email, String tid, String token, String customerId, List<Address> addressList, String authToken, String sessionId) {
        return new ShareableData(name, phoneNumber, email, tid, token, customerId, addressList, authToken, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareableData)) {
            return false;
        }
        ShareableData shareableData = (ShareableData) other;
        return Intrinsics.e(this.name, shareableData.name) && Intrinsics.e(this.phoneNumber, shareableData.phoneNumber) && Intrinsics.e(this.email, shareableData.email) && Intrinsics.e(this.tid, shareableData.tid) && Intrinsics.e(this.token, shareableData.token) && Intrinsics.e(this.customerId, shareableData.customerId) && Intrinsics.e(this.addressList, shareableData.addressList) && Intrinsics.e(this.authToken, shareableData.authToken) && Intrinsics.e(this.sessionId, shareableData.sessionId);
    }

    public final List<Address> getAddressList() {
        return this.addressList;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTid() {
        return this.tid;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.token;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.customerId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<Address> list = this.addressList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.authToken;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sessionId;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.phoneNumber;
        String str3 = this.email;
        String str4 = this.tid;
        String str5 = this.token;
        String str6 = this.customerId;
        List<Address> list = this.addressList;
        String str7 = this.authToken;
        String str8 = this.sessionId;
        StringBuilder sbW = w.w("ShareableData(name=", str, ", phoneNumber=", str2, ", email=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", tid=", str4, ", token=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", customerId=", str6, ", addressList=");
        androidx.activity.a.B(sbW, list, ", authToken=", str7, ", sessionId=");
        return l.v(sbW, str8, ")");
    }
}
