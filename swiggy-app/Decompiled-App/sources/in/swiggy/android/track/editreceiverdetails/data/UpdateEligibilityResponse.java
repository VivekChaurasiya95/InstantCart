package in.swiggy.android.track.editreceiverdetails.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ4\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010-\u0012\u0004\b/\u0010)\u001a\u0004\b.\u0010\u001c¨\u00062"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/UpdateEligibilityResponse;", "", "", "status_code", "", "status_message", "Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "data", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/editreceiverdetails/data/UpdateEligibilityResponse;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;)Lin/swiggy/android/track/editreceiverdetails/data/UpdateEligibilityResponse;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getStatus_code", "getStatus_code$annotations", "()V", "Ljava/lang/String;", "getStatus_message", "getStatus_message$annotations", "Lin/swiggy/android/track/editreceiverdetails/data/ResponseData;", "getData", "getData$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateEligibilityResponse {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final ResponseData data;
    private final Integer status_code;
    private final String status_message;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/data/UpdateEligibilityResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/editreceiverdetails/data/UpdateEligibilityResponse;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return UpdateEligibilityResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ UpdateEligibilityResponse(int i2, Integer num, String str, ResponseData responseData, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, UpdateEligibilityResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.status_code = num;
        this.status_message = str;
        this.data = responseData;
    }

    public static /* synthetic */ UpdateEligibilityResponse copy$default(UpdateEligibilityResponse updateEligibilityResponse, Integer num, String str, ResponseData responseData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = updateEligibilityResponse.status_code;
        }
        if ((i2 & 2) != 0) {
            str = updateEligibilityResponse.status_message;
        }
        if ((i2 & 4) != 0) {
            responseData = updateEligibilityResponse.data;
        }
        return updateEligibilityResponse.copy(num, str, responseData);
    }

    public static /* synthetic */ void getData$annotations() {
    }

    public static /* synthetic */ void getStatus_code$annotations() {
    }

    public static /* synthetic */ void getStatus_message$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(UpdateEligibilityResponse self, b output, SerialDescriptor serialDesc) {
        output.i(serialDesc, 0, o0.f88561a, self.status_code);
        output.i(serialDesc, 1, z1.f88597a, self.status_message);
        output.i(serialDesc, 2, ResponseData$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus_code() {
        return this.status_code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus_message() {
        return this.status_message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResponseData getData() {
        return this.data;
    }

    @NotNull
    public final UpdateEligibilityResponse copy(Integer status_code, String status_message, ResponseData data) {
        return new UpdateEligibilityResponse(status_code, status_message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateEligibilityResponse)) {
            return false;
        }
        UpdateEligibilityResponse updateEligibilityResponse = (UpdateEligibilityResponse) other;
        return Intrinsics.e(this.status_code, updateEligibilityResponse.status_code) && Intrinsics.e(this.status_message, updateEligibilityResponse.status_message) && Intrinsics.e(this.data, updateEligibilityResponse.data);
    }

    public final ResponseData getData() {
        return this.data;
    }

    public final Integer getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_message() {
        return this.status_message;
    }

    public int hashCode() {
        Integer num = this.status_code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.status_message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ResponseData responseData = this.data;
        return iHashCode2 + (responseData != null ? responseData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpdateEligibilityResponse(status_code=" + this.status_code + ", status_message=" + this.status_message + ", data=" + this.data + ")";
    }

    public UpdateEligibilityResponse(Integer num, String str, ResponseData responseData) {
        this.status_code = num;
        this.status_message = str;
        this.data = responseData;
    }
}
