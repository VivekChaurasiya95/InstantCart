package in.swiggy.android.track.editreceiverdetails.data;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ4\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010(\u0012\u0004\b,\u0010'\u001a\u0004\b+\u0010\u001a¨\u0006/"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "", "", "eligible", "", "ineligibility_reason", "reason_message", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEligible", "getEligible$annotations", "()V", "Ljava/lang/String;", "getIneligibility_reason", "getIneligibility_reason$annotations", "getReason_message", "getReason_message$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ResponseData {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean eligible;
    private final String ineligibility_reason;
    private final String reason_message;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/ResponseData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ResponseData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ResponseData(int i2, Boolean bool, String str, String str2, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, ResponseData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.eligible = bool;
        this.ineligibility_reason = str;
        this.reason_message = str2;
    }

    public static /* synthetic */ ResponseData copy$default(ResponseData responseData, Boolean bool, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = responseData.eligible;
        }
        if ((i2 & 2) != 0) {
            str = responseData.ineligibility_reason;
        }
        if ((i2 & 4) != 0) {
            str2 = responseData.reason_message;
        }
        return responseData.copy(bool, str, str2);
    }

    public static /* synthetic */ void getEligible$annotations() {
    }

    public static /* synthetic */ void getIneligibility_reason$annotations() {
    }

    public static /* synthetic */ void getReason_message$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(ResponseData self, b output, SerialDescriptor serialDesc) {
        output.i(serialDesc, 0, h.f88527a, self.eligible);
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 1, z1Var, self.ineligibility_reason);
        output.i(serialDesc, 2, z1Var, self.reason_message);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEligible() {
        return this.eligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIneligibility_reason() {
        return this.ineligibility_reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason_message() {
        return this.reason_message;
    }

    @NotNull
    public final ResponseData copy(Boolean eligible, String ineligibility_reason, String reason_message) {
        return new ResponseData(eligible, ineligibility_reason, reason_message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseData)) {
            return false;
        }
        ResponseData responseData = (ResponseData) other;
        return Intrinsics.e(this.eligible, responseData.eligible) && Intrinsics.e(this.ineligibility_reason, responseData.ineligibility_reason) && Intrinsics.e(this.reason_message, responseData.reason_message);
    }

    public final Boolean getEligible() {
        return this.eligible;
    }

    public final String getIneligibility_reason() {
        return this.ineligibility_reason;
    }

    public final String getReason_message() {
        return this.reason_message;
    }

    public int hashCode() {
        Boolean bool = this.eligible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.ineligibility_reason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reason_message;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Boolean bool = this.eligible;
        String str = this.ineligibility_reason;
        String str2 = this.reason_message;
        StringBuilder sb = new StringBuilder("ResponseData(eligible=");
        sb.append(bool);
        sb.append(", ineligibility_reason=");
        sb.append(str);
        sb.append(", reason_message=");
        return l.v(sb, str2, ")");
    }

    public ResponseData(Boolean bool, String str, String str2) {
        this.eligible = bool;
        this.ineligibility_reason = str;
        this.reason_message = str2;
    }
}
