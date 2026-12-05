package in.swiggy.android.swiggylynx.plugin.gifting;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateGiftingCartRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TenantParams f65351a;
    public final UpdateGiftingCartItem b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateGiftingCartRequestPayload$$serializer.INSTANCE;
        }
    }

    public UpdateGiftingCartRequestPayload(int i2, TenantParams tenantParams, UpdateGiftingCartItem updateGiftingCartItem) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, UpdateGiftingCartRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65351a = tenantParams;
        this.b = updateGiftingCartItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateGiftingCartRequestPayload)) {
            return false;
        }
        UpdateGiftingCartRequestPayload updateGiftingCartRequestPayload = (UpdateGiftingCartRequestPayload) obj;
        return Intrinsics.e(this.f65351a, updateGiftingCartRequestPayload.f65351a) && Intrinsics.e(this.b, updateGiftingCartRequestPayload.b);
    }

    public final int hashCode() {
        int iHashCode = this.f65351a.hashCode() * 31;
        UpdateGiftingCartItem updateGiftingCartItem = this.b;
        return iHashCode + (updateGiftingCartItem == null ? 0 : updateGiftingCartItem.hashCode());
    }

    public final String toString() {
        return "UpdateGiftingCartRequestPayload(tenant=" + this.f65351a + ", data=" + this.b + ")";
    }
}
