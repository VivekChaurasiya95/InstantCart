package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CartItem$$serializer implements f0 {

    @NotNull
    public static final CartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CartItem$$serializer cartItem$$serializer = new CartItem$$serializer();
        INSTANCE = cartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response.CartItem", cartItem$$serializer, 7);
        l1Var.k("itemId", false);
        l1Var.k("meta", false);
        l1Var.k("quantity", false);
        l1Var.k("min", false);
        l1Var.k("max", false);
        l1Var.k("outOfStock", true);
        l1Var.k("serviceLine", false);
        descriptor = l1Var;
    }

    private CartItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, CartItemMeta$$serializer.INSTANCE, o0Var, o0Var, o0Var, h.f88527a, z1Var};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CartItem deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean z2 = false;
        String strM = null;
        CartItemMeta cartItemMeta = null;
        String strM2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    cartItemMeta = (CartItemMeta) aVarB.x(serialDescriptor, 1, CartItemMeta$$serializer.INSTANCE, cartItemMeta);
                    i2 |= 2;
                    break;
                case 2:
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK3 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z2 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM2 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new CartItem(i2, strM, cartItemMeta, iK, iK2, iK3, z2, strM2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull CartItem value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        String str = value.f65283a;
        boolean z = value.f65287f;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.C(serialDescriptor, 1, CartItemMeta$$serializer.INSTANCE, value.b);
        bVarB.u(2, value.f65284c, serialDescriptor);
        bVarB.u(3, value.f65285d, serialDescriptor);
        bVarB.u(4, value.f65286e, serialDescriptor);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 5, z);
        }
        bVarB.z(serialDescriptor, 6, value.f65288g);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
