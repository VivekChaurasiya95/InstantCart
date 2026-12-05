package in.swiggy.android.swiggylynx.plugin.ozone.response;

import com.appsflyer.internal.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/ozone/response/UpdateAccessTokenResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateAccessTokenResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f65439a;
    public final String b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/ozone/response/UpdateAccessTokenResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/ozone/response/UpdateAccessTokenResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateAccessTokenResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpdateAccessTokenResponsePayload(int i2, String str, boolean z) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, UpdateAccessTokenResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65439a = z;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateAccessTokenResponsePayload)) {
            return false;
        }
        UpdateAccessTokenResponsePayload updateAccessTokenResponsePayload = (UpdateAccessTokenResponsePayload) obj;
        return this.f65439a == updateAccessTokenResponsePayload.f65439a && Intrinsics.e(this.b, updateAccessTokenResponsePayload.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f65439a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return k.h("UpdateAccessTokenResponsePayload(isUpdateFailed=", ", accessToken=", this.b, this.f65439a, ")");
    }

    public UpdateAccessTokenResponsePayload(boolean z, String str) {
        this.f65439a = z;
        this.b = str;
    }
}
