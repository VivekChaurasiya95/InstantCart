package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J@\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b1\u0010.\u001a\u0004\b0\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b4\u0010.\u001a\u0004\b3\u0010\u001eR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00105\u0012\u0004\b7\u0010.\u001a\u0004\b6\u0010 ¨\u0006:"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm;", "", "", "progressPercentage", "", "expanded", "", "timeout", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", EntityTileTextContainer.TITLE, "<init>", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/lang/Integer;", "component4", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", "copy", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getProgressPercentage", "getProgressPercentage$annotations", "()V", "Ljava/lang/Boolean;", "getExpanded", "getExpanded$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", "getTitle", "getTitle$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ProgressNudgeComm {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("expanded")
    private final Boolean expanded;

    @SerializedName("progressPercentage")
    private final Double progressPercentage;

    @SerializedName("timeout")
    private final Integer timeout;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final Title title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ProgressNudgeComm$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ProgressNudgeComm(int i2, Double d2, Boolean bool, Integer num, Title title, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.progressPercentage = null;
        } else {
            this.progressPercentage = d2;
        }
        if ((i2 & 2) == 0) {
            this.expanded = null;
        } else {
            this.expanded = bool;
        }
        if ((i2 & 4) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 8) == 0) {
            this.title = null;
        } else {
            this.title = title;
        }
    }

    public static /* synthetic */ ProgressNudgeComm copy$default(ProgressNudgeComm progressNudgeComm, Double d2, Boolean bool, Integer num, Title title, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = progressNudgeComm.progressPercentage;
        }
        if ((i2 & 2) != 0) {
            bool = progressNudgeComm.expanded;
        }
        if ((i2 & 4) != 0) {
            num = progressNudgeComm.timeout;
        }
        if ((i2 & 8) != 0) {
            title = progressNudgeComm.title;
        }
        return progressNudgeComm.copy(d2, bool, num, title);
    }

    public static /* synthetic */ void getExpanded$annotations() {
    }

    public static /* synthetic */ void getProgressPercentage$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(ProgressNudgeComm self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.progressPercentage != null) {
            output.i(serialDesc, 0, x.f88583a, self.progressPercentage);
        }
        if (output.o(serialDesc) || self.expanded != null) {
            output.i(serialDesc, 1, h.f88527a, self.expanded);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 2, o0.f88561a, self.timeout);
        }
        if (!output.o(serialDesc) && self.title == null) {
            return;
        }
        output.i(serialDesc, 3, Title$$serializer.INSTANCE, self.title);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getProgressPercentage() {
        return this.progressPercentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getExpanded() {
        return this.expanded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    @NotNull
    public final ProgressNudgeComm copy(Double progressPercentage, Boolean expanded, Integer timeout, Title title) {
        return new ProgressNudgeComm(progressPercentage, expanded, timeout, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressNudgeComm)) {
            return false;
        }
        ProgressNudgeComm progressNudgeComm = (ProgressNudgeComm) other;
        return Intrinsics.e(this.progressPercentage, progressNudgeComm.progressPercentage) && Intrinsics.e(this.expanded, progressNudgeComm.expanded) && Intrinsics.e(this.timeout, progressNudgeComm.timeout) && Intrinsics.e(this.title, progressNudgeComm.title);
    }

    public final Boolean getExpanded() {
        return this.expanded;
    }

    public final Double getProgressPercentage() {
        return this.progressPercentage;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final Title getTitle() {
        return this.title;
    }

    public int hashCode() {
        Double d2 = this.progressPercentage;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Boolean bool = this.expanded;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Title title = this.title;
        return iHashCode3 + (title != null ? title.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProgressNudgeComm(progressPercentage=" + this.progressPercentage + ", expanded=" + this.expanded + ", timeout=" + this.timeout + ", title=" + this.title + ")";
    }

    public ProgressNudgeComm() {
        this((Double) null, (Boolean) null, (Integer) null, (Title) null, 15, (DefaultConstructorMarker) null);
    }

    public ProgressNudgeComm(Double d2, Boolean bool, Integer num, Title title) {
        this.progressPercentage = d2;
        this.expanded = bool;
        this.timeout = num;
        this.title = title;
    }

    public /* synthetic */ ProgressNudgeComm(Double d2, Boolean bool, Integer num, Title title, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : title);
    }
}
