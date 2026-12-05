package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0015¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "success", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/SuccessNudge;", "getSuccess", "getSuccess$annotations", "()V", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class NudgeComms {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("success")
    private final SuccessNudge success;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/NudgeComms;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return NudgeComms$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ NudgeComms(int i2, SuccessNudge successNudge, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.success = null;
        } else {
            this.success = successNudge;
        }
    }

    public static /* synthetic */ NudgeComms copy$default(NudgeComms nudgeComms, SuccessNudge successNudge, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            successNudge = nudgeComms.success;
        }
        return nudgeComms.copy(successNudge);
    }

    public static /* synthetic */ void getSuccess$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(NudgeComms self, b output, SerialDescriptor serialDesc) {
        if (!output.o(serialDesc) && self.success == null) {
            return;
        }
        output.i(serialDesc, 0, SuccessNudge$$serializer.INSTANCE, self.success);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SuccessNudge getSuccess() {
        return this.success;
    }

    @NotNull
    public final NudgeComms copy(SuccessNudge success) {
        return new NudgeComms(success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NudgeComms) && Intrinsics.e(this.success, ((NudgeComms) other).success);
    }

    public final SuccessNudge getSuccess() {
        return this.success;
    }

    public int hashCode() {
        SuccessNudge successNudge = this.success;
        if (successNudge == null) {
            return 0;
        }
        return successNudge.hashCode();
    }

    @NotNull
    public String toString() {
        return "NudgeComms(success=" + this.success + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NudgeComms() {
        this((SuccessNudge) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public NudgeComms(SuccessNudge successNudge) {
        this.success = successNudge;
    }

    public /* synthetic */ NudgeComms(SuccessNudge successNudge, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : successNudge);
    }
}
