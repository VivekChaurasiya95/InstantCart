package in.swiggy.android.tejas.feature.tns.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/tns/model/b;", "", "", "entity", "Ljava/lang/String;", "getEntity", "()Ljava/lang/String;", "useCase", "getUseCase", "entityId", "getEntityId", "Lin/swiggy/android/tejas/feature/tns/model/c;", "tnsRequestData", "Lin/swiggy/android/tejas/feature/tns/model/c;", "getTnsRequestData", "()Lin/swiggy/android/tejas/feature/tns/model/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("entity_id")
    private final String entityId;

    @SerializedName("data")
    @NotNull
    private final c tnsRequestData;

    @SerializedName("entity")
    private final String entity = LogSubCategory.Context.DEVICE;

    @SerializedName("use_case")
    private final String useCase = "tns-signal";

    public b(String str, c cVar) {
        this.entityId = str;
        this.tnsRequestData = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(bVar.entityId, this.entityId) && Intrinsics.e(bVar.tnsRequestData.getIpAddress(), this.tnsRequestData.getIpAddress()) && Intrinsics.e(bVar.tnsRequestData.getGooglePlayIntegrity(), this.tnsRequestData.getGooglePlayIntegrity()) && Intrinsics.e(bVar.tnsRequestData.getIsDxAppInstalled(), this.tnsRequestData.getIsDxAppInstalled()) && Intrinsics.e(bVar.tnsRequestData.getLocation(), this.tnsRequestData.getLocation()) && Intrinsics.e(bVar.tnsRequestData.getCurrentAppVersion(), this.tnsRequestData.getCurrentAppVersion()) && Intrinsics.e(bVar.tnsRequestData.getIsRooted(), this.tnsRequestData.getIsRooted()) && Intrinsics.e(bVar.tnsRequestData.getPinLocation(), this.tnsRequestData.getPinLocation()) && Intrinsics.e(bVar.tnsRequestData.getSessionId(), this.tnsRequestData.getSessionId()) && Intrinsics.e(bVar.tnsRequestData.getCustomerId(), this.tnsRequestData.getCustomerId()) && Intrinsics.e(bVar.tnsRequestData.getUserAgent(), this.tnsRequestData.getUserAgent()) && Intrinsics.e(bVar.tnsRequestData.getIsOTPAutoRead(), this.tnsRequestData.getIsOTPAutoRead()) && Intrinsics.e(bVar.tnsRequestData.getDeviceMake(), this.tnsRequestData.getDeviceMake()) && Intrinsics.e(bVar.tnsRequestData.getDeviceModel(), this.tnsRequestData.getDeviceModel()) && Intrinsics.e(bVar.tnsRequestData.getInstallerPackageName(), this.tnsRequestData.getInstallerPackageName());
    }

    public final int hashCode() {
        String str = this.entity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.useCase;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entityId;
        return this.tnsRequestData.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.entity;
        String str2 = this.useCase;
        String str3 = this.entityId;
        c cVar = this.tnsRequestData;
        StringBuilder sbW = w.w("TnsApiRequest(entity=", str, ", useCase=", str2, ", entityId=");
        sbW.append(str3);
        sbW.append(", tnsRequestData=");
        sbW.append(cVar);
        sbW.append(")");
        return sbW.toString();
    }
}
