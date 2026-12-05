package in.swiggy.android.tejas.im.feature.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData$$serializer;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0015¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/GetIMCartResponse;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "data", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/GetIMCartResponse;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;)Lin/swiggy/android/tejas/im/feature/model/GetIMCartResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "getData", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GetIMCartResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("data")
    private final GetIMCartData data;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/GetIMCartResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/GetIMCartResponse;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return GetIMCartResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ GetIMCartResponse(int i2, GetIMCartData getIMCartData, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.data = null;
        } else {
            this.data = getIMCartData;
        }
    }

    public static /* synthetic */ GetIMCartResponse copy$default(GetIMCartResponse getIMCartResponse, GetIMCartData getIMCartData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            getIMCartData = getIMCartResponse.data;
        }
        return getIMCartResponse.copy(getIMCartData);
    }

    public static final /* synthetic */ void write$Self$tejas(GetIMCartResponse self, b output, SerialDescriptor serialDesc) {
        if (!output.o(serialDesc) && self.data == null) {
            return;
        }
        output.i(serialDesc, 0, GetIMCartData$$serializer.INSTANCE, self.data);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetIMCartData getData() {
        return this.data;
    }

    @NotNull
    public final GetIMCartResponse copy(GetIMCartData data) {
        return new GetIMCartResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetIMCartResponse) && Intrinsics.e(this.data, ((GetIMCartResponse) other).data);
    }

    public final GetIMCartData getData() {
        return this.data;
    }

    public int hashCode() {
        GetIMCartData getIMCartData = this.data;
        if (getIMCartData == null) {
            return 0;
        }
        return getIMCartData.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetIMCartResponse(data=" + this.data + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GetIMCartResponse() {
        this((GetIMCartData) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public GetIMCartResponse(GetIMCartData getIMCartData) {
        this.data = getIMCartData;
    }

    public /* synthetic */ GetIMCartResponse(GetIMCartData getIMCartData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : getIMCartData);
    }
}
