package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class UpdateLocalCartRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TenantParams f65124a;
    public final CartUpdateParams b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UpdateLocalCartCartResponsePayload f65125c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateLocalCartRequestPayload$$serializer.INSTANCE;
        }
    }

    public UpdateLocalCartRequestPayload(int i2, TenantParams tenantParams, CartUpdateParams cartUpdateParams, UpdateLocalCartCartResponsePayload updateLocalCartCartResponsePayload) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, UpdateLocalCartRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65124a = tenantParams;
        this.b = cartUpdateParams;
        if ((i2 & 4) == 0) {
            this.f65125c = null;
        } else {
            this.f65125c = updateLocalCartCartResponsePayload;
        }
    }

    public UpdateLocalCartRequestPayload(TenantParams tenantParams, CartUpdateParams cartUpdateParams, UpdateLocalCartCartResponsePayload updateLocalCartCartResponsePayload) {
        tenantParams.getClass();
        this.f65124a = tenantParams;
        this.b = cartUpdateParams;
        this.f65125c = updateLocalCartCartResponsePayload;
    }
}
