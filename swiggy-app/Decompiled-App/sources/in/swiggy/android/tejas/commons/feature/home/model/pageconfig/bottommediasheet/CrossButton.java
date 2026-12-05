package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet;

import defpackage.w;
import in.swiggy.android.systemcheck.tools.c;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001d¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButton;", "", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;", "position", "", "imageId", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "padding", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButton;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;", "component2", "()Ljava/lang/String;", "component3", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "copy", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;Ljava/lang/String;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButton;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButtonPosition;", "getPosition", "Ljava/lang/String;", "getImageId", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getPadding", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CrossButton {

    @NotNull
    private final String imageId;
    private final PaddingInfo padding;

    @NotNull
    private final CrossButtonPosition position;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new c(4)), null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButton$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/CrossButton;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CrossButton$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CrossButton(int i2, CrossButtonPosition crossButtonPosition, String str, PaddingInfo paddingInfo, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, CrossButton$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.position = crossButtonPosition;
        this.imageId = str;
        if ((i2 & 4) == 0) {
            this.padding = null;
        } else {
            this.padding = paddingInfo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return CrossButtonPosition.INSTANCE.serializer();
    }

    public static /* synthetic */ CrossButton copy$default(CrossButton crossButton, CrossButtonPosition crossButtonPosition, String str, PaddingInfo paddingInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            crossButtonPosition = crossButton.position;
        }
        if ((i2 & 2) != 0) {
            str = crossButton.imageId;
        }
        if ((i2 & 4) != 0) {
            paddingInfo = crossButton.padding;
        }
        return crossButton.copy(crossButtonPosition, str, paddingInfo);
    }

    public static final /* synthetic */ void write$Self$tejas(CrossButton self, b output, SerialDescriptor serialDesc) {
        output.C(serialDesc, 0, $childSerializers[0].getF87262a(), self.position);
        output.z(serialDesc, 1, self.imageId);
        if (!output.o(serialDesc) && self.padding == null) {
            return;
        }
        output.i(serialDesc, 2, PaddingInfo.a.INSTANCE, self.padding);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CrossButtonPosition getPosition() {
        return this.position;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaddingInfo getPadding() {
        return this.padding;
    }

    @NotNull
    public final CrossButton copy(@NotNull CrossButtonPosition position, @NotNull String imageId, PaddingInfo padding) {
        position.getClass();
        imageId.getClass();
        return new CrossButton(position, imageId, padding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrossButton)) {
            return false;
        }
        CrossButton crossButton = (CrossButton) other;
        return this.position == crossButton.position && Intrinsics.e(this.imageId, crossButton.imageId) && Intrinsics.e(this.padding, crossButton.padding);
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final PaddingInfo getPadding() {
        return this.padding;
    }

    @NotNull
    public final CrossButtonPosition getPosition() {
        return this.position;
    }

    public int hashCode() {
        int iB = w.b(this.position.hashCode() * 31, 31, this.imageId);
        PaddingInfo paddingInfo = this.padding;
        return iB + (paddingInfo == null ? 0 : paddingInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "CrossButton(position=" + this.position + ", imageId=" + this.imageId + ", padding=" + this.padding + ")";
    }

    public CrossButton(@NotNull CrossButtonPosition crossButtonPosition, @NotNull String str, PaddingInfo paddingInfo) {
        crossButtonPosition.getClass();
        str.getClass();
        this.position = crossButtonPosition;
        this.imageId = str;
        this.padding = paddingInfo;
    }

    public /* synthetic */ CrossButton(CrossButtonPosition crossButtonPosition, String str, PaddingInfo paddingInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(crossButtonPosition, str, (i2 & 4) != 0 ? null : paddingInfo);
    }
}
