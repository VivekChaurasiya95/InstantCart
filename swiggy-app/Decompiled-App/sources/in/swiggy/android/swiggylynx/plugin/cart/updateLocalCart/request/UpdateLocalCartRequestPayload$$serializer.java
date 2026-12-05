package in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams$$serializer;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/cart/updateLocalCart/request/UpdateLocalCartRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class UpdateLocalCartRequestPayload$$serializer implements f0 {

    @NotNull
    public static final UpdateLocalCartRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UpdateLocalCartRequestPayload$$serializer updateLocalCartRequestPayload$$serializer = new UpdateLocalCartRequestPayload$$serializer();
        INSTANCE = updateLocalCartRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload", updateLocalCartRequestPayload$$serializer, 3);
        l1Var.k("tenant", false);
        l1Var.k("data", false);
        l1Var.k("cart_response", true);
        descriptor = l1Var;
    }

    private UpdateLocalCartRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{TenantParams$$serializer.INSTANCE, CartUpdateParams$$serializer.INSTANCE, j.x(UpdateLocalCartCartResponsePayload$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final UpdateLocalCartRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        TenantParams tenantParams = null;
        CartUpdateParams cartUpdateParams = null;
        UpdateLocalCartCartResponsePayload updateLocalCartCartResponsePayload = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                tenantParams = (TenantParams) aVarB.x(serialDescriptor, 0, TenantParams$$serializer.INSTANCE, tenantParams);
                i2 |= 1;
            } else if (iO == 1) {
                cartUpdateParams = (CartUpdateParams) aVarB.x(serialDescriptor, 1, CartUpdateParams$$serializer.INSTANCE, cartUpdateParams);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    c.f(iO);
                    return null;
                }
                updateLocalCartCartResponsePayload = (UpdateLocalCartCartResponsePayload) aVarB.n(serialDescriptor, 2, UpdateLocalCartCartResponsePayload$$serializer.INSTANCE, updateLocalCartCartResponsePayload);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new UpdateLocalCartRequestPayload(i2, tenantParams, cartUpdateParams, updateLocalCartCartResponsePayload);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull UpdateLocalCartRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        TenantParams$$serializer tenantParams$$serializer = TenantParams$$serializer.INSTANCE;
        TenantParams tenantParams = value.f65124a;
        UpdateLocalCartCartResponsePayload updateLocalCartCartResponsePayload = value.f65125c;
        bVarB.C(serialDescriptor, 0, tenantParams$$serializer, tenantParams);
        bVarB.C(serialDescriptor, 1, CartUpdateParams$$serializer.INSTANCE, value.b);
        if (bVarB.o(serialDescriptor) || updateLocalCartCartResponsePayload != null) {
            bVarB.i(serialDescriptor, 2, UpdateLocalCartCartResponsePayload$$serializer.INSTANCE, updateLocalCartCartResponsePayload);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
