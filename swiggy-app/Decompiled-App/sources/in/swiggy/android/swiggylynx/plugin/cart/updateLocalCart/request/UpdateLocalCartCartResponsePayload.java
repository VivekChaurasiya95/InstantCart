package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartCartResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateLocalCartCartResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65123a;
    public final l b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartCartResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartCartResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateLocalCartCartResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpdateLocalCartCartResponsePayload(int i2, String str, l lVar) {
        if ((i2 & 1) == 0) {
            this.f65123a = null;
        } else {
            this.f65123a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateLocalCartCartResponsePayload)) {
            return false;
        }
        UpdateLocalCartCartResponsePayload updateLocalCartCartResponsePayload = (UpdateLocalCartCartResponsePayload) obj;
        return Intrinsics.e(this.f65123a, updateLocalCartCartResponsePayload.f65123a) && Intrinsics.e(this.b, updateLocalCartCartResponsePayload.b);
    }

    public final int hashCode() {
        String str = this.f65123a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        l lVar = this.b;
        return iHashCode + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        return "UpdateLocalCartCartResponsePayload(lastUpdatedTimestamp=" + this.f65123a + ", response=" + this.b + ")";
    }
}
