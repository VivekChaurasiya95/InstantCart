package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0017J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0017¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "Ljava/io/Serializable;", "", "lengthInCm", "widthInCm", "heightInCm", "volumeInCc", "<init>", "(IIII)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IIIIILkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getLengthInCm", "getWidthInCm", "getHeightInCm", "getVolumeInCc", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuDimensions implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("height_in_cm")
    private final int heightInCm;

    @SerializedName("length_in_cm")
    private final int lengthInCm;

    @SerializedName("volume_in_cc")
    private final int volumeInCc;

    @SerializedName("width_in_cm")
    private final int widthInCm;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuDimensions$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuDimensions(int i2, int i3, int i4, int i5, int i6, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, MartMenuDimensions$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.lengthInCm = i3;
        this.widthInCm = i4;
        this.heightInCm = i5;
        this.volumeInCc = i6;
    }

    public static /* synthetic */ MartMenuDimensions copy$default(MartMenuDimensions martMenuDimensions, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = martMenuDimensions.lengthInCm;
        }
        if ((i6 & 2) != 0) {
            i3 = martMenuDimensions.widthInCm;
        }
        if ((i6 & 4) != 0) {
            i4 = martMenuDimensions.heightInCm;
        }
        if ((i6 & 8) != 0) {
            i5 = martMenuDimensions.volumeInCc;
        }
        return martMenuDimensions.copy(i2, i3, i4, i5);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuDimensions self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.lengthInCm, serialDesc);
        output.u(1, self.widthInCm, serialDesc);
        output.u(2, self.heightInCm, serialDesc);
        output.u(3, self.volumeInCc, serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLengthInCm() {
        return this.lengthInCm;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidthInCm() {
        return this.widthInCm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeightInCm() {
        return this.heightInCm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVolumeInCc() {
        return this.volumeInCc;
    }

    @NotNull
    public final MartMenuDimensions copy(int lengthInCm, int widthInCm, int heightInCm, int volumeInCc) {
        return new MartMenuDimensions(lengthInCm, widthInCm, heightInCm, volumeInCc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuDimensions)) {
            return false;
        }
        MartMenuDimensions martMenuDimensions = (MartMenuDimensions) other;
        return this.lengthInCm == martMenuDimensions.lengthInCm && this.widthInCm == martMenuDimensions.widthInCm && this.heightInCm == martMenuDimensions.heightInCm && this.volumeInCc == martMenuDimensions.volumeInCc;
    }

    public final int getHeightInCm() {
        return this.heightInCm;
    }

    public final int getLengthInCm() {
        return this.lengthInCm;
    }

    public final int getVolumeInCc() {
        return this.volumeInCc;
    }

    public final int getWidthInCm() {
        return this.widthInCm;
    }

    public int hashCode() {
        return Integer.hashCode(this.volumeInCc) + l.b(this.heightInCm, l.b(this.widthInCm, Integer.hashCode(this.lengthInCm) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return androidx.compose.ui.unit.a.h(this.heightInCm, this.volumeInCc, ", volumeInCc=", ")", w.u("MartMenuDimensions(lengthInCm=", ", widthInCm=", this.lengthInCm, this.widthInCm, ", heightInCm="));
    }

    public MartMenuDimensions(int i2, int i3, int i4, int i5) {
        this.lengthInCm = i2;
        this.widthInCm = i3;
        this.heightInCm = i4;
        this.volumeInCc = i5;
    }
}
