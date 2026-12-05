package in.swiggy.android.tejas.im.feature.listing.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "Ljava/io/Serializable;", "", "storeId", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "storeDetails", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStoreId", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "getStoreDetails", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuStoreInfo implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("store_details")
    @NotNull
    private final MartMenuStoreDetails storeDetails;

    @SerializedName("store_id")
    @NotNull
    private final String storeId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuStoreInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuStoreInfo(int i2, String str, MartMenuStoreDetails martMenuStoreDetails, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, MartMenuStoreInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.storeId = str;
        this.storeDetails = martMenuStoreDetails;
    }

    public static /* synthetic */ MartMenuStoreInfo copy$default(MartMenuStoreInfo martMenuStoreInfo, String str, MartMenuStoreDetails martMenuStoreDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = martMenuStoreInfo.storeId;
        }
        if ((i2 & 2) != 0) {
            martMenuStoreDetails = martMenuStoreInfo.storeDetails;
        }
        return martMenuStoreInfo.copy(str, martMenuStoreDetails);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuStoreInfo self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.storeId);
        output.C(serialDesc, 1, MartMenuStoreDetails$$serializer.INSTANCE, self.storeDetails);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MartMenuStoreDetails getStoreDetails() {
        return this.storeDetails;
    }

    @NotNull
    public final MartMenuStoreInfo copy(@NotNull String storeId, @NotNull MartMenuStoreDetails storeDetails) {
        storeId.getClass();
        storeDetails.getClass();
        return new MartMenuStoreInfo(storeId, storeDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuStoreInfo)) {
            return false;
        }
        MartMenuStoreInfo martMenuStoreInfo = (MartMenuStoreInfo) other;
        return Intrinsics.e(this.storeId, martMenuStoreInfo.storeId) && Intrinsics.e(this.storeDetails, martMenuStoreInfo.storeDetails);
    }

    @NotNull
    public final MartMenuStoreDetails getStoreDetails() {
        return this.storeDetails;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        return this.storeDetails.hashCode() + (this.storeId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "MartMenuStoreInfo(storeId=" + this.storeId + ", storeDetails=" + this.storeDetails + ")";
    }

    public MartMenuStoreInfo(@NotNull String str, @NotNull MartMenuStoreDetails martMenuStoreDetails) {
        str.getClass();
        martMenuStoreDetails.getClass();
        this.storeId = str;
        this.storeDetails = martMenuStoreDetails;
    }
}
