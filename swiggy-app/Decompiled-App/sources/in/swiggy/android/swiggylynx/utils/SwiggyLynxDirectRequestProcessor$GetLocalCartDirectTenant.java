package in.swiggy.android.swiggylynx.utils;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"in/swiggy/android/swiggylynx/utils/SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66053a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/utils/SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f66053a = null;
        } else {
            this.f66053a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant) && Intrinsics.e(this.f66053a, ((SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant) obj).f66053a);
    }

    public final int hashCode() {
        String str = this.f66053a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("GetLocalCartDirectTenant(cartType=", this.f66053a, ")");
    }
}
