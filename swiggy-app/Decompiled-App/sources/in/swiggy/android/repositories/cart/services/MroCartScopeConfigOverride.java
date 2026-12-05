package in.swiggy.android.repositories.cart.services;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0083\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0014R\u0011\u0010&\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;", "", "", "maxActiveCarts", "<init>", "(Ljava/lang/Integer;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$repositories", "(Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Integer;)Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getMaxActiveCarts", "getMaxActiveCarts$annotations", "()V", "getAllowsMultiCart", "()Z", "allowsMultiCart", "Companion", "$serializer", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
final /* data */ class MroCartScopeConfigOverride {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Integer maxActiveCarts;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/repositories/cart/services/MroCartScopeConfigOverride;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MroCartScopeConfigOverride$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MroCartScopeConfigOverride(int i2, Integer num, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.maxActiveCarts = null;
        } else {
            this.maxActiveCarts = num;
        }
    }

    public static /* synthetic */ MroCartScopeConfigOverride copy$default(MroCartScopeConfigOverride mroCartScopeConfigOverride, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = mroCartScopeConfigOverride.maxActiveCarts;
        }
        return mroCartScopeConfigOverride.copy(num);
    }

    public static /* synthetic */ void getMaxActiveCarts$annotations() {
    }

    public static final /* synthetic */ void write$Self$repositories(MroCartScopeConfigOverride self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        if (!output.o(serialDesc) && self.maxActiveCarts == null) {
            return;
        }
        output.i(serialDesc, 0, o0.f88561a, self.maxActiveCarts);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxActiveCarts() {
        return this.maxActiveCarts;
    }

    @NotNull
    public final MroCartScopeConfigOverride copy(Integer maxActiveCarts) {
        return new MroCartScopeConfigOverride(maxActiveCarts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MroCartScopeConfigOverride) && Intrinsics.e(this.maxActiveCarts, ((MroCartScopeConfigOverride) other).maxActiveCarts);
    }

    public final boolean getAllowsMultiCart() {
        Integer num = this.maxActiveCarts;
        return (num != null ? num.intValue() : 0) > 1;
    }

    public final Integer getMaxActiveCarts() {
        return this.maxActiveCarts;
    }

    public int hashCode() {
        Integer num = this.maxActiveCarts;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public String toString() {
        return "MroCartScopeConfigOverride(maxActiveCarts=" + this.maxActiveCarts + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MroCartScopeConfigOverride() {
        this((Integer) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public MroCartScopeConfigOverride(Integer num) {
        this.maxActiveCarts = num;
    }

    public /* synthetic */ MroCartScopeConfigOverride(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num);
    }
}
