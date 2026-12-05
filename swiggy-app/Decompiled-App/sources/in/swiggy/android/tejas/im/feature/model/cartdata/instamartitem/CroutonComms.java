package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ@\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010-\u0012\u0004\b/\u0010,\u001a\u0004\b.\u0010\u001cR(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010-\u0012\u0004\b1\u0010,\u001a\u0004\b0\u0010\u001c¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "progressBarData", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm;", "postNudgeComms", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressNudgeComm;", "progressingNudgeComms", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;Ljava/util/List;Ljava/util/List;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/ProgressBarData;", "getProgressBarData", "getProgressBarData$annotations", "()V", "Ljava/util/List;", "getPostNudgeComms", "getPostNudgeComms$annotations", "getProgressingNudgeComms", "getProgressingNudgeComms$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CroutonComms {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("postNudgeComms")
    private final List<PostNudgeComm> postNudgeComms;

    @SerializedName("progressBarData")
    private final ProgressBarData progressBarData;

    @SerializedName("progressingNudgeComms")
    private final List<ProgressNudgeComm> progressingNudgeComms;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/CroutonComms;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CroutonComms$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(18))};
    }

    public /* synthetic */ CroutonComms(int i2, ProgressBarData progressBarData, List list, List list2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.progressBarData = null;
        } else {
            this.progressBarData = progressBarData;
        }
        if ((i2 & 2) == 0) {
            this.postNudgeComms = null;
        } else {
            this.postNudgeComms = list;
        }
        if ((i2 & 4) == 0) {
            this.progressingNudgeComms = null;
        } else {
            this.progressingNudgeComms = list2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(PostNudgeComm$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(ProgressNudgeComm$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CroutonComms copy$default(CroutonComms croutonComms, ProgressBarData progressBarData, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            progressBarData = croutonComms.progressBarData;
        }
        if ((i2 & 2) != 0) {
            list = croutonComms.postNudgeComms;
        }
        if ((i2 & 4) != 0) {
            list2 = croutonComms.progressingNudgeComms;
        }
        return croutonComms.copy(progressBarData, list, list2);
    }

    public static /* synthetic */ void getPostNudgeComms$annotations() {
    }

    public static /* synthetic */ void getProgressBarData$annotations() {
    }

    public static /* synthetic */ void getProgressingNudgeComms$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(CroutonComms self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.progressBarData != null) {
            output.i(serialDesc, 0, ProgressBarData$$serializer.INSTANCE, self.progressBarData);
        }
        if (output.o(serialDesc) || self.postNudgeComms != null) {
            output.i(serialDesc, 1, lazyArr[1].getF87262a(), self.postNudgeComms);
        }
        if (!output.o(serialDesc) && self.progressingNudgeComms == null) {
            return;
        }
        output.i(serialDesc, 2, lazyArr[2].getF87262a(), self.progressingNudgeComms);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProgressBarData getProgressBarData() {
        return this.progressBarData;
    }

    public final List<PostNudgeComm> component2() {
        return this.postNudgeComms;
    }

    public final List<ProgressNudgeComm> component3() {
        return this.progressingNudgeComms;
    }

    @NotNull
    public final CroutonComms copy(ProgressBarData progressBarData, List<PostNudgeComm> postNudgeComms, List<ProgressNudgeComm> progressingNudgeComms) {
        return new CroutonComms(progressBarData, postNudgeComms, progressingNudgeComms);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CroutonComms)) {
            return false;
        }
        CroutonComms croutonComms = (CroutonComms) other;
        return Intrinsics.e(this.progressBarData, croutonComms.progressBarData) && Intrinsics.e(this.postNudgeComms, croutonComms.postNudgeComms) && Intrinsics.e(this.progressingNudgeComms, croutonComms.progressingNudgeComms);
    }

    public final List<PostNudgeComm> getPostNudgeComms() {
        return this.postNudgeComms;
    }

    public final ProgressBarData getProgressBarData() {
        return this.progressBarData;
    }

    public final List<ProgressNudgeComm> getProgressingNudgeComms() {
        return this.progressingNudgeComms;
    }

    public int hashCode() {
        ProgressBarData progressBarData = this.progressBarData;
        int iHashCode = (progressBarData == null ? 0 : progressBarData.hashCode()) * 31;
        List<PostNudgeComm> list = this.postNudgeComms;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ProgressNudgeComm> list2 = this.progressingNudgeComms;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ProgressBarData progressBarData = this.progressBarData;
        List<PostNudgeComm> list = this.postNudgeComms;
        List<ProgressNudgeComm> list2 = this.progressingNudgeComms;
        StringBuilder sb = new StringBuilder("CroutonComms(progressBarData=");
        sb.append(progressBarData);
        sb.append(", postNudgeComms=");
        sb.append(list);
        sb.append(", progressingNudgeComms=");
        return a1.m(sb, list2, ")");
    }

    public CroutonComms() {
        this((ProgressBarData) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    public CroutonComms(ProgressBarData progressBarData, List<PostNudgeComm> list, List<ProgressNudgeComm> list2) {
        this.progressBarData = progressBarData;
        this.postNudgeComms = list;
        this.progressingNudgeComms = list2;
    }

    public /* synthetic */ CroutonComms(ProgressBarData progressBarData, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : progressBarData, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2);
    }
}
