package in.swiggy.android.tejas.im.activatePass;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/i;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "passId", "getPassId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "getUserId", "spinId", "getSpinId", "status", "getStatus", "", "usageCount", "I", "getUsageCount", "()I", "passMaxUsage", "getPassMaxUsage", "activatedTime", "getActivatedTime", "expiryTime", "getExpiryTime", "savingsAmount", "getSavingsAmount", "", "appliedOrderIds", "Ljava/util/List;", "getAppliedOrderIds", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("activatedTime")
    private final String activatedTime;

    @SerializedName("appliedOrderIds")
    @NotNull
    private final List<String> appliedOrderIds;

    @SerializedName("expiryTime")
    private final String expiryTime;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("passId")
    @NotNull
    private final String passId;

    @SerializedName("passMaxUsage")
    private final int passMaxUsage;

    @SerializedName("savingsAmount")
    @NotNull
    private final String savingsAmount;

    @SerializedName("spinId")
    @NotNull
    private final String spinId;

    @SerializedName("status")
    @NotNull
    private final String status;

    @SerializedName("usageCount")
    private final int usageCount;

    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    @NotNull
    private final String userId;

    public i() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.id = "";
        this.passId = "";
        this.userId = "";
        this.spinId = "";
        this.status = "";
        this.usageCount = 0;
        this.passMaxUsage = 0;
        this.activatedTime = null;
        this.expiryTime = null;
        this.savingsAmount = "0";
        this.appliedOrderIds = emptyList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.id, iVar.id) && Intrinsics.e(this.passId, iVar.passId) && Intrinsics.e(this.userId, iVar.userId) && Intrinsics.e(this.spinId, iVar.spinId) && Intrinsics.e(this.status, iVar.status) && this.usageCount == iVar.usageCount && this.passMaxUsage == iVar.passMaxUsage && Intrinsics.e(this.activatedTime, iVar.activatedTime) && Intrinsics.e(this.expiryTime, iVar.expiryTime) && Intrinsics.e(this.savingsAmount, iVar.savingsAmount) && Intrinsics.e(this.appliedOrderIds, iVar.appliedOrderIds);
    }

    public final int hashCode() {
        int iB = l.b(this.passMaxUsage, l.b(this.usageCount, w.b(w.b(w.b(w.b(this.id.hashCode() * 31, 31, this.passId), 31, this.userId), 31, this.spinId), 31, this.status), 31), 31);
        String str = this.activatedTime;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.expiryTime;
        return this.appliedOrderIds.hashCode() + w.b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.savingsAmount);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.passId;
        String str3 = this.userId;
        String str4 = this.spinId;
        String str5 = this.status;
        int i2 = this.usageCount;
        int i3 = this.passMaxUsage;
        String str6 = this.activatedTime;
        String str7 = this.expiryTime;
        String str8 = this.savingsAmount;
        List<String> list = this.appliedOrderIds;
        StringBuilder sbW = w.w("UserPass(id=", str, ", passId=", str2, ", userId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", spinId=", str4, ", status=");
        androidx.compose.ui.unit.a.y(sbW, str5, ", usageCount=", i2, ", passMaxUsage=");
        androidx.compose.ui.unit.a.x(sbW, i3, ", activatedTime=", str6, ", expiryTime=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", savingsAmount=", str8, ", appliedOrderIds=");
        return a1.m(sbW, list, ")");
    }
}
