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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomization;", "", "", "enabled", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;", "cta", "<init>", "(ZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomization;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Z", "component2", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;", "copy", "(ZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomization;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "getEnabled$annotations", "()V", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomizationCta;", "getCta", "getCta$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemCustomization {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cta")
    private final InstamartItemCustomizationCta cta;

    @SerializedName("enabled")
    private final boolean enabled;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomization$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemCustomization;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemCustomization$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemCustomization(int i2, boolean z, InstamartItemCustomizationCta instamartItemCustomizationCta, u1 u1Var) {
        this.enabled = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.cta = null;
        } else {
            this.cta = instamartItemCustomizationCta;
        }
    }

    public static /* synthetic */ InstamartItemCustomization copy$default(InstamartItemCustomization instamartItemCustomization, boolean z, InstamartItemCustomizationCta instamartItemCustomizationCta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = instamartItemCustomization.enabled;
        }
        if ((i2 & 2) != 0) {
            instamartItemCustomizationCta = instamartItemCustomization.cta;
        }
        return instamartItemCustomization.copy(z, instamartItemCustomizationCta);
    }

    public static /* synthetic */ void getCta$annotations() {
    }

    public static /* synthetic */ void getEnabled$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemCustomization self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.enabled) {
            output.y(serialDesc, 0, self.enabled);
        }
        if (!output.o(serialDesc) && self.cta == null) {
            return;
        }
        output.i(serialDesc, 1, InstamartItemCustomizationCta$$serializer.INSTANCE, self.cta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InstamartItemCustomizationCta getCta() {
        return this.cta;
    }

    @NotNull
    public final InstamartItemCustomization copy(boolean enabled, InstamartItemCustomizationCta cta) {
        return new InstamartItemCustomization(enabled, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemCustomization)) {
            return false;
        }
        InstamartItemCustomization instamartItemCustomization = (InstamartItemCustomization) other;
        return this.enabled == instamartItemCustomization.enabled && Intrinsics.e(this.cta, instamartItemCustomization.cta);
    }

    public final InstamartItemCustomizationCta getCta() {
        return this.cta;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        InstamartItemCustomizationCta instamartItemCustomizationCta = this.cta;
        return iHashCode + (instamartItemCustomizationCta == null ? 0 : instamartItemCustomizationCta.hashCode());
    }

    @NotNull
    public String toString() {
        return "InstamartItemCustomization(enabled=" + this.enabled + ", cta=" + this.cta + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstamartItemCustomization() {
        this(false, (InstamartItemCustomizationCta) null, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public InstamartItemCustomization(boolean z, InstamartItemCustomizationCta instamartItemCustomizationCta) {
        this.enabled = z;
        this.cta = instamartItemCustomizationCta;
    }

    public /* synthetic */ InstamartItemCustomization(boolean z, InstamartItemCustomizationCta instamartItemCustomizationCta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : instamartItemCustomizationCta);
    }
}
