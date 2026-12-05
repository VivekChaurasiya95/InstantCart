package in.swiggy.android.swiggylynx.plugin.tns;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/tns/ApiIntegrityError;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", CLConstants.FIELD_ERROR_CODE, "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "errorMessage", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ApiIntegrityError {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CLConstants.FIELD_ERROR_CODE)
    private final Integer errorCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("errorMessage")
    private final String errorMessage;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/tns/ApiIntegrityError$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/tns/ApiIntegrityError;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return ApiIntegrityError$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ApiIntegrityError(int i2, Integer num, String str) {
        if ((i2 & 1) == 0) {
            this.errorCode = null;
        } else {
            this.errorCode = num;
        }
        if ((i2 & 2) == 0) {
            this.errorMessage = null;
        } else {
            this.errorMessage = str;
        }
    }

    public static final /* synthetic */ void c(ApiIntegrityError apiIntegrityError, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || apiIntegrityError.errorCode != null) {
            bVar.i(serialDescriptor, 0, o0.f88561a, apiIntegrityError.errorCode);
        }
        if (!bVar.o(serialDescriptor) && apiIntegrityError.errorMessage == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, z1.f88597a, apiIntegrityError.errorMessage);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiIntegrityError)) {
            return false;
        }
        ApiIntegrityError apiIntegrityError = (ApiIntegrityError) obj;
        return Intrinsics.e(this.errorCode, apiIntegrityError.errorCode) && Intrinsics.e(this.errorMessage, apiIntegrityError.errorMessage);
    }

    public final int hashCode() {
        Integer num = this.errorCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.errorMessage;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ApiIntegrityError(errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ")";
    }

    public ApiIntegrityError() {
        this((String) null, 3);
    }

    public ApiIntegrityError(Integer num, String str) {
        this.errorCode = num;
        this.errorMessage = str;
    }

    public /* synthetic */ ApiIntegrityError(String str, int i2) {
        this((Integer) null, (i2 & 2) != 0 ? null : str);
    }
}
