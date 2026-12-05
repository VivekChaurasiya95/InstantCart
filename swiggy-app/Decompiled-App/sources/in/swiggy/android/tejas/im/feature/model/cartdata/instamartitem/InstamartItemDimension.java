package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuDimensions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0007\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ@\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010)\u0012\u0004\b.\u0010,\u001a\u0004\b-\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b0\u0010,\u001a\u0004\b/\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b2\u0010,\u001a\u0004\b1\u0010\u001a¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "", "", "lengthInCm", "widthInCm", "heightInCm", "volumeInCc", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "dimensions", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getLengthInCm", "getLengthInCm$annotations", "()V", "getWidthInCm", "getWidthInCm$annotations", "getHeightInCm", "getHeightInCm$annotations", "getVolumeInCc", "getVolumeInCc$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemDimension {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("height_in_cm")
    private final Integer heightInCm;

    @SerializedName("length_in_cm")
    private final Integer lengthInCm;

    @SerializedName("volume_in_cc")
    private final Integer volumeInCc;

    @SerializedName("width_in_cm")
    private final Integer widthInCm;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemDimension;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemDimension$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemDimension(int i2, Integer num, Integer num2, Integer num3, Integer num4, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.lengthInCm = null;
        } else {
            this.lengthInCm = num;
        }
        if ((i2 & 2) == 0) {
            this.widthInCm = null;
        } else {
            this.widthInCm = num2;
        }
        if ((i2 & 4) == 0) {
            this.heightInCm = null;
        } else {
            this.heightInCm = num3;
        }
        if ((i2 & 8) == 0) {
            this.volumeInCc = null;
        } else {
            this.volumeInCc = num4;
        }
    }

    public static /* synthetic */ InstamartItemDimension copy$default(InstamartItemDimension instamartItemDimension, Integer num, Integer num2, Integer num3, Integer num4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = instamartItemDimension.lengthInCm;
        }
        if ((i2 & 2) != 0) {
            num2 = instamartItemDimension.widthInCm;
        }
        if ((i2 & 4) != 0) {
            num3 = instamartItemDimension.heightInCm;
        }
        if ((i2 & 8) != 0) {
            num4 = instamartItemDimension.volumeInCc;
        }
        return instamartItemDimension.copy(num, num2, num3, num4);
    }

    public static /* synthetic */ void getHeightInCm$annotations() {
    }

    public static /* synthetic */ void getLengthInCm$annotations() {
    }

    public static /* synthetic */ void getVolumeInCc$annotations() {
    }

    public static /* synthetic */ void getWidthInCm$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemDimension self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.lengthInCm != null) {
            output.i(serialDesc, 0, o0.f88561a, self.lengthInCm);
        }
        if (output.o(serialDesc) || self.widthInCm != null) {
            output.i(serialDesc, 1, o0.f88561a, self.widthInCm);
        }
        if (output.o(serialDesc) || self.heightInCm != null) {
            output.i(serialDesc, 2, o0.f88561a, self.heightInCm);
        }
        if (!output.o(serialDesc) && self.volumeInCc == null) {
            return;
        }
        output.i(serialDesc, 3, o0.f88561a, self.volumeInCc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLengthInCm() {
        return this.lengthInCm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWidthInCm() {
        return this.widthInCm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHeightInCm() {
        return this.heightInCm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getVolumeInCc() {
        return this.volumeInCc;
    }

    @NotNull
    public final InstamartItemDimension copy(Integer lengthInCm, Integer widthInCm, Integer heightInCm, Integer volumeInCc) {
        return new InstamartItemDimension(lengthInCm, widthInCm, heightInCm, volumeInCc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemDimension)) {
            return false;
        }
        InstamartItemDimension instamartItemDimension = (InstamartItemDimension) other;
        return Intrinsics.e(this.lengthInCm, instamartItemDimension.lengthInCm) && Intrinsics.e(this.widthInCm, instamartItemDimension.widthInCm) && Intrinsics.e(this.heightInCm, instamartItemDimension.heightInCm) && Intrinsics.e(this.volumeInCc, instamartItemDimension.volumeInCc);
    }

    public final Integer getHeightInCm() {
        return this.heightInCm;
    }

    public final Integer getLengthInCm() {
        return this.lengthInCm;
    }

    public final Integer getVolumeInCc() {
        return this.volumeInCc;
    }

    public final Integer getWidthInCm() {
        return this.widthInCm;
    }

    public int hashCode() {
        Integer num = this.lengthInCm;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.widthInCm;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.heightInCm;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.volumeInCc;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InstamartItemDimension(lengthInCm=" + this.lengthInCm + ", widthInCm=" + this.widthInCm + ", heightInCm=" + this.heightInCm + ", volumeInCc=" + this.volumeInCc + ")";
    }

    public InstamartItemDimension() {
        this((Integer) null, (Integer) null, (Integer) null, (Integer) null, 15, (DefaultConstructorMarker) null);
    }

    public InstamartItemDimension(Integer num, Integer num2, Integer num3, Integer num4) {
        this.lengthInCm = num;
        this.widthInCm = num2;
        this.heightInCm = num3;
        this.volumeInCc = num4;
    }

    public /* synthetic */ InstamartItemDimension(Integer num, Integer num2, Integer num3, Integer num4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3, (i2 & 8) != 0 ? null : num4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstamartItemDimension(@NotNull MartMenuDimensions martMenuDimensions) {
        this(Integer.valueOf(martMenuDimensions.getLengthInCm()), Integer.valueOf(martMenuDimensions.getWidthInCm()), Integer.valueOf(martMenuDimensions.getHeightInCm()), Integer.valueOf(martMenuDimensions.getVolumeInCc()));
        martMenuDimensions.getClass();
    }
}
