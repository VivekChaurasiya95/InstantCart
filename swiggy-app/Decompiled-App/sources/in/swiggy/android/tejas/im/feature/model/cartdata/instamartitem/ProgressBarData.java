package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ@\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010+\u001a\u0004\b/\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\u001b¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "", "", "activeProgressBarPosition", "progressBarCount", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;", "activeProgressBar", "completedProgressBar", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getActiveProgressBarPosition", "getActiveProgressBarPosition$annotations", "()V", "getProgressBarCount", "getProgressBarCount$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBar;", "getActiveProgressBar", "getActiveProgressBar$annotations", "getCompletedProgressBar", "getCompletedProgressBar$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ProgressBarData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("activeProgressBar")
    private final ProgressBar activeProgressBar;

    @SerializedName("activeProgressBarPosition")
    private final Integer activeProgressBarPosition;

    @SerializedName("completedProgressBar")
    private final ProgressBar completedProgressBar;

    @SerializedName("progressBarCount")
    private final Integer progressBarCount;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ProgressBarData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ProgressBarData(int i2, Integer num, Integer num2, ProgressBar progressBar, ProgressBar progressBar2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.activeProgressBarPosition = null;
        } else {
            this.activeProgressBarPosition = num;
        }
        if ((i2 & 2) == 0) {
            this.progressBarCount = null;
        } else {
            this.progressBarCount = num2;
        }
        if ((i2 & 4) == 0) {
            this.activeProgressBar = null;
        } else {
            this.activeProgressBar = progressBar;
        }
        if ((i2 & 8) == 0) {
            this.completedProgressBar = null;
        } else {
            this.completedProgressBar = progressBar2;
        }
    }

    public static /* synthetic */ ProgressBarData copy$default(ProgressBarData progressBarData, Integer num, Integer num2, ProgressBar progressBar, ProgressBar progressBar2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = progressBarData.activeProgressBarPosition;
        }
        if ((i2 & 2) != 0) {
            num2 = progressBarData.progressBarCount;
        }
        if ((i2 & 4) != 0) {
            progressBar = progressBarData.activeProgressBar;
        }
        if ((i2 & 8) != 0) {
            progressBar2 = progressBarData.completedProgressBar;
        }
        return progressBarData.copy(num, num2, progressBar, progressBar2);
    }

    public static /* synthetic */ void getActiveProgressBar$annotations() {
    }

    public static /* synthetic */ void getActiveProgressBarPosition$annotations() {
    }

    public static /* synthetic */ void getCompletedProgressBar$annotations() {
    }

    public static /* synthetic */ void getProgressBarCount$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(ProgressBarData self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.activeProgressBarPosition != null) {
            output.i(serialDesc, 0, o0.f88561a, self.activeProgressBarPosition);
        }
        if (output.o(serialDesc) || self.progressBarCount != null) {
            output.i(serialDesc, 1, o0.f88561a, self.progressBarCount);
        }
        if (output.o(serialDesc) || self.activeProgressBar != null) {
            output.i(serialDesc, 2, ProgressBar$$serializer.INSTANCE, self.activeProgressBar);
        }
        if (!output.o(serialDesc) && self.completedProgressBar == null) {
            return;
        }
        output.i(serialDesc, 3, ProgressBar$$serializer.INSTANCE, self.completedProgressBar);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getActiveProgressBarPosition() {
        return this.activeProgressBarPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProgressBarCount() {
        return this.progressBarCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProgressBar getActiveProgressBar() {
        return this.activeProgressBar;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProgressBar getCompletedProgressBar() {
        return this.completedProgressBar;
    }

    @NotNull
    public final ProgressBarData copy(Integer activeProgressBarPosition, Integer progressBarCount, ProgressBar activeProgressBar, ProgressBar completedProgressBar) {
        return new ProgressBarData(activeProgressBarPosition, progressBarCount, activeProgressBar, completedProgressBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBarData)) {
            return false;
        }
        ProgressBarData progressBarData = (ProgressBarData) other;
        return Intrinsics.e(this.activeProgressBarPosition, progressBarData.activeProgressBarPosition) && Intrinsics.e(this.progressBarCount, progressBarData.progressBarCount) && Intrinsics.e(this.activeProgressBar, progressBarData.activeProgressBar) && Intrinsics.e(this.completedProgressBar, progressBarData.completedProgressBar);
    }

    public final ProgressBar getActiveProgressBar() {
        return this.activeProgressBar;
    }

    public final Integer getActiveProgressBarPosition() {
        return this.activeProgressBarPosition;
    }

    public final ProgressBar getCompletedProgressBar() {
        return this.completedProgressBar;
    }

    public final Integer getProgressBarCount() {
        return this.progressBarCount;
    }

    public int hashCode() {
        Integer num = this.activeProgressBarPosition;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.progressBarCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ProgressBar progressBar = this.activeProgressBar;
        int iHashCode3 = (iHashCode2 + (progressBar == null ? 0 : progressBar.hashCode())) * 31;
        ProgressBar progressBar2 = this.completedProgressBar;
        return iHashCode3 + (progressBar2 != null ? progressBar2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProgressBarData(activeProgressBarPosition=" + this.activeProgressBarPosition + ", progressBarCount=" + this.progressBarCount + ", activeProgressBar=" + this.activeProgressBar + ", completedProgressBar=" + this.completedProgressBar + ")";
    }

    public ProgressBarData() {
        this((Integer) null, (Integer) null, (ProgressBar) null, (ProgressBar) null, 15, (DefaultConstructorMarker) null);
    }

    public ProgressBarData(Integer num, Integer num2, ProgressBar progressBar, ProgressBar progressBar2) {
        this.activeProgressBarPosition = num;
        this.progressBarCount = num2;
        this.activeProgressBar = progressBar;
        this.completedProgressBar = progressBar2;
    }

    public /* synthetic */ ProgressBarData(Integer num, Integer num2, ProgressBar progressBar, ProgressBar progressBar2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : progressBar, (i2 & 8) != 0 ? null : progressBar2);
    }
}
