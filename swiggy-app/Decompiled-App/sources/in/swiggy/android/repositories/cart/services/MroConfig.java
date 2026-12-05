package in.swiggy.android.repositories.cart.services;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u0012\u0004\b#\u0010$\u001a\u0004\b\u0003\u0010\u0016R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b%\u0010$\u001a\u0004\b\u0004\u0010\u0016¨\u0006("}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroConfig;", "", "", "isFoodMultiCartEnabled", "isPrefetchEnabledForGlobalScope", "<init>", "(ZZ)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZZLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$repositories", "(Lin/swiggy/android/repositories/cart/services/MroConfig;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Z", "component2", "copy", "(ZZ)Lin/swiggy/android/repositories/cart/services/MroConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "isFoodMultiCartEnabled$annotations", "()V", "isPrefetchEnabledForGlobalScope$annotations", "Companion", "$serializer", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class MroConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isFoodMultiCartEnabled;
    private final boolean isPrefetchEnabledForGlobalScope;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/repositories/cart/services/MroConfig;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MroConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MroConfig(int i2, boolean z, boolean z2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.isFoodMultiCartEnabled = false;
        } else {
            this.isFoodMultiCartEnabled = z;
        }
        if ((i2 & 2) == 0) {
            this.isPrefetchEnabledForGlobalScope = false;
        } else {
            this.isPrefetchEnabledForGlobalScope = z2;
        }
    }

    public static /* synthetic */ MroConfig copy$default(MroConfig mroConfig, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = mroConfig.isFoodMultiCartEnabled;
        }
        if ((i2 & 2) != 0) {
            z2 = mroConfig.isPrefetchEnabledForGlobalScope;
        }
        return mroConfig.copy(z, z2);
    }

    public static /* synthetic */ void isFoodMultiCartEnabled$annotations() {
    }

    public static /* synthetic */ void isPrefetchEnabledForGlobalScope$annotations() {
    }

    public static final /* synthetic */ void write$Self$repositories(MroConfig self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.isFoodMultiCartEnabled) {
            output.y(serialDesc, 0, self.isFoodMultiCartEnabled);
        }
        if (output.o(serialDesc) || self.isPrefetchEnabledForGlobalScope) {
            output.y(serialDesc, 1, self.isPrefetchEnabledForGlobalScope);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsFoodMultiCartEnabled() {
        return this.isFoodMultiCartEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPrefetchEnabledForGlobalScope() {
        return this.isPrefetchEnabledForGlobalScope;
    }

    @NotNull
    public final MroConfig copy(boolean isFoodMultiCartEnabled, boolean isPrefetchEnabledForGlobalScope) {
        return new MroConfig(isFoodMultiCartEnabled, isPrefetchEnabledForGlobalScope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroConfig)) {
            return false;
        }
        MroConfig mroConfig = (MroConfig) other;
        return this.isFoodMultiCartEnabled == mroConfig.isFoodMultiCartEnabled && this.isPrefetchEnabledForGlobalScope == mroConfig.isPrefetchEnabledForGlobalScope;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPrefetchEnabledForGlobalScope) + (Boolean.hashCode(this.isFoodMultiCartEnabled) * 31);
    }

    public final boolean isFoodMultiCartEnabled() {
        return this.isFoodMultiCartEnabled;
    }

    public final boolean isPrefetchEnabledForGlobalScope() {
        return this.isPrefetchEnabledForGlobalScope;
    }

    @NotNull
    public String toString() {
        return "MroConfig(isFoodMultiCartEnabled=" + this.isFoodMultiCartEnabled + ", isPrefetchEnabledForGlobalScope=" + this.isPrefetchEnabledForGlobalScope + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MroConfig() {
        boolean z = false;
        this(z, z, 3, (DefaultConstructorMarker) null);
    }

    public MroConfig(boolean z, boolean z2) {
        this.isFoodMultiCartEnabled = z;
        this.isPrefetchEnabledForGlobalScope = z2;
    }

    public /* synthetic */ MroConfig(boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2);
    }
}
