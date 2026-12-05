package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuSkuSlotInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB/\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b\u0003\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u001c¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "", "", "isAvail", "", "message", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;", "skuSlotInfo", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "Ljava/lang/String;", "getMessage", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SkuSlotInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("is_avail")
    private final Boolean isAvail;

    @SerializedName("message")
    private final String message;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/SkuSlotInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return SkuSlotInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ SkuSlotInfo(int i2, Boolean bool, String str, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.isAvail = null;
        } else {
            this.isAvail = bool;
        }
        if ((i2 & 2) == 0) {
            this.message = null;
        } else {
            this.message = str;
        }
    }

    public static /* synthetic */ SkuSlotInfo copy$default(SkuSlotInfo skuSlotInfo, Boolean bool, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = skuSlotInfo.isAvail;
        }
        if ((i2 & 2) != 0) {
            str = skuSlotInfo.message;
        }
        return skuSlotInfo.copy(bool, str);
    }

    public static final /* synthetic */ void write$Self$tejas(SkuSlotInfo self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.isAvail != null) {
            output.i(serialDesc, 0, h.f88527a, self.isAvail);
        }
        if (!output.o(serialDesc) && self.message == null) {
            return;
        }
        output.i(serialDesc, 1, z1.f88597a, self.message);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsAvail() {
        return this.isAvail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final SkuSlotInfo copy(Boolean isAvail, String message) {
        return new SkuSlotInfo(isAvail, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkuSlotInfo)) {
            return false;
        }
        SkuSlotInfo skuSlotInfo = (SkuSlotInfo) other;
        return Intrinsics.e(this.isAvail, skuSlotInfo.isAvail) && Intrinsics.e(this.message, skuSlotInfo.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        Boolean bool = this.isAvail;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.message;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isAvail() {
        return this.isAvail;
    }

    @NotNull
    public String toString() {
        return "SkuSlotInfo(isAvail=" + this.isAvail + ", message=" + this.message + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkuSlotInfo() {
        this((Boolean) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public SkuSlotInfo(Boolean bool, String str) {
        this.isAvail = bool;
        this.message = str;
    }

    public /* synthetic */ SkuSlotInfo(Boolean bool, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SkuSlotInfo(@NotNull MartMenuSkuSlotInfo martMenuSkuSlotInfo) {
        this(Boolean.valueOf(martMenuSkuSlotInfo.isAvail()), martMenuSkuSlotInfo.getMessage());
        martMenuSkuSlotInfo.getClass();
    }
}
