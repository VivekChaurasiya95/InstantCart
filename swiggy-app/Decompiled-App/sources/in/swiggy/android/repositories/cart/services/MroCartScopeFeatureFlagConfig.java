package in.swiggy.android.repositories.cart.services;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u001f\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u0018\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0017¨\u0006&"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeFeatureFlagConfig;", "", "", "", "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;", "scopes", "<init>", "(Ljava/util/Map;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/util/Map;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$repositories", "(Lin/swiggy/android/repositories/cart/services/MroCartScopeFeatureFlagConfig;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lin/swiggy/android/repositories/cart/services/MroCartScopeFeatureFlagConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getScopes", "Companion", "$serializer", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
final /* data */ class MroCartScopeFeatureFlagConfig {
    private final Map<String, MroCartScopeConfigOverride> scopes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new e())};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeFeatureFlagConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/repositories/cart/services/MroCartScopeFeatureFlagConfig;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MroCartScopeFeatureFlagConfig$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MroCartScopeFeatureFlagConfig(int i2, Map map, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.scopes = null;
        } else {
            this.scopes = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new r0(z1.f88597a, MroCartScopeConfigOverride$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroCartScopeFeatureFlagConfig copy$default(MroCartScopeFeatureFlagConfig mroCartScopeFeatureFlagConfig, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = mroCartScopeFeatureFlagConfig.scopes;
        }
        return mroCartScopeFeatureFlagConfig.copy(map);
    }

    public static final /* synthetic */ void write$Self$repositories(MroCartScopeFeatureFlagConfig self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (!output.o(serialDesc) && self.scopes == null) {
            return;
        }
        output.i(serialDesc, 0, lazyArr[0].getF87262a(), self.scopes);
    }

    public final Map<String, MroCartScopeConfigOverride> component1() {
        return this.scopes;
    }

    @NotNull
    public final MroCartScopeFeatureFlagConfig copy(Map<String, MroCartScopeConfigOverride> scopes) {
        return new MroCartScopeFeatureFlagConfig(scopes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MroCartScopeFeatureFlagConfig) && Intrinsics.e(this.scopes, ((MroCartScopeFeatureFlagConfig) other).scopes);
    }

    public final Map<String, MroCartScopeConfigOverride> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        Map<String, MroCartScopeConfigOverride> map = this.scopes;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    @NotNull
    public String toString() {
        return "MroCartScopeFeatureFlagConfig(scopes=" + this.scopes + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MroCartScopeFeatureFlagConfig() {
        this((Map) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public MroCartScopeFeatureFlagConfig(Map<String, MroCartScopeConfigOverride> map) {
        this.scopes = map;
    }

    public /* synthetic */ MroCartScopeFeatureFlagConfig(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : map);
    }
}
