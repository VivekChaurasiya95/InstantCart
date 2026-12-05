package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J(\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0016R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010!\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0016¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "", "", "userStatus", "subscriptionPlanId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserStatus", "getUserStatus$annotations", "()V", "getSubscriptionPlanId", "getSubscriptionPlanId$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartSuperData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("subscriptionPlanId")
    private final String subscriptionPlanId;

    @SerializedName("userStatus")
    private final String userStatus;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartSuperData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartSuperData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartSuperData(int i2, String str, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.userStatus = null;
        } else {
            this.userStatus = str;
        }
        if ((i2 & 2) == 0) {
            this.subscriptionPlanId = null;
        } else {
            this.subscriptionPlanId = str2;
        }
    }

    public static /* synthetic */ InstamartSuperData copy$default(InstamartSuperData instamartSuperData, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instamartSuperData.userStatus;
        }
        if ((i2 & 2) != 0) {
            str2 = instamartSuperData.subscriptionPlanId;
        }
        return instamartSuperData.copy(str, str2);
    }

    public static /* synthetic */ void getSubscriptionPlanId$annotations() {
    }

    public static /* synthetic */ void getUserStatus$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartSuperData self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.userStatus != null) {
            output.i(serialDesc, 0, z1.f88597a, self.userStatus);
        }
        if (!output.o(serialDesc) && self.subscriptionPlanId == null) {
            return;
        }
        output.i(serialDesc, 1, z1.f88597a, self.subscriptionPlanId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserStatus() {
        return this.userStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    @NotNull
    public final InstamartSuperData copy(String userStatus, String subscriptionPlanId) {
        return new InstamartSuperData(userStatus, subscriptionPlanId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartSuperData)) {
            return false;
        }
        InstamartSuperData instamartSuperData = (InstamartSuperData) other;
        return Intrinsics.e(this.userStatus, instamartSuperData.userStatus) && Intrinsics.e(this.subscriptionPlanId, instamartSuperData.subscriptionPlanId);
    }

    public final String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }

    public final String getUserStatus() {
        return this.userStatus;
    }

    public int hashCode() {
        String str = this.userStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subscriptionPlanId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return l.q("InstamartSuperData(userStatus=", this.userStatus, ", subscriptionPlanId=", this.subscriptionPlanId, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstamartSuperData() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public InstamartSuperData(String str, String str2) {
        this.userStatus = str;
        this.subscriptionPlanId = str2;
    }

    public /* synthetic */ InstamartSuperData(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }
}
