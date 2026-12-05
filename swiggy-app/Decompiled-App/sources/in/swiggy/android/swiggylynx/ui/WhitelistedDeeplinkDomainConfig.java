package in.swiggy.android.swiggylynx.ui;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/WhitelistedDeeplinkDomainConfig;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class WhitelistedDeeplinkDomainConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f65938c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(26)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f65939a;
    public final boolean b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/WhitelistedDeeplinkDomainConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/ui/WhitelistedDeeplinkDomainConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WhitelistedDeeplinkDomainConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WhitelistedDeeplinkDomainConfig(int i2, List list, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, WhitelistedDeeplinkDomainConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65939a = list;
        this.b = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getF65939a() {
        return this.f65939a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhitelistedDeeplinkDomainConfig)) {
            return false;
        }
        WhitelistedDeeplinkDomainConfig whitelistedDeeplinkDomainConfig = (WhitelistedDeeplinkDomainConfig) obj;
        return Intrinsics.e(this.f65939a, whitelistedDeeplinkDomainConfig.f65939a) && this.b == whitelistedDeeplinkDomainConfig.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f65939a.hashCode() * 31);
    }

    public final String toString() {
        return "WhitelistedDeeplinkDomainConfig(whitelistedDomains=" + this.f65939a + ", isFeatureEnabledV2=" + this.b + ")";
    }
}
