package in.swiggy.android.swiggylynx.plugin.gifting;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u0012\u0004\b\n\u0010\b\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/CouponCode;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getCode$annotations", "()V", "code", "getBusinessLine$annotations", "businessLine", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CouponCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("code")
    @NotNull
    private final String code;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("businessLine")
    @NotNull
    private final String businessLine;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/CouponCode$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/gifting/CouponCode;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CouponCode$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CouponCode(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.code = "";
        } else {
            this.code = str;
        }
        if ((i2 & 2) == 0) {
            this.businessLine = "";
        } else {
            this.businessLine = str2;
        }
    }

    public static final /* synthetic */ void c(CouponCode couponCode, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || !Intrinsics.e(couponCode.code, "")) {
            bVar.z(serialDescriptor, 0, couponCode.code);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(couponCode.businessLine, "")) {
            return;
        }
        bVar.z(serialDescriptor, 1, couponCode.businessLine);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBusinessLine() {
        return this.businessLine;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponCode)) {
            return false;
        }
        CouponCode couponCode = (CouponCode) obj;
        return Intrinsics.e(this.code, couponCode.code) && Intrinsics.e(this.businessLine, couponCode.businessLine);
    }

    public final int hashCode() {
        return this.businessLine.hashCode() + (this.code.hashCode() * 31);
    }

    public final String toString() {
        return l.q("CouponCode(code=", this.code, ", businessLine=", this.businessLine, ")");
    }

    public CouponCode(String str, String str2) {
        str.getClass();
        this.code = str;
        this.businessLine = str2;
    }

    public CouponCode() {
        this("", "");
    }
}
